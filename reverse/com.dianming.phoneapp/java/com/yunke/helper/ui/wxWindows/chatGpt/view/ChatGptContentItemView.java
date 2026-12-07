package com.yunke.helper.ui.wxWindows.chatGpt.view;
public final class ChatGptContentItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int a;

    static ChatGptContentItemView()
    {
        return;
    }

    public ChatGptContentItemView(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.b(p3);
        return;
    }

    private final void b(String p3)
    {
        ((android.widget.TextView) android.view.LayoutInflater.from(this.getContext()).inflate(2131559588, this).findViewById(2131365517)).setText(p3);
        return;
    }
}
