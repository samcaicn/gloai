package com.yunke.home.model.response;
public final class TreeGroup {
    private final int count;
    private long duration;
    private final int hasChild;
    private final String id;
    private final String name;

    public TreeGroup(String p2, String p3, int p4, int p5, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.hasChild = p4;
        this.count = p5;
        this.duration = p6;
        return;
    }

    public final int getCount()
    {
        return this.count;
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final int getHasChild()
    {
        return this.hasChild;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final void setDuration(long p1)
    {
        this.duration = p1;
        return;
    }
}
