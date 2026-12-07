package com.yunke.home.ui.liveStream.quicklive.studio.view;
public abstract class a {
    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public final com.lansosdk.box.LSOLayerRender b;
    public com.yunke.api.studio.model.BaseComponent c;
    public com.LanSongSDK.box.LSOCamLayer d;

    public a(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2, com.lansosdk.box.LSOLayerRender p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layerRender");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.quicklive.studio.view.a p0, com.LanSongSDK.box.LSOCamLayer p1, com.yunke.api.studio.model.BaseComponent p2, Boolean p3, boolean p4, int p5, Object p6)
    {
        if (p6 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyGreenMattingParams");
        } else {
            if ((p5 & 1) != 0) {
                p1 = p0.d();
            }
            if ((p5 & 2) != 0) {
                p2 = p0.c();
            }
            if ((p5 & 4) != 0) {
                p3 = 0;
            }
            if ((p5 & 8) != 0) {
                p4 = 1;
            }
            p0.a(p1, p2, p3, p4);
            return;
        }
    }

    public final void a(com.LanSongSDK.box.LSOCamLayer p1, com.yunke.api.studio.model.BaseComponent p2, Boolean p3, boolean p4)
    {
        if ((p2 != null) && (p1 != null)) {
            String v3_6;
            if (p3 == null) {
                v3_6 = p2.isGreenMattingEnabled();
            } else {
                v3_6 = p3.booleanValue();
            }
            try {
                if (v3_6 == null) {
                    p1.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.NONE);
                } else {
                    p1.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
                    p1.setGreenMattingLevel(p2.getGreenMattingLevel());
                    p1.setMattingGreenMinThreshold(((float) p2.getMattingGreenMinThreshold()));
                    p1.setMattingGreenMaxThreshold(((float) p2.getMattingGreenMaxThreshold()));
                }
            } catch (com.lansosdk.box.LSOLayerRender v0_2) {
                Object[] v2_4 = new Object[0];
                timber.log.Timber.a.t(v0_2, "Failed to apply green matting params", v2_4);
                return;
            }
            if (p4) {
                this.b.requestRender();
            }
        }
        return;
    }

    public final com.yunke.api.studio.model.BaseComponent c()
    {
        return this.c;
    }

    public final com.LanSongSDK.box.LSOCamLayer d()
    {
        return this.d;
    }

    public final com.yunke.api.studio.model.BaseComponent e()
    {
        return this.c;
    }

    public final android.content.Context f()
    {
        android.content.Context v1_2 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        return v1_2;
    }

    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment g()
    {
        return this.a;
    }

    public final com.LanSongSDK.box.LSOCamLayer h()
    {
        return this.d;
    }

    public final com.lansosdk.box.LSOLayerRender i()
    {
        return this.b;
    }

    public abstract void j();

    public final void k(com.yunke.api.studio.model.BaseComponent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "component");
        this.c = p2;
        return;
    }

    public final void l(com.yunke.api.studio.model.BaseComponent p1)
    {
        this.c = p1;
        return;
    }

    public final void m(com.LanSongSDK.box.LSOCamLayer p1)
    {
        this.d = p1;
        return;
    }

    public abstract com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog n();

    public void o(boolean p2)
    {
        com.LanSongSDK.box.LSOCamLayer v0 = this.d();
        if (v0 != null) {
            int v2_1;
            if (p2 == 0) {
                v2_1 = 8;
            } else {
                v2_1 = 0;
            }
            v0.setVisibility(v2_1);
            this.b.requestRender();
        }
        return;
    }
}
