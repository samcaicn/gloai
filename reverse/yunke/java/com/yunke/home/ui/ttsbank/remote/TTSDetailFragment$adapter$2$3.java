package com.yunke.home.ui.ttsbank.remote;
final class TTSDetailFragment$adapter$2$3 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.ttsbank.remote.TTSDetailFragment this$0;

    public TTSDetailFragment$adapter$2$3(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p1)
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

    public final void invoke(int p2, boolean p3)
    {
        com.yunke.home.model.response.TTSLibrary v2_2 = ((com.yunke.home.model.response.TTSLibrary) com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.M(this.this$0).getItem(p2));
        if (v2_2 != null) {
            v2_2.setSelected(p3);
        }
        com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.Q(this.this$0);
        return;
    }
}
