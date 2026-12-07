package com.yunke.aivoicerecorder.domain.model;
public final class KeyMark implements y3.y {
    public final String a;
    public final long b;

    public KeyMark(String p2, long p3)
    {
        z4.j.f("id", p2);
        this.a = p2;
        this.b = p3;
        return;
    }

    public final long a()
    {
        return this.b;
    }

    public final boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.aivoicerecorder.domain.model.KeyMark)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.KeyMark) p6).a)) {
                    if (this.b == ((com.yunke.aivoicerecorder.domain.model.KeyMark) p6).b) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        return (Long.hashCode(this.b) + (this.a.hashCode() * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("KeyMark(id=");
        v0_1.append(this.a);
        v0_1.append(", timeMs=");
        v0_1.append(this.b);
        v0_1.append(")");
        return v0_1.toString();
    }
}
