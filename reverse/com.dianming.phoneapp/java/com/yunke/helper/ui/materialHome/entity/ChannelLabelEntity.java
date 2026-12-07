package com.yunke.helper.ui.materialHome.entity;
public final class ChannelLabelEntity {
    public static final int d = 8;
    private int a;
    private Boolean b;
    private com.yunke.common.net.entity.MaterialGroupNameEntity c;

    static ChannelLabelEntity()
    {
        return;
    }

    public ChannelLabelEntity(int p2, com.yunke.common.net.entity.MaterialGroupNameEntity p3)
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

    public final com.yunke.common.net.entity.MaterialGroupNameEntity b()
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

    public final void e(com.yunke.common.net.entity.MaterialGroupNameEntity p1)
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
