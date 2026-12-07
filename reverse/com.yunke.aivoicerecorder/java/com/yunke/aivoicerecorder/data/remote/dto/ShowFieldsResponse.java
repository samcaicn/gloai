package com.yunke.aivoicerecorder.data.remote.dto;
public final class ShowFieldsResponse {
    public final Integer a;
    public final String b;
    public final String c;
    public final com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData d;

    public ShowFieldsResponse(Integer p1, String p2, String p3, com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public synthetic ShowFieldsResponse(Integer p2, String p3, String p4, com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsResponse)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsResponse) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsResponse) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsResponse) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsResponse) p5).d)) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        int v1_6;
        int v0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_6 = v1_0.hashCode();
        } else {
            v1_6 = 0;
        }
        int v2_0;
        int v1_7 = (v1_6 * 31);
        int v2_3 = this.b;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v1_2 = ((v1_7 + v2_0) * 31);
        int v2_1 = this.c;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v1_4 = ((v1_2 + v2_2) * 31);
        com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData v3_1 = this.d;
        if (v3_1 != null) {
            v0 = v3_1.hashCode();
        }
        return (v1_4 + v0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("ShowFieldsResponse(code=");
        v0_1.append(this.a);
        v0_1.append(", message=");
        v0_1.append(this.b);
        v0_1.append(", msg=");
        v0_1.append(this.c);
        v0_1.append(", data=");
        v0_1.append(this.d);
        v0_1.append(")");
        return v0_1.toString();
    }
}
