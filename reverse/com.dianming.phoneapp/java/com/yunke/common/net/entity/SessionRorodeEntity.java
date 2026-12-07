package com.yunke.common.net.entity;
public class SessionRorodeEntity {
    private String content;
    private String desc;
    private String name;
    private String readState;
    private int type;

    public SessionRorodeEntity()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getDesc()
    {
        return this.desc;
    }

    public String getName()
    {
        return this.name;
    }

    public String getReadState()
    {
        return this.readState;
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

    public void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setReadState(String p1)
    {
        this.readState = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("SessionRorodeEntity{name=\'");
        v0_1.append(this.name);
        v0_1.append(39);
        v0_1.append(", content=\'");
        v0_1.append(this.content);
        v0_1.append(39);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(125);
        return v0_1.toString();
    }
}
