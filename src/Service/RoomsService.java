package Service;

import Code.ArrayListsManager;
import Code.Member;
import Code.StudyRoom;
import java.util.ArrayList;

public class RoomsService {
    private final ArrayListsManager manager = ArrayListsManager.instance;
    private final MembersService members = new MembersService();

    public ArrayList<StudyRoom> getRooms(){
        return manager.returnRooms();
    }

    public StudyRoom checkRoomStatus(String number){
        for (StudyRoom room : getRooms()){
            if (room.getRoomNo().equals(number.trim())){
                return room;
            }
        }
        throw new IllegalArgumentException("Enter a room number listed in Show Rooms.");
    }

    public void reserveRoom(String number, String memberId){
        StudyRoom room = checkRoomStatus(number);
        if (room.isReserved()){
            throw new IllegalArgumentException("Room already reserved.");
        }
        room.reserve(members.requireMember(memberId));
        manager.saveChanges(room::cancelReservation);
    }

    public void cancelReservation(String number){
        StudyRoom room = checkRoomStatus(number);
        if (!room.isReserved()){
            throw new IllegalArgumentException("This room has no reservation.");
        }
        Member member = room.getReservedByMember();
        room.cancelReservation();
        manager.saveChanges(() -> room.reserve(member));
    }
}
