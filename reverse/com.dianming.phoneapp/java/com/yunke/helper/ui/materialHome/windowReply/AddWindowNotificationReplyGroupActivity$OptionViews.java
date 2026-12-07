package com.yunke.helper.ui.materialHome.windowReply;
final class AddWindowNotificationReplyGroupActivity$OptionViews {
    private final android.view.View a;
    private final android.widget.TextView b;
    private final android.widget.ImageView c;

    public AddWindowNotificationReplyGroupActivity$OptionViews(android.view.View p2, android.widget.TextView p3, android.widget.ImageView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "indicator");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public static synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$OptionViews e(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$OptionViews p0, android.view.View p1, android.widget.TextView p2, android.widget.ImageView p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final android.view.View a()
    {
        return this.a;
    }

    public final android.widget.TextView b()
    {
        return this.b;
    }

    public final android.widget.ImageView c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$OptionViews d(android.view.View p2, android.widget.TextView p3, android.widget.ImageView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "indicator");
        return new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$OptionViews(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$OptionViews)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$OptionViews) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$OptionViews) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$OptionViews) p5).c)) {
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

    public final android.view.View f()
    {
        return this.a;
    }

    public final android.widget.ImageView g()
    {
        return this.c;
    }

    public final android.widget.TextView h()
    {
        return this.b;
    }

    public int hashCode()
    {
        return ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        android.widget.TextView v1 = this.b;
        android.widget.ImageView v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("OptionViews(container=");
        v3_1.append(v0_0);
        v3_1.append(", text=");
        v3_1.append(v1);
        v3_1.append(", indicator=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
