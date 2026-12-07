package com.yunke.home.model.request;
public final class GetDatasetListRequest {
    private final String company_code;
    private final int limit;
    private final int offset;
    private final String source;

    public GetDatasetListRequest(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "source");
        this.company_code = p2;
        this.source = p3;
        this.limit = p4;
        this.offset = p5;
        return;
    }

    public synthetic GetDatasetListRequest(String p1, String p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p2 = "livem";
        }
        this(p1, p2, p3, p4);
        return;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final int getLimit()
    {
        return this.limit;
    }

    public final int getOffset()
    {
        return this.offset;
    }

    public final String getSource()
    {
        return this.source;
    }
}
