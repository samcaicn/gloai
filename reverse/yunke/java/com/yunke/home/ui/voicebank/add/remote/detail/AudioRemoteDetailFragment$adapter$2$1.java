package com.yunke.home.ui.voicebank.add.remote.detail;
final class AudioRemoteDetailFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment this$0;

    public AudioRemoteDetailFragment$adapter$2$1(com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment p1)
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

    public final void invoke(int p3, int p4)
    {
        com.yunke.home.model.vo.AudioVO v0_3 = ((com.yunke.home.model.vo.AudioVO) com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment.z(this.this$0).getItem(p3));
        if (v0_3 != null) {
            com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment.z(this.this$0).A(p3);
            if (!v0_3.isPlaying()) {
                com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment.A(this.this$0).k(v0_3.getAudio().getUrl(), Integer.valueOf(p4));
                return;
            } else {
                com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment.A(this.this$0).m(v0_3.getAudio().getUrl(), p4);
                return;
            }
        } else {
            return;
        }
    }
}
