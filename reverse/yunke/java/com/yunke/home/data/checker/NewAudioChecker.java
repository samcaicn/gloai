package com.yunke.home.data.checker;
public final class NewAudioChecker extends com.yunke.home.data.checker.BaseChecker {

    public NewAudioChecker()
    {
        super(104);
        return;
    }

    public static final synthetic Object h(com.yunke.home.data.checker.NewAudioChecker p0, java.util.List p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.i(p1, p2, p3);
    }

    private final Object i(java.util.List p22, kotlinx.coroutines.flow.d p23, kotlin.coroutines.c p24)
    {
        int v2_0;
        String v1_1;
        if (!(p24 instanceof com.yunke.home.data.checker.NewAudioChecker$downloadAudio$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.home.data.checker.NewAudioChecker$downloadAudio$1(this, p24);
        } else {
            v1_1 = ((com.yunke.home.data.checker.NewAudioChecker$downloadAudio$1) p24);
            int v2_5 = ((com.yunke.home.data.checker.NewAudioChecker$downloadAudio$1) p24).label;
            if ((v2_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.NewAudioChecker$downloadAudio$1) p24).label = (v2_5 - -2147483648);
                v2_0 = this;
            }
        }
        int v2_2;
        String v11_2;
        Boolean v12_9;
        boolean v4_7;
        Boolean v0_11;
        com.yunke.home.model.vo.LiveCheckVO v13_0;
        Boolean v0_2 = v1_1.result;
        Object v3_0 = kotlin.coroutines.intrinsics.a.e();
        boolean v4_2 = v1_1.label;
        if (!v4_2) {
            kotlin.e.b(v0_2);
            if ((p22 != null) && (!p22.isEmpty())) {
                v11_2 = p22.iterator();
                v0_11 = p23;
                while (v11_2.hasNext()) {
                    com.yunke.home.model.vo.LiveCheckVO v13_7;
                    v4_7 = ((com.yunke.api.live.model.AudioInfo) v11_2.next());
                    Boolean v12_13 = com.yunke.base.utils.u.a;
                    if (v12_13.a(v4_7.getSourceUrl())) {
                        v13_7 = v4_7.getRealSourceUrl();
                    } else {
                        v13_7 = v4_7.getSourceUrl();
                    }
                    if (v12_13.a(v13_7)) {
                        Boolean v12_1 = com.yunke.base.YKAppContext.Companion;
                        if (!v12_1.getContext().getLiveService().isPlayOnline()) {
                            if (v2_0.e(v13_7)) {
                                v4_7.setSourceUrl(com.yunke.base.utils.TaskFileDirUtil.a.a(v12_1.getContext(), v13_7));
                            } else {
                                String v15_0 = new Object[0];
                                timber.log.Timber.a.a("直播音频文件不存在", v15_0);
                                Boolean v12_6 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v2_0.c(), "直播音频文件下载中");
                                v1_1.L$0 = v2_0;
                                v1_1.L$1 = v0_11;
                                v1_1.L$2 = v11_2;
                                v1_1.L$3 = v4_7;
                                v1_1.L$4 = v13_7;
                                v1_1.label = 2;
                                if (v0_11.emit(v12_6, v1_1) != v3_0) {
                                    v13_0 = v2_0;
                                    v2_2 = v13_7;
                                    v12_9 = v0_11;
                                    v1_1.L$0 = v13_0;
                                    v1_1.L$1 = v12_9;
                                    v1_1.L$2 = v11_2;
                                    v1_1.L$3 = v4_7;
                                    v1_1.L$4 = v2_2;
                                    v1_1.label = 3;
                                    v0_2 = com.yunke.home.data.CheckerHelper.a.b(v2_2, v1_1);
                                    if (v0_2 != v3_0) {
                                        boolean v4_0 = v2_2;
                                        v2_0 = v13_0;
                                        com.yunke.home.model.vo.LiveCheckVO v13_1 = v11_2;
                                        String v11_0 = v4_7;
                                        if (!((Boolean) v0_2).booleanValue()) {
                                            String v11_1 = new Object[0];
                                            timber.log.Timber.a.a("下载失败", v11_1);
                                            Boolean v0_6 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v2_0.c(), "直播音频下载失败", 0, 4, 0);
                                            v1_1.L$0 = v2_0;
                                            v1_1.L$1 = v12_9;
                                            v1_1.L$2 = v13_1;
                                            v1_1.L$3 = 0;
                                            v1_1.L$4 = 0;
                                            v1_1.label = 4;
                                            if (v12_9.emit(v0_6, v1_1) == v3_0) {
                                                return v3_0;
                                            }
                                        } else {
                                            com.yunke.base.utils.TaskFileDirUtil v14_9 = new StringBuilder();
                                            v14_9.append("下载成功：");
                                            v14_9.append(v4_0);
                                            String v15_4 = new Object[0];
                                            timber.log.Timber.a.a(v14_9.toString(), v15_4);
                                            v11_0.setSourceUrl(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v4_0));
                                        }
                                        v0_11 = v12_9;
                                        v11_2 = v13_1;
                                    }
                                }
                            }
                        } else {
                            return d4.a.a(1);
                        }
                    } else {
                        if (!w.b.a(new java.io.File(v13_7))) {
                            int v2_3 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v2_0.c(), "直播音频文件获取失败", 0, 4, 0);
                            v1_1.L$0 = 0;
                            v1_1.L$1 = 0;
                            v1_1.L$2 = 0;
                            v1_1.L$3 = 0;
                            v1_1.L$4 = 0;
                            v1_1.label = 1;
                            if (v0_11.emit(v2_3, v1_1) == v3_0) {
                                return v3_0;
                            }
                        }
                    }
                }
                return d4.a.a(1);
            } else {
                return d4.a.a(1);
            }
        } else {
            if (v4_2 == 1) {
                kotlin.e.b(v0_2);
            } else {
                if (v4_2 == 2) {
                    v2_2 = ((String) v1_1.L$4);
                    v4_7 = ((com.yunke.api.live.model.AudioInfo) v1_1.L$3);
                    v11_2 = ((java.util.Iterator) v1_1.L$2);
                    v12_9 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                    v13_0 = ((com.yunke.home.data.checker.NewAudioChecker) v1_1.L$0);
                    kotlin.e.b(v0_2);
                } else {
                    if (v4_2 == 3) {
                        v2_2 = ((String) v1_1.L$4);
                        v4_7 = ((com.yunke.api.live.model.AudioInfo) v1_1.L$3);
                        v11_2 = ((java.util.Iterator) v1_1.L$2);
                        v12_9 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                        v13_0 = ((com.yunke.home.data.checker.NewAudioChecker) v1_1.L$0);
                        kotlin.e.b(v0_2);
                    } else {
                        if (v4_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            int v2_8 = ((java.util.Iterator) v1_1.L$2);
                            boolean v4_11 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                            String v11_6 = ((com.yunke.home.data.checker.NewAudioChecker) v1_1.L$0);
                            kotlin.e.b(v0_2);
                            v11_2 = v2_8;
                            v2_0 = v11_6;
                            v0_11 = v4_11;
                        }
                    }
                }
            }
        }
        return d4.a.a(0);
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "直播音频检查中");
    }

    public Object f(android.content.Context p6, com.yunke.home.data.checker.a p7, java.util.List p8, kotlin.coroutines.c p9)
    {
        kotlinx.coroutines.flow.c v0_4 = p7.a().getComponents();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        kotlinx.coroutines.flow.c v0_5 = v0_4.iterator();
        while (v0_5.hasNext()) {
            int v2_1 = v0_5.next();
            boolean v3_1 = ((com.yunke.api.studio.model.BaseComponent) v2_1);
            if (((v3_1 instanceof com.yunke.api.studio.model.AudioComponent)) || ((v3_1 instanceof com.yunke.api.studio.model.BGMusicComponent))) {
                v1_1.add(v2_1);
            }
        }
        p8.add(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.NewAudioChecker$processChecker$flow$1(v1_1, this, p7, 0)));
        kotlin.l v5_1 = this.d();
        if (v5_1 == null) {
            return kotlin.l.a;
        } else {
            kotlin.l v5_3 = v5_1.f(p6, p7, p8, p9);
            if (v5_3 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v5_3;
            }
        }
    }
}
