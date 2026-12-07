package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$performSaveConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$performSaveConfig$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$name = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$performSaveConfig$1(this.this$0, this.$name, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$performSaveConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.lansosdk.box.LSOLayerDisplayView v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p7);
            this.this$0.showLoadingDialog();
            com.lansosdk.box.LSOLayerDisplayView v1_2 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.this$0.getVb()).displayView;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "displayView");
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$performSaveConfig$1$1 v3_2 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$performSaveConfig$1$1(this.this$0, this.$name);
            this.label = 1;
            if (com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper.a.b(v1_2, v3_2, this) == v0) {
                return v0;
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
            }
        }
        return kotlin.l.a;
    }
}
