package com.yunke.home.model.request;
public final class GetRemoteGroupRequest {
    private final int pageNum;
    private final int pageSize;
    private final String source;

    public GetRemoteGroupRequest()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public GetRemoteGroupRequest(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "source");
        this.source = p2;
        this.pageNum = p3;
        this.pageSize = p4;
        return;
    }

    public synthetic GetRemoteGroupRequest(String p1, int p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = "3";
        }
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 20;
        }
        this(p1, p2, p3);
        return;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final String getSource()
    {
        return this.source;
    }
}
