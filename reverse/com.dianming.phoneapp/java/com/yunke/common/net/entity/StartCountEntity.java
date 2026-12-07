package com.yunke.common.net.entity;
public class StartCountEntity implements x2.b {
    private int mChattingFromFriendCount;
    private int mChattingFromGroupCount;

    public StartCountEntity()
    {
        return;
    }

    public int getmChattingFromFriendCount()
    {
        return this.mChattingFromFriendCount;
    }

    public int getmChattingFromGroupCount()
    {
        return this.mChattingFromGroupCount;
    }

    public void setmChattingFromFriendCount(int p1)
    {
        this.mChattingFromFriendCount = p1;
        return;
    }

    public void setmChattingFromGroupCount(int p1)
    {
        this.mChattingFromGroupCount = p1;
        return;
    }
}
