package com.yunke.whats4b.bean;
public class MessageEvent {
    String message;

    public MessageEvent()
    {
        return;
    }

    public String getMessage()
    {
        return this.message;
    }

    public com.yunke.whats4b.bean.MessageEvent message(String p1)
    {
        this.message = p1;
        return this;
    }
}
