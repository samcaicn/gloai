package com.yunke.aivoicerecorder.domain.model;
public final class SceneDoc {
    public final String a;
    public final String b;
    public final java.util.List c;
    public final java.util.List d;
    public final java.util.List e;
    public final java.util.List f;
    public final java.util.List g;

    public SceneDoc(String p2, String p3, java.util.List p4, java.util.List p5, java.util.List p6, java.util.List p7, java.util.List p8)
    {
        z4.j.f("oneliner", p2);
        z4.j.f("overview", p3);
        z4.j.f("points", p4);
        z4.j.f("consensus", p5);
        z4.j.f("unres", p6);
        z4.j.f("quotes", p7);
        z4.j.f("speakers", p8);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public synthetic SceneDoc(String p2, String p3, java.util.List p4, java.util.List p5, java.util.List p6, java.util.List p7, java.util.List p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = "";
        }
        if ((p9 & 2) != 0) {
            p3 = "";
        }
        l4.u v0_1 = l4.u.d;
        if ((p9 & 4) != 0) {
            p4 = v0_1;
        }
        if ((p9 & 8) != 0) {
            p5 = v0_1;
        }
        if ((p9 & 16) != 0) {
            p6 = v0_1;
        }
        if ((p9 & 32) != 0) {
            p7 = v0_1;
        }
        if ((p9 & 64) != 0) {
            p8 = v0_1;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.SceneDoc)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p5).g)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        return (this.g.hashCode() + R.Z.e(this.f, R.Z.e(this.e, R.Z.e(this.d, R.Z.e(this.c, A.u.a((this.a.hashCode() * 31), 31, this.b), 31), 31), 31), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("SceneDoc(oneliner=", this.a, ", overview=", this.b, ", points=");
        v0_1.append(this.c);
        v0_1.append(", consensus=");
        v0_1.append(this.d);
        v0_1.append(", unres=");
        v0_1.append(this.e);
        v0_1.append(", quotes=");
        v0_1.append(this.f);
        v0_1.append(", speakers=");
        v0_1.append(this.g);
        v0_1.append(")");
        return v0_1.toString();
    }
}
