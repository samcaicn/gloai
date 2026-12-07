package com.yunke.aivoicerecorder.domain.model;
public final class TodoItem {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final String f;
    public final com.yunke.aivoicerecorder.domain.model.Quote g;
    public final String h;
    public final y3.I i;

    public TodoItem(String p2, String p3, String p4, String p5, Long p6, String p7, com.yunke.aivoicerecorder.domain.model.Quote p8, String p9, y3.I p10)
    {
        z4.j.f("id", p2);
        z4.j.f("recordingId", p3);
        z4.j.f("content", p4);
        z4.j.f("status", p10);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        return;
    }

    public synthetic TodoItem(String p2, String p3, String p4, String p5, Long p6, String p7, com.yunke.aivoicerecorder.domain.model.Quote p8, String p9, y3.I p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 8) != 0) {
            p5 = 0;
        }
        if ((p11 & 16) != 0) {
            p6 = 0;
        }
        if ((p11 & 32) != 0) {
            p7 = 0;
        }
        if ((p11 & 64) != 0) {
            p8 = 0;
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        if ((p11 & 256) != 0) {
            p10 = y3.I.PENDING_CONFIRM;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static com.yunke.aivoicerecorder.domain.model.TodoItem a(com.yunke.aivoicerecorder.domain.model.TodoItem p10, String p11, y3.I p12, int p13)
    {
        String v1 = p10.a;
        String v2 = p10.b;
        String v3 = p10.c;
        if ((p13 & 8) != 0) {
            p11 = p10.d;
        }
        Long v5 = p10.e;
        String v6 = p10.f;
        com.yunke.aivoicerecorder.domain.model.Quote v7 = p10.g;
        String v8 = p10.h;
        if ((p13 & 256) != 0) {
            p12 = p10.i;
        }
        z4.j.f("id", v1);
        z4.j.f("recordingId", v2);
        z4.j.f("content", v3);
        z4.j.f("status", p12);
        return new com.yunke.aivoicerecorder.domain.model.TodoItem(v1, v2, v3, p11, v5, v6, v7, v8, p12);
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.TodoItem)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).g)) {
                                            if (z4.j.a(this.h, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).h)) {
                                                if (this.i == ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).i) {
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
        String v3_1;
        int v0_1 = A.u.a(A.u.a((this.a.hashCode() * 31), 31, this.b), 31, this.c);
        int v2_0 = 0;
        String v3_0 = this.d;
        if (v3_0 != null) {
            v3_1 = v3_0.hashCode();
        } else {
            v3_1 = 0;
        }
        String v3_3;
        int v0_3 = ((v0_1 + v3_1) * 31);
        String v3_2 = this.e;
        if (v3_2 != null) {
            v3_3 = v3_2.hashCode();
        } else {
            v3_3 = 0;
        }
        String v3_5;
        int v0_6 = ((v0_3 + v3_3) * 31);
        String v3_4 = this.f;
        if (v3_4 != null) {
            v3_5 = v3_4.hashCode();
        } else {
            v3_5 = 0;
        }
        String v3_7;
        int v0_8 = ((v0_6 + v3_5) * 31);
        String v3_6 = this.g;
        if (v3_6 != null) {
            v3_7 = v3_6.hashCode();
        } else {
            v3_7 = 0;
        }
        int v0_10 = ((v0_8 + v3_7) * 31);
        String v3_8 = this.h;
        if (v3_8 != null) {
            v2_0 = v3_8.hashCode();
        }
        return (this.i.hashCode() + ((v0_10 + v2_0) * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("TodoItem(id=", this.a, ", recordingId=", this.b, ", content=");
        R.Z.w(v0_1, this.c, ", suggestedOwner=", this.d, ", suggestedDueMs=");
        v0_1.append(this.e);
        v0_1.append(", suggestedWhen=");
        v0_1.append(this.f);
        v0_1.append(", sourceQuote=");
        v0_1.append(this.g);
        v0_1.append(", customerId=");
        v0_1.append(this.h);
        v0_1.append(", status=");
        v0_1.append(this.i);
        v0_1.append(")");
        return v0_1.toString();
    }
}
