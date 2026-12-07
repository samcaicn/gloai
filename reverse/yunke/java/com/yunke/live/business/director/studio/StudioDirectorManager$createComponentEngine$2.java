package com.yunke.live.business.director.studio;
final class StudioDirectorManager$createComponentEngine$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.live.business.director.studio.engine.BaseRenderEngine $engine;
    final synthetic com.yunke.live.business.director.studio.StudioDirectorManager this$0;

    public StudioDirectorManager$createComponentEngine$2(com.yunke.live.business.director.studio.engine.BaseRenderEngine p1, com.yunke.live.business.director.studio.StudioDirectorManager p2)
    {
        this.$engine = p1;
        this.this$0 = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.LanSongSDK.box.LSOCamLayer) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.LanSongSDK.box.LSOCamLayer p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "layer");
        if ((this.$engine instanceof com.yunke.live.business.director.studio.engine.CameraRenderEngine)) {
            com.yunke.live.business.director.studio.StudioDirectorManager.p(this.this$0, p2);
        }
        com.yunke.live.business.director.studio.StudioDirectorManager.n(this.this$0).add(p2);
        com.yunke.live.business.director.studio.StudioDirectorManager.s(this.this$0);
        return;
    }
}
