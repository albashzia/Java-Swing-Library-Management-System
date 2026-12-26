package Service;

import Code.ArrayListsManager;
import Code.IssuedBook;
import Code.Member;
import Code.StudyRoom;

import java.util.ArrayList;
import java.util.Locale;

public class MembersService {
    private final ArrayListsManager manager = ArrayListsManager.instance;
    private final ArrayList<Member> members = manager.returnMembersArrayList();

    public ArrayList<Member> getMembers(){
        return new ArrayList<>(members);
    }

    public Member searchMemberById(String id){
        if (id.trim().isEmpty()){
            throw new IllegalArgumentException("Enter a member ID.");
        }
        for (Member member : members){
            if (member.getId().equalsIgnoreCase(id.trim())){
                return member;
            }
        }
        return null;
    }

    public Member requireMember(String id){
        Member member = searchMemberById(id);
        if (member == null){
            throw new IllegalArgumentException("Member not found.");
        }
        return member;
    }

    public ArrayList<Member> searchMemberByName(String name){
        String query = name.trim().toLowerCase(Locale.ROOT);
        if (query.isEmpty()){
            throw new IllegalArgumentException("Enter a member name.");
        }
        ArrayList<Member> matches = new ArrayList<>();
        for (Member member : members){
            if (member.getName().toLowerCase(Locale.ROOT).contains(query)){
                matches.add(member);
            }
        }
        return matches;
    }

    public void registerMember(String id, String name, String phone, String email){
        if (searchMemberById(id) != null){
            throw new IllegalArgumentException("Member ID already exists.");
        }
        if (name.trim().isEmpty()){
            throw new IllegalArgumentException("Enter a member name.");
        }
        String phoneDigits = phone.trim().replace(" ", "").replace("-", "");
        if (!phoneDigits.matches("[+]?[0-9]*(\\([0-9]+\\))?[0-9]+")
                || phone.trim().startsWith("-") || phone.trim().endsWith("-")){
            throw new IllegalArgumentException("Enter a valid phone number.");
        }
        email = email.trim();
        if (email.startsWith(".") || email.contains("..") || email.contains(".@")
                || !email.matches("[^@\\s]+@[^@\\s.]+(?:[.][^@\\s.]+)+")){
            throw new IllegalArgumentException("Enter a valid email address.");
        }
        manager.addMember(new Member(id.trim(), name.trim(), phone.trim(), email));
    }

    public void removeMember(String id){
        Member member = requireMember(id);
        for (IssuedBook loan : manager.returnIssuedBooks()){
            if (loan.getMember() == member){
                throw new IllegalArgumentException("Return this member's books first.");
            }
        }
        for (StudyRoom room : manager.returnRooms()){
            if (room.getReservedByMember() == member){
                throw new IllegalArgumentException("Cancel this member's room reservation first.");
            }
        }
        int index = members.indexOf(member);
        members.remove(index);
        manager.saveChanges(() -> members.add(index, member));
    }
}
