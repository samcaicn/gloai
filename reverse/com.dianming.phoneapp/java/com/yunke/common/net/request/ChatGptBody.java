package com.yunke.common.net.request;
public class ChatGptBody implements com.yunke.common.net.request.Body {
    private String question;

    public ChatGptBody()
    {
        return;
    }

    public String getQuestion()
    {
        return this.question;
    }

    public com.yunke.common.net.request.ChatGptBody setQuestion(String p1)
    {
        this.question = p1;
        return this;
    }
}
