package com.yunke.home.ui.newai.agents.chat;
final class DigitalEmployeeChatActivity$setupViews$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity this$0;

    public DigitalEmployeeChatActivity$setupViews$3(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public static synthetic void a(java.util.List p0, com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p1)
    {
        com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$setupViews$3.invoke$lambda$0(p0, p1);
        return;
    }

    private static final void invoke$lambda$0(java.util.List p1, com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNull(p1);
        if (!p1.isEmpty()) {
            androidx.recyclerview.widget.RecyclerView v2_1 = com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity.q(p2);
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_1 = 0;
            }
            v2_1.rvConversation.smoothScrollToPosition((p1.size() - 1));
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p3)
    {
        com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity.p(this.this$0).submitList(p3, new com.yunke.home.ui.newai.agents.chat.d(p3, this.this$0));
        return;
    }
}
