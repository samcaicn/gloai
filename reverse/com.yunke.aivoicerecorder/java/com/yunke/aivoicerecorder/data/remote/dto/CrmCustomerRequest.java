package com.yunke.aivoicerecorder.data.remote.dto;
public final class CrmCustomerRequest {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort e;

    public CrmCustomerRequest(String p2, String p3, String p4, String p5, com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort p6)
    {
        z4.j.f("userId", p2);
        z4.j.f("pageIndex", p3);
        z4.j.f("pageSize", p4);
        z4.j.f("sort", p6);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic CrmCustomerRequest(String p2, String p3, String p4, String p5, com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = new com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort(0, 0, 3, 0);
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p5).e)) {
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
        int v2_1;
        int v0_1 = A.u.a(A.u.a((this.a.hashCode() * 31), 31, this.b), 31, this.c);
        int v2_0 = this.d;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        return (this.e.hashCode() + ((v0_1 + v2_1) * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("CrmCustomerRequest(userId=", this.a, ", pageIndex=", this.b, ", pageSize=");
        R.Z.w(v0_1, this.c, ", keyword=", this.d, ", sort=");
        v0_1.append(this.e);
        v0_1.append(")");
        return v0_1.toString();
    }
}
