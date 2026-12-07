package com.yunke.helper.script.friendinfo;
public final class WechatFriendInfoFetcher implements com.yunke.helper.script.friendinfo.FriendInfoFetcher {
    public static final com.yunke.helper.script.friendinfo.WechatFriendInfoFetcher a;
    public static final int b;

    static WechatFriendInfoFetcher()
    {
        com.yunke.helper.script.friendinfo.WechatFriendInfoFetcher.a = new com.yunke.helper.script.friendinfo.WechatFriendInfoFetcher();
        return;
    }

    private WechatFriendInfoFetcher()
    {
        return;
    }

    public Object a(com.yunke.helper.script.friendinfo.FetchContext p3, kotlin.coroutines.Continuation p4)
    {
        return com.yunke.helper.script.wechat.WechatGetFriendInfoScript.a.c(p3.g(), p3.h(), p4);
    }

    public Object b(com.yunke.helper.script.friendinfo.FetchContext p3, kotlin.coroutines.Continuation p4)
    {
        return com.yunke.helper.script.wechat.WechatGetFriendInfoScript.a.a(p3.g(), p3.h(), p4);
    }
}
