package com.yunke.home.ui.task.detail;
public final class c {
    public final String a;
    public final String b;
    public final String c;
    public final int d;

    public c(String p2, String p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "typeText");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.c;
    }

    public final String c()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.task.detail.c)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.task.detail.c) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.task.detail.c) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.home.ui.task.detail.c) p5).c)) {
                            if (this.d == ((com.yunke.home.ui.task.detail.c) p5).d) {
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
        return ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d));
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v5_3 = this.d;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("MaterialItem(name=");
        v3_1.append(v0_0);
        v3_1.append(", url=");
        v3_1.append(v1);
        v3_1.append(", typeText=");
        v3_1.append(v2);
        v3_1.append(", type=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
