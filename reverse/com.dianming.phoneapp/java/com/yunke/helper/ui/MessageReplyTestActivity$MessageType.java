package com.yunke.helper.ui;
public final class MessageReplyTestActivity$MessageType {
    public static final int c;
    private final String a;
    private final String b;

    static MessageReplyTestActivity$MessageType()
    {
        return;
    }

    public MessageReplyTestActivity$MessageType(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static synthetic com.yunke.helper.ui.MessageReplyTestActivity$MessageType d(com.yunke.helper.ui.MessageReplyTestActivity$MessageType p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.MessageReplyTestActivity$MessageType c(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        return new com.yunke.helper.ui.MessageReplyTestActivity$MessageType(p2, p3);
    }

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.MessageReplyTestActivity$MessageType)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.MessageReplyTestActivity$MessageType) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.MessageReplyTestActivity$MessageType) p5).b)) {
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

    public final String f()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("MessageType(type=");
        v2_1.append(v0_0);
        v2_1.append(", name=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
