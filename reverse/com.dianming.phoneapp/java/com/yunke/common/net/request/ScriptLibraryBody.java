package com.yunke.common.net.request;
public class ScriptLibraryBody implements com.yunke.common.net.request.Body {
    private String groupId;
    private java.util.List ids;
    private String keyword;
    private int pageNum;
    private int pageSize;

    public ScriptLibraryBody()
    {
        return;
    }

    public com.yunke.common.net.request.ScriptLibraryBody ids(java.util.List p1)
    {
        this.ids = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptLibraryBody setGroupId(String p1)
    {
        this.groupId = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptLibraryBody setKeyword(String p1)
    {
        this.keyword = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptLibraryBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptLibraryBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
