package com.yunke.aivoicerecorder.domain.model;
public final class Chapter {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;

    public Chapter(String p2, String p3, String p4, long p5, long p7)
    {
        z4.j.f("id", p2);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p7;
        return;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.domain.model.Chapter)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.Chapter) p8).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.Chapter) p8).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.Chapter) p8).c)) {
                            if (this.d == ((com.yunke.aivoicerecorder.domain.model.Chapter) p8).d) {
                                if (this.e == ((com.yunke.aivoicerecorder.domain.model.Chapter) p8).e) {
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
        return (Long.hashCode(this.e) + R.Z.d(this.d, A.u.a(A.u.a((this.a.hashCode() * 31), 31, this.b), 31, this.c), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("Chapter(id=", this.a, ", title=", this.b, ", brief=");
        v0_1.append(this.c);
        v0_1.append(", startMs=");
        v0_1.append(this.d);
        v0_1.append(", durationMs=");
        v0_1.append(this.e);
        v0_1.append(")");
        return v0_1.toString();
    }
}
