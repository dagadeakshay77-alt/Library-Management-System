package com.tka.june16;

public abstract class Member {
	
	protected int memberId;
    protected String name;
    protected String phone;
    protected int maxBooksAllowed;

    public Member(int memberId, String name, String phone) {
        this.memberId = memberId;
        this.name = name;
        this.phone = phone;
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public int getMaxBooksAllowed() { return maxBooksAllowed; }

    public void displayMember() {
        System.out.println(memberId + " | " + name + " | " + phone + " | Limit: " + maxBooksAllowed);
    }
}

class StudentMember extends Member {
    public StudentMember(int memberId, String name, String phone) {
        super(memberId, name, phone);
        this.maxBooksAllowed = 2;
    }
}

class TeacherMember extends Member {
    public TeacherMember(int memberId, String name, String phone) {
        super(memberId, name, phone);
        this.maxBooksAllowed = 5;
    }
}

