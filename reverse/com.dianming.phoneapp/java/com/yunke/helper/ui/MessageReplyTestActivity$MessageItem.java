package com.yunke.helper.ui;
public final class MessageReplyTestActivity$MessageItem {
    public static final int e;
    private final String a;
    private final String b;
    private final String c;
    private final int d;

    static MessageReplyTestActivity$MessageItem()
    {
        return;
    }

    public MessageReplyTestActivity$MessageItem(String p2, String p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "typeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public static synthetic com.yunke.helper.ui.MessageReplyTestActivity$MessageItem f(com.yunke.helper.ui.MessageReplyTestActivity$MessageItem p0, String p1, String p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.d;
        }
        return p0.e(p1, p2, p3, p4);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.d;
    }

    public final com.yunke.helper.ui.MessageReplyTestActivity$MessageItem e(String p2, String p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "typeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        return new com.yunke.helper.ui.MessageReplyTestActivity$MessageItem(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.MessageReplyTestActivity$MessageItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.MessageReplyTestActivity$MessageItem) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.MessageReplyTestActivity$MessageItem) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.MessageReplyTestActivity$MessageItem) p5).c)) {
                            if (this.d == ((com.yunke.helper.ui.MessageReplyTestActivity$MessageItem) p5).d) {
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

    public final String g()
    {
        return this.c;
    }

    public final int h()
    {
        return this.d;
    }

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d));
    }

    public final String i()
    {
        return this.a;
    }

    public final String j()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        int v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("MessageItem(type=");
        v4_1.append(v0_0);
        v4_1.append(", typeName=");
        v4_1.append(v1);
        v4_1.append(", content=");
        v4_1.append(v2);
        v4_1.append(", delaySeconds=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
