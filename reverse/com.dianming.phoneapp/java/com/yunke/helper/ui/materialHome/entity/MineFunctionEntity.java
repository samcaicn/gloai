package com.yunke.helper.ui.materialHome.entity;
public final class MineFunctionEntity {
    public static final int d = 8;
    private String a;
    private int b;
    private Integer c;

    static MineFunctionEntity()
    {
        return;
    }

    public MineFunctionEntity(String p2, int p3, Integer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic MineFunctionEntity(String p1, int p2, Integer p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = Integer.valueOf(0);
        }
        this(p1, p2, p3);
        return;
    }

    public final int a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.a;
    }

    public final Integer c()
    {
        return this.c;
    }

    public final void d(int p1)
    {
        this.b = p1;
        return;
    }

    public final void e(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void f(Integer p1)
    {
        this.c = p1;
        return;
    }
}
