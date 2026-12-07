package com.yunke.live.business.director.studio.engine;
final class DigitalPersonRenderEngine$setupDigitalPersonPlayer$1 extends kotlin.jvm.internal.Lambda implements j4.q {
    final synthetic com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine this$0;

    public DigitalPersonRenderEngine$setupDigitalPersonPlayer$1(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1)
    {
        this.this$0 = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((com.LanSongSDK.box.LSOCamLayer) p1), ((Number) p2).intValue(), ((Number) p3).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.LanSongSDK.box.LSOCamLayer p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "layer");
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.A(this.this$0, p2, p3, p4);
        return;
    }
}
