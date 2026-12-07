package com.yunke.home.ui.blocked;
final class BlockedFragment$onViewCreated$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.blocked.BlockedFragment this$0;

    public BlockedFragment$onViewCreated$1(com.yunke.home.ui.blocked.BlockedFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p3)
    {
        android.widget.TextView v0_3 = ((com.yunke.home.databinding.FragmentBlockedBinding) this.this$0.getVb()).tvMessage;
        if (p3 == 0) {
            p3 = this.this$0.getString(com.yunke.home.R$string.blocked_default_message);
        } else {
            if (kotlin.text.StringsKt__StringsKt.W(p3)) {
                p3 = 0;
            }
            if (p3 == 0) {
            }
        }
        v0_3.setText(p3);
        return;
    }
}
