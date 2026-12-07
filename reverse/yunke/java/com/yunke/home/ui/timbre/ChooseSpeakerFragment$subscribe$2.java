package com.yunke.home.ui.timbre;
final class ChooseSpeakerFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.ChooseSpeakerFragment this$0;

    public ChooseSpeakerFragment$subscribe$2(com.yunke.home.ui.timbre.ChooseSpeakerFragment p1)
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
        com.yunke.home.ui.timbre.ChooseSpeakerFragment.A(this.this$0).A(p2);
        com.yunke.home.ui.timbre.ChooseSpeakerFragment.A(this.this$0).notifyDataSetChanged();
        return;
    }
}
