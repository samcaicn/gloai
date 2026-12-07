package com.yunke.home.model.request;
public final class DeleteDocumentRequest {
    private final String company_code;
    private final String dataset_id;
    private final String id;

    public DeleteDocumentRequest(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        this.dataset_id = p2;
        this.company_code = p3;
        this.id = p4;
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

    public final String getId()
    {
        return this.id;
    }
}
