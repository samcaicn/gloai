package com.yunke.home.data.checker;
public final class VideoChecker extends com.yunke.home.data.checker.BaseChecker {
    public static final com.yunke.home.data.checker.VideoChecker$Companion Companion;

    static VideoChecker()
    {
        com.yunke.home.data.checker.VideoChecker.Companion = new com.yunke.home.data.checker.VideoChecker$Companion(0);
        return;
    }

    public VideoChecker()
    {
        super(103);
        return;
    }

    public static final synthetic Object h(com.yunke.home.data.checker.VideoChecker p0, java.util.List p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.l(p1, p2, p3);
    }

    public static final synthetic Object i(com.yunke.home.data.checker.VideoChecker p0, String p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.m(p1, p2, p3);
    }

    public static final synthetic Object j(com.yunke.home.data.checker.VideoChecker p0, java.util.List p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.n(p1, p2, p3);
    }

    public static final synthetic Object k(com.yunke.home.data.checker.VideoChecker p0, com.yunke.api.live.model.TaskInfo p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.o(p1, p2, p3);
    }

    private final Object n(java.util.List p20, kotlinx.coroutines.flow.d p21, kotlin.coroutines.c p22)
    {
        String v2_0;
        String v1_1;
        if (!(p22 instanceof com.yunke.home.data.checker.VideoChecker$downloadVideo$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.home.data.checker.VideoChecker$downloadVideo$1(this, p22);
        } else {
            v1_1 = ((com.yunke.home.data.checker.VideoChecker$downloadVideo$1) p22);
            String v2_12 = ((com.yunke.home.data.checker.VideoChecker$downloadVideo$1) p22).label;
            if ((v2_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.VideoChecker$downloadVideo$1) p22).label = (v2_12 - -2147483648);
                v2_0 = this;
            }
        }
        Object v4_0;
        Object v4_5;
        Object v4_1;
        com.yunke.home.model.vo.LiveCheckVO v10_4;
        String v2_2;
        Object v9_15;
        Object v0_21;
        kotlinx.coroutines.flow.d v8_2;
        Object v0_1 = v1_1.result;
        Object v3_0 = kotlin.coroutines.intrinsics.a.e();
        switch (v1_1.label) {
            case 0:
                kotlin.e.b(v0_1);
                if ((p20 != null) && (!p20.isEmpty())) {
                    v4_5 = p20.iterator();
                    v0_21 = p21;
                    while (v4_5.hasNext()) {
                        kotlinx.coroutines.flow.d v8_17 = ((com.yunke.api.live.model.VideoInfo) v4_5.next());
                        if ((kotlin.text.t.F(v8_17.getSourceUrl(), "https://hlsflv-liveshow", 0, 2, 0)) || (kotlin.text.t.F(v8_17.getSourceUrl(), "https://flv-digital", 0, 2, 0))) {
                        } else {
                            com.yunke.home.model.vo.LiveCheckVO v10_3;
                            Object v9_3 = com.yunke.base.utils.u.a;
                            if (v9_3.a(v8_17.getSourceUrl())) {
                                v10_3 = v8_17.getRealSourceUrl();
                            } else {
                                v10_3 = v8_17.getSourceUrl();
                            }
                            if (v9_3.a(v10_3)) {
                                if (v2_0.e(v10_3)) {
                                    v8_17.setSourceUrl(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v10_3));
                                    kotlinx.coroutines.flow.d v8_0 = v8_17.getSourceUrl();
                                    v1_1.L$0 = v2_0;
                                    v1_1.L$1 = v0_21;
                                    v1_1.L$2 = v4_5;
                                    v1_1.label = 7;
                                    kotlinx.coroutines.flow.d v8_1 = v2_0.m(v8_0, v0_21, v1_1);
                                    if (v8_1 != v3_0) {
                                        v4_0 = v0_21;
                                        v0_1 = v8_1;
                                        v8_2 = v4_5;
                                        if (((Boolean) v0_1).booleanValue()) {
                                            v0_21 = v4_0;
                                            v4_5 = v8_2;
                                        } else {
                                            return d4.a.a(0);
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    String v12_0 = new Object[0];
                                    timber.log.Timber.a.a("直播视频文件不存在", v12_0);
                                    Object v9_11 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v2_0.c(), "直播视频文件下载中");
                                    v1_1.L$0 = v2_0;
                                    v1_1.L$1 = v0_21;
                                    v1_1.L$2 = v4_5;
                                    v1_1.L$3 = v8_17;
                                    v1_1.L$4 = v10_3;
                                    v1_1.label = 3;
                                    if (v0_21.emit(v9_11, v1_1) != v3_0) {
                                        v10_4 = v2_0;
                                        v2_2 = v10_3;
                                        v8_2 = v4_5;
                                        v4_1 = v8_17;
                                        v9_15 = v0_21;
                                        v1_1.L$0 = v10_4;
                                        v1_1.L$1 = v9_15;
                                        v1_1.L$2 = v8_2;
                                        v1_1.L$3 = v4_1;
                                        v1_1.L$4 = v2_2;
                                        v1_1.label = 4;
                                        v0_1 = com.yunke.home.data.CheckerHelper.a.b(v2_2, v1_1);
                                        if (v0_1 != v3_0) {
                                            if (!((Boolean) v0_1).booleanValue()) {
                                                Object v4_3 = new Object[0];
                                                timber.log.Timber.a.a("下载失败", v4_3);
                                                Object v0_9 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v10_4.c(), "直播视频下载失败", 0, 4, 0);
                                                v1_1.L$0 = 0;
                                                v1_1.L$1 = 0;
                                                v1_1.L$2 = 0;
                                                v1_1.L$3 = 0;
                                                v1_1.L$4 = 0;
                                                v1_1.label = 6;
                                                if (v9_15.emit(v0_9, v1_1) != v3_0) {
                                                    return d4.a.a(0);
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                com.yunke.base.YKAppContext v11_8 = new StringBuilder();
                                                v11_8.append("下载成功：");
                                                v11_8.append(v2_2);
                                                String v12_4 = new Object[0];
                                                timber.log.Timber.a.a(v11_8.toString(), v12_4);
                                                v4_1.setSourceUrl(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v2_2));
                                                Object v0_15 = v4_1.getSourceUrl();
                                                v1_1.L$0 = v10_4;
                                                v1_1.L$1 = v9_15;
                                                v1_1.L$2 = v8_2;
                                                v1_1.L$3 = 0;
                                                v1_1.L$4 = 0;
                                                v1_1.label = 5;
                                                v0_1 = v10_4.m(v0_15, v9_15, v1_1);
                                                if (v0_1 != v3_0) {
                                                    v4_0 = v9_15;
                                                    v2_0 = v10_4;
                                                    if (((Boolean) v0_1).booleanValue()) {
                                                    } else {
                                                        return d4.a.a(0);
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                }
                            } else {
                                if (w.b.a(new java.io.File(v10_3))) {
                                    v1_1.L$0 = v2_0;
                                    v1_1.L$1 = v0_21;
                                    v1_1.L$2 = v4_5;
                                    v1_1.label = 2;
                                    kotlinx.coroutines.flow.d v8_6 = v2_0.m(v10_3, v0_21, v1_1);
                                    if (v8_6 != v3_0) {
                                        v4_0 = v0_21;
                                        v0_1 = v8_6;
                                        v8_2 = v4_5;
                                        if (((Boolean) v0_1).booleanValue()) {
                                        } else {
                                            return d4.a.a(0);
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    String v2_8 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v2_0.c(), "直播视频文件获取失败", 0, 4, 0);
                                    v1_1.L$0 = 0;
                                    v1_1.L$1 = 0;
                                    v1_1.L$2 = 0;
                                    v1_1.label = 1;
                                    if (v0_21.emit(v2_8, v1_1) != v3_0) {
                                    } else {
                                        return v3_0;
                                    }
                                }
                            }
                        }
                    }
                    return d4.a.a(1);
                } else {
                    return d4.a.a(1);
                }
            case 1:
                kotlin.e.b(v0_1);
                break;
            case 2:
                String v2_15 = ((java.util.Iterator) v1_1.L$2);
                v4_0 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                kotlinx.coroutines.flow.d v8_14 = ((com.yunke.home.data.checker.VideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                v8_2 = v2_15;
                v2_0 = v8_14;
                break;
            case 3:
                v2_2 = ((String) v1_1.L$4);
                v4_1 = ((com.yunke.api.live.model.VideoInfo) v1_1.L$3);
                v8_2 = ((java.util.Iterator) v1_1.L$2);
                v9_15 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                v10_4 = ((com.yunke.home.data.checker.VideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                break;
            case 4:
                v2_2 = ((String) v1_1.L$4);
                v4_1 = ((com.yunke.api.live.model.VideoInfo) v1_1.L$3);
                v8_2 = ((java.util.Iterator) v1_1.L$2);
                v9_15 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                v10_4 = ((com.yunke.home.data.checker.VideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                break;
            case 5:
                String v2_10 = ((java.util.Iterator) v1_1.L$2);
                v4_0 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                kotlinx.coroutines.flow.d v8_10 = ((com.yunke.home.data.checker.VideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                v8_2 = v2_10;
                v2_0 = v8_10;
                break;
            case 6:
                kotlin.e.b(v0_1);
                return d4.a.a(0);
            case 7:
                String v2_6 = ((java.util.Iterator) v1_1.L$2);
                v4_0 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                kotlinx.coroutines.flow.d v8_8 = ((com.yunke.home.data.checker.VideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                v8_2 = v2_6;
                v2_0 = v8_8;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return d4.a.a(0);
    }

    private final Object o(com.yunke.api.live.model.TaskInfo p11, kotlinx.coroutines.flow.d p12, kotlin.coroutines.c p13)
    {
        com.yunke.home.data.checker.VideoChecker$processDownload$1 v0_2;
        if (!(p13 instanceof com.yunke.home.data.checker.VideoChecker$processDownload$1)) {
            v0_2 = new com.yunke.home.data.checker.VideoChecker$processDownload$1(this, p13);
        } else {
            v0_2 = ((com.yunke.home.data.checker.VideoChecker$processDownload$1) p13);
            Object v1_2 = ((com.yunke.home.data.checker.VideoChecker$processDownload$1) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.VideoChecker$processDownload$1) p13).label = (v1_2 - -2147483648);
            }
        }
        Boolean v12_2;
        com.yunke.home.data.checker.VideoChecker v10_3;
        Object v13_4 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v13_4);
            if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isPlayOnline()) {
                Object v13_14;
                Object v13_12 = p11.getLiveVideoLayerConfig();
                if (v13_12 == null) {
                    v13_14 = 0;
                } else {
                    Object v13_13 = v13_12.getVideoLayerItemInfo();
                    if (v13_13 == null) {
                    } else {
                        v13_14 = v13_13.getVideoInfos();
                    }
                }
                v0_2.L$0 = this;
                v0_2.L$1 = p11;
                v0_2.L$2 = p12;
                v0_2.label = 1;
                v13_4 = this.n(v13_14, p12, v0_2);
                if (v13_4 != v1_1) {
                    if (((Boolean) v13_4).booleanValue()) {
                        Object v13_19;
                        Object v13_17 = p11.getLiveMixLayerConfig();
                        if (v13_17 == null) {
                            v13_19 = 0;
                        } else {
                            Object v13_18 = v13_17.getVideoLayerItemInfo();
                            if (v13_18 == null) {
                            } else {
                                v13_19 = v13_18.getVideoInfos();
                            }
                        }
                        v0_2.L$0 = this;
                        v0_2.L$1 = p11;
                        v0_2.L$2 = p12;
                        v0_2.label = 2;
                        v13_4 = this.n(v13_19, p12, v0_2);
                        if (v13_4 != v1_1) {
                            v12_2 = this;
                            v10_3 = p12;
                            if (((Boolean) v13_4).booleanValue()) {
                                Object v13_3;
                                Object v13_1 = p11.getLiveGreenLayerConfig();
                                if (v13_1 == null) {
                                    v13_3 = 0;
                                } else {
                                    Object v13_2 = v13_1.getFrontVideoLayerItemInfo();
                                    if (v13_2 == null) {
                                    } else {
                                        v13_3 = v13_2.getVideoInfos();
                                    }
                                }
                                v0_2.L$0 = v12_2;
                                v0_2.L$1 = p11;
                                v0_2.L$2 = v10_3;
                                v0_2.label = 3;
                                v13_4 = v12_2.n(v13_3, v10_3, v0_2);
                                if (v13_4 != v1_1) {
                                    if (((Boolean) v13_4).booleanValue()) {
                                        java.util.List v11_4;
                                        java.util.List v11_2 = p11.getLiveGreenLayerConfig();
                                        if (v11_2 == null) {
                                            v11_4 = 0;
                                        } else {
                                            java.util.List v11_3 = v11_2.getBackgroundLayerItemInfo();
                                            if (v11_3 == null) {
                                            } else {
                                                v11_4 = v11_3.getVideoInfos();
                                            }
                                        }
                                        v0_2.L$0 = 0;
                                        v0_2.L$1 = 0;
                                        v0_2.L$2 = 0;
                                        v0_2.label = 4;
                                        v13_4 = v12_2.n(v11_4, v10_3, v0_2);
                                        if (v13_4 == v1_1) {
                                            return v1_1;
                                        }
                                    } else {
                                        return d4.a.a(0);
                                    }
                                }
                            } else {
                                return d4.a.a(0);
                            }
                        }
                    } else {
                        return d4.a.a(0);
                    }
                }
            } else {
                return d4.a.a(1);
            }
        } else {
            if (v2_0 == 1) {
                p12 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                p11 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                this = ((com.yunke.home.data.checker.VideoChecker) v0_2.L$0);
                kotlin.e.b(v13_4);
            } else {
                if (v2_0 == 2) {
                    v10_3 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                    p11 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                    v12_2 = ((com.yunke.home.data.checker.VideoChecker) v0_2.L$0);
                    kotlin.e.b(v13_4);
                } else {
                    if (v2_0 == 3) {
                        v10_3 = ((kotlinx.coroutines.flow.d) v0_2.L$2);
                        p11 = ((com.yunke.api.live.model.TaskInfo) v0_2.L$1);
                        v12_2 = ((com.yunke.home.data.checker.VideoChecker) v0_2.L$0);
                        kotlin.e.b(v13_4);
                    } else {
                        if (v2_0 != 4) {
                            com.yunke.home.data.checker.VideoChecker v10_5 = new IllegalStateException;
                            v10_5("call to \'resume\' before \'invoke\' with coroutine");
                            throw v10_5;
                        } else {
                            kotlin.e.b(v13_4);
                        }
                    }
                }
            }
        }
        if (((Boolean) v13_4).booleanValue()) {
            return d4.a.a(1);
        } else {
            return d4.a.a(0);
        }
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "直播视频检查中");
    }

    public Object f(android.content.Context p8, com.yunke.home.data.checker.a p9, java.util.List p10, kotlin.coroutines.c p11)
    {
        int v0_2;
        com.yunke.api.live.model.TaskInfo v2 = p9.a().getTaskInfo();
        int v0_4 = p9.a().getHumanRoomId();
        if ((v0_4 != 0) && (v0_4.length() != 0)) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if ((!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isPlayOnline()) && (v0_2 != 0)) {
            com.yunke.home.data.checker.VideoChecker$processChecker$flow$1 v5_4 = 1;
        } else {
            v5_4 = 0;
        }
        p10.add(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.VideoChecker$processChecker$flow$1(v2, this, (v0_2 ^ 1), v5_4, 0)));
        kotlin.l v7_2 = this.d();
        if (v7_2 == null) {
            return kotlin.l.a;
        } else {
            kotlin.l v7_4 = v7_2.f(p8, p9, p10, p11);
            if (v7_4 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v7_4;
            }
        }
    }

    public final Object l(java.util.List p7, kotlinx.coroutines.flow.d p8, kotlin.coroutines.c p9)
    {
        com.yunke.home.data.checker.VideoChecker$checkRemoteFileExist$1 v0_2;
        if (!(p9 instanceof com.yunke.home.data.checker.VideoChecker$checkRemoteFileExist$1)) {
            v0_2 = new com.yunke.home.data.checker.VideoChecker$checkRemoteFileExist$1(this, p9);
        } else {
            v0_2 = ((com.yunke.home.data.checker.VideoChecker$checkRemoteFileExist$1) p9);
            Object v1_2 = ((com.yunke.home.data.checker.VideoChecker$checkRemoteFileExist$1) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.VideoChecker$checkRemoteFileExist$1) p9).label = (v1_2 - -2147483648);
            }
        }
        Boolean v6_1;
        Boolean v7_2;
        Object v9_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        boolean v2_0 = v0_2.label;
        if (!v2_0) {
            kotlin.e.b(v9_1);
            if ((p7 != null) && (!p7.isEmpty())) {
                v7_2 = this;
                v6_1 = p7.iterator();
            } else {
                return d4.a.a(1);
            }
        } else {
            if (v2_0 != 1) {
                Boolean v6_3 = new IllegalStateException;
                v6_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_3;
            } else {
                v6_1 = ((java.util.Iterator) v0_2.L$2);
                Boolean v7_5 = ((kotlinx.coroutines.flow.d) v0_2.L$1);
                kotlinx.coroutines.flow.d v8_2 = ((com.yunke.home.data.checker.VideoChecker) v0_2.L$0);
                kotlin.e.b(v9_1);
                p8 = v7_5;
                v7_2 = v8_2;
                if (!((Boolean) v9_1).booleanValue()) {
                    return d4.a.a(0);
                }
            }
        }
        while (v6_1.hasNext()) {
            Object v9_7 = ((com.yunke.api.live.model.VideoInfo) v6_1.next());
            if (com.yunke.base.utils.u.a.a(v9_7.getSourceUrl())) {
                Object v9_8 = v9_7.getSourceUrl();
                v0_2.L$0 = v7_2;
                v0_2.L$1 = p8;
                v0_2.L$2 = v6_1;
                v0_2.label = 1;
                v9_1 = v7_2.m(v9_8, p8, v0_2);
                if (v9_1 != v1_1) {
                } else {
                    return v1_1;
                }
            }
        }
        return d4.a.a(1);
    }

    public final Object m(String p17, kotlinx.coroutines.flow.d p18, kotlin.coroutines.c p19)
    {
        kotlinx.coroutines.flow.d v3_0;
        android.media.MediaPlayer v2_1;
        if (!(p19 instanceof com.yunke.home.data.checker.VideoChecker$checkVideoFile$1)) {
            v3_0 = this;
            v2_1 = new com.yunke.home.data.checker.VideoChecker$checkVideoFile$1(this, p19);
        } else {
            v2_1 = ((com.yunke.home.data.checker.VideoChecker$checkVideoFile$1) p19);
            kotlinx.coroutines.flow.d v3_2 = ((com.yunke.home.data.checker.VideoChecker$checkVideoFile$1) p19).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.VideoChecker$checkVideoFile$1) p19).label = (v3_2 - -2147483648);
                v3_0 = this;
            }
        }
        android.media.MediaPlayer v1_1 = v2_1.result;
        Object v4_0 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$a v5_0 = v2_1.label;
        try {
            if (v5_0 == null) {
                kotlin.e.b(v1_1);
                if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isPlayOnline()) {
                    android.media.MediaPlayer v1_7 = new android.media.MediaPlayer();
                    try {
                        timber.log.Timber$a v5_2 = timber.log.Timber.a.v("videoChecker");
                        String v8_2 = new StringBuilder();
                        v8_2.append("checkVideoFile:");
                        v8_2.append(p17);
                        Object[] v9_1 = new Object[0];
                        v5_2.a(v8_2.toString(), v9_1);
                        v1_7.setDataSource(p17);
                        v1_7.prepare();
                        v1_7.release();
                        return d4.a.a(1);
                    } catch (Object v0_2) {
                        Object[] v9_2 = new Object[0];
                        timber.log.Timber.a.t(v0_2, "Error loading file", v9_2);
                        Object v0_3 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v3_0.c(), "视频准备失败", 0, 4, 0);
                        v2_1.L$0 = v1_7;
                        v2_1.label = 1;
                        if (p18.emit(v0_3, v2_1) != v4_0) {
                            android.media.MediaPlayer v2_4 = v1_7;
                            Object v0_10 = d4.a.a(0);
                            v2_4.release();
                            return v0_10;
                        } else {
                            return v4_0;
                        }
                    } catch (Object v0_5) {
                        v2_4 = v1_7;
                    }
                } else {
                    return d4.a.a(1);
                }
            } else {
                if (v5_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_4 = ((android.media.MediaPlayer) v2_1.L$0);
                    kotlin.e.b(v1_1);
                    v0_10 = d4.a.a(0);
                    v2_4.release();
                    return v0_10;
                }
            }
        } catch (Object v0_5) {
        }
        v2_4.release();
        throw v0_5;
    }
}
