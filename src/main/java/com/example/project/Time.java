package com.example.project;


public class Time{
    //PRIVATE INSTANCE VARIABLES HERE
    private int hour;
    private int minute;
    private int seconds;
    //CONSTRUCTOR HERE 
    //constructure should take in 3 parameters (int hour, int minute, int seconds)
    public Time(int hour, int minute, int seconds) {
        this.hour = hour;
        this.minute = minute;
        this.seconds = seconds;
    }

    //GETTERS 

 

    public String info(){
        hour 
        return "";
    }


    public void tick(){
        seconds++;
        if (seconds == 60) {
            seconds = 0;
            minute++;
        } 
        if (minute == 60) {
            minute = 0;
            hour++;
        }
        if (hour == 24) {
            hour = 0;
        }
    }


    public void add(Time time2){
       this.hour += time2.hour;
       this.minute += time2.minute;
       this.seconds += time2.minute;
        if (seconds >= 60) {
            seconds -= 60;
            minute++;
        } 
        if (minute >= 60) {
            minute -= 60;
            hour++;
        }
        if (hour >= 24) {
            hour -= 24;
        }
       
    }
}

