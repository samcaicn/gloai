package com.yunke.repository.body;
public final class SyncFriendCommunicationTimeBody {
    private String communicationTime;
    private String friendWxId;
    private String userWxId;

    public SyncFriendCommunicationTimeBody()
    {
        return;
    }

    public final String getCommunicationTime()
    {
        return this.communicationTime;
    }

    public final String getFriendWxId()
    {
        return this.friendWxId;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public final void setCommunicationTime(String p1)
    {
        this.communicationTime = p1;
        return;
    }

    public final void setFriendWxId(String p1)
    {
        this.friendWxId = p1;
        return;
    }

    public final void setUserWxId(String p1)
    {
        this.userWxId = p1;
        return;
    }
}
