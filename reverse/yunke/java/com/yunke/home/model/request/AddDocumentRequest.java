package com.yunke.home.model.request;
public final class AddDocumentRequest {
    private final String company_code;
    private final String content_type;
    private final String dataset_id;
    private final java.util.List tags;
    private final String title;
    private final boolean to_vector;
    private final String url;

    public AddDocumentRequest(String p2, String p3, String p4, boolean p5, java.util.List p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "tags");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "content_type");
        this.dataset_id = p2;
        this.company_code = p3;
        this.title = p4;
        this.to_vector = p5;
        this.tags = p6;
        this.url = p7;
        this.content_type = p8;
        return;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getContent_type()
    {
        return this.content_type;
    }

    public final String getDataset_id()
    {
        return this.dataset_id;
    }

    public final java.util.List getTags()
    {
        return this.tags;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final boolean getTo_vector()
    {
        return this.to_vector;
    }

    public final String getUrl()
    {
        return this.url;
    }
}
