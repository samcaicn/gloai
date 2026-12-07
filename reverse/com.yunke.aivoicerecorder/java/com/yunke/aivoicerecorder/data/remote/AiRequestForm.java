package com.yunke.aivoicerecorder.data.remote;
public final class AiRequestForm {
    public final String a;
    public final String b;
    public final String c;

    public AiRequestForm(String p2, String p3, String p4)
    {
        z4.j.f("recordingId", p2);
        z4.j.f("source", p3);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic AiRequestForm(String p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.AiRequestForm)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.AiRequestForm) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.AiRequestForm) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.AiRequestForm) p5).c)) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        int v3_1;
        int v0_4 = A.u.a((this.a.hashCode() * 31), 31, this.b);
        int v3_2 = this.c;
        if (v3_2 != 0) {
            v3_1 = v3_2.hashCode();
        } else {
            v3_1 = 0;
        }
        return (v0_4 + v3_1);
    }

    public final String toString()
    {
        return R.Z.r(R.Z.t("AiRequestForm(recordingId=", this.a, ", source=", this.b, ", callActionId="), this.c, ")");
    }
}
