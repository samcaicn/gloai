package com.yunke.aivoicerecorder.domain.model;
public final class SceneQuote {
    public final String a;
    public final long b;
    public final String c;

    public synthetic SceneQuote(String p2, long p3, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p5 = "";
        }
        this(p2, p5, p3);
        return;
    }

    public SceneQuote(String p2, String p3, long p4)
    {
        z4.j.f("speakerName", p2);
        z4.j.f("text", p3);
        this.a = p2;
        this.b = p4;
        this.c = p3;
        return;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.domain.model.SceneQuote)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.SceneQuote) p8).a)) {
                    if (this.b == ((com.yunke.aivoicerecorder.domain.model.SceneQuote) p8).b) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.SceneQuote) p8).c)) {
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
        return (this.c.hashCode() + R.Z.d(this.b, (this.a.hashCode() * 31), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("SceneQuote(speakerName=");
        v0_1.append(this.a);
        v0_1.append(", timeMs=");
        v0_1.append(this.b);
        v0_1.append(", text=");
        v0_1.append(this.c);
        v0_1.append(")");
        return v0_1.toString();
    }
}
