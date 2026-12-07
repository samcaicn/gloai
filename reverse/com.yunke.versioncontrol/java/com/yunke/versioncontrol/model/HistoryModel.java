package com.yunke.versioncontrol.model;
public class HistoryModel {
    private java.util.List content;
    private String dataStr;

    public HistoryModel()
    {
        return;
    }

    public HistoryModel(String p1, java.util.List p2)
    {
        this.dataStr = p1;
        this.content = p2;
        return;
    }

    public java.util.List getContent()
    {
        return this.content;
    }

    public String getDataStr()
    {
        return this.dataStr;
    }

    public void setContent(java.util.List p1)
    {
        this.content = p1;
        return;
    }

    public void setDataStr(String p1)
    {
        this.dataStr = p1;
        return;
    }

    public String toString()
    {
        String v0_2 = new StringBuilder("HistoryModel{dataStr=\'");
        v0_2.append(this.dataStr);
        v0_2.append("\', content=");
        v0_2.append(this.content);
        v0_2.append(125);
        return v0_2.toString();
    }
}
