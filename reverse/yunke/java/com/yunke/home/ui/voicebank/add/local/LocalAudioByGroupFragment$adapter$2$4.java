package com.yunke.home.ui.voicebank.add.local;
final class LocalAudioByGroupFragment$adapter$2$4 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment this$0;

    public LocalAudioByGroupFragment$adapter$2$4(com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p4, int p5)
    {
        int v4_8 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.M(this.this$0).getItem(p4));
        if (v4_8 != 0) {
            com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.P(this.this$0).q(Long.parseLong(v4_8.getVideo().getId()), v4_8.getOrder());
        }
        int v4_5 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.M(this.this$0).getItem(p5));
        if (v4_5 != 0) {
            com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.P(this.this$0).q(Long.parseLong(v4_5.getVideo().getId()), v4_5.getOrder());
        }
        return;
    }
}
