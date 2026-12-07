package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p9);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(6000, this) != v0) {
                String v9_3 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.l0(this.this$0);
                if (v9_3 != null) {
                    String v1_2 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.m0(this.this$0);
                    if (v1_2 != null) {
                        String v3_2 = this.this$0.V1().getNameStr();
                        if (this.this$0.isAdded()) {
                            com.lansosdk.box.LSOLayerDisplayView v5_1 = new Object[0];
                            timber.log.Timber.a.a("房间无封面，自动截取画布生成封面", v5_1);
                            com.lansosdk.box.LSOLayerDisplayView v5_5 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.this$0.getVb()).displayView;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "displayView");
                            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1$1 v6_3 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1$1(this.this$0, v9_3, v1_2, v3_2);
                            this.label = 2;
                            if (com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper.a.b(v5_5, v6_3, this) == v0) {
                                return v0;
                            }
                        } else {
                            return kotlin.l.a;
                        }
                    } else {
                        return kotlin.l.a;
                    }
                } else {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p9);
            } else {
                if (v1_1 != 2) {
                    Object v8_5 = new IllegalStateException;
                    v8_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_5;
                } else {
                    kotlin.e.b(p9);
                }
            }
        }
        return kotlin.l.a;
    }
}
