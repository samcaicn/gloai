package com.yunke.aivoicerecorder.data.remote.dto;
public final class CrmCustomerSort {
    public final String a;
    public final String b;

    public CrmCustomerSort(String p2, String p3)
    {
        z4.j.f("field", p2);
        z4.j.f("order", p3);
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic CrmCustomerSort(String p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "lastConnectTime_na";
        }
        if ((p3 & 2) != 0) {
            p2 = "desc";
        }
        this(p1, p2);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort) p5).b)) {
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
        return (this.b.hashCode() + (this.a.hashCode() * 31));
    }

    public final String toString()
    {
        return A.u.k("CrmCustomerSort(field=", this.a, ", order=", this.b, ")");
    }
}
