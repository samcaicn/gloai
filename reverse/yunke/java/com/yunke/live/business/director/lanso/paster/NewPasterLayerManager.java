package com.yunke.live.business.director.lanso.paster;
public final class NewPasterLayerManager implements com.yunke.live.business.g {
    public static final com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$Companion Companion;
    public final com.lansosdk.box.LSOLayerRender a;
    public final com.yunke.api.live.model.TaskInfo b;
    public final java.util.List c;
    public final com.yunke.api.live.model.PasterPlayMode d;
    public final java.util.HashMap e;
    public String f;
    public kotlinx.coroutines.u1 g;
    public final boolean h;
    public final java.util.List i;
    public final java.util.List j;
    public final java.util.List k;
    public final java.util.List l;
    public int m;
    public long n;
    public long o;

    static NewPasterLayerManager()
    {
        com.yunke.live.business.director.lanso.paster.NewPasterLayerManager.Companion = new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$Companion(0);
        return;
    }

    public NewPasterLayerManager(com.lansosdk.box.LSOLayerRender p3, com.yunke.api.live.model.TaskInfo p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layerRender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "fixOutputLayerList");
        this.a = p3;
        this.b = p4;
        this.c = p5;
        String v3_1 = p4.getPasterPlayMode();
        if (v3_1 == null) {
            v3_1 = new com.yunke.api.live.model.PasterPlayMode(0, 0, 3, 0);
        }
        String v1_2;
        this.d = v3_1;
        String v3_3 = p4.getPasterMaterialMap();
        this.e = v3_3;
        if ((v3_3 != null) && (!v3_3.isEmpty())) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        this.h = (1 ^ v1_2);
        Object[] v4_1 = p4.getPasterLayerConfigs();
        this.i = v4_1;
        this.j = new java.util.ArrayList();
        this.k = new java.util.ArrayList();
        this.l = new java.util.ArrayList();
        timber.log.Timber$a v2_1 = timber.log.Timber.a;
        Object[] v0_13 = new StringBuilder();
        v0_13.append("Paster:");
        v0_13.append(v4_1);
        Object[] v0_14 = new Object[0];
        v2_1.a(v0_13.toString(), v0_14);
        Object[] v4_4 = new StringBuilder();
        v4_4.append("Paster:");
        v4_4.append(v3_3);
        Object[] v4_5 = new Object[0];
        v2_1.a(v4_4.toString(), v4_5);
        return;
    }

    public static final synthetic void d(com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p0, int p1, com.yunke.api.live.model.LayerConfigScene p2, com.yunke.api.live.model.LayerConfigInfo p3, boolean p4)
    {
        p0.k(p1, p2, p3, p4);
        return;
    }

    public static final synthetic void e(com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p0, int p1, com.LanSongSDK.box.LSOCamLayer p2, com.yunke.api.live.model.LayerConfigInfo p3, boolean p4)
    {
        p0.l(p1, p2, p3, p4);
        return;
    }

    public static final synthetic void f(com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p0)
    {
        p0.m();
        return;
    }

    public static final synthetic void g(com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p0)
    {
        p0.s();
        return;
    }

    public static final synthetic boolean h(com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p0)
    {
        return p0.h;
    }

    public static final synthetic void i(com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p0, com.yunke.api.live.model.LayerConfigScene p1)
    {
        p0.v(p1);
        return;
    }

    public static final synthetic void j(com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p0)
    {
        p0.x();
        return;
    }

    private final void s()
    {
        java.util.List v0_0 = this.g;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.j.clear();
        this.k.clear();
        this.x();
        return;
    }

    public void a()
    {
        com.yunke.api.live.model.LayerConfigScene v0_0 = System.currentTimeMillis();
        this.n = v0_0;
        this.o = v0_0;
        this.m = 0;
        int v1_2 = timber.log.Timber.a.v("NewPasterLayerManager");
        String v2_0 = this.n;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("onShowStart: reset playIndex=0, startTime=");
        v4_1.append(v2_0);
        com.yunke.api.live.model.LayerConfigScene v0_1 = new Object[0];
        v1_2.a(v4_1.toString(), v0_1);
        if (!this.h) {
            com.yunke.api.live.model.LayerConfigScene v0_3 = this.i;
            if (v0_3 != null) {
                com.yunke.api.live.model.LayerConfigScene v0_5 = ((com.yunke.api.live.model.LayerConfigScene) v0_3.get(this.m));
                if (v0_5 != null) {
                    this.v(v0_5);
                }
            }
        }
        return;
    }

    public void b(com.yunke.live.business.b p2, com.yunke.live.model.info.ProgramInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "programInfo");
        int v0_5 = this.i;
        if ((v0_5 != 0) && (!v0_5.isEmpty())) {
            if (!this.h) {
                if (this.d.getMode() != 0) {
                    if (this.d.getMode() == 1) {
                        this.r(p2);
                    }
                } else {
                    this.p(p2, p3);
                    return;
                }
            } else {
                this.q(p2, p3);
                return;
            }
        }
        return;
    }

    public void c()
    {
        this.n = 0;
        this.o = 0;
        this.m = 0;
        String v1_2 = this.g;
        if (v1_2 != null) {
            kotlinx.coroutines.u1$a.b(v1_2, 0, 1, 0);
        }
        this.g = 0;
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.v("NewPasterLayerManager").a("onShowStop: reset all variables", v0_1);
        return;
    }

    public final void k(int p11, com.yunke.api.live.model.LayerConfigScene p12, com.yunke.api.live.model.LayerConfigInfo p13, boolean p14)
    {
        if (this.a.isRunning()) {
            com.yunke.api.live.model.LayerConfigInfo v12_1 = this.t(p12, p13);
            String v0_6 = timber.log.Timber.a;
            String v2_4 = p13.getScaleWidth();
            String v3_0 = p13.getScaleHeight();
            String v4_0 = p13.getPositionX();
            float v5_0 = p13.getPositionY();
            float v6_1 = new StringBuilder();
            v6_1.append("addImageLayer called:  width=");
            v6_1.append(v2_4);
            v6_1.append(", height=");
            v6_1.append(v3_0);
            v6_1.append(", positionX=");
            v6_1.append(v4_0);
            v6_1.append(", positionY=");
            v6_1.append(v5_0);
            float v5_1 = new Object[0];
            v0_6.a(v6_1.toString(), v5_1);
            String v4_2 = v12_1.getScaleWidth();
            float v5_2 = v12_1.getScaleHeight();
            float v6_2 = v12_1.getPositionX();
            float v7_1 = v12_1.getPositionY();
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("mapped layer config: scaleWidth=");
            v8_1.append(v4_2);
            v8_1.append(", scaleHeight=");
            v8_1.append(v5_2);
            v8_1.append(", positionX=");
            v8_1.append(v6_2);
            v8_1.append(", positionY=");
            v8_1.append(v7_1);
            com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$b v1_1 = new Object[0];
            v0_6.a(v8_1.toString(), v1_1);
            com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$b v1_2 = p13.getFilePath();
            String v2_3 = "";
            if (v1_2 == null) {
                v1_2 = "";
            }
            String v0_4;
            if (!com.yunke.base.utils.u.a.a(v1_2)) {
                v0_4 = p13.getFilePath();
            } else {
                com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$b v1_4 = com.yunke.base.YKAppContext.Companion.getContext();
                String v3_2 = p13.getFilePath();
                if (v3_2 != null) {
                    v2_3 = v3_2;
                }
                v0_4 = com.yunke.base.utils.TaskFileDirUtil.a.a(v1_4, v2_3);
            }
            if (!p13.isGif()) {
                this.a.addBitmapLayer(v0_4, new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$b(this, p11, v12_1, p14));
                return;
            } else {
                this.a.addGifLayer(v0_4, new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$a(this, p11, v12_1, p14));
                return;
            }
        } else {
            Object[] v11_2 = new Object[0];
            timber.log.Timber.a.v("NewPasterLayerManager").r("LayerRender is not running, cannot add image layer", v11_2);
            return;
        }
    }

    public final void l(int p3, com.LanSongSDK.box.LSOCamLayer p4, com.yunke.api.live.model.LayerConfigInfo p5, boolean p6)
    {
        int v0_4;
        p4.setScaledValue(p5.getScaleWidth(), p5.getScaleHeight());
        p4.setPosition(p5.getPositionX(), p5.getPositionY());
        p4.setRotation((p5.getRotation() - 1119092736));
        if (!p5.isVisible()) {
            v0_4 = 8;
        } else {
            v0_4 = 0;
        }
        p4.setVisibility(v0_4);
        p4.setTouchEnable(0);
        if ((p4.getLayerType() != 3) && (p5.isGreenMattingOn())) {
            p4.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
        }
        if (!p6) {
            this.j.add(kotlin.f.a(Integer.valueOf(p3), p4));
        } else {
            this.k.add(kotlin.f.a(Integer.valueOf(p3), p4));
        }
        this.x();
        return;
    }

    public final void m()
    {
        if (!this.l.isEmpty()) {
            java.util.Iterator v0_3 = this.l.iterator();
            while (v0_3.hasNext()) {
                this.a.releaseLayer(((com.LanSongSDK.box.LSOCamLayer) ((kotlin.Pair) v0_3.next()).getSecond()), new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$c());
            }
        }
        this.l.clear();
        return;
    }

    public final java.util.List n()
    {
        return this.k;
    }

    public final java.util.List o()
    {
        return this.j;
    }

    public final void p(com.yunke.live.business.b p5, com.yunke.live.model.info.ProgramInfo p6)
    {
        Object[] v0_1;
        StringBuilder v1_0 = 1;
        if (!(p5 instanceof h3.a)) {
            v0_1 = (p5 instanceof i3.a);
        } else {
            v0_1 = 1;
        }
        com.yunke.api.live.model.LayerConfigScene v5_4;
        if (v0_1 == null) {
            if (!(p5 instanceof f3.a)) {
                if ((!(p5 instanceof g3.a)) || (p6.getMaterialType() != com.yunke.api.rpa.model.MaterialType.FRONT)) {
                    v5_4 = 0;
                } else {
                    v5_4 = 1;
                }
            } else {
                if (p6.getMaterialType() != com.yunke.api.rpa.model.MaterialType.AUDIO) {
                }
            }
        } else {
            if (p6.getMaterialType() != com.yunke.api.rpa.model.MaterialType.BACK) {
            }
        }
        if (v5_4 != null) {
            com.yunke.api.live.model.LayerConfigScene v5_7;
            com.yunke.api.live.model.LayerConfigScene v5_5 = this.i;
            if ((v5_5 == null) || (v5_5.size() != 1)) {
                v5_7 = 0;
            } else {
                v5_7 = 1;
            }
            if (v5_7 == null) {
                com.yunke.api.live.model.LayerConfigScene v5_9 = (this.m + 1);
                int v6_4 = this.i;
                if (v6_4 != 0) {
                    v1_0 = v6_4.size();
                }
                Object[] v0_3;
                this.m = (v5_9 % v1_0);
                com.yunke.api.live.model.LayerConfigScene v5_12 = timber.log.Timber.a.v("NewPasterLayerManager");
                int v6_6 = this.m;
                Object[] v0_2 = this.i;
                if (v0_2 == null) {
                    v0_3 = 0;
                } else {
                    v0_3 = Integer.valueOf(v0_2.size());
                }
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("Media mode switch: playIndex=");
                v1_2.append(v6_6);
                v1_2.append(", total=");
                v1_2.append(v0_3);
                Object[] v0_5 = new Object[0];
                v5_12.a(v1_2.toString(), v0_5);
                com.yunke.api.live.model.LayerConfigScene v5_13 = this.i;
                if (v5_13 != null) {
                    com.yunke.api.live.model.LayerConfigScene v5_15 = ((com.yunke.api.live.model.LayerConfigScene) v5_13.get(this.m));
                    if (v5_15 != null) {
                        this.v(v5_15);
                    }
                }
            }
        }
        return;
    }

    public final void q(com.yunke.live.business.b p4, com.yunke.live.model.info.ProgramInfo p5)
    {
        String v0_5;
        Object[] v1_0 = 1;
        if (!(p4 instanceof h3.a)) {
            v0_5 = (p4 instanceof i3.a);
        } else {
            v0_5 = 1;
        }
        if (v0_5 == null) {
            if (!(p4 instanceof f3.a)) {
                if ((!(p4 instanceof g3.a)) || (p5.getMaterialType() != com.yunke.api.rpa.model.MaterialType.FRONT)) {
                    v1_0 = 0;
                }
            } else {
                if (p5.getMaterialType() != com.yunke.api.rpa.model.MaterialType.AUDIO) {
                }
            }
        } else {
            if (p5.getMaterialType() != com.yunke.api.rpa.model.MaterialType.BACK) {
            }
        }
        if (v1_0 != null) {
            String v4_8;
            String v4_4 = p5.getData();
            if (!(v4_4 instanceof com.yunke.api.live.model.VideoInfo)) {
                if (!(v4_4 instanceof com.yunke.api.live.model.AudioInfo)) {
                    return;
                } else {
                    v4_8 = ((com.yunke.api.live.model.AudioInfo) p5.getData()).getId();
                }
            } else {
                v4_8 = ((com.yunke.api.live.model.VideoInfo) p5.getData()).getId();
            }
            this.f = v4_8;
            String v0_7 = new StringBuilder();
            v0_7.append("当前播放素材：");
            v0_7.append(v4_8);
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.a(v0_7.toString(), v1_2);
            this.u(v4_8);
        }
        return;
    }

    public final void r(com.yunke.live.business.b p7)
    {
        if ((p7 instanceof com.yunke.live.business.director.DurationProgramManager)) {
            int v0_0 = System.currentTimeMillis();
            if (this.n != 0) {
                long v2_0 = ((v0_0 - this.o) / ((long) 60000));
                if (v2_0 >= ((long) this.d.getIntervalMinute())) {
                    com.yunke.api.live.model.LayerConfigScene v7_6 = this.i;
                    StringBuilder v4_2 = 1;
                    if ((v7_6 == null) || (v7_6.size() != 1)) {
                        com.yunke.api.live.model.LayerConfigScene v7_9 = (this.m + 1);
                        String v5_0 = this.i;
                        if (v5_0 != null) {
                            v4_2 = v5_0.size();
                        }
                        this.m = (v7_9 % v4_2);
                        this.o = v0_0;
                        com.yunke.api.live.model.LayerConfigScene v7_12 = timber.log.Timber.a.v("NewPasterLayerManager");
                        int v0_2 = this.m;
                        Object[] v1_1 = this.d.getIntervalMinute();
                        StringBuilder v4_4 = new StringBuilder();
                        v4_4.append("Time interval switch: playIndex=");
                        v4_4.append(v0_2);
                        v4_4.append(", elapsedMinutes=");
                        v4_4.append(v2_0);
                        v4_4.append(", intervalMinute=");
                        v4_4.append(v1_1);
                        Object[] v1_3 = new Object[0];
                        v7_12.a(v4_4.toString(), v1_3);
                        com.yunke.api.live.model.LayerConfigScene v7_13 = this.i;
                        if (v7_13 != null) {
                            com.yunke.api.live.model.LayerConfigScene v7_16 = ((com.yunke.api.live.model.LayerConfigScene) v7_13.get(this.m));
                            if (v7_16 != null) {
                                this.v(v7_16);
                            }
                        }
                    }
                }
            } else {
                this.n = v0_0;
                this.o = v0_0;
                return;
            }
        }
        return;
    }

    public final com.yunke.api.live.model.LayerConfigInfo t(com.yunke.api.live.model.LayerConfigScene p25, com.yunke.api.live.model.LayerConfigInfo p26)
    {
        com.yunke.api.live.model.LayerConfigInfo v0_4 = this.b.getRenderFormat();
        if (v0_4 != null) {
            float v1_2 = p25.getCanvasWidth();
            float v2_4 = p25.getCanvasHeight();
            com.yunke.api.live.model.LayerConfigInfo v4_1 = new StringBuilder();
            v4_1.append("mapLayerParam2Canvas: originalCanvasWidth=");
            v4_1.append(v1_2);
            v4_1.append(", originalCanvasHeight=");
            v4_1.append(v2_4);
            com.yunke.api.live.model.LayerConfigInfo v4_3 = new Object[0];
            timber.log.Timber.a.a(v4_1.toString(), v4_3);
            float v1_0 = ((float) v1_2);
            com.yunke.api.live.model.LayerConfigInfo v0_5 = (v1_0 / ((float) v0_4.getCompHeight()));
            return com.yunke.api.live.model.LayerConfigInfo.copy$default(p26, 0, 0, 0, 0, 0, 0, kotlin.ranges.a.g((p26.getPositionY() / v0_5), ((float) v0_4.getCompWith())), ((v1_0 - p26.getPositionX()) / v0_5), (p26.getScaleWidth() / v0_5), (p26.getScaleHeight() / v0_5), 0, 0, 0, 0, 0, 0, 0, 130111, 0);
        } else {
            return p26;
        }
    }

    public final void u(String p2)
    {
        java.util.HashMap v0 = this.e;
        if (v0 != null) {
            int v2_3;
            int v2_2 = ((java.util.List) v0.get(p2));
            if (v2_2 == 0) {
                v2_3 = 0;
            } else {
                this.w(v2_2);
                v2_3 = kotlin.l.a;
            }
            if (v2_3 == 0) {
                this.s();
            }
        }
        return;
    }

    public final void v(com.yunke.api.live.model.LayerConfigScene p8)
    {
        int v0_7 = timber.log.Timber.a.v("NewPasterLayerManager");
        kotlinx.coroutines.m0 v1_6 = p8.getList().size();
        int v2_4 = new StringBuilder();
        v2_4.append("showPaster:  layerCount=");
        v2_4.append(v1_6);
        int v2_1 = new Object[0];
        v0_7.a(v2_4.toString(), v2_1);
        this.l.clear();
        if (!this.j.isEmpty()) {
            this.l.addAll(this.j);
        }
        if (!this.k.isEmpty()) {
            this.l.addAll(this.k);
        }
        this.j.clear();
        this.k.clear();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$showPaster$1(p8, this, 0), 3, 0);
        return;
    }

    public final void w(java.util.List p10)
    {
        kotlinx.coroutines.u1 v0 = this.g;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.g = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$showRemote$1(p10, this, 0), 3, 0);
        return;
    }

    public final void x()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.lansosdk.box.LSOLayerRender v1_4 = this.k;
        if (v1_4.size() > 1) {
            kotlin.collections.s.w(v1_4, new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$d());
        }
        com.lansosdk.box.LSOLayerRender v1_1 = this.k.iterator();
        while (v1_1.hasNext()) {
            v0_1.add(((kotlin.Pair) v1_1.next()).getSecond());
        }
        v0_1.addAll(this.c);
        com.lansosdk.box.LSOLayerRender v1_3 = this.j;
        if (v1_3.size() > 1) {
            kotlin.collections.s.w(v1_3, new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$e());
        }
        com.lansosdk.box.LSOLayerRender v1_6 = this.j.iterator();
        while (v1_6.hasNext()) {
            v0_1.add(((kotlin.Pair) v1_6.next()).getSecond());
        }
        com.lansosdk.box.LSOLayerRender v1_8 = timber.log.Timber.a.v("NewPasterLayerManager");
        String v2_7 = new StringBuilder();
        v2_7.append("updateOutputLayer: ");
        v2_7.append(v0_1);
        Object[] v3_2 = new Object[0];
        v1_8.a(v2_7.toString(), v3_2);
        this.a.setOnPlayerOutLayers(v0_1);
        this.a.requestRender();
        return;
    }
}
