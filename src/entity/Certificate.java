package entity;

import java.time.LocalDate;

public class Certificate{
    private String id;
    private String name;
    private String rank;
    private LocalDate date;

    public Certificate(String id, String name, String rank, LocalDate date){
        this.id = id;
        this.name = name;
        this.rank = rank;
        this.date = date;
    }

    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getRank(){
        return rank;
    }
    public LocalDate getDate(){
        return date;
    }
}