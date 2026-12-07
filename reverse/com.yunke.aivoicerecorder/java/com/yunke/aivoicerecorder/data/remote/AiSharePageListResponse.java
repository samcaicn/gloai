package com.yunke.aivoicerecorder.data.remote;
public final class AiSharePageListResponse {
    public final boolean a;
    public final String b;
    public final java.util.List c;

    public AiSharePageListResponse(boolean p2, String p3, java.util.List p4)
    {
        z4.j.f("data", p4);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic AiSharePageListResponse(boolean p1, String p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = l4.u.d;
        }
        this(p1, p2, p3);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse)) {
                if (this.a == ((com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse) p5).a) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse) p5).c)) {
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
        int v1_1;
        int v0_3 = (Boolean.hashCode(this.a) * 31);
        int v1_0 = this.b;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        return (this.c.hashCode() + ((v0_3 + v1_1) * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("AiSharePageListResponse(success=");
        v0_1.append(this.a);
        v0_1.append(", message=");
        v0_1.append(this.b);
        v0_1.append(", data=");
        v0_1.append(this.c);
        v0_1.append(")");
        return v0_1.toString();
    }
}
