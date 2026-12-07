package com.yunke.whats4b.bean;
public class VoiceResponse {
    String filename;
    String owner;

    public VoiceResponse()
    {
        return;
    }

    public VoiceResponse(String p1, String p2)
    {
        this.filename = p1;
        this.owner = p2;
        return;
    }

    public String getFilename()
    {
        return this.filename;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public void setFilename(String p1)
    {
        this.filename = p1;
        return;
    }

    public void setOwner(String p1)
    {
        this.owner = p1;
        return;
    }

    public String toString()
    {
        return new StringBuilder().append("owner: ").append(this.owner).append(",filename: ").append(this.filename).toString();
    }
}
