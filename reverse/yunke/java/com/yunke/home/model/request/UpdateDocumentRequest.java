package com.yunke.home.model.request;
public final class UpdateDocumentRequest {
    private final String company_code;
    private final String content_type;
    private final String dataset_id;
    private final String id;
    private final String status;
    private final java.util.List tags;
    private final String title;
    private final String url;

    public UpdateDocumentRequest(String p2, String p3, String p4, String p5, String p6, String p7, java.util.List p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content_type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "tags");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "url");
        this.dataset_id = p2;
        this.content_type = p3;
        this.company_code = p4;
        this.id = p5;
        this.title = p6;
        this.status = p7;
        this.tags = p8;
        this.url = p9;
        return;
    }

    public synthetic UpdateDocumentRequest(String p11, String p12, String p13, String p14, String p15, String p16, java.util.List p17, String p18, int p19, kotlin.jvm.internal.DefaultConstructorMarker p20)
    {
        String v7;
        if ((p19 & 32) == 0) {
            v7 = p16;
        } else {
            v7 = "update";
        }
        this(p11, p12, p13, p14, p15, v7, p17, p18);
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

    public final String getId()
    {
        return this.id;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final java.util.List getTags()
    {
        return this.tags;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getUrl()
    {
        return this.url;
    }
}
