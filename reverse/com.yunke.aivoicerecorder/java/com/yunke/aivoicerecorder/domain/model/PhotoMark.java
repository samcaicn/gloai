package com.yunke.aivoicerecorder.domain.model;
public final class PhotoMark implements y3.y {
    public final String a;
    public final long b;
    public final String c;

    public PhotoMark(String p2, String p3, long p4)
    {
        z4.j.f("id", p2);
        this.a = p2;
        this.b = p4;
        this.c = p3;
        return;
    }

    public final long a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.c;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.domain.model.PhotoMark)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.PhotoMark) p8).a)) {
                    if (this.b == ((com.yunke.aivoicerecorder.domain.model.PhotoMark) p8).b) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.PhotoMark) p8).c)) {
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
        StringBuilder v0_1 = new StringBuilder("PhotoMark(id=");
        v0_1.append(this.a);
        v0_1.append(", timeMs=");
        v0_1.append(this.b);
        v0_1.append(", uri=");
        v0_1.append(this.c);
        v0_1.append(")");
        return v0_1.toString();
    }
}
