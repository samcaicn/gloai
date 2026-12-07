package com.yunke.common.net.entity;
public class AppTaskHistoryInfoContentModel {
    private String content;
    private String remark;
    private String title;
    private int type;

    public AppTaskHistoryInfoContentModel()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public String getTitle()
    {
        return this.title;
    }

    public int getType()
    {
        return this.type;
    }

    public void setContent(String p1)
    {
        this.content = p1;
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

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
