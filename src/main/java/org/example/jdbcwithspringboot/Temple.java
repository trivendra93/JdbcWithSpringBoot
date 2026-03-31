package org.example.jdbcwithspringboot;

public class Temple {
    private int tid;
    private String tname;

    public int getTid() {
        return tid;
    }

    public void setTid(int tid) {
        this.tid = tid;
    }

    public String getTname() {
        return tname;
    }

    public void setTname(String tname) {
        this.tname = tname;
    }

    public Temple(int tid, String tname) {
        this.tid = tid;
        this.tname = tname;
    }

    public Temple() {
    }

    @Override
    public String toString() {
        return "Temple{" +
                "tid=" + tid +
                ", tname='" + tname + '\'' +
                '}';
    }
}
