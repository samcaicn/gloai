package com.yunke.home.model.request;
public final class ALDigitalEmployeeListRequest {
    private final String name;
    private final int pageNum;
    private final int pageSize;

    public ALDigitalEmployeeListRequest()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ALDigitalEmployeeListRequest(int p1, int p2, String p3)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.name = p3;
        return;
    }

    public synthetic ALDigitalEmployeeListRequest(int p1, int p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 1;
        }
        if ((p4 & 2) != 0) {
            p2 = 50;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public final String getName()
    {
        return this.name;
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
