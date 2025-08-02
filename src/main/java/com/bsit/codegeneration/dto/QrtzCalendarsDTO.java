package com.bsit.codegeneration.dto;

public class QrtzCalendarsDTO {

    private String schedName;

    private String calendarName;

    private String calendar;

    public String getSchedName() {
        return schedName;
    }

    public void setSchedName(String schedName) {
        this.schedName = schedName;
    }

    public String getCalendarName() {
        return calendarName;
    }

    public void setCalendarName(String calendarName) {
        this.calendarName = calendarName;
    }

    public String getCalendar() {
        return calendar;
    }

    public void setCalendar(String calendar) {
        this.calendar = calendar;
    }

    public static class Builder {

        private QrtzCalendarsDTO instance = new QrtzCalendarsDTO();;

        public Builder schedName(String schedName) {
            instance.setSchedName(schedName);
            return this;
        }

        public Builder calendarName(String calendarName) {
            instance.setCalendarName(calendarName);
            return this;
        }

        public Builder calendar(String calendar) {
            instance.setCalendar(calendar);
            return this;
        }

        public QrtzCalendarsDTO build() {
            return instance;
        }
    }
}
