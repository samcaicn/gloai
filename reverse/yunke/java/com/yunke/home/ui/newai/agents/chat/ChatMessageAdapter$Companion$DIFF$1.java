package com.yunke.home.ui.newai.agents.chat;
public final class ChatMessageAdapter$Companion$DIFF$1 extends androidx.recyclerview.widget.DiffUtil$ItemCallback {

    public ChatMessageAdapter$Companion$DIFF$1()
    {
        return;
    }

    public boolean a(com.yunke.home.ui.newai.agents.chat.a p1, com.yunke.home.ui.newai.agents.chat.a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "oldItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "newItem");
        return kotlin.jvm.internal.Intrinsics.areEqual(p1, p2);
    }

    public bridge synthetic boolean areContentsTheSame(Object p1, Object p2)
    {
        return this.a(((com.yunke.home.ui.newai.agents.chat.a) p1), ((com.yunke.home.ui.newai.agents.chat.a) p2));
    }

    public bridge synthetic boolean areItemsTheSame(Object p1, Object p2)
    {
        return this.b(((com.yunke.home.ui.newai.agents.chat.a) p1), ((com.yunke.home.ui.newai.agents.chat.a) p2));
    }

    public boolean b(com.yunke.home.ui.newai.agents.chat.a p3, com.yunke.home.ui.newai.agents.chat.a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "oldItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "newItem");
        if (p3.a() != p4.a()) {
            return 0;
        } else {
            return 1;
        }
    }
}
