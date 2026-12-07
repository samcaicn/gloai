package com.yunke.aivoicerecorder.data.remote.dto;
public final class CallRecordQueryResponse {
    public final String a;
    public final String b;
    public final com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData c;

    public CallRecordQueryResponse(String p1, String p2, com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public synthetic CallRecordQueryResponse(String p2, String p3, com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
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
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryResponse)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryResponse) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryResponse) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryResponse) p5).c)) {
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
        com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData v3_1 = this.c;
        if (v3_1 != null) {
            v0 = v3_1.hashCode();
        }
        return (v1_2 + v0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("CallRecordQueryResponse(code=", this.a, ", message=", this.b, ", data=");
        v0_1.append(this.c);
        v0_1.append(")");
        return v0_1.toString();
    }
}
