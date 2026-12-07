package com.yunke.aivoicerecorder.domain.model;
public final class TodoExtra {
    public final String a;
    public final String b;

    public TodoExtra(String p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public synthetic TodoExtra(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.TodoExtra)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.TodoExtra) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.TodoExtra) p5).b)) {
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
        int v1_2;
        int v0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_2 = v1_0.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_3 = (v1_2 * 31);
        String v2_1 = this.b;
        if (v2_1 != null) {
            v0 = v2_1.hashCode();
        }
        return (v1_3 + v0);
    }

    public final String toString()
    {
        return A.u.k("TodoExtra(whenText=", this.a, ", note=", this.b, ")");
    }
}
