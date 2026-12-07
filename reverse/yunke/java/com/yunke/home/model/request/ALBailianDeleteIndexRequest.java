package com.yunke.home.model.request;
public final class ALBailianDeleteIndexRequest {
    private final String indexId;

    public ALBailianDeleteIndexRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "indexId");
        this.indexId = p2;
        return;
    }

    public final String getIndexId()
    {
        return this.indexId;
    }
}
