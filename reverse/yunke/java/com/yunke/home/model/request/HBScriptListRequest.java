package com.yunke.home.model.request;
public final class HBScriptListRequest {
    private final int page;
    private final int rn;
    private final java.util.List scriptIds;

    public HBScriptListRequest()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public HBScriptListRequest(java.util.List p1, int p2, int p3)
    {
        this.scriptIds = p1;
        this.page = p2;
        this.rn = p3;
        return;
    }

    public synthetic HBScriptListRequest(java.util.List p1, int p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 10;
        }
        this(p1, p2, p3);
        return;
    }

    public final int getPage()
    {
        return this.page;
    }

    public final int getRn()
    {
        return this.rn;
    }

    public final java.util.List getScriptIds()
    {
        return this.scriptIds;
    }
}
