package com.yunke.helper.ui;
final class MessageReplyTestActivity$initRecyclerView$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.MessageReplyTestActivity a;

    MessageReplyTestActivity$initRecyclerView$1(com.yunke.helper.ui.MessageReplyTestActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int p4)
    {
        com.yunke.helper.ui.MessageReplyTestActivity.N(this.a).remove(p4);
        com.yunke.helper.ui.MessageReplyTestActivity v0_1 = com.yunke.helper.ui.MessageReplyTestActivity.M(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("messageAdapter");
            v0_1 = 0;
        }
        v0_1.notifyItemRemoved(p4);
        com.yunke.helper.ui.MessageReplyTestActivity.P(this.a);
        com.yunke.helper.ui.MessageReplyTestActivity v0_3 = this.a;
        android.widget.Toast v4_1 = (p4 + 1);
        int v1_1 = new StringBuilder();
        v1_1.append("已删除第");
        v1_1.append(v4_1);
        v1_1.append("条消息");
        android.widget.Toast.makeText(v0_3, v1_1.toString(), 0).show();
        return;
    }
}
