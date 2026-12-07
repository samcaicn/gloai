package com.yunke.auxiliary.bean;
public class ChatBean implements java.io.Serializable {
    private static final long serialVersionUID = 1;
    private String content;
    private boolean isNew;
    private String itemId;
    private java.util.List keywords;
    private com.yunke.auxiliary.bean.ChatEnum type;

    public ChatBean()
    {
        this.isNew = 0;
        return;
    }

    public ChatBean(String p1, com.yunke.auxiliary.bean.ChatEnum p2)
    {
        this.content = p1;
        this.type = p2;
        this.isNew = 0;
        return;
    }

    public ChatBean(String p1, com.yunke.auxiliary.bean.ChatEnum p2, boolean p3)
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

    public String getItemId()
    {
        return this.itemId;
    }

    public java.util.List getKeywords()
    {
        return this.keywords;
    }

    public com.yunke.auxiliary.bean.ChatEnum getType()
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

    public void setItemId(String p1)
    {
        this.itemId = p1;
        return;
    }

    public void setKeywords(java.util.List p1)
    {
        this.keywords = p1;
        return;
    }

    public void setNew(boolean p1)
    {
        this.isNew = p1;
        return;
    }

    public void setType(com.yunke.auxiliary.bean.ChatEnum p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        return new StringBuilder("ChatBean{content=\'").append(this.content).append("\', type=").append(this.type).append(", isNew=").append(this.isNew).append(", keywords=").append(this.keywords).append(125).toString();
    }
}
