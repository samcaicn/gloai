package com.yunke.common.net.request;
public class ChatGptMessageBody implements com.yunke.common.net.request.Body, java.io.Serializable {
    private String content;
    private String role;

    public ChatGptMessageBody()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getRole()
    {
        return this.role;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setRole(String p1)
    {
        this.role = p1;
        return;
    }
}
