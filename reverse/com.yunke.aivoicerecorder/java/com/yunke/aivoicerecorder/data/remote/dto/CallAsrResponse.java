package com.yunke.aivoicerecorder.data.remote.dto;
public final class CallAsrResponse {
    public final Boolean a;
    public final String b;
    public final com.yunke.aivoicerecorder.data.remote.dto.CallAsrData c;

    public CallAsrResponse(Boolean p1, String p2, com.yunke.aivoicerecorder.data.remote.dto.CallAsrData p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public synthetic CallAsrResponse(Boolean p2, String p3, com.yunke.aivoicerecorder.data.remote.dto.CallAsrData p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse) p5).c)) {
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
        int v1_4;
        int v0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_4 = v1_0.hashCode();
        } else {
            v1_4 = 0;
        }
        int v2_0;
        int v1_5 = (v1_4 * 31);
        int v2_1 = this.b;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v1_2 = ((v1_5 + v2_0) * 31);
        com.yunke.aivoicerecorder.data.remote.dto.CallAsrData v3_1 = this.c;
        if (v3_1 != null) {
            v0 = v3_1.hashCode();
        }
        return (v1_2 + v0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("CallAsrResponse(success=");
        v0_1.append(this.a);
        v0_1.append(", message=");
        v0_1.append(this.b);
        v0_1.append(", data=");
        v0_1.append(this.c);
        v0_1.append(")");
        return v0_1.toString();
    }
}
