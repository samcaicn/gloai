package com.yunke.home.model.request;
public final class IDRequest {
    private final String id;

    public IDRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.id = p2;
        return;
    }

    public final String getId()
    {
        return this.id;
    }
}
