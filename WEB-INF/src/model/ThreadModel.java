package model;

import java.sql.Timestamp;

public class ThreadModel {
    private String id;
    private String title;
    private String description;
    private String uid;
    private String uname;
    private Timestamp date;
    private int cmCount;

    public void setId(String id) {
        this.id = id;
    }
    public String getId() {
        return id; 
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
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

    public void setDate(Timestamp date) {
        this.date = date;
    }
    public Timestamp getDate() {
        return date;
    }

    public void setCmCount(int cmCount) {
        this.cmCount = cmCount;
    }
    public int getCmCount() {
        return cmCount;
    }
}