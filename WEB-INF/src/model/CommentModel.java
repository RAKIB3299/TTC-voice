package model;

import java.sql.Timestamp;

public class CommentModel {
    private int id; 
    private int thId;
    private String uid;
    private String uname;
    private String talk;
    private Timestamp date;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setThId(int thId) {
        this.thId = thId;
    }

    public int getThId() {
        return thId;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }
    public String getUid() {
        return uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }
    public String getUname() {
        return uname;
    }

    public void setTalk(String talk) {
        this.talk = talk;
    }
    public String getTalk() {
        return talk; 
    }

    public void setDate(Timestamp date) {
        this.date = date;
    }
    public Timestamp getDate() {
        return date;
    }
}