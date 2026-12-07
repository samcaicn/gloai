package com.yunke.home.model.request;
public final class GetDocumentListRequest {
    private final String company_code;
    private final String dataset_id;
    private final int limit;
    private final int offset;

    public GetDocumentListRequest(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "dataset_id");
        this.company_code = p2;
        this.dataset_id = p3;
        this.limit = p4;
        this.offset = p5;
        return;
    }

    public synthetic GetDocumentListRequest(String p1, String p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2, p3, p4);
        return;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getDataset_id()
    {
        return this.dataset_id;
    }

    public final int getLimit()
    {
        return this.limit;
    }

    public final int getOffset()
    {
        return this.offset;
    }
}
