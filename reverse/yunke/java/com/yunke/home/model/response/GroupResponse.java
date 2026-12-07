package com.yunke.home.model.response;
public final class GroupResponse {
    private final String id;
    private final String name;

    public GroupResponse(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        return;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }
}
