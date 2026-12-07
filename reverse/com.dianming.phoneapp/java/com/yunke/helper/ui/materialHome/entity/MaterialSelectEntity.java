package com.yunke.helper.ui.materialHome.entity;
public final class MaterialSelectEntity {
    public static final int d = 8;
    private String a;
    private String b;
    private boolean c;

    static MaterialSelectEntity()
    {
        return;
    }

    public MaterialSelectEntity(String p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.b = p3;
        this.c = p4;
        this.a = p2;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final void d(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void e(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void f(boolean p1)
    {
        this.c = p1;
        return;
    }
}
