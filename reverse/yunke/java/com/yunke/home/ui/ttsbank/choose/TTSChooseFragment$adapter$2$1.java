package com.yunke.home.ui.ttsbank.choose;
final class TTSChooseFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.ttsbank.choose.TTSChooseFragment this$0;

    public TTSChooseFragment$adapter$2$1(com.yunke.home.ui.ttsbank.choose.TTSChooseFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Boolean) p2).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(int p1, boolean p2)
    {
        com.yunke.home.model.response.TTSInfo v1_2 = ((com.yunke.home.model.response.TTSInfo) com.yunke.home.ui.ttsbank.choose.TTSChooseFragment.M(this.this$0).getItem(p1));
        if (v1_2 != null) {
            if (!v1_2.isSelected()) {
                com.yunke.home.ui.ttsbank.choose.TTSChooseFragment.N(this.this$0).e(v1_2);
            } else {
                com.yunke.home.ui.ttsbank.choose.TTSChooseFragment.N(this.this$0).a(v1_2);
            }
            com.yunke.home.ui.ttsbank.choose.TTSChooseFragment.Q(this.this$0);
            return;
        } else {
            return;
        }
    }
}
