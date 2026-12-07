package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic String $currentName;
    final synthetic String $currentPlatform;
    final synthetic String $currentRoomId;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, String p2, String p3, String p4)
    {
        this.this$0 = p1;
        this.$currentRoomId = p2;
        this.$currentName = p3;
        this.$currentPlatform = p4;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p11)
    {
        if ((p11 != null) && (!kotlin.text.StringsKt__StringsKt.W(p11))) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.n0(this.this$0);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.Q0(this.this$0, p11);
            androidx.lifecycle.LifecycleOwner v0_0 = this.this$0.getViewLifecycleOwner();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_0), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1$1$1(this.$currentRoomId, this.$currentName, this.$currentPlatform, p11, 0), 2, 0);
        }
        return;
    }
}
