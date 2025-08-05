package service;

import model.Member;
import java.util.ArrayList;
import java.util.List;

public class MemberService {
    private List<Member> members = new ArrayList<>();

    public MemberService() {
        FileStorageService.loadMembers(members);
    }

    public void addMember(String name, String dateJoined) {
        // Auto-generate member ID
        String newId = "101"; // Default starting ID
        if (!members.isEmpty()) {
            Member lastMember = members.get(members.size() - 1);
            int lastId = Integer.parseInt(lastMember.getId());
            newId = String.valueOf(lastId + 1);
        }

        Member member = new Member(newId, name, dateJoined, 0.0);
        members.add(member);
        FileStorageService.saveMembers(members);
        System.out.println("aMember added successfully! ID = " + newId);
    }

    public void viewAllMembers() {
        System.out.println("==== Members List ====");
        for (Member m : members) {
            System.out.println(m);
        }
    }

    public Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    public void updateMembersFile() {
        FileStorageService.saveMembers(members);
    }

    public List<Member> getMembers() {
        return members;
    }
}
