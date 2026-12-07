package com.yunke.guitask.api;
public final class c {
    private final String a;
    private final java.util.List b;
    private final double c;
    private final boolean d;
    public final com.yunke.guitask.api.MetaData e;

    public c(String p2, java.util.List p3, double p4, boolean p6, com.yunke.guitask.api.MetaData p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        this.e = p7;
        return;
    }

    public synthetic c(String p1, java.util.List p2, double p3, boolean p5, com.yunke.guitask.api.MetaData p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p1 = "doubao-seed-1-8-251228";
        }
        if ((p7 & 4) != 0) {
            p3 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p1, p2, p3, p5, p6);
        return;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.guitask.api.c)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.guitask.api.c) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.guitask.api.c) p8).b)) {
                        if (Double.compare(this.c, ((com.yunke.guitask.api.c) p8).c) == 0) {
                            if (this.d == ((com.yunke.guitask.api.c) p8).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.guitask.api.c) p8).e)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        int v3_2;
        int v0_4 = (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Double.hashCode(this.c)) * 31) + Boolean.hashCode(this.d)) * 31);
        int v3_1 = this.e;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_4 + v3_2);
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        double v2 = this.c;
        boolean v4 = this.d;
        String v7_3 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("GuiTaskDoubaoRequest(model=");
        v5_1.append(v0_0);
        v5_1.append(", messages=");
        v5_1.append(v1);
        v5_1.append(", temperature=");
        v5_1.append(v2);
        v5_1.append(", stream=");
        v5_1.append(v4);
        v5_1.append(", metadata=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
