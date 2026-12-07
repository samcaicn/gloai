package com.yunke.common.net.request.material;
public class PublishEventBody implements com.yunke.common.net.request.Body {
    private String content;
    private String groupId;
    private String id;
    private String imagePath;
    private String labels;
    private String labelsValue;
    private String remark;
    private String title;
    private int type;

    public PublishEventBody()
    {
        return;
    }

    public com.yunke.common.net.request.material.PublishEventBody content(String p1)
    {
        this.content = p1;
        return this;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getId()
    {
        return this.id;
    }

    public String getLabels()
    {
        return this.labels;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public int getType()
    {
        return this.type;
    }

    public com.yunke.common.net.request.material.PublishEventBody groupId(String p1)
    {
        this.groupId = p1;
        return this;
    }

    public com.yunke.common.net.request.material.PublishEventBody id(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.material.PublishEventBody imagePath(String p1)
    {
        this.imagePath = p1;
        return this;
    }

    public com.yunke.common.net.request.material.PublishEventBody labels(String p1)
    {
        this.labels = p1;
        return this;
    }

    public com.yunke.common.net.request.material.PublishEventBody labelsValue(String p1)
    {
        this.labelsValue = p1;
        return this;
    }

    public com.yunke.common.net.request.material.PublishEventBody remark(String p1)
    {
        this.remark = p1;
        return this;
    }

    public com.yunke.common.net.request.material.PublishEventBody title(String p1)
    {
        this.title = p1;
        return this;
    }

    public com.yunke.common.net.request.material.PublishEventBody type(int p1)
    {
        this.type = p1;
        return this;
    }
}
