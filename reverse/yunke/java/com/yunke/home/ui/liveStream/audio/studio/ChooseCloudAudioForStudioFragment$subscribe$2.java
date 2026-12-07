package com.yunke.home.ui.liveStream.audio.studio;
final class ChooseCloudAudioForStudioFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment this$0;

    public ChooseCloudAudioForStudioFragment$subscribe$2(com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment p1)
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
        com.yunke.home.view.MaterialState v0_4 = com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.Q(this.this$0).g().iterator();
        do {
            Object v2_0 = 0;
            if (v0_4.hasNext()) {
                Object v1_0 = v0_4.next();
                String v3_3 = ((com.yunke.home.model.response.AudioLibrary) ((com.yunke.home.model.vo.TreeGroupVO) v1_0).getPayload());
                if (v3_3 != null) {
                    v2_0 = v3_3.getId();
                }
            }
            Object v2_2 = ((com.yunke.home.model.vo.TreeGroupVO) v2_0);
            if (v2_2 != null) {
                v2_2.addOrUpdateProgress(p5.getState(), p5.getProgress());
                com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.Q(this.this$0).i(v2_2);
                return;
            } else {
                return;
            }
        } while(!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, p5.getId()));
        v2_0 = v1_0;
    }
}
