package com.yunke.home.model.request;
public final class GetChunksRequest {
    private final String company_code;
    private final String dataset_id;
    private final String document_id;
    private final int limit;
    private final int offset;

    public GetChunksRequest(String p2, String p3, String p4, int p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "document_id");
        this.dataset_id = p2;
        this.company_code = p3;
        this.document_id = p4;
        this.limit = p5;
        this.offset = p6;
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

    public final String getDocument_id()
    {
        return this.document_id;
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
