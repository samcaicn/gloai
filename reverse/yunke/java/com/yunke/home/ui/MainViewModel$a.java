package com.yunke.home.ui;
public final class MainViewModel$a {
    public final String a;
    public final java.util.List b;
    public final String c;
    public final boolean d;

    public MainViewModel$a(String p2, java.util.List p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ticket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "companies");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "phone");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public final java.util.List a()
    {
        return this.b;
    }

    public final boolean b()
    {
        return this.d;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.MainViewModel$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.MainViewModel$a) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.MainViewModel$a) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.home.ui.MainViewModel$a) p5).c)) {
                            if (this.d == ((com.yunke.home.ui.MainViewModel$a) p5).d) {
                                return 1;
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Boolean.hashCode(this.d));
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        String v2 = this.c;
        String v5_3 = this.d;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("PendingCompanySelection(ticket=");
        v3_1.append(v0_0);
        v3_1.append(", companies=");
        v3_1.append(v1);
        v3_1.append(", phone=");
        v3_1.append(v2);
        v3_1.append(", fromCodeMode=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
