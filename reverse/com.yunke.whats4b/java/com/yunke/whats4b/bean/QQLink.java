package com.yunke.whats4b.bean;
public class QQLink {
    private String desc;
    private Object obj;

    public QQLink()
    {
        return;
    }

    public QQLink(String p1, Object p2)
    {
        this.desc = p1;
        this.obj = p2;
        return;
    }

    public String getDesc()
    {
        return this.desc;
    }

    public Object getObj()
    {
        return this.obj;
    }

    public void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public void setObj(Object p1)
    {
        this.obj = p1;
        return;
    }
}
