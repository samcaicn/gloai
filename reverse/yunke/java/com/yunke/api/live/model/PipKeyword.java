package com.yunke.api.live.model;
public final class PipKeyword {
    private final String keyword;
    private final String materialId;

    public PipKeyword(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "materialId");
        this.keyword = p2;
        this.materialId = p3;
        return;
    }

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final String getMaterialId()
    {
        return this.materialId;
    }
}
