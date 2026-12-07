package com.yunke.common.net.entity;
public class MaterialInfoEntity implements x2.b {
    private String content;
    private String imagePath;
    private String remark;
    private String title;
    private String type;

    public MaterialInfoEntity()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getImagePath()
    {
        return this.imagePath;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public String getTitle()
    {
        return this.title;
    }

    public String getType()
    {
        return this.type;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setImagePath(String p1)
    {
        this.imagePath = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }
}
