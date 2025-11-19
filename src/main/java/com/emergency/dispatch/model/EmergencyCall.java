package com.emergency.dispatch.model;

import javax.persistence.*;

@Entity
public class EmergencyCall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String callerName;
    private String location;
    private String type;
    private int priority;

    @ManyToOne
    @JoinColumn(name = "dispatcher_id")
    private DispatcherUser dispatcherUser;

    public EmergencyCall() {}

    public EmergencyCall(String callerName, String location, String type, int priority, DispatcherUser dispatcherUser) {
        this.callerName = callerName;
        this.location = location;
        this.type = type;
        this.priority = priority;
        this.dispatcherUser = dispatcherUser;
    }

    public Long getId() {
        return id;
    }

    public String getCallerName() {
        return callerName;
    }

    public void setCallerName(String callerName) {
        this.callerName = callerName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public DispatcherUser getDispatcherUser() {
        return dispatcherUser;
    }

    public void setDispatcherUser(DispatcherUser dispatcherUser) {
        this.dispatcherUser = dispatcherUser;
    }
}
