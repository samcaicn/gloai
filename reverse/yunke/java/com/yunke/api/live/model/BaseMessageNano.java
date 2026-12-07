package com.yunke.api.live.model;
public class BaseMessageNano {
    private Boolean isAnchor;
    private com.yunke.api.live.model.LivePlatform livePlatform;
    private long time;
    private String userId;
    private String userName;

    public BaseMessageNano()
    {
        this.livePlatform = com.yunke.api.live.model.LivePlatform.CUSTOM;
        return;
    }

    public final com.yunke.api.live.model.LivePlatform getLivePlatform()
    {
        return this.livePlatform;
    }

    public final long getTime()
    {
        return this.time;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getUserName()
    {
        return this.userName;
    }

    public final Boolean isAnchor()
    {
        return this.isAnchor;
    }

    public final void setAnchor(Boolean p1)
    {
        this.isAnchor = p1;
        return;
    }

    public final void setLivePlatform(com.yunke.api.live.model.LivePlatform p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.livePlatform = p2;
        return;
    }

    public final void setTime(long p1)
    {
        this.time = p1;
        return;
    }

    public final void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public final void setUserName(String p1)
    {
        this.userName = p1;
        return;
    }
}
