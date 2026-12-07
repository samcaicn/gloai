package com.yunke.helper.ui.function.fragment;
public final class FunctionSendMessageFragment$startTask$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment a;
    final synthetic String b;
    final synthetic String c;
    final synthetic String d;
    final synthetic int e;
    final synthetic boolean f;
    final synthetic String g;
    final synthetic java.util.List h;

    FunctionSendMessageFragment$startTask$1(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p1, String p2, String p3, String p4, int p5, boolean p6, String p7, java.util.List p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        return;
    }

    public void a(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        super.a(p2, p3);
        return;
    }

    public void b(java.util.List p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "permissions");
        com.yunke.util.j.a("群发助手", "有权限");
        this.a.d0(this.b, this.c, this.d, (this.e + 1), this.f, this.g, this.h);
        return;
    }
}
