package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$ConversationMessages {
    private final boolean a;
    private String b;
    private final java.util.List c;
    private int d;

    public WeworkMessageUploadManager$ConversationMessages()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public WeworkMessageUploadManager$ConversationMessages(boolean p2, String p3, java.util.List p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "conversationName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "messages");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public synthetic WeworkMessageUploadManager$ConversationMessages(boolean p2, String p3, java.util.List p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = new java.util.concurrent.CopyOnWriteArrayList();
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages f(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages p0, boolean p1, String p2, java.util.List p3, int p4, int p5, Object p6)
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

    public final boolean a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final java.util.List c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.d;
    }

    public final com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages e(boolean p2, String p3, java.util.List p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "conversationName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "messages");
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages)) {
                if (this.a == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) p5).c)) {
                            if (this.d == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) p5).d) {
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
        return this.b;
    }

    public final java.util.List h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        return ((((((v0_0 * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d));
    }

    public final int i()
    {
        return this.d;
    }

    public final boolean j()
    {
        return this.a;
    }

    public final void k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void l(int p1)
    {
        this.d = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        java.util.List v2 = this.c;
        int v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ConversationMessages(isGroupChat=");
        v4_1.append(v0_0);
        v4_1.append(", conversationName=");
        v4_1.append(v1);
        v4_1.append(", messages=");
        v4_1.append(v2);
        v4_1.append(", retryCount=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
