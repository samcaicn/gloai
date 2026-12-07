package com.yunke.aivoicerecorder.data.remote;
public final class MarkArchive {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;

    public MarkArchive(String p2, String p3, long p4, String p6, String p7)
    {
        z4.j.f("type", p2);
        z4.j.f("id", p3);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        this.e = p7;
        return;
    }

    public synthetic MarkArchive(String p2, String p3, long p4, String p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 8) != 0) {
            p6 = 0;
        }
        if ((p8 & 16) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p6, p7);
        return;
    }

    public static com.yunke.aivoicerecorder.data.remote.MarkArchive a(com.yunke.aivoicerecorder.data.remote.MarkArchive p7, String p8)
    {
        String v1 = p7.a;
        String v2 = p7.b;
        long v3 = p7.c;
        String v5 = p7.d;
        z4.j.f("type", v1);
        z4.j.f("id", v2);
        return new com.yunke.aivoicerecorder.data.remote.MarkArchive(v1, v2, v3, v5, p8);
    }

    public final String b()
    {
        return this.e;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.data.remote.MarkArchive)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.MarkArchive) p8).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.MarkArchive) p8).b)) {
                        if (this.c == ((com.yunke.aivoicerecorder.data.remote.MarkArchive) p8).c) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.data.remote.MarkArchive) p8).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.MarkArchive) p8).e)) {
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

    public final int hashCode()
    {
        int v3_1;
        int v0_1 = R.Z.d(this.c, A.u.a((this.a.hashCode() * 31), 31, this.b), 31);
        int v2_0 = 0;
        int v3_0 = this.d;
        if (v3_0 != 0) {
            v3_1 = v3_0.hashCode();
        } else {
            v3_1 = 0;
        }
        int v0_3 = ((v0_1 + v3_1) * 31);
        String v4_1 = this.e;
        if (v4_1 != null) {
            v2_0 = v4_1.hashCode();
        }
        return (v0_3 + v2_0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("MarkArchive(type=", this.a, ", id=", this.b, ", timeMs=");
        v0_1.append(this.c);
        v0_1.append(", text=");
        v0_1.append(this.d);
        v0_1.append(", url=");
        v0_1.append(this.e);
        v0_1.append(")");
        return v0_1.toString();
    }
}
