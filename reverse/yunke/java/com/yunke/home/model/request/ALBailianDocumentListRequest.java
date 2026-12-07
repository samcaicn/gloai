package com.yunke.home.model.request;
public final class ALBailianDocumentListRequest {
    private final String documentName;
    private final String indexId;
    private final int pageNum;
    private final int pageSize;

    public ALBailianDocumentListRequest(String p2, int p3, int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "indexId");
        this.indexId = p2;
        this.pageNum = p3;
        this.pageSize = p4;
        this.documentName = p5;
        return;
    }

    public synthetic ALBailianDocumentListRequest(String p1, int p2, int p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = 50;
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public final String getDocumentName()
    {
        return this.documentName;
    }

    public final String getIndexId()
    {
        return this.indexId;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }
}
