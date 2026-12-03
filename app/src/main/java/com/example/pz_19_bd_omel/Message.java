package com.example.pz_19_bd_omel;

public class Message {
    private String key;
    private String text;
    private String sender;
    private boolean sent;
    private boolean delivered;
    private boolean read;

    public Message() { }

    public Message(String text, String sender) {
        this.text = text;
        this.sender = sender;
        this.sent = true;
        this.delivered = false;
        this.read = false;
    }
    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public boolean isSent() { return sent; }
    public void setSent(boolean sent) { this.sent = sent; }
    public boolean isDelivered() { return delivered; }
    public void setDelivered(boolean delivered) { this.delivered = delivered; }
    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }

    // Возвращает текстовую метку статуса
    public String getStatusText() {
        if (read) return "Прочитано";
        if (delivered) return "Доставлено";
        return "Отправлено";
    }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
}
