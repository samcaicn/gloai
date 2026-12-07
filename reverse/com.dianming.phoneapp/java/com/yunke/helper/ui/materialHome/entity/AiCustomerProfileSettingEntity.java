package com.yunke.helper.ui.materialHome.entity;
public final class AiCustomerProfileSettingEntity {
    public static final int c = 8;
    private String a;
    private int b;

    static AiCustomerProfileSettingEntity()
    {
        return;
    }

    public AiCustomerProfileSettingEntity(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "labels");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final void c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void d(int p1)
    {
        this.b = p1;
        return;
    }
}
