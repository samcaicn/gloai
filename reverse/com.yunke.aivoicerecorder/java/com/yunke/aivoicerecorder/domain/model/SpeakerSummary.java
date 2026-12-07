package com.yunke.aivoicerecorder.domain.model;
public final class SpeakerSummary {
    public final String a;
    public final String b;
    public final String c;

    public SpeakerSummary(String p2, String p3, String p4)
    {
        z4.j.f("name", p2);
        z4.j.f("tag", p3);
        z4.j.f("summary", p4);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic SpeakerSummary(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.SpeakerSummary)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.SpeakerSummary) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.SpeakerSummary) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.SpeakerSummary) p5).c)) {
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
        return (this.c.hashCode() + A.u.a((this.a.hashCode() * 31), 31, this.b));
    }

    public final String toString()
    {
        return R.Z.r(R.Z.t("SpeakerSummary(name=", this.a, ", tag=", this.b, ", summary="), this.c, ")");
    }
}
