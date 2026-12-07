package com.yunke.common.net.request;
public class WeWorkAutoFriendBody implements com.yunke.common.net.request.Body {
    private int pageSize;
    private String taskKey;

    public WeWorkAutoFriendBody()
    {
        return;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public String getTaskKey()
    {
        return this.taskKey;
    }

    public com.yunke.common.net.request.WeWorkAutoFriendBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.WeWorkAutoFriendBody setTaskKey(String p1)
    {
        this.taskKey = p1;
        return this;
    }
}
