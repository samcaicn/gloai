package com.yunke.dispatcher.api.wx.bean;
public class WxChatBox implements java.io.Serializable {
    private static final long serialVersionUID = 8138705470738149757;
    private boolean isChatGroup;
    private String packageName;
    private final java.util.List wxChatMessages;

    public WxChatBox()
    {
        this.isChatGroup = 0;
        this.packageName = "";
        this.wxChatMessages = new java.util.ArrayList();
        return;
    }

    public declared_synchronized void addWxChatMessages(com.yunke.dispatcher.api.wx.bean.WxChatBox$WxChatMessage p2)
    {
        this.wxChatMessages.add(p2);
        return;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.dispatcher.api.wx.bean.WxChatBox)) {
                if ((this.isChatGroup != ((com.yunke.dispatcher.api.wx.bean.WxChatBox) p5).isChatGroup) || ((!java.util.Objects.equals(this.packageName, ((com.yunke.dispatcher.api.wx.bean.WxChatBox) p5).packageName)) || (!java.util.Objects.equals(this.wxChatMessages, ((com.yunke.dispatcher.api.wx.bean.WxChatBox) p5).wxChatMessages)))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public String getPackageName()
    {
        return this.packageName;
    }

    public declared_synchronized java.util.List getWxChatMessages()
    {
        return new java.util.ArrayList(this.wxChatMessages);
    }

    public int hashCode()
    {
        return java.util.Objects.hash(new Object[] {Boolean.valueOf(this.isChatGroup), this.packageName, this.wxChatMessages}));
    }

    public boolean isChatGroup()
    {
        return this.isChatGroup;
    }

    public void setChatGroup(boolean p1)
    {
        this.isChatGroup = p1;
        return;
    }

    public void setPackageName(String p1)
    {
        if (p1 == null) {
            p1 = "";
        }
        this.packageName = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WxChatBox{isChatGroup=");
        v0_1.append(this.isChatGroup);
        v0_1.append(", packageName=\'");
        v0_1.append(this.packageName);
        v0_1.append(39);
        v0_1.append(", wxChatMessages=");
        v0_1.append(this.wxChatMessages);
        v0_1.append(125);
        return v0_1.toString();
    }
}
