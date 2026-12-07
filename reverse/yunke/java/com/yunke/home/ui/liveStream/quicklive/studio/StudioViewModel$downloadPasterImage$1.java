package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioViewModel$downloadPasterImage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isBackground;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel this$0;

    public StudioViewModel$downloadPasterImage$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p1, boolean p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$isBackground = p2;
        this.$url = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$downloadPasterImage$1(this.this$0, this.$isBackground, this.$url, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$downloadPasterImage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.android.lib.base.utils.common.SingleLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            com.android.lib.base.data.Resource v7_5 = kotlinx.coroutines.x0.b();
            com.android.lib.base.data.Resource$Companion v1_0 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$downloadPasterImage$1$path$1(this.this$0, this.$url, 0);
            this.label = 1;
            p7 = kotlinx.coroutines.g.e(v7_5, v1_0, this);
            if (p7 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(p7);
            }
        }
        if ((((String) p7) != null) && (((String) p7).length() != 0)) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.f.a(((String) p7), d4.a.a(this.$isBackground))));
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new com.yunke.home.model.exception.CheckVideoErrorException("贴片下载失败")));
        }
        return kotlin.l.a;
    }
}
