package com.yunke.home.model.request;
public final class AddGroupRequest {
    private final String id;
    private final String name;
    private final String source;

    public AddGroupRequest(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.id = p2;
        this.source = p3;
        this.name = p4;
        return;
    }

    public synthetic AddGroupRequest(String p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 2) != 0) {
            p2 = "3";
        }
        this(p1, p2, p3);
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

    public final String getSource()
    {
        return this.source;
    }
}
