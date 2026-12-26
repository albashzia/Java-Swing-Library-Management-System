package Code;

import java.io.Serializable;

public class StudyRoom implements Serializable {
    private String roomNo;
    private Member reservedByMember;

    StudyRoom(){
        this.roomNo = null;
        this.reservedByMember = null;
    }

    StudyRoom(String roomNo, Member reservedByMember){
        this.roomNo = roomNo;
        this.reservedByMember = reservedByMember;
    }

    public String getRoomNo(){
        return roomNo;
    }

    public boolean isReserved(){
        return reservedByMember != null;
    }

    public Member getReservedByMember(){
        return reservedByMember;
    }

    public void reserve(Member member){
        reservedByMember = member;
    }

    public void cancelReservation(){
        reservedByMember = null;
    }
}
