package com.yunke.live.business.director.studio;
public final class StudioDirectorNoRenderManager extends com.yunke.live.business.b implements com.yunke.live.business.director.studio.d {
    public static final com.yunke.live.business.director.studio.StudioDirectorNoRenderManager$Companion Companion;
    public static final java.util.List g;
    public final com.yunke.api.live.model.LiveInfo b;
    public final java.util.Map c;
    public int d;
    public com.yunke.live.model.info.ProgramInfo e;
    public final kotlin.c f;

    static StudioDirectorNoRenderManager()
    {
        com.yunke.live.business.director.studio.StudioDirectorNoRenderManager.Companion = new com.yunke.live.business.director.studio.StudioDirectorNoRenderManager$Companion(0);
        com.yunke.live.business.director.studio.StudioDirectorNoRenderManager.g = kotlin.collections.o.m(new Integer[] {Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3)}));
        return;
    }

    public StudioDirectorNoRenderManager(com.yunke.live.business.a p2, com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "directorSystemManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        super(p2);
        super.b = p3;
        super.c = new java.util.LinkedHashMap();
        super.f = kotlin.d.a(com.yunke.live.business.director.studio.StudioDirectorNoRenderManager$innerScope$2.INSTANCE);
        return;
    }

    public static final synthetic Object k(com.yunke.live.business.director.studio.StudioDirectorNoRenderManager p0, com.yunke.api.studio.model.BaseComponent p1, kotlin.coroutines.c p2)
    {
        return p0.m(p1, p2);
    }

    private final Integer l()
    {
        int v1_0 = com.yunke.live.business.director.studio.StudioDirectorNoRenderManager.g;
        if (this.d < v1_0.size()) {
            int v0_1 = ((Number) v1_0.get(this.d)).intValue();
            this.d = (this.d + 1);
            return Integer.valueOf(v0_1);
        } else {
            return 0;
        }
    }

    private final Object m(com.yunke.api.studio.model.BaseComponent p8, kotlin.coroutines.c p9)
    {
        timber.log.Timber$b v9_22 = this.e().getTaskInfo().getRenderFormat();
        if (v9_22 != null) {
            StringBuilder v3_1;
            StringBuilder v5_4;
            switch (com.yunke.live.business.director.studio.StudioDirectorNoRenderManager$a.a[p8.getType().ordinal()]) {
                case 1:
                    if (((p8 instanceof com.yunke.api.studio.model.VideoComponent)) && (!((com.yunke.api.studio.model.VideoComponent) p8).getVideoList().isEmpty())) {
                        StringBuilder v5_8 = this.l();
                        if (v5_8 == null) {
                            kotlin.l v7_11 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
                            String v8_7 = p8.getId();
                            timber.log.Timber$b v9_11 = new StringBuilder();
                            v9_11.append("视频组件 ");
                            v9_11.append(v8_7);
                            v9_11.append(" 无法分配音频通道");
                            timber.log.Timber$b v9_12 = new Object[0];
                            v7_11.d(v9_11.toString(), v9_12);
                            return kotlin.l.a;
                        } else {
                            v5_4 = new com.yunke.live.business.director.studio.engine.VideoNoRenderEngine(this, v9_22, ((com.yunke.api.studio.model.VideoComponent) p8), v5_8.intValue());
                            v3_1 = v5_4;
                        }
                    } else {
                        kotlin.l v7_18 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
                        String v8_10 = p8.getId();
                        timber.log.Timber$b v9_17 = new StringBuilder();
                        v9_17.append("视频组件无效或列表为空: ");
                        v9_17.append(v8_10);
                        timber.log.Timber$b v9_18 = new Object[0];
                        v7_18.r(v9_17.toString(), v9_18);
                        return kotlin.l.a;
                    }
                case 2:
                    if (((p8 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) && (((com.yunke.api.studio.model.DigitalPersonComponent) p8).getUrl().length() != 0)) {
                        StringBuilder v5_2 = this.l();
                        if (v5_2 == null) {
                            kotlin.l v7_5 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
                            String v8_3 = p8.getId();
                            timber.log.Timber$b v9_5 = new StringBuilder();
                            v9_5.append("数字人 ");
                            v9_5.append(v8_3);
                            v9_5.append(" 无法分配音频通道");
                            timber.log.Timber$b v9_6 = new Object[0];
                            v7_5.d(v9_5.toString(), v9_6);
                            return kotlin.l.a;
                        } else {
                            v5_4 = new com.yunke.live.business.director.studio.engine.DigitalPersonNoRenderEngine(this, v9_22, ((com.yunke.api.studio.model.DigitalPersonComponent) p8), v5_2.intValue());
                        }
                    } else {
                        kotlin.l v7_8 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
                        String v8_5 = p8.getId();
                        timber.log.Timber$b v9_8 = new StringBuilder();
                        v9_8.append("数字人组件无效: ");
                        v9_8.append(v8_5);
                        timber.log.Timber$b v9_9 = new Object[0];
                        v7_8.r(v9_8.toString(), v9_9);
                        return kotlin.l.a;
                    }
                case 3:
                    if (((p8 instanceof com.yunke.api.studio.model.BGMusicComponent)) && (!((com.yunke.api.studio.model.BGMusicComponent) p8).getAudioLibraryList().isEmpty())) {
                        v3_1 = new com.yunke.live.business.director.studio.engine.BGMusicRenderEngine(this, v9_22, 0, ((com.yunke.api.studio.model.BGMusicComponent) p8));
                    } else {
                        kotlin.l v7_2 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
                        String v8_1 = p8.getId();
                        timber.log.Timber$b v9_2 = new StringBuilder();
                        v9_2.append("背景音乐组件无效: ");
                        v9_2.append(v8_1);
                        timber.log.Timber$b v9_3 = new Object[0];
                        v7_2.r(v9_2.toString(), v9_3);
                        return kotlin.l.a;
                    }
                case 4:
                    if (((p8 instanceof com.yunke.api.studio.model.AudioComponent)) && (!((com.yunke.api.studio.model.AudioComponent) p8).getAudioLibraryList().isEmpty())) {
                        v3_1 = new com.yunke.live.business.director.studio.engine.AudioRenderEngine(this, v9_22, 0, ((com.yunke.api.studio.model.AudioComponent) p8));
                    } else {
                        kotlin.l v7_29 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
                        String v8_17 = p8.getId();
                        timber.log.Timber$b v9_27 = new StringBuilder();
                        v9_27.append("音频组件无效: ");
                        v9_27.append(v8_17);
                        timber.log.Timber$b v9_28 = new Object[0];
                        v7_29.r(v9_27.toString(), v9_28);
                        return kotlin.l.a;
                    }
                case 5:
                    if (((p8 instanceof com.yunke.api.studio.model.ScriptComponent)) && (((com.yunke.api.studio.model.ScriptComponent) p8).hasScript())) {
                        v3_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine(this, v9_22, 0, ((com.yunke.api.studio.model.ScriptComponent) p8));
                    } else {
                        kotlin.l v7_26 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
                        String v8_15 = p8.getId();
                        timber.log.Timber$b v9_24 = new StringBuilder();
                        v9_24.append("剧本组件无效: ");
                        v9_24.append(v8_15);
                        timber.log.Timber$b v9_25 = new Object[0];
                        v7_26.r(v9_24.toString(), v9_25);
                        return kotlin.l.a;
                    }
                case 6:
                case 7:
                    kotlin.l v7_14 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
                    timber.log.Timber$b v9_15 = p8.getType();
                    String v8_12 = p8.getId();
                    String v1_10 = new StringBuilder();
                    v1_10.append("无图层模式跳过组件类型: ");
                    v1_10.append(v9_15);
                    v1_10.append(", id=");
                    v1_10.append(v8_12);
                    timber.log.Timber$b v9_21 = new Object[0];
                    v7_14.a(v1_10.toString(), v9_21);
                    return kotlin.l.a;
                default:
                    kotlin.l v7_20 = new kotlin.NoWhenBranchMatchedException;
                    v7_20();
                    throw v7_20;
            }
            timber.log.Timber$b v9_14 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
            String v1_6 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v3_1.getClass()).getSimpleName();
            String v2_9 = p8.getId();
            StringBuilder v5_11 = new StringBuilder();
            v5_11.append("创建引擎: ");
            v5_11.append(v1_6);
            v5_11.append(", id=");
            v5_11.append(v2_9);
            Object[] v0_0 = new Object[0];
            v9_14.a(v5_11.toString(), v0_0);
            v3_1.m();
            this.c.put(p8.getId(), v3_1);
            return kotlin.l.a;
        } else {
            String v8_13 = new Object[0];
            timber.log.Timber.a.v("StudioDirectorNoRenderMgr").d("renderFormat 为空", v8_13);
            return kotlin.l.a;
        }
    }

    private final kotlinx.coroutines.m0 n()
    {
        return ((kotlinx.coroutines.m0) this.f.getValue());
    }

    public void a()
    {
        this.h().e(this);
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
                this.e = v2_3;
                this.h().j(this, v2_3);
            }
            return;
        } else {
            com.yunke.live.business.a v3_2 = new com.yunke.live.model.info.ProgramInfo(p2, p4);
            this.e = v3_2;
            this.h().j(this, v3_2);
            return;
        }
    }

    public void i()
    {
        com.yunke.rpa.YKRpaService v0_2 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
        String v1_4 = this.e().getComponents().size();
        Object[] v2_1 = new StringBuilder();
        v2_1.append("无图层导播开始，组件数: ");
        v2_1.append(v1_4);
        Object[] v2_3 = new Object[0];
        v0_2.a(v2_1.toString(), v2_3);
        kotlinx.coroutines.g.b(this.n(), 0, 0, new com.yunke.live.business.director.studio.StudioDirectorNoRenderManager$startProgram$1(this, 0), 3, 0);
        com.yunke.rpa.YKRpaService.Companion.getInstance().startLive(this.e());
        return;
    }

    public void j()
    {
        String v3_6 = new Object[0];
        timber.log.Timber.a.v("StudioDirectorNoRenderMgr").a("停止无图层导播", v3_6);
        int v0_2 = this.c.values().iterator();
        while (v0_2.hasNext()) {
            String v3_2 = ((com.yunke.live.business.director.studio.engine.BaseRenderEngine) v0_2.next());
            try {
                v3_2.n();
            } catch (Exception v4_0) {
                timber.log.Timber$b v5_1 = timber.log.Timber.a.v("StudioDirectorNoRenderMgr");
                String v3_4 = v3_2.g().getId();
                Object[] v6_1 = new StringBuilder();
                v6_1.append("释放引擎失败: ");
                v6_1.append(v3_4);
                Object[] v6_2 = new Object[0];
                v5_1.f(v4_0, v6_1.toString(), v6_2);
            }
        }
        this.c.clear();
        this.d = 0;
        kotlinx.coroutines.n0.c(this.n(), 0, 1, 0);
        return;
    }

    public final boolean o()
    {
        int v2_3 = this.c.values();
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

    public final void p()
    {
        int v3_3 = this.c.values();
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

    public final void q()
    {
        int v3_3 = this.c.values();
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
}
