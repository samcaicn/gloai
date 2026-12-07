package com.yunke.helper.ui.automaticHosting;
public final class AutomaticHostingEntity {
    public static final int j = 8;
    private String a;
    private Boolean b;
    private Boolean c;
    private long d;
    private String e;
    private String f;
    private String g;
    private com.yunke.repository.model.GetEnterpriseBodyDetailsModel h;
    private int i;

    static AutomaticHostingEntity()
    {
        return;
    }

    public AutomaticHostingEntity()
    {
        this.a = "";
        Boolean v1 = Boolean.FALSE;
        this.b = v1;
        this.c = v1;
        this.e = "";
        this.f = "";
        this.g = "2";
        this.i = 1;
        return;
    }

    public final long a()
    {
        return this.d;
    }

    public final String b()
    {
        return this.a;
    }

    public final String c()
    {
        return this.e;
    }

    public final String d()
    {
        return this.f;
    }

    public final String e()
    {
        return this.g;
    }

    public final com.yunke.repository.model.GetEnterpriseBodyDetailsModel f()
    {
        return this.h;
    }

    public final Boolean g()
    {
        return this.b;
    }

    public final Boolean h()
    {
        return this.c;
    }

    public final int i()
    {
        return this.i;
    }

    public final void j(long p1)
    {
        this.d = p1;
        return;
    }

    public final void k(String p1)
    {
        this.a = p1;
        return;
    }

    public final void l(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final void m(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final void n(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }

    public final void o(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p1)
    {
        this.h = p1;
        return;
    }

    public final void p(Boolean p1)
    {
        this.b = p1;
        return;
    }

    public final void q(Boolean p1)
    {
        this.c = p1;
        return;
    }

    public final void r(int p1)
    {
        this.i = p1;
        return;
    }
}
