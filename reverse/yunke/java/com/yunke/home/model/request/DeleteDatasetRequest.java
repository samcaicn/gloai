package com.yunke.home.model.request;
public final class DeleteDatasetRequest {
    private final String company_code;
    private final String id;

    public DeleteDatasetRequest(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.company_code = p2;
        this.id = p3;
        return;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getId()
    {
        return this.id;
    }
}
