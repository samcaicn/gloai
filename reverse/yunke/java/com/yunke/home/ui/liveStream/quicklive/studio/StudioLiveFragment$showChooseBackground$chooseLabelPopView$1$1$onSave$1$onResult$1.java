package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1$onSave$1$onResult$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1$onSave$1$onResult$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, com.luck.picture.lib.entity.LocalMedia p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$localMedia = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1$onSave$1$onResult$1(this.this$0, this.$localMedia, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1$onSave$1$onResult$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p4);
            this.this$0.showLoadingDialog();
            com.android.lib.base.utils.l v4_1 = this.this$0.a2();
            String v1_0 = this.$localMedia;
            this.label = 1;
            p4 = v4_1.q(v1_0, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        if (!((Boolean) p4).booleanValue()) {
            android.content.Context v0_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v0_2, "添加图片失败");
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.E0(this.this$0, this.$localMedia.getRealPath());
            this.this$0.T1().x0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.b0(this.this$0));
        }
        this.this$0.dismissLoadingDialog();
        return kotlin.l.a;
    }
}
