package com.yunke.home.ui.pasterbank.add.local.layer;
public final class PasterLayerHelper {
    public static final com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$Companion Companion;
    public final com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment a;
    public final boolean b;
    public final com.yunke.api.live.model.RatioType c;
    public final Integer d;
    public final Integer e;
    public com.lansosdk.box.LSOLayerRender f;
    public int g;
    public int h;
    public final java.util.concurrent.atomic.AtomicBoolean i;
    public final java.util.concurrent.atomic.AtomicBoolean j;
    public final java.util.List k;
    public int l;
    public com.lansosdk.box.LSOOutSideCamera m;
    public android.graphics.SurfaceTexture n;
    public com.LanSongSDK.box.LSOCamLayer o;
    public kotlinx.coroutines.u1 p;

    static PasterLayerHelper()
    {
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.Companion = new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$Companion(0);
        return;
    }

    public PasterLayerHelper(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p2, boolean p3, com.yunke.api.live.model.RatioType p4, Integer p5, Integer p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "ratioType");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.g = 1080;
        this.h = 1920;
        this.i = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.j = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.k = new java.util.ArrayList();
        return;
    }

    public static final void A(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v0_2 = p2.f;
        if (v0_2 != 0) {
            ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) p2.a.getVb()).touchView.setTouchPlayer(v0_2);
            ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) p2.a.getVb()).touchView.setShowGreenIcon(1);
        }
        return;
    }

    public static synthetic void a(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.A(p0);
        return;
    }

    public static final synthetic void b(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0, com.LanSongSDK.box.LSOCamLayer p1, com.yunke.api.live.model.LayerConfigInfo p2)
    {
        p0.o(p1, p2);
        return;
    }

    public static final synthetic void c(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0, com.LanSongSDK.box.LSOCamLayer p1, String p2, int p3, int p4, boolean p5, boolean p6)
    {
        p0.p(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void d(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0)
    {
        p0.q();
        return;
    }

    public static final synthetic com.LanSongSDK.box.LSOCamLayer e(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0)
    {
        return p0.o;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment f(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0)
    {
        return p0.a;
    }

    public static final synthetic com.lansosdk.box.LSOOutSideCamera g(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0)
    {
        return p0.m;
    }

    public static final synthetic void h(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0)
    {
        p0.z();
        return;
    }

    public static final synthetic boolean i(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0)
    {
        return p0.b;
    }

    public static final synthetic void j(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0, com.LanSongSDK.box.LSOCamLayer p1)
    {
        p0.o = p1;
        return;
    }

    public static final synthetic void k(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p0, android.graphics.SurfaceTexture p1)
    {
        p0.n = p1;
        return;
    }

    public final void B()
    {
        this.J();
        return;
    }

    public final void C()
    {
        this.J();
        return;
    }

    public final void D()
    {
        int v2_1 = new Object[0];
        timber.log.Timber.a.v("PasterLayerHelper").a("releaseLayer", v2_1);
        this.j.set(0);
        this.i.set(0);
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.i();
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter v0_6 = this.p;
        if (v0_6 != null) {
            kotlinx.coroutines.u1$a.b(v0_6, 0, 1, 0);
        }
        this.k.clear();
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter v0_8 = this.m;
        if (v0_8 != null) {
            v0_8.release();
        }
        this.a.P().clear();
        this.l = 0;
        return;
    }

    public final void E(int p3)
    {
        com.LanSongSDK.box.LSOCamLayer v3_3 = ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) this.a.P().getItem(p3));
        if (v3_3 != null) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v3_3.d(), this.o)) {
                ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.i();
                return;
            } else {
                ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.z(this.f, v3_3.d());
                return;
            }
        } else {
            ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.i();
            return;
        }
    }

    public final void F(int p1)
    {
        this.h = p1;
        return;
    }

    public final void G(com.lansosdk.box.LSOLayerRender p1)
    {
        this.f = p1;
        return;
    }

    public final void H(int p1)
    {
        this.g = p1;
        return;
    }

    public final void I(int p2)
    {
        int v2_4 = ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) this.a.P().getItem(p2));
        if (v2_4 != 0) {
            int v2_2;
            com.LanSongSDK.box.LSOCamLayer v0_2 = v2_4.d();
            if (!v2_4.g()) {
                v2_2 = 8;
            } else {
                v2_2 = 0;
            }
            v0_2.setVisibility(v2_2);
            ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.i();
            return;
        } else {
            return;
        }
    }

    public final void J()
    {
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.i();
        this.k.clear();
        com.LanSongSDK.box.LSOCamLayer v0_3 = this.a.P().g().iterator();
        while (v0_3.hasNext()) {
            this.k.add(((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) v0_3.next()).d());
        }
        com.LanSongSDK.box.LSOCamLayer v0_4 = this.f;
        if (v0_4 != null) {
            v0_4.setOnPlayerOutLayers(this.k);
        }
        if (!this.i.compareAndSet(0, 1)) {
            com.LanSongSDK.box.LSOCamLayer v0_8 = this.f;
            if (v0_8 != null) {
                v0_8.updateLayerDisplayView(((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).displayView.surfaceTexture(), this.k);
            }
        } else {
            com.lansosdk.box.LSOLayerRender v3 = this.f;
            if (v3 != null) {
                v3.addLayerDisplayView(((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).displayView.surfaceTexture(), ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).displayView.getViewWidth(), ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).displayView.getViewHeight(), this.k, new com.LanSongSDK.box.LSODisplayViewOption(3, 1));
            }
        }
        com.LanSongSDK.box.LSOCamLayer v0_27 = ((com.LanSongSDK.box.LSOCamLayer) kotlin.collections.CollectionsKt___CollectionsKt.n0(this.k));
        if ((v0_27 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_27, this.o))) {
            ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.z(this.f, v0_27);
        }
        return;
    }

    public final void l(int p6, int p7)
    {
        timber.log.Timber$a v0_0 = this.f;
        if (v0_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.isRunning()) {
                timber.log.Timber$a v0_2 = timber.log.Timber.a;
                com.lansosdk.box.LSOLayerRender v3_0 = new StringBuilder();
                v3_0.append("width: ");
                v3_0.append(p6);
                v3_0.append(", height: ");
                v3_0.append(p7);
                kotlin.l v4_2 = new Object[0];
                v0_2.a(v3_0.toString(), v4_2);
                String v6_1 = ((float) p6);
                Object[] v7_1 = ((float) p7);
                if ((((float) p6) > ((float) p6)) || (((float) p7) > ((float) p7))) {
                    com.lansosdk.box.LSOLayerRender v3_5 = Math.min((((float) p6) / ((float) p6)), (((float) p7) / ((float) p7)));
                    v6_1 = (((float) p6) * v3_5);
                    v7_1 = (((float) p7) * v3_5);
                }
                com.lansosdk.box.LSOLayerRender v3_6 = this.m;
                if (v3_6 != null) {
                    v3_6.cameraId = 0;
                }
                kotlin.l v4_4 = 0;
                if (v3_6 != null) {
                    com.lansosdk.box.LSOLayerRender v3_7 = this.f;
                    if (v3_7 != null) {
                        v3_7.addSurfaceLayer(((int) v6_1), ((int) v7_1), new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$addCameraLayer$1$1(this));
                        v4_4 = kotlin.l.a;
                    }
                }
                if (v4_4 == null) {
                    Object[] v7_3 = new Object[0];
                    v0_2.v("PasterLayerHelper").r("OutSideCamera is null, cannot add camera layer", v7_3);
                }
                return;
            } else {
                Object[] v7_4 = new Object[0];
                timber.log.Timber.a.v("PasterLayerHelper").r("LayerRender is not running, cannot add camera layer", v7_4);
                return;
            }
        } else {
            Object[] v7_5 = new Object[0];
            timber.log.Timber.a.v("PasterLayerHelper").r("LayerRender is null, cannot add camera layer", v7_5);
            return;
        }
    }

    public final void m(String p10, int p11, int p12, boolean p13, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "path");
        com.lansosdk.box.LSOLayerRender v0_1 = timber.log.Timber.a;
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$c v2_5 = v0_1.v("PasterLayerHelper");
        String v3_6 = new StringBuilder();
        v3_6.append("addImageLayer called: path=");
        v3_6.append(p10);
        v3_6.append(", width=");
        v3_6.append(p11);
        v3_6.append(", height=");
        v3_6.append(p12);
        v3_6.append(", isGif=");
        v3_6.append(p13);
        Object[] v5_0 = new Object[0];
        v2_5.a(v3_6.toString(), v5_0);
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$c v2_0 = this.f;
        if (v2_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
            if (v2_0.isRunning()) {
                if (!p13) {
                    com.lansosdk.box.LSOLayerRender v9_1 = this.f;
                    if (v9_1 != null) {
                        v9_1.addBitmapLayer(p10, new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$c(this, p10, p11, p12, p13, p14));
                    }
                } else {
                    com.lansosdk.box.LSOLayerRender v0_2 = this.f;
                    if (v0_2 != null) {
                        v0_2.addGifLayer(p10, new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$b(this, p10, p11, p12, p13, p14));
                        return;
                    }
                }
                return;
            } else {
                Object[] v11_1 = new Object[0];
                v0_1.v("PasterLayerHelper").r("LayerRender is not running, cannot add image layer", v11_1);
                return;
            }
        } else {
            Object[] v11_2 = new Object[0];
            v0_1.v("PasterLayerHelper").r("LayerRender is null, cannot add image layer", v11_2);
            return;
        }
    }

    public final void n(com.yunke.api.live.model.LayerConfigInfo p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "layerConfigInfo");
        com.lansosdk.box.LSOLayerRender v0_2 = this.f;
        if (v0_2 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            if (v0_2.isRunning()) {
                String v1_0 = p9.getFilePath();
                int v3 = p9.getOriginalWidth();
                int v4 = p9.getOriginalHeight();
                boolean v5 = p9.isGif();
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("addImageLayer called: path=");
                v6_1.append(v1_0);
                v6_1.append(", width=");
                v6_1.append(v3);
                v6_1.append(", height=");
                v6_1.append(v4);
                v6_1.append(", isGif=");
                v6_1.append(v5);
                com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$e v2_0 = new Object[0];
                timber.log.Timber.a.a(v6_1.toString(), v2_0);
                if (!p9.isGif()) {
                    com.lansosdk.box.LSOLayerRender v0_4 = this.f;
                    if (v0_4 != null) {
                        v0_4.addBitmapLayer(p9.getFilePath(), new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$e(this, p9));
                    }
                } else {
                    com.lansosdk.box.LSOLayerRender v0_5 = this.f;
                    if (v0_5 != null) {
                        v0_5.addGifLayer(p9.getFilePath(), new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$d(this, p9));
                        return;
                    }
                }
                return;
            } else {
                com.lansosdk.box.LSOLayerRender v0_6 = new Object[0];
                timber.log.Timber.a.v("PasterLayerHelper").r("LayerRender is not running, cannot add image layer", v0_6);
                return;
            }
        } else {
            com.lansosdk.box.LSOLayerRender v0_7 = new Object[0];
            timber.log.Timber.a.v("PasterLayerHelper").r("LayerRender is null, cannot add image layer", v0_7);
            return;
        }
    }

    public final void o(com.LanSongSDK.box.LSOCamLayer p7, com.yunke.api.live.model.LayerConfigInfo p8)
    {
        com.LanSongSDK.box.LSOGreenMattingType v0_3;
        p7.setScaledValue(p8.getScaleWidth(), p8.getScaleHeight());
        p7.setPosition(p8.getPositionX(), p8.getPositionY());
        p7.setRotation(p8.getRotation());
        if (!p8.isVisible()) {
            v0_3 = 8;
        } else {
            v0_3 = 0;
        }
        p7.setVisibility(v0_3);
        p7.setTouchEnable(1);
        if ((p8.isGreenMattingOn()) && (p7.getLayerType() != 3)) {
            p7.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
        }
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$applyImageLayerFromParams$1(this, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem.Companion.fromLayer(p7, p8.getLayerName(), p8.getFilePath(), this.a.P().getItemCount()), 0), 3, 0);
        return;
    }

    public final void p(com.LanSongSDK.box.LSOCamLayer p9, String p10, int p11, int p12, boolean p13, boolean p14)
    {
        androidx.lifecycle.LifecycleCoroutineScope v0_0 = 0;
        p9.setVisibility(0);
        if (!p14) {
            int v1_2 = this.g;
            int v2_3 = this.h;
            String v11_1 = ((float) p11);
            com.yunke.home.ui.pasterbank.add.local.layer.LayerItem$Companion v12_1 = ((float) p12);
            com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$applyImageLayerParams$1 v3_2 = timber.log.Timber.a;
            int v5_0 = v3_2.v("PasterLayerHelper");
            String v6_1 = new StringBuilder();
            v6_1.append("maxWidth=");
            v6_1.append(v1_2);
            v6_1.append(", maxHeight=");
            v6_1.append(v2_3);
            v6_1.append(", scaledWidth=");
            v6_1.append(((float) p11));
            v6_1.append(", scaledHeight=");
            v6_1.append(((float) p12));
            Object[] v7_4 = new Object[0];
            v5_0.a(v6_1.toString(), v7_4);
            int v1_1 = ((float) v1_2);
            if ((((float) p11) > v1_1) || (((float) p12) > ((float) v2_3))) {
                int v1_4 = Math.min((v1_1 / ((float) p11)), (((float) v2_3) / ((float) p12)));
                v11_1 = (((float) p11) * v1_4);
                v12_1 = (((float) p12) * v1_4);
            }
            p9.setScaledValue(v11_1, v12_1);
            p9.setPosition(((float) (this.g / 2)), ((float) (this.h / 2)));
            String v11_5 = v3_2.v("PasterLayerHelper");
            com.yunke.home.ui.pasterbank.add.local.layer.LayerItem$Companion v12_5 = p9.getScaleWidth();
            int v1_5 = p9.getScaleHeight();
            int v2_5 = new StringBuilder();
            v2_5.append("scaleWidth=");
            v2_5.append(v12_5);
            v2_5.append(", scaleWidth=");
            v2_5.append(v1_5);
            v2_5.append(", ");
            int v1_6 = new Object[0];
            v11_5.a(v2_5.toString(), v1_6);
        } else {
            p9.setScaleType(com.LanSongSDK.box.LSOScaleType.FILL_COMPOSITION);
        }
        String v11_7;
        if (!p14) {
            if (p13 == null) {
                v11_7 = "图片图层";
            } else {
                v11_7 = "GIF图层";
            }
        } else {
            v11_7 = "背景图层";
        }
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter v13_2 = (this.l + 1);
        this.l = v13_2;
        int v1_8 = new StringBuilder();
        v1_8.append(v11_7);
        v1_8.append(v13_2);
        String v11_8 = v1_8.toString();
        if (!p14) {
            v0_0 = this.a.P().getItemCount();
        }
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$applyImageLayerParams$1(p14, this, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem.Companion.fromLayer(p9, v11_8, p10, v0_0), 0), 3, 0);
        return;
    }

    public final void q()
    {
        kotlinx.coroutines.u1 v0_0 = this.p;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.p = kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$autoRefresh$1(this, 0), 3, 0);
        return;
    }

    public final void r()
    {
        Object[] v0_0 = this.m;
        if (v0_0 != null) {
            timber.log.Timber$b v2_1 = this.n;
            if (v2_1 != null) {
                v0_0.changeCamera(v2_1);
            } else {
                Object[] v0_2 = new Object[0];
                timber.log.Timber.a.v("PasterLayerHelper").r("changeCamera: cameraSurfaceTexture is null, cannot change camera", v0_2);
                return;
            }
        }
        return;
    }

    public final void s()
    {
        this.J();
        return;
    }

    public final void t()
    {
        int v0_0 = this.f;
        if (v0_0 != 0) {
            v0_0.release();
        }
        this.f = 0;
        return;
    }

    public final int u()
    {
        return this.h;
    }

    public final com.lansosdk.box.LSOLayerRender v()
    {
        return this.f;
    }

    public final int w()
    {
        return this.g;
    }

    public final void x()
    {
        if (this.j.compareAndSet(0, 1)) {
            com.lansosdk.box.LSOLayerDisplayView v0_2;
            com.lansosdk.box.LSOLayerDisplayView v0_1 = com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$a.a[this.c.ordinal()];
            if (v0_1 == 1) {
                v0_2 = 1058013184;
            } else {
                if (v0_1 == 2) {
                    v0_2 = 1068149419;
                } else {
                    if (v0_1 != 3) {
                        kotlin.NoWhenBranchMatchedException v4_1 = new kotlin.NoWhenBranchMatchedException;
                        v4_1();
                        throw v4_1;
                    } else {
                        v0_2 = 1071877689;
                    }
                }
            }
            int v1_8;
            int v1_3 = this.d;
            if (v1_3 == 0) {
                v1_8 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.getWidth();
            } else {
                v1_8 = v1_3.intValue();
            }
            com.lansosdk.box.LSOLayerDisplayView v0_3;
            this.g = v1_8;
            int v2_1 = this.e;
            if (v2_1 == 0) {
                v0_3 = ((int) (((float) v1_8) * v0_2));
            } else {
                v0_3 = v2_1.intValue();
            }
            this.h = v0_3;
            com.lansosdk.box.LSOLayerDisplayView v0_6 = new com.lansosdk.box.LSOOutSideCamera(this.a.requireActivity(), this.g, this.h);
            v0_6.initCamera();
            this.m = v0_6;
            com.lansosdk.box.LSOLayerDisplayView v0_10 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "touchView");
            x.c.p(v0_10, this.g, this.h);
            com.lansosdk.box.LSOLayerDisplayView v0_15 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).displayView;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "displayView");
            x.c.p(v0_15, this.g, this.h);
            this.y();
        }
        return;
    }

    public final void y()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$initRender$1(this, 0), 3, 0);
        return;
    }

    public final void z()
    {
        if (this.f != null) {
            ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).displayView.onCreate(this.g, this.h, new com.yunke.home.ui.pasterbank.add.local.layer.p(this));
            ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.setOnLayerTouchListener(new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$f(this));
            return;
        } else {
            return;
        }
    }
}
