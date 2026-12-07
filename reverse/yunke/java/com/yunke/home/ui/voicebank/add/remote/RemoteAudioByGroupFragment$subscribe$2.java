package com.yunke.home.ui.voicebank.add.remote;
final class RemoteAudioByGroupFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment this$0;

    public RemoteAudioByGroupFragment$subscribe$2(com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment p1)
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

    public final void invoke(com.yunke.home.model.vo.UpdateMaterialItemVO p5)
    {
        com.yunke.home.view.MaterialState v0_4 = com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment.J(this.this$0).g().iterator();
        while (v0_4.hasNext()) {
            com.yunke.home.model.vo.ChooseAudioLibraryVO v1_0 = v0_4.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.vo.ChooseAudioLibraryVO) v1_0).getVideo().getId(), p5.getId())) {
            }
            com.yunke.home.model.vo.ChooseAudioLibraryVO v1_1 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) v1_0);
            if (v1_1 != null) {
                v1_1.addOrUpdateProgress(p5.getState(), p5.getProgress());
                com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment.J(this.this$0).i(v1_1);
                return;
            } else {
                return;
            }
        }
        v1_0 = 0;
    }
}
