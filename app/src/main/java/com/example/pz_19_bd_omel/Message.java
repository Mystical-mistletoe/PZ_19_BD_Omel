package com.example.pz_19_bd_omel;

public class Message {
    private String text;
    private boolean sent, delivered, read;
    public Message(String text) {
        this.text = text;
        this.sent = true;       // по умолчанию отправлено
        this.delivered = false;
        this.read = false;
    }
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
}
