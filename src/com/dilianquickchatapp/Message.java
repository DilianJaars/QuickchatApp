
package com.dilianquickchatapp;
public class Message {
    private String id,hash,recipient,text;
    public Message(String id,String hash,String recipient,String text){
        this.id=id; this.hash=hash; this.recipient=recipient; this.text=text;
    }
    public String getMessageID(){ return id; }
    public String getMessageHash(){ return hash; }
    public String getRecipient(){ return recipient; }
    public String getMessageText(){ return text; }
}
