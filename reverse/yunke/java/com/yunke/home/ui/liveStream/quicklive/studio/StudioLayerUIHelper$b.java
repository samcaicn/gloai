package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLayerUIHelper$b implements com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper a;

    public StudioLayerUIHelper$b(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.api.studio.model.BaseComponent p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "component");
        if (p3 > 0) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).n(p2.getId());
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.x(this.a, 0);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.F(this.a);
        }
        return;
    }

    public void b(com.yunke.api.studio.model.BaseComponent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "component");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).R(p3);
        com.LanSongSDK.box.LSOCamLayer v0_2 = ((com.LanSongSDK.box.LSOCamLayer) this.a.W().get(p3.getId()));
        if ((v0_2 != null) && ((p3.isLocked()) && (com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.n(this.a) == v0_2))) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.r(this.a).touchView.e();
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.B(this.a, 0);
        }
        return;
    }

    public void c(com.yunke.api.studio.model.BaseComponent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "component");
        if (!p3.isLocked()) {
            if (p3.isVisible()) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).M(p3.getId());
                Object[] v3_3 = ((com.LanSongSDK.box.LSOCamLayer) this.a.W().get(p3.getId()));
                if (v3_3 == null) {
                    Object[] v3_5 = new Object[0];
                    timber.log.Timber.a.r("未找到组件对应的图层", v3_5);
                    return;
                } else {
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.B(this.a, v3_3);
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.r(this.a).touchView.w(this.a.X(), v3_3);
                    return;
                }
            } else {
                com.android.lib.base.utils.l.a.d(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.m(this.a), "图层已隐藏，无法操作");
                return;
            }
        } else {
            com.android.lib.base.utils.l.a.d(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.m(this.a), "图层已锁定，无法操作");
            return;
        }
    }

    public void d(com.yunke.api.studio.model.BaseComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        java.util.Iterator v0_3 = this.a.V().iterator();
        do {
            Object v2_0 = 0;
            if (v0_3.hasNext()) {
                Object v1_0 = v0_3.next();
                String v3_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v1_0).c();
                if (v3_2 != null) {
                    v2_0 = v3_2.getId();
                }
            }
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.D(this.a, ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v2_0));
            return;
        } while(!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, p5.getId()));
        v2_0 = v1_0;
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.D(this.a, ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v2_0));
        return;
    }

    public void e(com.yunke.api.studio.model.BaseComponent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "component");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).R(p6);
        Object[] v0_1 = this.a.V().iterator();
        while (v0_1.hasNext()) {
            boolean v3_3;
            String v1_1 = v0_1.next();
            boolean v3_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v1_1).c();
            if (!v3_2) {
                v3_3 = 0;
            } else {
                v3_3 = v3_2.getId();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v3_3, p6.getId())) {
            }
            String v1_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v1_1);
            if (v1_2 != null) {
                v1_2.o(p6.isVisible());
                Object[] v0_4 = v1_2.d();
                if (v0_4 != null) {
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper v5_1 = this.a;
                    if ((!p6.isVisible()) && (com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.n(v5_1) == v0_4)) {
                        Object[] v0_7 = new Object[0];
                        timber.log.Timber.a.a("隐藏的图层被选中，清除选中状态", v0_7);
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.r(v5_1).touchView.e();
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.B(v5_1, 0);
                    }
                }
            }
            return;
        }
        v1_1 = 0;
    }

    public void f(com.yunke.api.studio.model.BaseComponent p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "component");
        if (p3 < (com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.q(this.a).getItemCount() - 1)) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).N(p2.getId());
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.x(this.a, 0);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.F(this.a);
        }
        return;
    }
}
