package com.yunke.common.net.request;
public class FriendWxNicknameBody implements com.yunke.common.net.request.Body {
    private String friendWxNickname;

    public FriendWxNicknameBody()
    {
        return;
    }

    public com.yunke.common.net.request.FriendWxNicknameBody friendWxNickname(String p1)
    {
        this.friendWxNickname = p1;
        return this;
    }
}
