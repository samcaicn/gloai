package com.yunke.home.ui.liveStream.audio.cloud;
final class CloudAudioChooseFragment$adapter$2$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment this$0;

    public CloudAudioChooseFragment$adapter$2$3(com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment p1)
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

    public final void invoke(int p3)
    {
        if (com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.T(this.this$0)) {
            com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.S(this.this$0).clear();
            com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.U(this.this$0, 0);
        }
        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.Q(this.this$0).getItem(p3));
        if (v3_2 != null) {
            com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.S(this.this$0).add(v3_2);
            com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.V(this.this$0, v3_2.getId());
            com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.X(this.this$0);
            this.this$0.C();
            return;
        } else {
            return;
        }
    }
}
