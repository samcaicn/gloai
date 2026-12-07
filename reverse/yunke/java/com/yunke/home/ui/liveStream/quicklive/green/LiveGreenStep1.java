package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenStep1 {
    public final com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment a;
    public com.luck.picture.lib.entity.LocalMedia b;
    public final kotlin.c c;

    public LiveGreenStep1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        this.a = p2;
        this.c = kotlin.d.a(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$binding$2(this));
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.n(p0, p1);
        return;
    }

    public static synthetic boolean b(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0, android.view.View p1)
    {
        return com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.m(p0, p1);
    }

    public static final synthetic void c(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0, String p1)
    {
        p0.i(p1);
        return;
    }

    public static final synthetic com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding d(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0)
    {
        return p0.j();
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment e(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0)
    {
        return p0.a;
    }

    public static final synthetic void f(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0, com.luck.picture.lib.entity.LocalMedia p1)
    {
        p0.o(p1);
        return;
    }

    public static final synthetic void g(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0)
    {
        p0.p();
        return;
    }

    public static final synthetic void h(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0, com.LanSongSDK.box.LSOCamLayer p1, String p2)
    {
        p0.r(p1, p2);
        return;
    }

    public static final boolean m(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.o(0);
        return 1;
    }

    public static final void n(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.o(0);
        return;
    }

    public final void i(String p4)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$a v1_3 = new StringBuilder();
        v1_3.append("filePath：");
        v1_3.append(p4);
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.a(v1_3.toString(), v2_2);
        this.p();
        com.lansosdk.box.LSOLayerRender v0_2 = this.a.i0();
        if (v0_2 != null) {
            v0_2.addVideoLayer(p4, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$a(this, p4));
        }
        return;
    }

    public final com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding j()
    {
        return ((com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding) this.c.getValue());
    }

    public final void k()
    {
        this.l();
        this.q();
        return;
    }

    public final void l()
    {
        this.j().cmvBackgroundImage.a(com.yunke.home.R$drawable.icon_choose_local_img, "图片背景");
        this.j().cmvRemoteBackgroundVideo.a(com.yunke.home.R$drawable.icon_choose_remote_material, "云端背景");
        this.j().cmvLocalBackgroundVideo.a(com.yunke.home.R$drawable.icon_choose_local_material, "本地背景");
        this.j().cmvBackgroundImage.setOnLongClickListener(new com.yunke.home.ui.liveStream.quicklive.green.c(this));
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = this.j().cmvBackgroundImage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "cmvBackgroundImage");
        x.c.n(v1_3, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$initViews$2(this), 1, 0);
        this.j().cmvBackgroundImage.setBadgeClickListener(new com.yunke.home.ui.liveStream.quicklive.green.d(this));
        androidx.constraintlayout.widget.ConstraintLayout v1_7 = this.j().cmvRemoteBackgroundVideo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "cmvRemoteBackgroundVideo");
        x.c.n(v1_7, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$initViews$4(this), 1, 0);
        androidx.constraintlayout.widget.ConstraintLayout v1_8 = this.j().cmvLocalBackgroundVideo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "cmvLocalBackgroundVideo");
        x.c.n(v1_8, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$initViews$5(this), 1, 0);
        androidx.constraintlayout.widget.ConstraintLayout v1_9 = this.j().btnNext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "btnNext");
        x.c.n(v1_9, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$initViews$6(this), 1, 0);
        return;
    }

    public final void o(com.luck.picture.lib.entity.LocalMedia p4)
    {
        int v1_1;
        this.b = p4;
        int v0_1 = this.a.T();
        if (p4 == null) {
            v1_1 = 0;
        } else {
            v1_1 = p4.getRealPath();
        }
        v0_1.M0(v1_1);
        if (p4 != null) {
            com.bumptech.glide.Glide.with(this.a).load(p4.getRealPath()).into(((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).ivBackground);
            this.j().cmvBackgroundImage.setEnabled(1);
            this.j().cmvBackgroundImage.c(" X ", 1);
            this.j().cmvLocalBackgroundVideo.setEnabled(0);
            this.j().cmvRemoteBackgroundVideo.setEnabled(0);
            return;
        } else {
            ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).ivBackground.setImageResource(0);
            this.j().cmvBackgroundImage.setEnabled(1);
            this.j().cmvBackgroundImage.c("", 0);
            this.j().cmvLocalBackgroundVideo.setEnabled(1);
            this.j().cmvRemoteBackgroundVideo.setEnabled(1);
            return;
        }
    }

    public final void p()
    {
        com.LanSongSDK.box.LSOCamLayer v0_1 = this.a.f0();
        if (v0_1 != null) {
            com.lansosdk.box.LSOLayerRender v2_2 = this.a.i0();
            if (v2_2 != null) {
                v2_2.releaseLayer(v0_1, 0);
            }
        }
        return;
    }

    public final void q()
    {
        androidx.lifecycle.LiveData v0_2 = this.a.T().j0();
        androidx.lifecycle.LifecycleOwner v1_1 = this.a.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$b v3_1 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$b;
        v3_1(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$subscribe$1(this));
        v0_2.observe(v1_1, v3_1);
        return;
    }

    public final void r(com.LanSongSDK.box.LSOCamLayer p8, String p9)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$updateLayer$1(p8, this, p9, 0), 3, 0);
        return;
    }
}
