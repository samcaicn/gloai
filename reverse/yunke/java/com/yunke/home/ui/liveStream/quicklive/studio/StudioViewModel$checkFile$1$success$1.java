package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioViewModel$checkFile$1$success$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel this$0;

    public StudioViewModel$checkFile$1$success$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p1, com.luck.picture.lib.entity.LocalMedia p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$localMedia = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$checkFile$1$success$1(this.this$0, this.$localMedia, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$checkFile$1$success$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        int v2 = 1;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                String v6_5 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.a(this.this$0);
                String v3_1 = this.$localMedia.getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getRealPath(...)");
                this.label = 1;
                p6 = v6_5.b("paster", v3_1, this);
                if (p6 != v0) {
                    this.$localMedia.setRealPath(((String) p6));
                } else {
                    return v0;
                }
            } else {
                if (v1_0 != 1) {
                    Boolean v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (Boolean v5_2) {
            timber.log.Timber.a.s(v5_2);
            v2 = 0;
        }
        return d4.a.a(v2);
    }
}
