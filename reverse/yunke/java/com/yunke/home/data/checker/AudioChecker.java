package com.yunke.home.data.checker;
public final class AudioChecker extends com.yunke.home.data.checker.BaseChecker {

    public AudioChecker()
    {
        super(104);
        return;
    }

    public static final synthetic Object h(com.yunke.home.data.checker.AudioChecker p0, java.util.List p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.j(p1, p2, p3);
    }

    public static final synthetic Object i(com.yunke.home.data.checker.AudioChecker p0, com.yunke.api.live.model.TaskInfo p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.k(p1, p2, p3);
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "直播音频检查中");
    }

    public Object f(android.content.Context p4, com.yunke.home.data.checker.a p5, java.util.List p6, kotlin.coroutines.c p7)
    {
        p6.add(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.AudioChecker$processChecker$flow$1(this, p5.a().getTaskInfo(), 0)));
        kotlin.l v3_1 = this.d();
        if (v3_1 == null) {
            return kotlin.l.a;
        } else {
            kotlin.l v3_3 = v3_1.f(p4, p5, p6, p7);
            if (v3_3 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v3_3;
            }
        }
    }

    public final Object j(java.util.List p22, kotlinx.coroutines.flow.d p23, kotlin.coroutines.c p24)
    {
        String v1_1;
        int v2_0;
        if (!(p24 instanceof com.yunke.home.data.checker.AudioChecker$downloadAudio$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.home.data.checker.AudioChecker$downloadAudio$1(this, p24);
        } else {
            v1_1 = ((com.yunke.home.data.checker.AudioChecker$downloadAudio$1) p24);
            int v2_5 = ((com.yunke.home.data.checker.AudioChecker$downloadAudio$1) p24).label;
            if ((v2_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.AudioChecker$downloadAudio$1) p24).label = (v2_5 - -2147483648);
                v2_0 = this;
            }
        }
        Boolean v12_9;
        Boolean v0_11;
        int v2_2;
        String v11_2;
        boolean v4_7;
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
                    v13_0 = ((com.yunke.home.data.checker.AudioChecker) v1_1.L$0);
                    kotlin.e.b(v0_2);
                } else {
                    if (v4_2 == 3) {
                        v2_2 = ((String) v1_1.L$4);
                        v4_7 = ((com.yunke.api.live.model.AudioInfo) v1_1.L$3);
                        v11_2 = ((java.util.Iterator) v1_1.L$2);
                        v12_9 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                        v13_0 = ((com.yunke.home.data.checker.AudioChecker) v1_1.L$0);
                        kotlin.e.b(v0_2);
                    } else {
                        if (v4_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            int v2_8 = ((java.util.Iterator) v1_1.L$2);
                            boolean v4_11 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                            String v11_6 = ((com.yunke.home.data.checker.AudioChecker) v1_1.L$0);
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

    public final Object k(com.yunke.api.live.model.TaskInfo p8, kotlinx.coroutines.flow.d p9, kotlin.coroutines.c p10)
    {
        com.yunke.home.data.checker.AudioChecker$processDownload$1 v0_2;
        if (!(p10 instanceof com.yunke.home.data.checker.AudioChecker$processDownload$1)) {
            v0_2 = new com.yunke.home.data.checker.AudioChecker$processDownload$1(this, p10);
        } else {
            v0_2 = ((com.yunke.home.data.checker.AudioChecker$processDownload$1) p10);
            Object v1_2 = ((com.yunke.home.data.checker.AudioChecker$processDownload$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.AudioChecker$processDownload$1) p10).label = (v1_2 - -2147483648);
            }
        }
        Boolean v9_1;
        com.yunke.home.data.checker.AudioChecker v7_1;
        Object v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        switch (v0_2.label) {
            case 0:
                Object v10_31;
                kotlin.e.b(v10_1);
                Object v10_30 = p8.getLiveActionLayerConfig();
                if (v10_30 == null) {
                    v10_31 = 0;
                } else {
                    v10_31 = v10_30.getBgAudioLibraries();
                }
                v0_2.L$0 = this;
                v0_2.L$1 = p8;
                v0_2.L$2 = p9;
                v0_2.label = 1;
                v10_1 = this.j(v10_31, p9, v0_2);
                if (v10_1 != v1_1) {
                    if (((Boolean) v10_1).booleanValue()) {
                        Object v10_36;
                        Object v10_34 = p8.getLiveGreenLayerConfig();
                        if (v10_34 == null) {
                            v10_36 = 0;
                        } else {
                            Object v10_35 = v10_34.getFrontVideoLayerItemInfo();
                            if (v10_35 == null) {
                            } else {
                                v10_36 = v10_35.getBgAudioInfos();
                            }
                        }
                        v0_2.L$0 = this;
                        v0_2.L$1 = p8;
                        v0_2.L$2 = p9;
                        v0_2.label = 2;
                        v10_1 = this.j(v10_36, p9, v0_2);
                        if (v10_1 != v1_1) {
                            v9_1 = this;
                            v7_1 = p9;
                            if (((Boolean) v10_1).booleanValue()) {
                                Object v10_6;
                                Object v10_4 = p8.getLiveVideoLayerConfig();
                                if (v10_4 == null) {
                                    v10_6 = 0;
                                } else {
                                    Object v10_5 = v10_4.getVideoLayerItemInfo();
                                    if (v10_5 == null) {
                                    } else {
                                        v10_6 = v10_5.getBgAudioInfos();
                                    }
                                }
                                v0_2.L$0 = v9_1;
                                v0_2.L$1 = p8;
                                v0_2.L$2 = v7_1;
                                v0_2.label = 3;
                                v10_1 = v9_1.j(v10_6, v7_1, v0_2);
                                if (v10_1 != v1_1) {
                                    if (((Boolean) v10_1).booleanValue()) {
                                        Object v10_11;
                                        Object v10_9 = p8.getLiveMixLayerConfig();
                                        if (v10_9 == null) {
                                            v10_11 = 0;
                                        } else {
                                            Object v10_10 = v10_9.getVideoLayerItemInfo();
                                            if (v10_10 == null) {
                                            } else {
                                                v10_11 = v10_10.getBgAudioInfos();
                                            }
                                        }
                                        v0_2.L$0 = v9_1;
                                        v0_2.L$1 = p8;
                                        v0_2.L$2 = v7_1;
                                        v0_2.label = 4;
                                        v10_1 = v9_1.j(v10_11, v7_1, v0_2);
                                        if (v10_1 != v1_1) {
                                            if (((Boolean) v10_1).booleanValue()) {
                                                Object v10_15;
                                                Object v10_14 = p8.getLiveActionLayerConfig();
                                                if (v10_14 == null) {
                                                    v10_15 = 0;
                                                } else {
                                                    v10_15 = v10_14.getAudioInfoList();
                                                }
                                                v0_2.L$0 = v9_1;
                                                v0_2.L$1 = p8;
                                                v0_2.L$2 = v7_1;
                                                v0_2.label = 5;
                                                v10_1 = v9_1.j(v10_15, v7_1, v0_2);
                                                if (v10_1 != v1_1) {
                                                    if (((Boolean) v10_1).booleanValue()) {
                                                        Object v10_20;
                                                        Object v10_18 = p8.getLiveVideoLayerConfig();
                                                        if (v10_18 == null) {
                                                            v10_20 = 0;
                                                        } else {
                                                            Object v10_19 = v10_18.getVideoLayerItemInfo();
                                                            if (v10_19 == null) {
                                                            } else {
                                                                v10_20 = v10_19.getAudioInfos();
                                                            }
                                                        }
                                                        v0_2.L$0 = v9_1;
                                                        v0_2.L$1 = p8;
                                                        v0_2.L$2 = v7_1;
                                                        v0_2.label = 6;
                                                        v10_1 = v9_1.j(v10_20, v7_1, v0_2);
                                                        if (v10_1 != v1_1) {
                                                            if (((Boolean) v10_1).booleanValue()) {
                                                                Object v10_25;
                                                                Object v10_23 = p8.getLiveMixLayerConfig();
                                                                if (v10_23 == null) {
                                                                    v10_25 = 0;
                                                                } else {
                                                                    Object v10_24 = v10_23.getVideoLayerItemInfo();
                                                                    if (v10_24 == null) {
                                                                    } else {
                                                                        v10_25 = v10_24.getAudioInfos();
                                                                    }
                                                                }
                                                                v0_2.L$0 = v9_1;
                                                                v0_2.L$1 = p8;
                                                                v0_2.L$2 = v7_1;
                                                                v0_2.label = 7;
                                                                v10_1 = v9_1.j(v10_25, v7_1, v0_2);
                                                                if (v10_1 != v1_1) {
                                                                    if (((Boolean) v10_1).booleanValue()) {
                                                                        java.util.List v8_3;
                                                                        java.util.List v8_1 = p8.getLiveGreenLayerConfig();
                                                                        if (v8_1 == null) {
                                                                            v8_3 = 0;
                                                                        } else {
                                                                            java.util.List v8_2 = v8_1.getFrontVideoLayerItemInfo();
                                                                            if (v8_2 == null) {
                                                                            } else {
                                                                                v8_3 = v8_2.getAudioInfos();
                                                                            }
                                                                        }
                                                                        v0_2.L$0 = 0;
                                                                        v0_2.L$1 = 0;
                                                                        v0_2.L$2 = 0;
                                                                        v0_2.label = 8;
                                                                        v10_1 = v9_1.j(v8_3, v7_1, v0_2);
                                                                        if (v10_1 != v1_1) {
                                                                            if (((Boolean) v10_1).booleanValue()) {
                                                                                return d4.a.a(1);
                                                                            } else {
                                                                                return d4.a.a(0);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return d4.a.a(0);
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return d4.a.a(0);
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return d4.a.a(0);
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return d4.a.a(0);
                                            }
                                        } else {
                                        }
                                    } else {
                                        return d4.a.a(0);
                                    }
                                } else {
                                }
                            } else {
                                return d4.a.a(0);
                            }
                        } else {
                        }
                    } else {
                        return d4.a.a(0);
                    }
                } else {
                }
            case 1:
                p9 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                p8 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                this = ((com.yunke.home.data.checker.AudioChecker) v0_2.L$0);
                kotlin.e.b(v10_1);
                break;
            case 2:
                v7_1 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                p8 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                v9_1 = ((com.yunke.home.data.checker.AudioChecker) v0_2.L$0);
                kotlin.e.b(v10_1);
                break;
            case 3:
                v7_1 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                p8 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                v9_1 = ((com.yunke.home.data.checker.AudioChecker) v0_2.L$0);
                kotlin.e.b(v10_1);
                break;
            case 4:
                v7_1 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                p8 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                v9_1 = ((com.yunke.home.data.checker.AudioChecker) v0_2.L$0);
                kotlin.e.b(v10_1);
                break;
            case 5:
                v7_1 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                p8 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                v9_1 = ((com.yunke.home.data.checker.AudioChecker) v0_2.L$0);
                kotlin.e.b(v10_1);
                break;
            case 6:
                v7_1 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                p8 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                v9_1 = ((com.yunke.home.data.checker.AudioChecker) v0_2.L$0);
                kotlin.e.b(v10_1);
                break;
            case 7:
                v7_1 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                p8 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                v9_1 = ((com.yunke.home.data.checker.AudioChecker) v0_2.L$0);
                kotlin.e.b(v10_1);
                break;
            case 8:
                kotlin.e.b(v10_1);
                break;
            default:
                com.yunke.home.data.checker.AudioChecker v7_13 = new IllegalStateException;
                v7_13("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_13;
        }
        return v1_1;
    }
}
