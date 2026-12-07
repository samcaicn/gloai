package com.yunke.home.model.request;
public final class ALBailianDeleteDocumentRequest {
    private final java.util.List fileIds;
    private final String indexId;

    public ALBailianDeleteDocumentRequest(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "indexId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fileIds");
        this.indexId = p2;
        this.fileIds = p3;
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
}
