package com.yunke.aivoicerecorder.data.remote;
public final class AiSharePageUrlData {
    public final String a;

    public AiSharePageUrlData(String p1)
    {
        this.a = p1;
        return;
    }

    public synthetic AiSharePageUrlData(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.aivoicerecorder.data.remote.AiSharePageUrlData)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.AiSharePageUrlData) p4).a)) {
                    return 1;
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
        int v0_1 = this.a;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public final String toString()
    {
        return s.s.d("AiSharePageUrlData(url=", this.a, ")");
    }
}
