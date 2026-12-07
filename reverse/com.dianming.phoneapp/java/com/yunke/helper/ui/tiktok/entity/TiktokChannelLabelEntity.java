package com.yunke.helper.ui.tiktok.entity;
public final class TiktokChannelLabelEntity {
    public static final int d = 8;
    private int a;
    private Boolean b;
    private com.yunke.repository.db.table.TokerTiktokLabelModel c;

    static TiktokChannelLabelEntity()
    {
        return;
    }

    public TiktokChannelLabelEntity(int p2, com.yunke.repository.db.table.TokerTiktokLabelModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "entity");
        this.a = p2;
        this.b = Boolean.FALSE;
        this.c = p3;
        return;
    }

    public final Boolean a()
    {
        return this.b;
    }

    public final com.yunke.repository.db.table.TokerTiktokLabelModel b()
    {
        return this.c;
    }

    public final int c()
    {
        return this.a;
    }

    public final void d(Boolean p1)
    {
        this.b = p1;
        return;
    }

    public final void e(com.yunke.repository.db.table.TokerTiktokLabelModel p1)
    {
        this.c = p1;
        return;
    }

    public final void f(int p1)
    {
        this.a = p1;
        return;
    }
}
