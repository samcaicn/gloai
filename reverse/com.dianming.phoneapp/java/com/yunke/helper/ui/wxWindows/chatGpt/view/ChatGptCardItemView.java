package com.yunke.helper.ui.wxWindows.chatGpt.view;
public final class ChatGptCardItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;
    private com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView$OnCardItemClickListener a;

    static ChatGptCardItemView()
    {
        return;
    }

    public ChatGptCardItemView(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.d(p3);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView p0, String p1, android.view.View p2)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView.f(p0, p1, p2);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView p0, String p1, android.view.View p2)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView.e(p0, p1, p2);
        return;
    }

    private final void d(String p4)
    {
        android.widget.ImageView v0_4 = android.view.LayoutInflater.from(this.getContext()).inflate(2131559591, this);
        ((android.widget.TextView) v0_4.findViewById(2131365517)).setText(p4);
        ((android.widget.ImageView) v0_4.findViewById(2131363743)).setOnClickListener(new h3.a(this, p4));
        ((android.widget.ImageView) v0_4.findViewById(2131363517)).setOnClickListener(new h3.b(this, p4));
        return;
    }

    private static final void e(com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView p0, String p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$message");
        com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView$OnCardItemClickListener v0_1 = p0.a;
        if (v0_1 != null) {
            v0_1.a(2, p1);
        }
        return;
    }

    private static final void f(com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView p0, String p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$message");
        com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView$OnCardItemClickListener v0_1 = p0.a;
        if (v0_1 != null) {
            v0_1.a(1, p1);
        }
        return;
    }

    public final void setOnCardItemClickListener(com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView$OnCardItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.a = p2;
        return;
    }
}
