package com.beemail;


public class Message {
    private Message id;
    private long timestamp;
    private String content;
    private boolean isDelivered;
    private boolean isRead;



    //    Constructors
    public Message(Message id, long timestamp, String content, boolean isDelivered, boolean isRead) {
        this.id = id;
        this.timestamp = timestamp;
        this.content = content;
        this.isDelivered = isDelivered;
        this.isRead = isRead;
    }

    // Return Message Content to Console
    public static String returnMessageContents(App app, Message message){
        return String.format("Message ID: %s %nTimeStamp: %d%nContent: %s%n Delivered: %b%nRead: %b",
                message.id, message.timestamp, message.content, message.isDelivered, message.isRead);

    }



    //Getters and Setters

    public Message getId() {
        return id;
    }

    public void setId(Message id) {
        this.id = id;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isDelivered() {
        return isDelivered;
    }

    public void setDelivered(boolean delivered) {
        isDelivered = delivered;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }
}
