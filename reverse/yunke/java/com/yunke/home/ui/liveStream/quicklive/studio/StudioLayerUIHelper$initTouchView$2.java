package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLayerUIHelper$initTouchView$2 implements com.yunke.home.view.LiveLayerTouchView$j {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper a;

    public StudioLayerUIHelper$initTouchView$2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.LanSongSDK.box.LSOCamLayer p5)
    {
        if (p5 != null) {
            Object[] v5_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.l(this.a, p5);
            if (v5_1 != null) {
                java.util.Iterator v0_4 = this.a.V().iterator();
                do {
                    Object v2_0 = 0;
                    if (v0_4.hasNext()) {
                        Object v1_1 = v0_4.next();
                        com.yunke.api.studio.model.BaseComponent v3_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v1_1).c();
                        if (v3_2 != null) {
                            v2_0 = v3_2.getId();
                        }
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.D(this.a, ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v2_0));
                    return;
                } while(!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, v5_1));
                v2_0 = v1_1;
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.D(this.a, ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v2_0));
                return;
            } else {
                Object[] v5_3 = new Object[0];
                timber.log.Timber.a.r("未找到图层对应的组件，无法删除", v5_3);
                return;
            }
        } else {
            return;
        }
    }

    public void b(com.LanSongSDK.box.LSOCamLayer p1, float p2, float p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).H();
        return;
    }

    public void c(com.LanSongSDK.box.LSOCamLayer p4, float p5)
    {
        if (p4 != null) {
            String v4_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.l(this.a, p4);
            if (v4_1 != null) {
                java.util.Iterator v0_3 = ((Iterable) com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).y().getValue()).iterator();
                while (v0_3.hasNext()) {
                    com.yunke.api.studio.model.BaseComponent v1_1 = v0_3.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.studio.model.BaseComponent) v1_1).getId(), v4_1)) {
                    }
                    com.yunke.api.studio.model.BaseComponent v1_2 = ((com.yunke.api.studio.model.BaseComponent) v1_1);
                    if (v1_2 != null) {
                        v1_2.setRotation(p5);
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).R(v1_2);
                        return;
                    }
                }
                v1_1 = 0;
            }
        }
        return;
    }

    public void onLayerDeleted(com.LanSongSDK.box.LSOCamLayer p5)
    {
        if (p5 != null) {
            String v0_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.l(this.a, p5);
            if (v0_1 != null) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$initTouchView$2$onLayerDeleted$1 v1_2 = ((Iterable) com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).y().getValue()).iterator();
                while (v1_2.hasNext()) {
                    com.yunke.api.studio.model.BaseComponent v2_1 = v1_2.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.studio.model.BaseComponent) v2_1).getId(), v0_1)) {
                    }
                    com.yunke.api.studio.model.BaseComponent v2_2 = ((com.yunke.api.studio.model.BaseComponent) v2_1);
                    if (v2_2 != null) {
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper v4_1 = this.a;
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.C(v4_1, v2_2.getName(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$initTouchView$2$onLayerDeleted$1(v4_1, p5, v2_2));
                        return;
                    }
                }
                v2_1 = 0;
            } else {
                Object[] v5_2 = new Object[0];
                timber.log.Timber.a.r("未找到图层对应的组件，无法删除", v5_2);
                return;
            }
        }
        return;
    }

    public void onLayerMove(com.LanSongSDK.box.LSOCamLayer p1, float p2, float p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).H();
        return;
    }

    public void onLayerSelected(com.LanSongSDK.box.LSOCamLayer p5)
    {
        boolean v0_0 = timber.log.Timber.a;
        String v1_3 = new StringBuilder();
        v1_3.append("画布图层被选中: ");
        v1_3.append(p5);
        boolean v3_4 = new Object[0];
        v0_0.a(v1_3.toString(), v3_4);
        if (p5 != null) {
            String v1_2 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.l(this.a, p5);
            if (v1_2 == null) {
                Object[] v5_1 = new Object[0];
                v0_0.r("未找到图层对应的组件", v5_1);
            } else {
                boolean v0_6 = ((Iterable) com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).y().getValue()).iterator();
                while (v0_6.hasNext()) {
                    com.yunke.api.studio.model.BaseComponent v2_2 = v0_6.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.studio.model.BaseComponent) v2_2).getId(), v1_2)) {
                    }
                    com.yunke.api.studio.model.BaseComponent v2_3 = ((com.yunke.api.studio.model.BaseComponent) v2_2);
                    if (v2_3 != null) {
                        if (!v2_3.isLocked()) {
                            if (!v2_3.isVisible()) {
                                com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.r(this.a).touchView.e();
                                return;
                            }
                        } else {
                            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.r(this.a).touchView.e();
                            return;
                        }
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).M(v1_2);
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.B(this.a, p5);
                    return;
                }
                v2_2 = 0;
            }
        }
        return;
    }

    public void onLayerTouchUp()
    {
        return;
    }

    public void onTouchOutSide()
    {
        return;
    }
}
