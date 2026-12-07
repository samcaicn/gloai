package com.yunke.common.net.request;
public class ChatGptQuestionBody implements com.yunke.common.net.request.Body, java.io.Serializable {
    private String filename;
    private String introduction;
    private String question;

    public ChatGptQuestionBody()
    {
        return;
    }

    public String getFilename()
    {
        return this.filename;
    }

    public String getIntroduction()
    {
        return this.introduction;
    }

    public String getQuestion()
    {
        return this.question;
    }

    public com.yunke.common.net.request.ChatGptQuestionBody setFilename(String p1)
    {
        this.filename = p1;
        return this;
    }

    public com.yunke.common.net.request.ChatGptQuestionBody setIntroduction(String p1)
    {
        this.introduction = p1;
        return this;
    }

    public com.yunke.common.net.request.ChatGptQuestionBody setQuestion(String p1)
    {
        this.question = p1;
        return this;
    }
}
