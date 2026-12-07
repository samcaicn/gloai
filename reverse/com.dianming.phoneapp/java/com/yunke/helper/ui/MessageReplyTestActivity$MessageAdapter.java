package com.yunke.helper.ui;
public final class MessageReplyTestActivity$MessageAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private final java.util.List a;
    private final kotlin.jvm.functions.Function1 b;
    final synthetic com.yunke.helper.ui.MessageReplyTestActivity c;

    public MessageReplyTestActivity$MessageAdapter(com.yunke.helper.ui.MessageReplyTestActivity p2, java.util.List p3, kotlin.jvm.functions.Function1 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onDeleteClick");
        this.c = p2;
        this.a = p3;
        this.b = p4;
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter.c(p0, p1, p2);
        return;
    }

    private static final void c(com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.b.invoke(Integer.valueOf(p1));
        return;
    }

    public void b(com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter$ViewHolder p6, int p7)
    {
        StringBuilder v2_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        com.yunke.helper.ui.g5 v0_6 = ((com.yunke.helper.ui.MessageReplyTestActivity$MessageItem) this.a.get(p7));
        p6.a().tvMsgType.setText(v0_6.j());
        android.widget.TextView v1_1 = p6.a().tvMsgContent;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_6.i(), "1")) {
            StringBuilder v2_3 = v0_6.g();
            String v3_2 = new StringBuilder();
            v3_2.append("[链接] ");
            v3_2.append(v2_3);
            v2_4 = v3_2.toString();
        } else {
            v2_4 = v0_6.g();
        }
        v1_1.setText(v2_4);
        android.widget.TextView v1_3 = p6.a().tvMsgDelay;
        com.yunke.helper.ui.g5 v0_2 = v0_6.h();
        StringBuilder v2_6 = new StringBuilder();
        v2_6.append("延迟: ");
        v2_6.append(v0_2);
        v2_6.append("秒");
        v1_3.setText(v2_6.toString());
        p6.a().btnDelete.setOnClickListener(new com.yunke.helper.ui.g5(this, p7));
        return;
    }

    public com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter$ViewHolder d(android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.helper.ui.databinding.ItemMessageReplyTestBinding v2_1 = com.yunke.helper.ui.databinding.ItemMessageReplyTestBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(\n               …      false\n            )");
        return new com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter$ViewHolder(this, v2_1);
    }

    public int getItemCount()
    {
        return this.a.size();
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.b(((com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter$ViewHolder) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.d(p1, p2);
    }
}
