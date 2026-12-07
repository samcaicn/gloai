package com.yunke.common.net.request.probe;
public class ArticleLibraryBody implements com.yunke.common.net.request.Body {
    private String keyWord;
    private int pageNum;
    private int pageSize;
    private int type;

    public ArticleLibraryBody()
    {
        this.type = 3;
        return;
    }

    public com.yunke.common.net.request.probe.ArticleLibraryBody setKeyWord(String p1)
    {
        this.keyWord = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.ArticleLibraryBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.ArticleLibraryBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
