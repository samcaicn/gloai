package com.yunke.helper.task.data;
public class VoiceCollectEntity implements x2.b {
    private String desc;
    private String path;
    private String title;
    private String url;

    public VoiceCollectEntity()
    {
        return;
    }

    public com.yunke.helper.task.data.VoiceCollectEntity desc(String p1)
    {
        this.desc = p1;
        return this;
    }

    public String getDesc()
    {
        return this.desc;
    }

    public String getPath()
    {
        return this.path;
    }

    public String getTitle()
    {
        return this.title;
    }

    public String getUrl()
    {
        return this.url;
    }

    public com.yunke.helper.task.data.VoiceCollectEntity path(String p1)
    {
        this.path = p1;
        return this;
    }

    public void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public void setPath(String p1)
    {
        this.path = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public com.yunke.helper.task.data.VoiceCollectEntity title(String p1)
    {
        this.title = p1;
        return this;
    }

    public com.yunke.helper.task.data.VoiceCollectEntity url(String p1)
    {
        this.url = p1;
        return this;
    }
}
