package com.yunke.home.ui.ttsbank.remote;
final class TTSDetailFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.ttsbank.remote.TTSDetailFragment this$0;

    public TTSDetailFragment$subscribe$3(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.response.TTSLibrary) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.TTSLibrary p5)
    {
        int v0_1 = com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.M(this.this$0);
        kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
        int v0_2 = v0_1.h(p5);
        String v2_2 = new StringBuilder();
        v2_2.append("index:");
        v2_2.append(v0_2);
        Object[] v3_1 = new Object[0];
        timber.log.Timber.a.p(v2_2.toString(), v3_1);
        if ((v0_2 >= 0) && (v0_2 < com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.M(this.this$0).getItemCount())) {
            com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.M(this.this$0).k(v0_2, p5);
        }
        return;
    }
}
