package com.yunke.home.ui.ttsbank.remote;
final class TTSDetailFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.ttsbank.remote.TTSDetailFragment this$0;

    public TTSDetailFragment$subscribe$2(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.vo.UpdateMaterialItemVO) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.vo.UpdateMaterialItemVO p1)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.M(this.this$0).notifyDataSetChanged();
        return;
    }
}
