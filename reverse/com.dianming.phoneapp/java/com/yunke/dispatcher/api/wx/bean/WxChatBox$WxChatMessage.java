package com.yunke.dispatcher.api.wx.bean;
public class WxChatBox$WxChatMessage implements java.io.Serializable {
    public static final int TYPE_USER_LEFT = 1;
    public static final int TYPE_USER_RIGHT = 2;
    private static final long serialVersionUID = 7183355992932846910;
    private int id;
    private String msg;
    private String user;
    private int userType;

    public WxChatBox$WxChatMessage()
    {
        this.id = -1;
        this.userType = 1;
        this.user = "";
        this.msg = "";
        return;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.dispatcher.api.wx.bean.WxChatBox$WxChatMessage)) {
                if ((this.id != ((com.yunke.dispatcher.api.wx.bean.WxChatBox$WxChatMessage) p5).id) || ((this.userType != ((com.yunke.dispatcher.api.wx.bean.WxChatBox$WxChatMessage) p5).userType) || ((!java.util.Objects.equals(this.user, ((com.yunke.dispatcher.api.wx.bean.WxChatBox$WxChatMessage) p5).user)) || (!java.util.Objects.equals(this.msg, ((com.yunke.dispatcher.api.wx.bean.WxChatBox$WxChatMessage) p5).msg))))) {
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

    public int getId()
    {
        return this.id;
    }

    public String getMsg()
    {
        return this.msg;
    }

    public String getUser()
    {
        return this.user;
    }

    public int getUserType()
    {
        return this.userType;
    }

    public int hashCode()
    {
        return java.util.Objects.hash(new Object[] {Integer.valueOf(this.id), Integer.valueOf(this.userType), this.user, this.msg}));
    }

    public void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public void setMsg(String p1)
    {
        this.msg = p1;
        return;
    }

    public void setUser(String p1)
    {
        this.user = p1;
        return;
    }

    public void setUserType(int p1)
    {
        this.userType = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WxChatMessage{id=");
        v0_1.append(this.id);
        v0_1.append(", userType=");
        v0_1.append(this.userType);
        v0_1.append(", user=\'");
        v0_1.append(this.user);
        v0_1.append(39);
        v0_1.append(", msg=\'");
        v0_1.append(this.msg);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
