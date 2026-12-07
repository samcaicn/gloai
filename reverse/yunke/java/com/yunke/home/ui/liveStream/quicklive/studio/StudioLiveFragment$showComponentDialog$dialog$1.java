package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$showComponentDialog$dialog$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$showComponentDialog$dialog$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.studio.model.ComponentType) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.studio.model.ComponentType p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "componentType");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.e0(this.this$0.T1(), p4, 0, 2, 0);
        return;
    }
}
