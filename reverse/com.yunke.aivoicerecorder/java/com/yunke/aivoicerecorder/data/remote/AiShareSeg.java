package com.yunke.aivoicerecorder.data.remote;
public final class AiShareSeg {
    public final String a;
    public final String b;
    public final String c;

    public AiShareSeg(String p2, String p3, String p4)
    {
        z4.j.f("speaker", p2);
        z4.j.f("text", p4);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.AiShareSeg)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.AiShareSeg) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.AiShareSeg) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.AiShareSeg) p5).c)) {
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
        return R.Z.r(R.Z.t("AiShareSeg(speaker=", this.a, ", time=", this.b, ", text="), this.c, ")");
    }
}
