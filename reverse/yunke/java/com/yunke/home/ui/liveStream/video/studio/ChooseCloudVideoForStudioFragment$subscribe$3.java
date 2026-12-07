package com.yunke.home.ui.liveStream.video.studio;
final class ChooseCloudVideoForStudioFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment this$0;

    public ChooseCloudVideoForStudioFragment$subscribe$3(com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.android.lib.base.data.a.a)) {
                if (!(p5 instanceof p.a)) {
                    if ((p5 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                } else {
                    this.this$0.dismissLoadingDialog();
                    int v0_5 = com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.Q(this.this$0).h(((p.a) p5).c());
                    String v2_1 = new StringBuilder();
                    v2_1.append("index:");
                    v2_1.append(v0_5);
                    Object[] v3_2 = new Object[0];
                    timber.log.Timber.a.p(v2_1.toString(), v3_2);
                    if ((v0_5 >= 0) && (v0_5 < com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.Q(this.this$0).getItemCount())) {
                        com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.Q(this.this$0).k(v0_5, ((p.a) p5).c());
                        return;
                    }
                }
            }
            return;
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v4_5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "requireContext(...)");
            Object v5_5 = ((p.b) p5).a().getMessage();
            if (v5_5 == null) {
                v5_5 = "操作失败";
            }
            com.android.lib.base.utils.l.a.d(v4_5, v5_5);
            return;
        }
    }
}
