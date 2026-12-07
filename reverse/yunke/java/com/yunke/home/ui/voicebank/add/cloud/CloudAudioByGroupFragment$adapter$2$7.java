package com.yunke.home.ui.voicebank.add.cloud;
final class CloudAudioByGroupFragment$adapter$2$7 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment this$0;

    public CloudAudioByGroupFragment$adapter$2$7(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p1)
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
        int v0_1;
        String v2_8 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.Q(this.this$0).getItem(p2));
        if (v2_8 == null) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.home.model.response.AudioLibrary) v2_8.getPayload());
        }
        if (v0_1 != 0) {
            if (p3 == null) {
                com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.S(this.this$0).remove(((com.yunke.home.model.response.AudioLibrary) v2_8.getPayload()).getId());
            } else {
                com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.S(this.this$0).add(((com.yunke.home.model.response.AudioLibrary) v2_8.getPayload()).getId());
            }
        }
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.X(this.this$0);
        return;
    }
}
