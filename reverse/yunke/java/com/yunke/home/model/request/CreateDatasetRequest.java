package com.yunke.home.model.request;
public final class CreateDatasetRequest {
    private final String company_code;
    private final String description;
    private final String id;
    private final String name;
    private final String source;

    public CreateDatasetRequest(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "description");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "source");
        this.id = p2;
        this.company_code = p3;
        this.name = p4;
        this.description = p5;
        this.source = p6;
        return;
    }

    public synthetic CreateDatasetRequest(String p1, String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p1 = 0;
        }
        if ((p6 & 16) != 0) {
            p5 = "livem";
        }
        this(p1, p2, p3, p4, p5);
        return;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getSource()
    {
        return this.source;
    }
}
