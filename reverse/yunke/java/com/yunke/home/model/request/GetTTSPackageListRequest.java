package com.yunke.home.model.request;
public final class GetTTSPackageListRequest {
    private final boolean isPage;
    private final String packageName;
    private final int pageNum;
    private final int pageSize;
    private final int status;

    public GetTTSPackageListRequest()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public GetTTSPackageListRequest(int p1, int p2, int p3, boolean p4, String p5)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.status = p3;
        this.isPage = p4;
        this.packageName = p5;
        return;
    }

    public synthetic GetTTSPackageListRequest(int p2, int p3, int p4, boolean p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 20;
        }
        if ((p7 & 2) != 0) {
            p3 = 1;
        }
        if ((p7 & 4) != 0) {
            p4 = 1;
        }
        if ((p7 & 8) != 0) {
            p5 = 1;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public final String getPackageName()
    {
        return this.packageName;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final boolean isPage()
    {
        return this.isPage;
    }
}
