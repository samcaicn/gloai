package com.yunke.home.model.request;
public final class ALBailianCreateIndexRequest {
    private final String description;
    private final String name;

    public ALBailianCreateIndexRequest(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "description");
        this.name = p2;
        this.description = p3;
        return;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getName()
    {
        return this.name;
    }
}
