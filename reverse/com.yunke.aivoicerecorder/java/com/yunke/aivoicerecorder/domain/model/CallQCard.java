package com.yunke.aivoicerecorder.domain.model;
public final class CallQCard {
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;

    public CallQCard(boolean p2, String p3, String p4, String p5, String p6, boolean p7)
    {
        z4.j.f("type", p3);
        z4.j.f("question", p4);
        z4.j.f("answer", p5);
        z4.j.f("analysis", p6);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic CallQCard(boolean p2, String p3, String p4, String p5, String p6, boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 1;
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = "";
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.CallQCard)) {
                if (this.a == ((com.yunke.aivoicerecorder.domain.model.CallQCard) p5).a) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.CallQCard) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.CallQCard) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.CallQCard) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.domain.model.CallQCard) p5).e)) {
                                    if (this.f == ((com.yunke.aivoicerecorder.domain.model.CallQCard) p5).f) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        return (Boolean.hashCode(this.f) + A.u.a(A.u.a(A.u.a(A.u.a((Boolean.hashCode(this.a) * 31), 31, this.b), 31, this.c), 31, this.d), 31, this.e));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("CallQCard(isCustomer=");
        v0_1.append(this.a);
        v0_1.append(", type=");
        v0_1.append(this.b);
        v0_1.append(", question=");
        R.Z.w(v0_1, this.c, ", answer=", this.d, ", analysis=");
        v0_1.append(this.e);
        v0_1.append(", resolved=");
        v0_1.append(this.f);
        v0_1.append(")");
        return v0_1.toString();
    }
}
