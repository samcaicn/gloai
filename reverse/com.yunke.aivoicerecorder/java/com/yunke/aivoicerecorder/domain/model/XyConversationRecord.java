package com.yunke.aivoicerecorder.domain.model;
public final class XyConversationRecord {
    public final String a;
    public final String b;
    public final long c;
    public final java.util.List d;

    public XyConversationRecord(String p2, String p3, long p4, java.util.List p6)
    {
        z4.j.f("conversationId", p2);
        z4.j.f("title", p3);
        z4.j.f("messages", p6);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        return;
    }

    public synthetic XyConversationRecord(String p7, String p8, long p9, java.util.List p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 8) != 0) {
            p11 = l4.u.d;
        }
        this(p7, p8, p9, p11);
        return;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.domain.model.XyConversationRecord)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) p8).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) p8).b)) {
                        if (this.c == ((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) p8).c) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) p8).d)) {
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
        return (this.d.hashCode() + R.Z.d(this.c, A.u.a((this.a.hashCode() * 31), 31, this.b), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("XyConversationRecord(conversationId=", this.a, ", title=", this.b, ", updatedAtMs=");
        v0_1.append(this.c);
        v0_1.append(", messages=");
        v0_1.append(this.d);
        v0_1.append(")");
        return v0_1.toString();
    }
}
