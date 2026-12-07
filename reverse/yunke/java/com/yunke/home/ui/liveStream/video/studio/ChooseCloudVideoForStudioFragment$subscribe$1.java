package com.yunke.home.ui.liveStream.video.studio;
final class ChooseCloudVideoForStudioFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment this$0;

    public ChooseCloudVideoForStudioFragment$subscribe$1(com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment p1)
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
        if (!(p5 instanceof com.android.lib.base.data.a)) {
            if (!(p5 instanceof p.b)) {
                if ((p5 instanceof p.d)) {
                    this.this$0.dismissLoadingDialog();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
                    if (!(((p.d) p5) instanceof p.c)) {
                        if ((((p.d) p5) instanceof p.a)) {
                            com.android.lib.base.ui.c.d(this.this$0, ((java.util.List) ((p.a) p5).c()), com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment$subscribe$1$2.INSTANCE, 0);
                        }
                    } else {
                        com.android.lib.base.ui.c.d(this.this$0, 0, com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment$subscribe$1$1.INSTANCE, 0);
                    }
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.android.lib.base.ui.c.a(this.this$0, ((p.b) p5).a());
            }
        } else {
            com.android.lib.base.ui.c.e(this.this$0);
            this.this$0.showLoadingDialog();
        }
        if (!(p5 instanceof p.a)) {
            com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.Z(this.this$0);
            return;
        } else {
            com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.a0(this.this$0);
            return;
        }
    }
}
