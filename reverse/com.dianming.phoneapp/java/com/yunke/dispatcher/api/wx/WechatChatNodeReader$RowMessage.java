package com.yunke.dispatcher.api.wx;
 class WechatChatNodeReader$RowMessage {
    private final String content;
    private final boolean isFriend;
    private final String nickName;

    private WechatChatNodeReader$RowMessage(boolean p1, String p2, String p3)
    {
        this.isFriend = p1;
        this.nickName = p2;
        this.content = p3;
        return;
    }

    synthetic WechatChatNodeReader$RowMessage(boolean p1, String p2, String p3, com.yunke.dispatcher.api.wx.a p4)
    {
        this(p1, p2, p3);
        return;
    }

    static bridge synthetic String a(com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage p0)
    {
        return p0.content;
    }

    static bridge synthetic boolean b(com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage p0)
    {
        return p0.isFriend;
    }

    static bridge synthetic String c(com.yunke.dispatcher.api.wx.WechatChatNodeReader$RowMessage p0)
    {
        return p0.nickName;
    }
}
