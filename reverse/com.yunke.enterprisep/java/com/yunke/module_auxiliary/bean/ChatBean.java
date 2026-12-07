package com.yunke.module_auxiliary.bean;
public class ChatBean implements java.io.Serializable {
    private static final long serialVersionUID = 1;
    private String content;
    private boolean isNew;
    private com.yunke.module_auxiliary.bean.ChatEnum type;

    public ChatBean()
    {
        this.isNew = 0;
        return;
    }

    public ChatBean(String p1, com.yunke.module_auxiliary.bean.ChatEnum p2)
    {
        this.content = p1;
        this.type = p2;
        this.isNew = 0;
        return;
    }

    public ChatBean(String p1, com.yunke.module_auxiliary.bean.ChatEnum p2, boolean p3)
    {
        this.content = p1;
        this.type = p2;
        this.isNew = p3;
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public com.yunke.module_auxiliary.bean.ChatEnum getType()
    {
        return this.type;
    }

    public boolean isNew()
    {
        return this.isNew;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setNew(boolean p1)
    {
        this.isNew = p1;
        return;
    }

    public void setType(com.yunke.module_auxiliary.bean.ChatEnum p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_2 = new StringBuilder("ChatBean{content=\'");
        v0_2.append(this.content);
        v0_2.append("\', type=");
        v0_2.append(this.type);
        v0_2.append(", isNew=");
        return androidx.constraintlayout.core.motion.utils.a.r(v0_2, this.isNew, 125);
    }
}
