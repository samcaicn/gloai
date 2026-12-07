package com.yunke.home.model.request;
public final class ALBailianAddDocumentsRequest {
    private final java.util.List fileIds;
    private final String indexId;
    private final String sourceType;
    private final String url;

    public ALBailianAddDocumentsRequest(String p2, String p3, java.util.List p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "indexId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sourceType");
        this.indexId = p2;
        this.sourceType = p3;
        this.fileIds = p4;
        this.url = p5;
        return;
    }

    public synthetic ALBailianAddDocumentsRequest(String p2, String p3, java.util.List p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = "DATA_CENTER_FILE";
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public final java.util.List getFileIds()
    {
        return this.fileIds;
    }

    public final String getIndexId()
    {
        return this.indexId;
    }

    public final String getSourceType()
    {
        return this.sourceType;
    }

    public final String getUrl()
    {
        return this.url;
    }
}
