package com.yunke.live.business.director.studio;
public final class StudioDirectorManager extends com.yunke.live.business.b implements com.yunke.live.business.director.studio.d, com.yunke.live.business.hook.image.a {
    public static final com.yunke.live.business.director.studio.StudioDirectorManager$Companion Companion;
    public static final java.util.List l;
    public final com.yunke.api.live.model.LiveInfo b;
    public long c;
    public com.yunke.live.business.director.studio.StudioLayerRenderWrapper d;
    public final java.util.Map e;
    public final java.util.List f;
    public com.LanSongSDK.box.LSOCamLayer g;
    public com.yunke.live.model.info.ProgramInfo h;
    public int i;
    public final kotlin.c j;
    public com.yunke.live.business.avsync.AvSyncController k;

    static StudioDirectorManager()
    {
        com.yunke.live.business.director.studio.StudioDirectorManager.Companion = new com.yunke.live.business.director.studio.StudioDirectorManager$Companion(0);
        com.yunke.live.business.director.studio.StudioDirectorManager.l = kotlin.collections.o.m(new Integer[] {Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3)}));
        return;
    }

    public StudioDirectorManager(com.yunke.live.business.a p2, com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "directorSystemManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        super(p2);
        super.b = p3;
        super.e = new java.util.LinkedHashMap();
        super.f = new java.util.ArrayList();
        super.j = kotlin.d.a(com.yunke.live.business.director.studio.StudioDirectorManager$innerScope$2.INSTANCE);
        return;
    }

    public static synthetic int G(com.yunke.live.business.director.studio.StudioDirectorManager p0, int p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.F(p1, p2);
    }

    public static final synthetic Object k(com.yunke.live.business.director.studio.StudioDirectorManager p0, com.yunke.api.studio.model.BaseComponent p1, kotlin.coroutines.c p2)
    {
        return p0.v(p1, p2);
    }

    public static final synthetic java.util.Map l(com.yunke.live.business.director.studio.StudioDirectorManager p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.live.business.director.studio.StudioLayerRenderWrapper m(com.yunke.live.business.director.studio.StudioDirectorManager p0)
    {
        return p0.d;
    }

    public static final synthetic java.util.List n(com.yunke.live.business.director.studio.StudioDirectorManager p0)
    {
        return p0.f;
    }

    public static final synthetic java.util.List o()
    {
        return com.yunke.live.business.director.studio.StudioDirectorManager.l;
    }

    public static final synthetic void p(com.yunke.live.business.director.studio.StudioDirectorManager p0, com.LanSongSDK.box.LSOCamLayer p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void q(com.yunke.live.business.director.studio.StudioDirectorManager p0, com.yunke.live.business.director.studio.StudioLayerRenderWrapper p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void r(com.yunke.live.business.director.studio.StudioDirectorManager p0, String p1)
    {
        p0.H(p1);
        return;
    }

    public static final synthetic void s(com.yunke.live.business.director.studio.StudioDirectorManager p0)
    {
        p0.K();
        return;
    }

    public final boolean A()
    {
        int v3_2 = this.e.values();
        if ((v3_2 == 0) || (!v3_2.isEmpty())) {
            int v3_4 = v3_2.iterator();
            while (v3_4.hasNext()) {
                boolean v1_2 = ((com.yunke.live.business.director.studio.engine.BaseRenderEngine) v3_4.next());
                if (((v1_2 instanceof com.yunke.live.business.director.studio.engine.VideoRenderEngine)) || ((v1_2 instanceof com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine))) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final void B()
    {
        int v3_3 = this.e.values();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v3_4 = v3_3.iterator();
        while (v3_4.hasNext()) {
            int v1_1 = v3_4.next();
            if ((v1_1 instanceof com.yunke.live.business.director.studio.engine.AudioRenderEngine)) {
                v0_1.add(v1_1);
            }
        }
        int v3_2 = v0_1.size();
        int v1_0 = 0;
        while (v1_0 < v3_2) {
            com.yunke.live.business.director.studio.engine.AudioRenderEngine v2_0 = v0_1.get(v1_0);
            v1_0++;
            ((com.yunke.live.business.director.studio.engine.AudioRenderEngine) v2_0).x();
        }
        return;
    }

    public final boolean C()
    {
        java.util.ArrayList v0_3 = this.e.values();
        int v1_3 = new java.util.ArrayList();
        java.util.ArrayList v0_4 = v0_3.iterator();
        while (v0_4.hasNext()) {
            int v2_2 = v0_4.next();
            if ((v2_2 instanceof com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine)) {
                v1_3.add(v2_2);
            }
        }
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        int v2_0 = v1_3.size();
        int v3_0 = 0;
        int v4_0 = 0;
        while (v4_0 < v2_0) {
            boolean v5_3 = v1_3.get(v4_0);
            v4_0++;
            if (((com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine) v5_3).N()) {
                v0_2.add(v5_3);
            }
        }
        if (!v0_2.isEmpty()) {
            int v1_1 = v0_2.size();
            int v2_1 = 0;
            while (v3_0 < v1_1) {
                boolean v5_0 = v0_2.get(v3_0);
                v3_0++;
                if (((com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine) v5_0).T()) {
                    v2_1 = 1;
                }
            }
            if (v2_1 != 0) {
                com.yunke.live.business.avsync.AvSyncController v7_1 = this.k;
                if (v7_1 != null) {
                    v7_1.e(1);
                }
            }
            return v2_1;
        } else {
            return 0;
        }
    }

    public final void D()
    {
        int v3_3 = this.e.values();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v3_4 = v3_3.iterator();
        while (v3_4.hasNext()) {
            int v1_1 = v3_4.next();
            if ((v1_1 instanceof com.yunke.live.business.director.studio.engine.AudioRenderEngine)) {
                v0_1.add(v1_1);
            }
        }
        int v3_2 = v0_1.size();
        int v1_0 = 0;
        while (v1_0 < v3_2) {
            com.yunke.live.business.director.studio.engine.AudioRenderEngine v2_0 = v0_1.get(v1_0);
            v1_0++;
            ((com.yunke.live.business.director.studio.engine.AudioRenderEngine) v2_0).B();
        }
        return;
    }

    public final void E()
    {
        int v0_2 = this.e.values();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        int v0_3 = v0_2.iterator();
        while (v0_3.hasNext()) {
            int v2_1 = v0_3.next();
            if ((v2_1 instanceof com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine)) {
                v1_1.add(v2_1);
            }
        }
        int v0_1 = v1_1.size();
        int v3_0 = 0;
        while (v3_0 < v0_1) {
            com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine v4_0 = v1_1.get(v3_0);
            v3_0++;
            ((com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine) v4_0).Y();
        }
        com.yunke.live.business.avsync.AvSyncController v5_1 = this.k;
        if (v5_1 != null) {
            v5_1.e(0);
        }
        return;
    }

    public final int F(int p4, boolean p5)
    {
        int v4_1 = kotlin.ranges.a.l(p4, 0, 1000);
        java.util.Iterator v0_3 = this.e.values().iterator();
        while (v0_3.hasNext()) {
            com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine v1_3 = ((com.yunke.live.business.director.studio.engine.BaseRenderEngine) v0_3.next());
            if (!(v1_3 instanceof com.yunke.live.business.director.studio.engine.VideoRenderEngine)) {
                if ((v1_3 instanceof com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine)) {
                    ((com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine) v1_3).a0(v4_1);
                }
            } else {
                ((com.yunke.live.business.director.studio.engine.VideoRenderEngine) v1_3).D(v4_1);
            }
        }
        if (!p5) {
            com.yunke.live.business.avsync.AvSyncController v3_1 = this.k;
            if (v3_1 != null) {
                v3_1.d(v4_1);
            }
        }
        return v4_1;
    }

    public final void H(String p6)
    {
        com.yunke.live.business.director.studio.StudioDirectorManager$b v1_2;
        if (p6 == null) {
            v1_2 = android.graphics.BitmapFactory.decodeResource(com.yunke.base.YKAppContext.Companion.getContext().getResources(), com.yunke.base.R$drawable.bg_studio_live_default);
        } else {
            if (p6.length() != 0) {
                com.yunke.live.business.director.studio.StudioDirectorManager$b v1_1;
                if (!com.yunke.base.utils.u.a.a(p6)) {
                    v1_1 = p6;
                } else {
                    v1_1 = com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p6);
                }
                v1_2 = android.graphics.BitmapFactory.decodeFile(v1_1);
                if (v1_2 == null) {
                    v1_2 = android.graphics.BitmapFactory.decodeResource(com.yunke.base.YKAppContext.Companion.getContext().getResources(), com.yunke.base.R$drawable.bg_studio_live_default);
                }
            } else {
            }
        }
        if (v1_2 != null) {
            com.lansosdk.box.LSOLayerRender v6_1 = this.d;
            if (v6_1 != null) {
                com.lansosdk.box.LSOLayerRender v6_2 = v6_1.c();
                if (v6_2 != null) {
                    v6_2.setBackGroundBitmap(m3.b.a.b(v1_2, 270), new com.yunke.live.business.director.studio.StudioDirectorManager$b(this));
                }
            }
            return;
        } else {
            timber.log.Timber.a.v("StudioDirectorManager").r("背景图解码失败，跳过设置背景：%s", new Object[] {p6}));
            return;
        }
    }

    public final void I()
    {
        if (this.k == null) {
            this.k = new com.yunke.live.business.avsync.AvSyncController(new com.yunke.live.business.director.studio.StudioDirectorManager$startAvSync$1(this), new com.yunke.live.business.director.studio.StudioDirectorManager$startAvSync$2(this), new com.yunke.live.business.director.studio.StudioDirectorManager$startAvSync$3(this), com.yunke.live.business.director.studio.StudioDirectorManager$startAvSync$4.INSTANCE);
            com.yunke.live.business.avsync.AvSyncLog v1_2 = this.e().getTaskInfo().getLivePlatform();
            com.yunke.base.YKAppContext v2_1 = com.yunke.api.live.LiveConfig.a.m();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("model=");
            v3_1.append(android.os.Build.MODEL);
            v3_1.append(";platform=");
            v3_1.append(v1_2);
            v3_1.append(";enable=");
            v3_1.append(v2_1);
            com.yunke.live.business.avsync.AvSyncLog.a.m(com.yunke.base.YKAppContext.Companion.getContext(), v3_1.toString());
            com.yunke.live.business.avsync.AvSyncController v5_1 = this.k;
            if (v5_1 != null) {
                v5_1.h();
            }
        }
        return;
    }

    public final void J()
    {
        int v0_0 = this.k;
        if (v0_0 != 0) {
            v0_0.i();
        }
        this.k = 0;
        com.yunke.live.business.avsync.AvSyncLog.a.g();
        return;
    }

    public final void K()
    {
        String v2_5 = kotlin.collections.CollectionsKt___CollectionsKt.y0(this.f, new com.yunke.live.business.director.studio.StudioDirectorManager$c(this));
        Object[] v3_6 = this.d;
        if (v3_6 != null) {
            Object[] v3_0 = v3_6.c();
            if (v3_0 != null) {
                v3_0.setOnPlayerOutLayers(v2_5);
            }
        }
        timber.log.Timber$b v5_1 = this.d;
        if (v5_1 != null) {
            v5_1.g();
        }
        timber.log.Timber$b v5_4 = timber.log.Timber.a.v("StudioDirectorManager");
        String v2_3 = v2_5.size();
        Object[] v3_3 = new StringBuilder();
        v3_3.append("输出图层列表已更新，图层数量: ");
        v3_3.append(v2_3);
        Object[] v3_4 = new Object[0];
        v5_4.a(v3_3.toString(), v3_4);
        return;
    }

    public void a()
    {
        this.h().e(this);
        return;
    }

    public void b(byte[] p1)
    {
        if (p1 != null) {
            com.LanSongSDK.box.LSOCamLayer v0_1 = this.g;
            if (v0_1 != null) {
                v0_1.pushNV12Data(p1);
            }
        }
        return;
    }

    public void c(com.yunke.api.live.model.DataSizeType p5, int p6, int p7)
    {
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "dataSizeType");
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_4 = this.d;
        com.yunke.api.live.model.LiveLayerConfigCreator v1_0 = 0;
        if (v0_4 == null) {
            v0_7 = 0;
        } else {
            v0_7 = v0_4.d();
        }
        if (v0_7 != null) {
            v1_0 = v0_7.getDataSizeType();
        }
        if ((v1_0 != p5) || ((System.currentTimeMillis() - this.c) >= 10000)) {
            this.c = System.currentTimeMillis();
            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_6 = this.d;
            if (v0_6 != null) {
                v0_6.j(com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE.getRenderFormatByDataSizeType(p5, p6, p7));
            }
            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v4_1 = this.d;
            if (v4_1 != null) {
                v4_1.g();
            }
        }
        return;
    }

    public void d(int p5)
    {
        int v0_2 = timber.log.Timber.a.v("StudioDirectorManager");
        com.LanSongSDK.box.LSOCamLayer v1_6 = new StringBuilder();
        v1_6.append("hookStart:");
        v1_6.append(p5);
        Object[] v3 = new Object[0];
        v0_2.a(v1_6.toString(), v3);
        int v0_1 = 1;
        if (p5 != 1) {
            v0_1 = 0;
        }
        java.util.Iterator v5_2 = this.f.iterator();
        while (v5_2.hasNext()) {
            ((com.LanSongSDK.box.LSOCamLayer) v5_2.next()).setLayerMirror(0, v0_1);
        }
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v4_1 = this.d;
        if (v4_1 != null) {
            v4_1.g();
        }
        return;
    }

    public com.yunke.api.live.model.LiveInfo e()
    {
        return this.b;
    }

    public void f(com.yunke.api.live.model.VideoInfo p2, com.yunke.api.live.model.AudioInfo p3, com.yunke.api.rpa.model.MaterialType p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "materialType");
        if (p2 == null) {
            if (p3 != null) {
                com.yunke.live.model.info.ProgramInfo v2_3 = new com.yunke.live.model.info.ProgramInfo(p3, p4);
                this.h = v2_3;
                this.h().j(this, v2_3);
            }
            return;
        } else {
            com.yunke.live.business.a v3_2 = new com.yunke.live.model.info.ProgramInfo(p2, p4);
            this.h = v3_2;
            this.h().j(this, v3_2);
            return;
        }
    }

    public void g()
    {
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_1 = this.d;
        if (v0_1 != null) {
            v0_1.g();
        }
        return;
    }

    public void i()
    {
        com.yunke.rpa.YKRpaService v0_5 = timber.log.Timber.a.v("StudioDirectorManager");
        com.yunke.api.live.model.LiveInfo v1_13 = this.e().getComponents().size();
        int v2_1 = new StringBuilder();
        v2_1.append("开始导播，组件数量: ");
        v2_1.append(v1_13);
        int v2_3 = new Object[0];
        v0_5.a(v2_1.toString(), v2_3);
        com.yunke.rpa.YKRpaService v0_3 = this.e().getTaskInfo().getRenderFormat();
        if (v0_3 == null) {
            v0_3 = com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE.getRequestSizeByLivePlatform(this.e().getTaskInfo().getRatioType());
            this.e().getTaskInfo().setRenderFormat(v0_3);
        }
        this.d = new com.yunke.live.business.director.studio.StudioLayerRenderWrapper(com.yunke.base.YKAppContext.Companion.getContext(), v0_3);
        com.yunke.live.YKLiveService.Companion.getInstance().getImageHookManager().r(this);
        kotlinx.coroutines.g.b(this.x(), 0, 0, new com.yunke.live.business.director.studio.StudioDirectorManager$startProgram$1(this, 0), 3, 0);
        com.yunke.rpa.YKRpaService.Companion.getInstance().startLive(this.e());
        this.I();
        return;
    }

    public void j()
    {
        int v3_1 = new Object[0];
        timber.log.Timber.a.v("StudioDirectorManager").a("停止导播", v3_1);
        this.J();
        com.yunke.live.YKLiveService.Companion.getInstance().getImageHookManager().r(0);
        kotlinx.coroutines.m0 v4_0 = this.e.values().iterator();
        while (v4_0.hasNext()) {
            String v5_2 = ((com.yunke.live.business.director.studio.engine.BaseRenderEngine) v4_0.next());
            try {
                v5_2.n();
            } catch (Exception v0_12) {
                timber.log.Timber$b v6_2 = timber.log.Timber.a.v("StudioDirectorManager");
                String v5_4 = v5_2.g().getId();
                Object[] v7_3 = new StringBuilder();
                v7_3.append("释放引擎失败: ");
                v7_3.append(v5_4);
                Object[] v7_4 = new Object[0];
                v6_2.f(v0_12, v7_3.toString(), v7_4);
            }
        }
        this.e.clear();
        this.f.clear();
        this.g = 0;
        this.i = 0;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.studio.StudioDirectorManager$stopProgram$2(this, 0), 3, 0);
        kotlinx.coroutines.n0.c(this.x(), 0, 1, 0);
        Exception v0_10 = new Object[0];
        timber.log.Timber.a.v("StudioDirectorManager").a("导播已停止", v0_10);
        return;
    }

    public final Integer t()
    {
        int v1_0 = com.yunke.live.business.director.studio.StudioDirectorManager.l;
        if (this.i < v1_0.size()) {
            int v0_1 = ((Number) v1_0.get(this.i)).intValue();
            this.i = (this.i + 1);
            return Integer.valueOf(v0_1);
        } else {
            return 0;
        }
    }

    public final boolean u()
    {
        int v4_4 = this.e.values();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v4_6 = v4_4.iterator();
        while (v4_6.hasNext()) {
            int v1_1 = v4_6.next();
            if ((v1_1 instanceof com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine)) {
                v0_1.add(v1_1);
            }
        }
        if (!v0_1.isEmpty()) {
            int v4_3 = v0_1.size();
            int v2_0 = 0;
            while (v2_0 < v4_3) {
                boolean v3_0 = v0_1.get(v2_0);
                v2_0++;
                if (((com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine) v3_0).N()) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final Object v(com.yunke.api.studio.model.BaseComponent p13, kotlin.coroutines.c p14)
    {
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_0 = this.d;
        if (v0_0 != null) {
            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_12;
            com.yunke.live.business.director.studio.engine.VideoRenderEngine v9_1 = 0;
            switch (com.yunke.live.business.director.studio.StudioDirectorManager$a.a[p13.getType().ordinal()]) {
                case 1:
                    kotlin.l v11_2 = v0_0;
                    if (!(p13 instanceof com.yunke.api.studio.model.VideoComponent)) {
                        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_34 = timber.log.Timber.a.v("StudioDirectorManager");
                        timber.log.Timber$b v2_44 = p13.getId();
                        String v3_33 = new StringBuilder();
                        v3_33.append("组件类型不匹配: ");
                        v3_33.append(v2_44);
                        String v3_34 = new Object[0];
                        v0_34.r(v3_33.toString(), v3_34);
                    } else {
                        if (!((com.yunke.api.studio.model.VideoComponent) p13).getVideoList().isEmpty()) {
                            Integer v10_1 = this.t();
                            if (v10_1 != null) {
                                timber.log.Timber$b v2_48 = this.e().getTaskInfo().getRenderFormat();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_48);
                                String v3_35 = v11_2.c();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_35);
                                v0_12 = new com.yunke.live.business.director.studio.engine.VideoRenderEngine(this, v2_48, v3_35, ((com.yunke.api.studio.model.VideoComponent) p13), v10_1.intValue());
                                timber.log.Timber$b v2_50 = timber.log.Timber.a.v("StudioDirectorManager");
                                String v3_36 = p13.getId();
                                Object[] v4_9 = new StringBuilder();
                                v4_9.append("视频组件 ");
                                v4_9.append(v3_36);
                                v4_9.append(" 分配音频通道: ");
                                v4_9.append(v10_1);
                                Object[] v4_10 = new Object[0];
                                v2_50.a(v4_9.toString(), v4_10);
                                v9_1 = v0_12;
                            } else {
                                com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_47 = timber.log.Timber.a.v("StudioDirectorManager");
                                com.yunke.live.business.director.studio.StudioDirectorManager v1_14 = p13.getId();
                                timber.log.Timber$b v2_56 = new StringBuilder();
                                v2_56.append("视频组件 ");
                                v2_56.append(v1_14);
                                v2_56.append(" 无法分配音频通道，已达到最大数量(3)");
                                timber.log.Timber$b v2_57 = new Object[0];
                                v0_47.d(v2_56.toString(), v2_57);
                                return kotlin.l.a;
                            }
                        } else {
                            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_50 = timber.log.Timber.a.v("StudioDirectorManager");
                            com.yunke.live.business.director.studio.StudioDirectorManager v1_16 = p13.getId();
                            timber.log.Timber$b v2_59 = new StringBuilder();
                            v2_59.append("视频组件 ");
                            v2_59.append(v1_16);
                            v2_59.append(" 没有视频列表，跳过");
                            timber.log.Timber$b v2_60 = new Object[0];
                            v0_50.r(v2_59.toString(), v2_60);
                            return kotlin.l.a;
                        }
                    }
                case 2:
                    if (!(p13 instanceof com.yunke.api.studio.model.CameraComponent)) {
                        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_30 = timber.log.Timber.a.v("StudioDirectorManager");
                        timber.log.Timber$b v2_37 = p13.getId();
                        String v3_26 = new StringBuilder();
                        v3_26.append("组件类型不匹配: ");
                        v3_26.append(v2_37);
                        String v3_27 = new Object[0];
                        v0_30.r(v3_26.toString(), v3_27);
                    } else {
                        timber.log.Timber$b v2_43 = this.e().getTaskInfo().getRenderFormat();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_43);
                        String v3_28 = this.d;
                        if (v3_28 != null) {
                            v9_1 = v3_28.c();
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1);
                        v0_12 = new com.yunke.live.business.director.studio.engine.CameraRenderEngine(this, v2_43, v9_1, ((com.yunke.api.studio.model.CameraComponent) p13));
                    }
                    break;
                case 3:
                    kotlin.l v11_1 = v0_0;
                    if (!(p13 instanceof com.yunke.api.studio.model.ImageComponent)) {
                        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_22 = timber.log.Timber.a.v("StudioDirectorManager");
                        timber.log.Timber$b v2_26 = p13.getId();
                        String v3_20 = new StringBuilder();
                        v3_20.append("组件类型不匹配: ");
                        v3_20.append(v2_26);
                        String v3_21 = new Object[0];
                        v0_22.r(v3_20.toString(), v3_21);
                    } else {
                        if (!((com.yunke.api.studio.model.ImageComponent) p13).getImagePathList().isEmpty()) {
                            timber.log.Timber$b v2_32 = this.e().getTaskInfo().getRenderFormat();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_32);
                            String v3_22 = v11_1.c();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_22);
                            v9_1 = new com.yunke.live.business.director.studio.engine.ImageRenderEngine(this, v2_32, v3_22, ((com.yunke.api.studio.model.ImageComponent) p13));
                        } else {
                            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_26 = timber.log.Timber.a.v("StudioDirectorManager");
                            com.yunke.live.business.director.studio.StudioDirectorManager v1_10 = p13.getId();
                            timber.log.Timber$b v2_35 = new StringBuilder();
                            v2_35.append("图片组件 ");
                            v2_35.append(v1_10);
                            v2_35.append(" 没有图片列表，跳过");
                            timber.log.Timber$b v2_36 = new Object[0];
                            v0_26.r(v2_35.toString(), v2_36);
                            return kotlin.l.a;
                        }
                    }
                case 4:
                    if (!(p13 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                    } else {
                        if (((com.yunke.api.studio.model.DigitalPersonComponent) p13).getUrl().length() != 0) {
                            Integer v10_0 = this.t();
                            if (v10_0 != null) {
                                timber.log.Timber$b v2_15 = v0_0;
                                String v3_13 = this.e().getTaskInfo().getRenderFormat();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_13);
                                timber.log.Timber$b v2_16 = v3_13;
                                String v3_14 = v2_15.c();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_14);
                                v0_12 = new com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine(this, v2_16, v3_14, ((com.yunke.api.studio.model.DigitalPersonComponent) p13), v10_0.intValue());
                                timber.log.Timber$b v2_18 = timber.log.Timber.a.v("StudioDirectorManager");
                                String v3_15 = p13.getId();
                                Object[] v4_4 = new StringBuilder();
                                v4_4.append("数字人组件 ");
                                v4_4.append(v3_15);
                                v4_4.append(" 分配音频通道: ");
                                v4_4.append(v10_0);
                                Object[] v4_5 = new Object[0];
                                v2_18.a(v4_4.toString(), v4_5);
                            } else {
                                com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_15 = timber.log.Timber.a.v("StudioDirectorManager");
                                com.yunke.live.business.director.studio.StudioDirectorManager v1_5 = p13.getId();
                                timber.log.Timber$b v2_21 = new StringBuilder();
                                v2_21.append("数字人组件 ");
                                v2_21.append(v1_5);
                                v2_21.append(" 无法分配音频通道，已达到最大数量(3)");
                                timber.log.Timber$b v2_22 = new Object[0];
                                v0_15.d(v2_21.toString(), v2_22);
                                return kotlin.l.a;
                            }
                        } else {
                            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_18 = timber.log.Timber.a.v("StudioDirectorManager");
                            com.yunke.live.business.director.studio.StudioDirectorManager v1_7 = p13.getId();
                            timber.log.Timber$b v2_24 = new StringBuilder();
                            v2_24.append("数字人组件 ");
                            v2_24.append(v1_7);
                            v2_24.append(" 没有URL，跳过");
                            timber.log.Timber$b v2_25 = new Object[0];
                            v0_18.r(v2_24.toString(), v2_25);
                            return kotlin.l.a;
                        }
                    }
                case 5:
                    if (!(p13 instanceof com.yunke.api.studio.model.BGMusicComponent)) {
                        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_5 = timber.log.Timber.a.v("StudioDirectorManager");
                        timber.log.Timber$b v2_4 = p13.getId();
                        String v3_3 = new StringBuilder();
                        v3_3.append("组件类型不匹配: ");
                        v3_3.append(v2_4);
                        String v3_4 = new Object[0];
                        v0_5.r(v3_3.toString(), v3_4);
                    } else {
                        if (!((com.yunke.api.studio.model.BGMusicComponent) p13).getAudioLibraryList().isEmpty()) {
                            String v3_9 = this.e().getTaskInfo().getRenderFormat();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_9);
                            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_6 = v0_0.c();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                            v9_1 = new com.yunke.live.business.director.studio.engine.BGMusicRenderEngine(this, v3_9, v0_6, ((com.yunke.api.studio.model.BGMusicComponent) p13));
                        } else {
                            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_8 = timber.log.Timber.a.v("StudioDirectorManager");
                            com.yunke.live.business.director.studio.StudioDirectorManager v1_2 = p13.getId();
                            timber.log.Timber$b v2_9 = new StringBuilder();
                            v2_9.append("背景音乐组件 ");
                            v2_9.append(v1_2);
                            v2_9.append(" 没有音频列表，跳过");
                            timber.log.Timber$b v2_11 = new Object[0];
                            v0_8.r(v2_9.toString(), v2_11);
                            return kotlin.l.a;
                        }
                    }
                case 6:
                    if (!(p13 instanceof com.yunke.api.studio.model.AudioComponent)) {
                        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_62 = timber.log.Timber.a.v("StudioDirectorManager");
                        timber.log.Timber$b v2_67 = p13.getId();
                        String v3_46 = new StringBuilder();
                        v3_46.append("组件类型不匹配: ");
                        v3_46.append(v2_67);
                        String v3_47 = new Object[0];
                        v0_62.r(v3_46.toString(), v3_47);
                    } else {
                        if (!((com.yunke.api.studio.model.AudioComponent) p13).getAudioLibraryList().isEmpty()) {
                            String v3_52 = this.e().getTaskInfo().getRenderFormat();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_52);
                            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_63 = v0_0.c();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_63);
                            v9_1 = new com.yunke.live.business.director.studio.engine.AudioRenderEngine(this, v3_52, v0_63, ((com.yunke.api.studio.model.AudioComponent) p13));
                        } else {
                            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_2 = timber.log.Timber.a.v("StudioDirectorManager");
                            com.yunke.live.business.director.studio.StudioDirectorManager v1_0 = p13.getId();
                            timber.log.Timber$b v2_1 = new StringBuilder();
                            v2_1.append("音频组件 ");
                            v2_1.append(v1_0);
                            v2_1.append(" 没有音频列表，跳过");
                            timber.log.Timber$b v2_2 = new Object[0];
                            v0_2.r(v2_1.toString(), v2_2);
                            return kotlin.l.a;
                        }
                    }
                case 7:
                    if (!(p13 instanceof com.yunke.api.studio.model.ScriptComponent)) {
                        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_13 = timber.log.Timber.a.v("StudioDirectorManager");
                        timber.log.Timber$b v2_20 = p13.getId();
                        String v3_18 = new StringBuilder();
                        v3_18.append("组件类型不匹配: ");
                        v3_18.append(v2_20);
                        String v3_24 = new Object[0];
                        v0_13.r(v3_18.toString(), v3_24);
                    } else {
                        if (((com.yunke.api.studio.model.ScriptComponent) p13).hasScript()) {
                            String v3_42 = this.e().getTaskInfo().getRenderFormat();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_42);
                            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_52 = v0_0.c();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_52);
                            v9_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine(this, v3_42, v0_52, ((com.yunke.api.studio.model.ScriptComponent) p13));
                        } else {
                            com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_59 = timber.log.Timber.a.v("StudioDirectorManager");
                            com.yunke.live.business.director.studio.StudioDirectorManager v1_20 = p13.getId();
                            timber.log.Timber$b v2_64 = new StringBuilder();
                            v2_64.append("剧本组件 ");
                            v2_64.append(v1_20);
                            v2_64.append(" 未选择剧本，跳过");
                            timber.log.Timber$b v2_65 = new Object[0];
                            v0_59.r(v2_64.toString(), v2_65);
                            return kotlin.l.a;
                        }
                    }
                default:
                    throw new kotlin.NoWhenBranchMatchedException();
            }
            if (v9_1 != null) {
                com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_39 = timber.log.Timber.a.v("StudioDirectorManager");
                timber.log.Timber$b v2_52 = new StringBuilder();
                v2_52.append("组件引擎创建成功: ");
                v2_52.append(v9_1);
                String v3_41 = new Object[0];
                v0_39.a(v2_52.toString(), v3_41);
                v9_1.m();
                this.e.put(p13.getId(), v9_1);
                if (p13.getHasLayer()) {
                    v9_1.e(new com.yunke.live.business.director.studio.StudioDirectorManager$createComponentEngine$2(v9_1, this));
                    com.yunke.live.business.director.studio.StudioLayerRenderWrapper v0_44 = this.d;
                    if (v0_44 != null) {
                        v0_44.g();
                    }
                }
            }
            return kotlin.l.a;
        } else {
            com.yunke.live.business.director.studio.StudioDirectorManager v1_19 = new Object[0];
            timber.log.Timber.a.v("StudioDirectorManager").d("图层渲染器未初始化", v1_19);
            return kotlin.l.a;
        }
    }

    public final int w()
    {
        int v0_1 = this.k;
        if (v0_1 == 0) {
            return -1;
        } else {
            return v0_1.b();
        }
    }

    public final kotlinx.coroutines.m0 x()
    {
        return ((kotlinx.coroutines.m0) this.j.getValue());
    }

    public final int y()
    {
        java.util.Iterator v4_3 = this.e.values().iterator();
        int v1 = 0;
        while (v4_3.hasNext()) {
            int v2_2;
            int v2_1 = ((com.yunke.live.business.director.studio.engine.BaseRenderEngine) v4_3.next());
            if (!(v2_1 instanceof com.yunke.live.business.director.studio.engine.VideoRenderEngine)) {
                if (!(v2_1 instanceof com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine)) {
                    v2_2 = 0;
                } else {
                    v2_2 = ((com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine) v2_1).R();
                }
            } else {
                v2_2 = ((com.yunke.live.business.director.studio.engine.VideoRenderEngine) v2_1).y();
            }
            if (v2_2 > v1) {
                v1 = v2_2;
            }
        }
        return v1;
    }

    public final boolean z()
    {
        int v2_3 = this.e.values();
        if ((v2_3 == 0) || (!v2_3.isEmpty())) {
            int v2_4 = v2_3.iterator();
            while (v2_4.hasNext()) {
                if ((((com.yunke.live.business.director.studio.engine.BaseRenderEngine) v2_4.next()) instanceof com.yunke.live.business.director.studio.engine.AudioRenderEngine)) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }
}
