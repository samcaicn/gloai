package com.yunke.home.ui.voicebank.add.remote;
final class RemoteAudioByGroupFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment this$0;

    public RemoteAudioByGroupFragment$adapter$2$2(com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p2)
    {
        com.yunke.home.model.vo.ChooseAudioLibraryVO v2_2 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment.J(this.this$0).getItem(p2));
        if (v2_2 != null) {
            com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment.M(this.this$0, v2_2);
            return;
        } else {
            return;
        }
    }
}
