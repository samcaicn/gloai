package com.yunke.home.ui.timbre;
final class ChooseSpeakerTabFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.ChooseSpeakerTabFragment this$0;

    public ChooseSpeakerTabFragment$subscribe$2(com.yunke.home.ui.timbre.ChooseSpeakerTabFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.home.model.SpeakInfo) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.home.model.SpeakInfo p2)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.z(this.this$0).A(p2);
        com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.z(this.this$0).notifyDataSetChanged();
        return;
    }
}
