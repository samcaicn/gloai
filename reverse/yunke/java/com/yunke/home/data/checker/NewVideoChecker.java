package com.yunke.home.data.checker;
public final class NewVideoChecker extends com.yunke.home.data.checker.BaseChecker {
    public static final com.yunke.home.data.checker.NewVideoChecker$Companion d;
    public final boolean c;

    static NewVideoChecker()
    {
        com.yunke.home.data.checker.NewVideoChecker.d = new com.yunke.home.data.checker.NewVideoChecker$Companion(0);
        return;
    }

    public NewVideoChecker()
    {
        super(103);
        super.c = com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isPlayOnline();
        return;
    }

    public static final synthetic Object h(com.yunke.home.data.checker.NewVideoChecker p0, String p1, String p2, kotlinx.coroutines.flow.d p3, kotlin.coroutines.c p4)
    {
        return p0.o(p1, p2, p3, p4);
    }

    public static final synthetic Object i(com.yunke.home.data.checker.NewVideoChecker p0, java.util.List p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.p(p1, p2, p3);
    }

    public static final synthetic Object j(com.yunke.home.data.checker.NewVideoChecker p0, com.yunke.home.data.HBXDataRepository p1, int p2, com.yunke.api.studio.model.DigitalPersonComponent p3, kotlinx.coroutines.flow.d p4, kotlin.coroutines.c p5)
    {
        return p0.q(p1, p2, p3, p4, p5);
    }

    public static final synthetic Object k(com.yunke.home.data.checker.NewVideoChecker p0, com.yunke.home.data.HBXDataRepository p1, int p2, kotlin.coroutines.c p3)
    {
        return p0.r(p1, p2, p3);
    }

    public static final synthetic Object l(com.yunke.home.data.checker.NewVideoChecker p0, com.yunke.api.live.model.LiveInfo p1, com.yunke.api.studio.model.DigitalPersonComponent p2, kotlinx.coroutines.flow.d p3, kotlin.coroutines.c p4)
    {
        return p0.s(p1, p2, p3, p4);
    }

    public static final synthetic Object m(com.yunke.home.data.checker.NewVideoChecker p0, com.yunke.api.live.model.LiveInfo p1, kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        return p0.t(p1, p2, p3);
    }

    public static final synthetic Object n(com.yunke.home.data.checker.NewVideoChecker p0, com.yunke.home.data.HBXDataRepository p1, int p2, com.yunke.api.studio.model.DigitalPersonComponent p3, kotlinx.coroutines.flow.d p4, kotlin.coroutines.c p5)
    {
        return p0.u(p1, p2, p3, p4, p5);
    }

    public Object a(android.content.Context p1, com.yunke.home.data.checker.a p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "直播视频检查中");
    }

    public Object f(android.content.Context p6, com.yunke.home.data.checker.a p7, java.util.List p8, kotlin.coroutines.c p9)
    {
        kotlinx.coroutines.flow.c v0_4 = p7.a().getComponents();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        kotlinx.coroutines.flow.c v0_5 = v0_4.iterator();
        while (v0_5.hasNext()) {
            int v2_1 = v0_5.next();
            boolean v3_1 = ((com.yunke.api.studio.model.BaseComponent) v2_1);
            if (((v3_1 instanceof com.yunke.api.studio.model.VideoComponent)) || ((v3_1 instanceof com.yunke.api.studio.model.DigitalPersonComponent))) {
                v1_1.add(v2_1);
            }
        }
        p8.add(kotlinx.coroutines.flow.e.x(new com.yunke.home.data.checker.NewVideoChecker$processChecker$flow$1(v1_1, this, p7, 0)));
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

    public final Object o(String p17, String p18, kotlinx.coroutines.flow.d p19, kotlin.coroutines.c p20)
    {
        kotlinx.coroutines.flow.d v3_0;
        android.media.MediaPlayer v2_1;
        if (!(p20 instanceof com.yunke.home.data.checker.NewVideoChecker$checkVideoFilePlayable$1)) {
            v3_0 = this;
            v2_1 = new com.yunke.home.data.checker.NewVideoChecker$checkVideoFilePlayable$1(this, p20);
        } else {
            v2_1 = ((com.yunke.home.data.checker.NewVideoChecker$checkVideoFilePlayable$1) p20);
            kotlinx.coroutines.flow.d v3_2 = ((com.yunke.home.data.checker.NewVideoChecker$checkVideoFilePlayable$1) p20).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.NewVideoChecker$checkVideoFilePlayable$1) p20).label = (v3_2 - -2147483648);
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
                        v8_2.append(p18);
                        Object[] v9_1 = new Object[0];
                        v5_2.a(v8_2.toString(), v9_1);
                        v1_7.setDataSource(p18);
                        v1_7.prepare();
                        v1_7.release();
                        return d4.a.a(1);
                    } catch (Object v0_3) {
                        Object[] v9_2 = new Object[0];
                        timber.log.Timber.a.t(v0_3, "Error loading file", v9_2);
                        int v11 = v3_0.c();
                        Object v0_5 = new StringBuilder();
                        v0_5.append("视频【");
                        v0_5.append(p17);
                        v0_5.append("】准备失败");
                        Object v0_6 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v11, v0_5.toString(), 0, 4, 0);
                        v2_1.L$0 = v1_7;
                        v2_1.label = 1;
                        if (p19.emit(v0_6, v2_1) != v4_0) {
                            android.media.MediaPlayer v2_4 = v1_7;
                            Object v0_12 = d4.a.a(0);
                            v2_4.release();
                            return v0_12;
                        } else {
                            return v4_0;
                        }
                    } catch (Object v0_1) {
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
                    v0_12 = d4.a.a(0);
                    v2_4.release();
                    return v0_12;
                }
            }
        } catch (Object v0_1) {
        }
        v2_4.release();
        throw v0_1;
    }

    public final Object p(java.util.List p20, kotlinx.coroutines.flow.d p21, kotlin.coroutines.c p22)
    {
        String v1_1;
        int v2_0;
        if (!(p22 instanceof com.yunke.home.data.checker.NewVideoChecker$downloadVideo$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.home.data.checker.NewVideoChecker$downloadVideo$1(this, p22);
        } else {
            v1_1 = ((com.yunke.home.data.checker.NewVideoChecker$downloadVideo$1) p22);
            int v2_13 = ((com.yunke.home.data.checker.NewVideoChecker$downloadVideo$1) p22).label;
            if ((v2_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.NewVideoChecker$downloadVideo$1) p22).label = (v2_13 - -2147483648);
                v2_0 = this;
            }
        }
        Object v4_2;
        Object v10_12;
        Object v0_23;
        Object v9_2;
        Object v4_9;
        Object v4_0;
        com.yunke.home.model.vo.LiveCheckVO v11_4;
        int v2_2;
        Object v0_1 = v1_1.result;
        Object v3_0 = kotlin.coroutines.intrinsics.a.e();
        switch (v1_1.label) {
            case 0:
                kotlin.e.b(v0_1);
                if ((p20 != null) && (!p20.isEmpty())) {
                    v4_9 = p20.iterator();
                    v0_23 = p21;
                    while (v4_9.hasNext()) {
                        com.yunke.home.model.vo.LiveCheckVO v11_2;
                        Object v9_17 = ((com.yunke.api.live.model.VideoInfo) v4_9.next());
                        Object v10_19 = com.yunke.base.utils.u.a;
                        if (v10_19.a(v9_17.getSourceUrl())) {
                            v11_2 = v9_17.getRealSourceUrl();
                        } else {
                            v11_2 = v9_17.getSourceUrl();
                        }
                        if (kotlin.text.t.D(v11_2, "rtmp://", 1)) {
                        } else {
                            if (v10_19.a(v11_2)) {
                                if (!v2_0.c) {
                                    if (v2_0.e(v11_2)) {
                                        v9_17.setSourceUrl(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v11_2));
                                        Object v10_5 = v9_17.getName();
                                        Object v9_0 = v9_17.getSourceUrl();
                                        v1_1.L$0 = v2_0;
                                        v1_1.L$1 = v0_23;
                                        v1_1.L$2 = v4_9;
                                        v1_1.label = 8;
                                        Object v9_1 = v2_0.o(v10_5, v9_0, v0_23, v1_1);
                                        if (v9_1 != v3_0) {
                                            v4_0 = v0_23;
                                            v0_1 = v9_1;
                                            v9_2 = v4_9;
                                            if (((Boolean) v0_1).booleanValue()) {
                                                v0_23 = v4_0;
                                                v4_9 = v9_2;
                                            } else {
                                                return d4.a.a(0);
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        String v13_0 = new Object[0];
                                        timber.log.Timber.a.a("直播视频文件不存在", v13_0);
                                        com.yunke.base.YKAppContext v12_5 = v2_0.c();
                                        String v13_1 = v9_17.getName();
                                        StringBuilder v14_1 = new StringBuilder();
                                        v14_1.append("直播视频【");
                                        v14_1.append(v13_1);
                                        v14_1.append("】下载中");
                                        Object v10_8 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v12_5, v14_1.toString());
                                        v1_1.L$0 = v2_0;
                                        v1_1.L$1 = v0_23;
                                        v1_1.L$2 = v4_9;
                                        v1_1.L$3 = v9_17;
                                        v1_1.L$4 = v11_2;
                                        v1_1.label = 4;
                                        if (v0_23.emit(v10_8, v1_1) != v3_0) {
                                            v11_4 = v2_0;
                                            v2_2 = v11_2;
                                            v9_2 = v4_9;
                                            v4_2 = v9_17;
                                            v10_12 = v0_23;
                                            v1_1.L$0 = v11_4;
                                            v1_1.L$1 = v10_12;
                                            v1_1.L$2 = v9_2;
                                            v1_1.L$3 = v4_2;
                                            v1_1.L$4 = v2_2;
                                            v1_1.label = 5;
                                            v0_1 = com.yunke.home.data.CheckerHelper.a.b(v2_2, v1_1);
                                            if (v0_1 != v3_0) {
                                                if (!((Boolean) v0_1).booleanValue()) {
                                                    int v2_3 = v4_2.getName();
                                                    int v6_2 = new StringBuilder();
                                                    v6_2.append("【");
                                                    v6_2.append(v2_3);
                                                    v6_2.append("】下载失败");
                                                    Object v9_4 = new Object[0];
                                                    timber.log.Timber.a.a(v6_2.toString(), v9_4);
                                                    String v13_4 = v11_4.c();
                                                    Object v0_9 = v4_2.getName();
                                                    Object v4_4 = new StringBuilder();
                                                    v4_4.append("直播视频【");
                                                    v4_4.append(v0_9);
                                                    v4_4.append("】下载失败");
                                                    Object v0_10 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v13_4, v4_4.toString(), 0, 4, 0);
                                                    v1_1.L$0 = 0;
                                                    v1_1.L$1 = 0;
                                                    v1_1.L$2 = 0;
                                                    v1_1.L$3 = 0;
                                                    v1_1.L$4 = 0;
                                                    v1_1.label = 7;
                                                    if (v10_12.emit(v0_10, v1_1) != v3_0) {
                                                        return d4.a.a(0);
                                                    } else {
                                                        return v3_0;
                                                    }
                                                } else {
                                                    com.yunke.base.YKAppContext v12_10 = new StringBuilder();
                                                    v12_10.append("下载成功：");
                                                    v12_10.append(v2_2);
                                                    String v13_6 = new Object[0];
                                                    timber.log.Timber.a.a(v12_10.toString(), v13_6);
                                                    v4_2.setSourceUrl(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v2_2));
                                                    Object v0_16 = v4_2.getName();
                                                    int v2_8 = v4_2.getSourceUrl();
                                                    v1_1.L$0 = v11_4;
                                                    v1_1.L$1 = v10_12;
                                                    v1_1.L$2 = v9_2;
                                                    v1_1.L$3 = 0;
                                                    v1_1.L$4 = 0;
                                                    v1_1.label = 6;
                                                    v0_1 = v11_4.o(v0_16, v2_8, v10_12, v1_1);
                                                    if (v0_1 != v3_0) {
                                                        v4_0 = v10_12;
                                                        v2_0 = v11_4;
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
                                    int v6_4 = new Object[0];
                                    timber.log.Timber.a.a("远程视频在线播放，不需要下载， 直接检测是否可播放", v6_4);
                                    Object v4_8 = v9_17.getName();
                                    String v5_2 = v9_17.getSourceUrl();
                                    v1_1.L$0 = 0;
                                    v1_1.L$1 = 0;
                                    v1_1.L$2 = 0;
                                    v1_1.label = 3;
                                    Object v0_20 = v2_0.o(v4_8, v5_2, v0_23, v1_1);
                                    if (v0_20 != v3_0) {
                                        return v0_20;
                                    } else {
                                        return v3_0;
                                    }
                                }
                            } else {
                                if (w.b.a(new java.io.File(v11_2))) {
                                    Object v9_7 = v9_17.getName();
                                    v1_1.L$0 = v2_0;
                                    v1_1.L$1 = v0_23;
                                    v1_1.L$2 = v4_9;
                                    v1_1.label = 2;
                                    Object v9_8 = v2_0.o(v9_7, v11_2, v0_23, v1_1);
                                    if (v9_8 != v3_0) {
                                        v4_0 = v0_23;
                                        v0_1 = v9_8;
                                        v9_2 = v4_9;
                                        if (((Boolean) v0_1).booleanValue()) {
                                        } else {
                                            return d4.a.a(0);
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    int v2_9 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v2_0.c(), "直播视频文件获取失败", 0, 4, 0);
                                    v1_1.L$0 = 0;
                                    v1_1.L$1 = 0;
                                    v1_1.L$2 = 0;
                                    v1_1.label = 1;
                                    if (v0_23.emit(v2_9, v1_1) != v3_0) {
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
                int v2_16 = ((java.util.Iterator) v1_1.L$2);
                v4_0 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                Object v9_14 = ((com.yunke.home.data.checker.NewVideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                v9_2 = v2_16;
                v2_0 = v9_14;
                break;
            case 3:
                kotlin.e.b(v0_1);
                return v0_1;
            case 4:
                v2_2 = ((String) v1_1.L$4);
                v4_2 = ((com.yunke.api.live.model.VideoInfo) v1_1.L$3);
                v9_2 = ((java.util.Iterator) v1_1.L$2);
                v10_12 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                v11_4 = ((com.yunke.home.data.checker.NewVideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                break;
            case 5:
                v2_2 = ((String) v1_1.L$4);
                v4_2 = ((com.yunke.api.live.model.VideoInfo) v1_1.L$3);
                v9_2 = ((java.util.Iterator) v1_1.L$2);
                v10_12 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                v11_4 = ((com.yunke.home.data.checker.NewVideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                break;
            case 6:
                int v2_11 = ((java.util.Iterator) v1_1.L$2);
                v4_0 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                Object v9_10 = ((com.yunke.home.data.checker.NewVideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                v9_2 = v2_11;
                v2_0 = v9_10;
                break;
            case 7:
                kotlin.e.b(v0_1);
                return d4.a.a(0);
            case 8:
                int v2_7 = ((java.util.Iterator) v1_1.L$2);
                v4_0 = ((kotlinx.coroutines.flow.d) v1_1.L$1);
                Object v9_6 = ((com.yunke.home.data.checker.NewVideoChecker) v1_1.L$0);
                kotlin.e.b(v0_1);
                v9_2 = v2_7;
                v2_0 = v9_6;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return d4.a.a(0);
    }

    public final Object q(com.yunke.home.data.HBXDataRepository p20, int p21, com.yunke.api.studio.model.DigitalPersonComponent p22, kotlinx.coroutines.flow.d p23, kotlin.coroutines.c p24)
    {
        com.yunke.home.data.checker.NewVideoChecker$monitorBaiduCarouselGenProgress$1 v3_1;
        if (!(p24 instanceof com.yunke.home.data.checker.NewVideoChecker$monitorBaiduCarouselGenProgress$1)) {
            v3_1 = new com.yunke.home.data.checker.NewVideoChecker$monitorBaiduCarouselGenProgress$1(this, p24);
        } else {
            v3_1 = ((com.yunke.home.data.checker.NewVideoChecker$monitorBaiduCarouselGenProgress$1) p24);
            Object v4_2 = ((com.yunke.home.data.checker.NewVideoChecker$monitorBaiduCarouselGenProgress$1) p24).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.NewVideoChecker$monitorBaiduCarouselGenProgress$1) p24).label = (v4_2 - -2147483648);
            }
        }
        try {
            Object[] v0_1;
            int v15_0;
            int v2_14;
            int v13_0;
            Object[] v0_6;
            int v13_2;
            Object[] v1_1;
            int v7_6;
            int v11_6;
            String v17_0;
            Object[] v1_5;
            Object[] v0_14;
            int v7_8;
            int v12_1;
            int v14_1;
            int v5_0;
            int v14_2;
            int v18;
            int v5_1;
            int v12_3;
            int v2_4 = v3_1.result;
            Object v4_1 = kotlin.coroutines.intrinsics.a.e();
            int v6_0 = 3;
            int v7_1 = "数字人脚本生成中...";
            int v8_4 = 2;
            int v10_2 = 0;
            switch (v3_1.label) {
                case 0:
                    kotlin.e.b(v2_4);
                    int v2_16 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.c(), "数字人脚本生成中...");
                    v3_1.L$0 = this;
                    v3_1.L$1 = p20;
                    v12_3 = p22;
                    v3_1.L$2 = p22;
                    v3_1.L$3 = p23;
                    v3_1.I$0 = p21;
                    v3_1.I$1 = 0;
                    v3_1.label = 1;
                    if (p23.emit(v2_16, v3_1) != v4_1) {
                        v5_0 = p23;
                        v1_1 = p21;
                        v13_0 = p20;
                        v14_1 = this;
                        v0_1 = 0;
                        if (v0_1 >= 180) {
                            int v2_2 = new Object[v10_2];
                            timber.log.Timber.a.r("百度数字人轮播：脚本生成等待超时（30 分钟）", v2_2);
                            Object[] v0_3 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v14_1.c(), "数字人脚本生成超时", 0, 4, 0);
                            v3_1.L$0 = 0;
                            v3_1.L$1 = 0;
                            v3_1.L$2 = 0;
                            v3_1.L$3 = 0;
                            v3_1.label = 6;
                            if (v5_0.emit(v0_3, v3_1) != v4_1) {
                                v17_0 = 0;
                                return d4.a.a(v17_0);
                            } else {
                            }
                        } else {
                            v3_1.L$0 = v14_1;
                            v3_1.L$1 = v13_0;
                            v3_1.L$2 = v12_3;
                            v3_1.L$3 = v5_0;
                            v3_1.I$0 = v1_1;
                            v3_1.I$1 = v0_1;
                            v3_1.label = v8_4;
                            if (kotlinx.coroutines.DelayKt.b(10000, v3_1) != v4_1) {
                                v15_0 = v14_1;
                                v14_2 = v13_0;
                                v13_2 = v12_3;
                                v12_1 = v5_0;
                                v5_1 = v1_1;
                                v1_5 = v0_1;
                                int v8_1 = ((long) v5_1);
                                v3_1.L$0 = v15_0;
                                v3_1.L$1 = v14_2;
                                v3_1.L$2 = v13_2;
                                v3_1.L$3 = v12_1;
                                v3_1.I$0 = v5_1;
                                v3_1.I$1 = v1_5;
                                v3_1.label = v6_0;
                                v0_6 = v14_2.d(v8_1, v3_1);
                                if (v0_6 != v4_1) {
                                    Object[] v0_7 = ((com.yunke.home.model.response.HBScriptInfo) v0_6);
                                    if (v0_7 != null) {
                                        int v8_3;
                                        int v2_6 = v0_7.getCarousel();
                                        if (v2_6 == 0) {
                                            v8_3 = 0;
                                        } else {
                                            v8_3 = v2_6.getState();
                                        }
                                        int v11_3;
                                        Object[] v0_10 = v0_7.getExternal_room_info().getRoom_id();
                                        int v2_9 = com.yunke.home.model.response.CarouselGenPolicy.INSTANCE.resolve(v8_3, v0_10);
                                        int v9_2 = timber.log.Timber.a;
                                        if (v8_3 == 0) {
                                            v11_3 = 0;
                                        } else {
                                            v11_3 = v8_3.getTask_status();
                                        }
                                        int v6_1;
                                        if (v8_3 == 0) {
                                            v6_1 = 0;
                                        } else {
                                            v6_1 = v8_3.getGen_status();
                                        }
                                        int v10_1;
                                        if (v8_3 == 0) {
                                            v10_1 = 0;
                                        } else {
                                            v10_1 = v8_3.getGen_progress();
                                        }
                                        v18 = v7_1;
                                        int v7_3 = new StringBuilder();
                                        int v21_1 = v8_3;
                                        v7_3.append("百度数字人轮播：taskStatus=");
                                        v7_3.append(v11_3);
                                        v7_3.append(", genStatus=");
                                        v7_3.append(v6_1);
                                        v7_3.append(", genProgress=");
                                        v7_3.append(v10_1);
                                        v7_3.append(", roomId=");
                                        v7_3.append(v0_10);
                                        v7_3.append(", phase=");
                                        v7_3.append(v2_9);
                                        v7_3.append(", retry=");
                                        v7_3.append(v1_5);
                                        int v8_7 = new Object[0];
                                        v9_2.a(v7_3.toString(), v8_7);
                                        int v6_8 = com.yunke.home.data.checker.NewVideoChecker$a.c[v2_9.ordinal()];
                                        if (v6_8 == 1) {
                                            Object[] v0_11 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v15_0.c(), "数字人合成失败: 脚本生成失败", 0, 4, 0);
                                            v3_1.L$0 = 0;
                                            v3_1.L$1 = 0;
                                            v3_1.L$2 = 0;
                                            v3_1.L$3 = 0;
                                            v3_1.label = 4;
                                            if (v12_1.emit(v0_11, v3_1) != v4_1) {
                                                v7_6 = 0;
                                                return d4.a.a(v7_6);
                                            } else {
                                            }
                                        } else {
                                            if (v6_8 == 2) {
                                                if (v0_10 != null) {
                                                    v13_2.setRoomId(v0_10);
                                                }
                                                Object[] v1_9 = new StringBuilder();
                                                v1_9.append("百度数字人轮播：脚本生成结束，进入合流，roomId=");
                                                v1_9.append(v0_10);
                                                Object[] v1_10 = new Object[0];
                                                v9_2.a(v1_9.toString(), v1_10);
                                                return d4.a.a(1);
                                            } else {
                                                v7_8 = 3;
                                                if (v6_8 == 3) {
                                                    Object[] v0_17;
                                                    if (v21_1 == 0) {
                                                        v0_17 = 0;
                                                    } else {
                                                        v0_17 = v21_1.getGen_progress();
                                                    }
                                                    if (v0_17 == null) {
                                                        v0_17 = "";
                                                    }
                                                    Object[] v0_18;
                                                    if (v21_1 == 0) {
                                                        v2_14 = 2;
                                                        if (v0_17.length() != 0) {
                                                            int v6_14 = new StringBuilder();
                                                            v6_14.append("数字人脚本生成中 ");
                                                            v6_14.append(v0_17);
                                                            v0_18 = v6_14.toString();
                                                        } else {
                                                            v0_18 = v18;
                                                        }
                                                    } else {
                                                        int v6_10 = v21_1.getTask_status();
                                                        if (v6_10 != 0) {
                                                            v2_14 = 2;
                                                            if (v6_10.intValue() != 2) {
                                                            } else {
                                                                v0_18 = "数字人脚本生成完成，准备合成...";
                                                            }
                                                        }
                                                    }
                                                    Object[] v0_19 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v15_0.c(), v0_18);
                                                    v3_1.L$0 = v15_0;
                                                    v3_1.L$1 = v14_2;
                                                    v3_1.L$2 = v13_2;
                                                    v3_1.L$3 = v12_1;
                                                    v3_1.I$0 = v5_1;
                                                    v3_1.I$1 = v1_5;
                                                    v3_1.label = 5;
                                                    if (v12_1.emit(v0_19, v3_1) != v4_1) {
                                                        v0_14 = v1_5;
                                                        v1_1 = v5_1;
                                                        v5_0 = v12_1;
                                                        v12_3 = v13_2;
                                                        v13_0 = v14_2;
                                                        v14_1 = v15_0;
                                                        v11_6 = 1;
                                                        v0_1 = (v0_14 + v11_6);
                                                        v8_4 = v2_14;
                                                        v6_0 = v7_8;
                                                        v7_1 = v18;
                                                        v10_2 = 0;
                                                    } else {
                                                    }
                                                } else {
                                                    v0_1 = v1_5;
                                                    v1_1 = v5_1;
                                                    v5_0 = v12_1;
                                                    v12_3 = v13_2;
                                                    v13_0 = v14_2;
                                                    v14_1 = v15_0;
                                                    v2_14 = 2;
                                                }
                                            }
                                        }
                                    } else {
                                        v0_1 = (v1_5 + 1);
                                        v1_1 = v5_1;
                                        v5_0 = v12_1;
                                        v12_3 = v13_2;
                                        v13_0 = v14_2;
                                        v14_1 = v15_0;
                                        v8_4 = 2;
                                    }
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                case 1:
                    v0_1 = v3_1.I$1;
                    v1_1 = v3_1.I$0;
                    v5_0 = ((kotlinx.coroutines.flow.d) v3_1.L$3);
                    v12_3 = ((com.yunke.api.studio.model.DigitalPersonComponent) v3_1.L$2);
                    v13_0 = ((com.yunke.home.data.HBXDataRepository) v3_1.L$1);
                    v14_1 = ((com.yunke.home.data.checker.NewVideoChecker) v3_1.L$0);
                    kotlin.e.b(v2_4);
                    break;
                case 2:
                    v0_1 = v3_1.I$1;
                    v1_1 = v3_1.I$0;
                    v5_0 = ((kotlinx.coroutines.flow.d) v3_1.L$3);
                    int v12_6 = ((com.yunke.api.studio.model.DigitalPersonComponent) v3_1.L$2);
                    int v13_6 = ((com.yunke.home.data.HBXDataRepository) v3_1.L$1);
                    int v14_6 = ((com.yunke.home.data.checker.NewVideoChecker) v3_1.L$0);
                    kotlin.e.b(v2_4);
                    v15_0 = v14_6;
                    v14_2 = v13_6;
                    v13_2 = v12_6;
                    break;
                case 3:
                    v1_5 = v3_1.I$1;
                    v5_1 = v3_1.I$0;
                    v12_1 = ((kotlinx.coroutines.flow.d) v3_1.L$3);
                    v13_2 = ((com.yunke.api.studio.model.DigitalPersonComponent) v3_1.L$2);
                    v14_2 = ((com.yunke.home.data.HBXDataRepository) v3_1.L$1);
                    v15_0 = ((com.yunke.home.data.checker.NewVideoChecker) v3_1.L$0);
                    kotlin.e.b(v2_4);
                    v0_6 = v2_4;
                    break;
                case 4:
                    kotlin.e.b(v2_4);
                    v7_6 = 0;
                    return d4.a.a(v7_6);
                case 5:
                    v0_14 = v3_1.I$1;
                    v1_1 = v3_1.I$0;
                    v5_0 = ((kotlinx.coroutines.flow.d) v3_1.L$3);
                    v12_3 = ((com.yunke.api.studio.model.DigitalPersonComponent) v3_1.L$2);
                    v13_0 = ((com.yunke.home.data.HBXDataRepository) v3_1.L$1);
                    v14_1 = ((com.yunke.home.data.checker.NewVideoChecker) v3_1.L$0);
                    kotlin.e.b(v2_4);
                    v18 = "数字人脚本生成中...";
                    v2_14 = 2;
                    v11_6 = 1;
                    v7_8 = 3;
                    break;
                case 6:
                    kotlin.e.b(v2_4);
                    v17_0 = 0;
                    return d4.a.a(v17_0);
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object[] v0_8) {
            int v2_5 = new Object[v10_2];
            timber.log.Timber.a.t(v0_8, "百度数字人轮播：脚本生成状态查询失败", v2_5);
            v0_7 = 0;
        }
        return v4_1;
    }

    public final Object r(com.yunke.home.data.HBXDataRepository p11, int p12, kotlin.coroutines.c p13)
    {
        com.yunke.home.data.checker.NewVideoChecker$monitorBaiduDigitalPersonMergeProgress$1 v0_2;
        if (!(p13 instanceof com.yunke.home.data.checker.NewVideoChecker$monitorBaiduDigitalPersonMergeProgress$1)) {
            v0_2 = new com.yunke.home.data.checker.NewVideoChecker$monitorBaiduDigitalPersonMergeProgress$1(this, p13);
        } else {
            v0_2 = ((com.yunke.home.data.checker.NewVideoChecker$monitorBaiduDigitalPersonMergeProgress$1) p13);
            int v1_4 = ((com.yunke.home.data.checker.NewVideoChecker$monitorBaiduDigitalPersonMergeProgress$1) p13).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.NewVideoChecker$monitorBaiduDigitalPersonMergeProgress$1) p13).label = (v1_4 - -2147483648);
            }
        }
        com.yunke.home.model.response.MergeWaitPhase v10_6;
        int v1_1;
        int v1_2;
        String v5_4;
        Object[] v11_3;
        String v12_2;
        com.yunke.home.model.response.MergeWaitPhase v10_8 = v0_2.result;
        Object v13_1 = kotlin.coroutines.intrinsics.a.e();
        int v1_3 = v0_2.label;
        try {
            if (v1_3 == 0) {
                kotlin.e.b(v10_8);
                v10_6 = 60;
                v1_1 = 0;
                if (v1_1 >= v10_6) {
                    String v12_1 = new Object[0];
                    timber.log.Timber.a.a("百度数字人合成超时", v12_1);
                    return com.yunke.home.model.response.MergeWaitPhase.FAILED;
                } else {
                    String v5_1 = kotlin.time.c.s(5000, kotlin.time.DurationUnit.MILLISECONDS);
                    v0_2.L$0 = p11;
                    v0_2.I$0 = p12;
                    v0_2.I$1 = v1_1;
                    v0_2.I$2 = v10_6;
                    v0_2.label = 1;
                    if (kotlinx.coroutines.DelayKt.c(v5_1, v0_2) != v13_1) {
                        v1_2 = p12;
                        v12_2 = v1_1;
                        v5_4 = p11;
                        v11_3 = v10_6;
                        timber.log.Timber$a v6_2 = ((long) v1_2);
                        v0_2.L$0 = v5_4;
                        v0_2.I$0 = v1_2;
                        v0_2.I$1 = v12_2;
                        v0_2.I$2 = v11_3;
                        v0_2.label = 2;
                        v10_8 = v5_4.d(v6_2, v0_2);
                        if (v10_8 == v13_1) {
                        }
                    }
                }
            } else {
                if (v1_3 == 1) {
                    v11_3 = v0_2.I$2;
                    v12_2 = v0_2.I$1;
                    v1_2 = v0_2.I$0;
                    v5_4 = ((com.yunke.home.data.HBXDataRepository) v0_2.L$0);
                    kotlin.e.b(v10_8);
                } else {
                    if (v1_3 != 2) {
                        com.yunke.home.model.response.MergeWaitPhase v10_12 = new IllegalStateException;
                        v10_12("call to \'resume\' before \'invoke\' with coroutine");
                        throw v10_12;
                    } else {
                        v11_3 = v0_2.I$2;
                        v12_2 = v0_2.I$1;
                        v1_2 = v0_2.I$0;
                        v5_4 = ((com.yunke.home.data.HBXDataRepository) v0_2.L$0);
                        kotlin.e.b(v10_8);
                        v1_1 = v12_2;
                        p12 = v1_2;
                        try {
                            com.yunke.home.model.response.MergeWaitPhase v10_13 = ((com.yunke.home.model.response.HBScriptInfo) v10_8);
                        } catch (com.yunke.home.model.response.MergeWaitPhase v10_10) {
                            v1_2 = p12;
                            v12_2 = v1_1;
                            int[] v8_0 = new Object[0];
                            timber.log.Timber.a.t(v10_10, "百度数字人合成状态error", v8_0);
                            p12 = v1_2;
                            v1_1 = (v12_2 + 1);
                            v10_6 = v11_3;
                            p11 = v5_4;
                        }
                        if (v10_13 != null) {
                            com.yunke.home.model.response.MergeWaitPhase v10_15 = v10_13.getExternal_room_info().getPush_status();
                            timber.log.Timber$a v6_4 = timber.log.Timber.a;
                            Object[] v7_4 = new StringBuilder();
                            v7_4.append("百度数字人合成状态: ");
                            v7_4.append(v10_15);
                            int[] v8_2 = new Object[0];
                            v6_4.a(v7_4.toString(), v8_2);
                            Object[] v7_9 = com.yunke.home.data.checker.NewVideoChecker$a.a[com.yunke.home.model.response.DigitalPersonPrepPolicy.INSTANCE.resolveMergeWait(v10_15).ordinal()];
                            if (v7_9 == 1) {
                                Object[] v11_6 = new StringBuilder();
                                v11_6.append("百度数字人已在推流（");
                                v11_6.append(v10_15);
                                v11_6.append("），跳过推流");
                                Object[] v11_7 = new Object[0];
                                v6_4.a(v11_6.toString(), v11_7);
                                return com.yunke.home.model.response.MergeWaitPhase.ALREADY_PUSHING;
                            } else {
                                if (v7_9 == 2) {
                                    Object[] v11_9 = new StringBuilder();
                                    v11_9.append("百度数字人合成失败：");
                                    v11_9.append(v10_15);
                                    Object[] v11_10 = new Object[0];
                                    v6_4.r(v11_9.toString(), v11_10);
                                    return com.yunke.home.model.response.MergeWaitPhase.FAILED;
                                } else {
                                    if (v7_9 == 3) {
                                        v1_1++;
                                        Object[] v7_0 = new Object[0];
                                        v6_4.a("百度数字人合成中...", v7_0);
                                    } else {
                                        if (v7_9 == 4) {
                                            Object[] v11_1 = new Object[0];
                                            v6_4.a("百度数字人合成成功", v11_1);
                                            return com.yunke.home.model.response.MergeWaitPhase.READY_TO_PUSH;
                                        }
                                    }
                                }
                            }
                        } else {
                            Object[] v7_1 = new Object[0];
                            timber.log.Timber.a.a("百度数字人合成状态: scriptInfo = null", v7_1);
                            v1_1++;
                        }
                    }
                }
            }
        } catch (com.yunke.home.model.response.MergeWaitPhase v10_10) {
        }
        return v13_1;
    }

    public final Object s(com.yunke.api.live.model.LiveInfo p24, com.yunke.api.studio.model.DigitalPersonComponent p25, kotlinx.coroutines.flow.d p26, kotlin.coroutines.c p27)
    {
        String v3_1;
        int v1_0 = this;
        String v2_0 = p26;
        if (!(p27 instanceof com.yunke.home.data.checker.NewVideoChecker$processBaiduDigitalPerson$1)) {
            v3_1 = new com.yunke.home.data.checker.NewVideoChecker$processBaiduDigitalPerson$1(this, p27);
        } else {
            v3_1 = ((com.yunke.home.data.checker.NewVideoChecker$processBaiduDigitalPerson$1) p27);
            Object[] v4_16 = ((com.yunke.home.data.checker.NewVideoChecker$processBaiduDigitalPerson$1) p27).label;
            if ((v4_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.NewVideoChecker$processBaiduDigitalPerson$1) p27).label = (v4_16 - -2147483648);
            }
        }
        int v7_1 = v3_1;
        Object[] v4_1;
        Object[] v4_10;
        int v1_14;
        String v0_0;
        String v2_1;
        Object[] v4_9;
        int v1_1;
        Object[] v14_0;
        String v2_11;
        String v3_4;
        String v6_1;
        String v15_0;
        Object[] v5_8;
        String v6_4;
        Object[] v5_9;
        String v6_7;
        int v1_13;
        Object[] v5_1;
        int v7_0;
        Object[] v4_5;
        String v9_0;
        Object[] v8_7;
        String v2_12;
        String v15_2;
        Object[] v8_1;
        int v1_9;
        String v0_2 = v7_1.result;
        String v3_2 = kotlin.coroutines.intrinsics.a.e();
        switch (v7_1.label) {
            case 0:
                kotlin.e.b(v0_2);
                v4_5 = p25.getScriptId();
                if (v4_5 != null) {
                    v6_4 = new com.yunke.home.data.HBXDataRepository();
                    Object[] v8_4 = ((long) v4_5);
                    try {
                        v7_1.L$0 = this;
                        v14_0 = p24;
                        try {
                            v7_1.L$1 = p24;
                            v15_0 = p25;
                            try {
                                v7_1.L$2 = p25;
                                v7_1.L$3 = p26;
                                v7_1.L$4 = v6_4;
                                v7_1.I$0 = v4_5;
                                v7_1.label = 2;
                                v0_2 = v6_4.d(v8_4, v7_1);
                            } catch (String v0_1) {
                                int v13_0 = new Object[0];
                                timber.log.Timber.a.t(v0_1, "百度数字人：查询剧本现状失败，按未开启处理", v13_0);
                                Object[] v4_6 = v1_0;
                                int v1_3 = v6_4;
                                String v6_6 = v4_5;
                                String v0_3 = 0;
                                v8_7 = v2_0;
                                String v2_5;
                                if (v0_3 == null) {
                                    v2_5 = 0;
                                } else {
                                    String v2_4 = v0_3.getExternal_room_info();
                                    if (v2_4 == null) {
                                    } else {
                                        v2_5 = v2_4.getRoom_id();
                                    }
                                }
                                String v0_6;
                                if (v0_3 == null) {
                                    v0_6 = -1;
                                } else {
                                    String v0_5 = v0_3.getExternal_room_info();
                                    if (v0_5 == null) {
                                    } else {
                                        v0_6 = v0_5.getPush_status();
                                    }
                                }
                                int v7_2;
                                Object[] v5_3;
                                String v9_9 = com.yunke.home.data.checker.NewVideoChecker$a.b[com.yunke.home.model.response.DigitalPersonPrepPolicy.INSTANCE.resolveExistingRoom(v2_5, v0_6).ordinal()];
                                if (v9_9 == 1) {
                                    v5_3 = v1_3;
                                    v9_0 = v7_1;
                                    v7_2 = v15_0;
                                    v7_2.setRoomId(v2_5);
                                    int v1_5 = new StringBuilder();
                                    v1_5.append("百度数字人：房间已就绪（待直播），复用 roomId=");
                                    v1_5.append(v2_5);
                                    v1_5.append("，直接推流");
                                    String v2_7 = new Object[0];
                                    timber.log.Timber.a.a(v1_5.toString(), v2_7);
                                } else {
                                    if (v9_9 == 2) {
                                        Object[] v5_4 = v1_3;
                                        v9_0 = v7_1;
                                        int v7_3 = v15_0;
                                        v7_3.setRoomId(v2_5);
                                        StringBuilder v10_3 = new StringBuilder();
                                        v10_3.append("百度数字人：房间已在推流（pushStatus=");
                                        v10_3.append(v0_6);
                                        v10_3.append("），复用 roomId=");
                                        v10_3.append(v2_5);
                                        String v2_8 = new Object[0];
                                        timber.log.Timber.a.a(v10_3.toString(), v2_8);
                                        String v0_12 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v4_6.c(), "数字人推流中...");
                                        v9_0.L$0 = v4_6;
                                        v9_0.L$1 = v14_0;
                                        v9_0.L$2 = v7_3;
                                        v9_0.L$3 = v8_7;
                                        v9_0.L$4 = v5_4;
                                        v9_0.I$0 = v6_6;
                                        v9_0.I$1 = 0;
                                        v9_0.label = 3;
                                        if (v8_7.emit(v0_12, v9_0) != v3_2) {
                                            v0_0 = v4_6;
                                            v4_1 = v5_4;
                                            v2_1 = v6_6;
                                            v6_1 = v7_3;
                                            v5_1 = v8_7;
                                            v1_1 = 0;
                                            v8_1 = v14_0;
                                            v7_0 = v0_0;
                                            v15_2 = v6_1;
                                            v14_0 = v8_1;
                                            v8_7 = v5_1;
                                            if (v1_1 == 0) {
                                                v6_7 = v7_0;
                                                v2_12 = v8_7;
                                                String v0_31 = v15_2.getRoomId();
                                                if (v0_31 != null) {
                                                    int v7_6 = new Object[0];
                                                    timber.log.Timber.a.a("百度数字人：获取推流地址", v7_6);
                                                    try {
                                                        v9_0.L$0 = v6_7;
                                                        v9_0.L$1 = v14_0;
                                                        v9_0.L$2 = v15_2;
                                                        v9_0.L$3 = v2_12;
                                                        v9_0.L$4 = 0;
                                                        v9_0.I$0 = v0_31;
                                                        v9_0.label = 9;
                                                        int v1_21 = v4_1.f(v0_31, v9_0);
                                                    } catch (String v0_38) {
                                                        timber.log.Timber.a.s(v0_38);
                                                        String v0_41 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v6_7.c(), "获取推流地址失败", 0, 4, 0);
                                                        v9_0.L$0 = 0;
                                                        v9_0.L$1 = 0;
                                                        v9_0.L$2 = 0;
                                                        v9_0.L$3 = 0;
                                                        v9_0.L$4 = 0;
                                                        v9_0.label = 10;
                                                        if (v2_12.emit(v0_41, v9_0) != v3_2) {
                                                            return d4.a.a(0);
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    }
                                                    if (v1_21 != v3_2) {
                                                        v1_9 = v0_31;
                                                        v0_2 = v1_21;
                                                        v4_9 = v14_0;
                                                        String v0_32 = ((com.yunke.home.model.response.DigitalStreamInfoData) v0_2);
                                                        Object[] v5_13 = v0_32.getPull_url();
                                                        if ((v5_13 != null) && (v5_13.length() != 0)) {
                                                            Object[] v8_9 = new Object[0];
                                                            timber.log.Timber.a.a("百度数字人：替换信息", v8_9);
                                                            Object[] v5_17 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v6_7.c(), "数字人推流成功");
                                                            v9_0.L$0 = v4_9;
                                                            v9_0.L$1 = v15_2;
                                                            v9_0.L$2 = v0_32;
                                                            v9_0.L$3 = 0;
                                                            v9_0.I$0 = v1_9;
                                                            v9_0.label = 12;
                                                            if (v2_12.emit(v5_17, v9_0) != v3_2) {
                                                                v2_11 = v0_32;
                                                                v3_4 = v15_2;
                                                                v3_4.setUrl(v2_11.getPull_url());
                                                                v4_9.setHumanRoomId(String.valueOf(v1_9));
                                                                v4_9.setComponentsContent(v4_9.syncComponentsToContent());
                                                                return d4.a.a(1);
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        } else {
                                                            String v0_37 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v6_7.c(), "获取推流地址失败", 0, 4, 0);
                                                            v9_0.L$0 = 0;
                                                            v9_0.L$1 = 0;
                                                            v9_0.L$2 = 0;
                                                            v9_0.L$3 = 0;
                                                            v9_0.label = 11;
                                                            if (v2_12.emit(v0_37, v9_0) != v3_2) {
                                                                return d4.a.a(0);
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } else {
                                                    String v0_44 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v6_7.c(), "数字人推流失败", 0, 4, 0);
                                                    v9_0.L$0 = 0;
                                                    v9_0.L$1 = 0;
                                                    v9_0.L$2 = 0;
                                                    v9_0.L$3 = 0;
                                                    v9_0.L$4 = 0;
                                                    v9_0.label = 8;
                                                    if (v2_12.emit(v0_44, v9_0) != v3_2) {
                                                        return d4.a.a(0);
                                                    } else {
                                                        return v3_2;
                                                    }
                                                }
                                            } else {
                                                Object[] v5_6 = new Object[0];
                                                timber.log.Timber.a.a("百度数字人：开始推流", v5_6);
                                                String v0_21 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v7_0.c(), "数字人开始推流");
                                                v9_0.L$0 = v7_0;
                                                v9_0.L$1 = v14_0;
                                                v9_0.L$2 = v15_2;
                                                v9_0.L$3 = v8_7;
                                                v9_0.L$4 = v4_1;
                                                v9_0.I$0 = v2_1;
                                                v9_0.label = 5;
                                                if (v8_7.emit(v0_21, v9_0) != v3_2) {
                                                    v5_8 = v2_1;
                                                    v1_13 = v7_0;
                                                    v2_12 = v8_7;
                                                    try {
                                                        v9_0.L$0 = v1_13;
                                                        v9_0.L$1 = v14_0;
                                                        v9_0.L$2 = v15_2;
                                                        v9_0.L$3 = v2_12;
                                                        v9_0.L$4 = v4_1;
                                                        v9_0.label = 6;
                                                        int v7_5 = v9_0;
                                                        v9_0 = 0;
                                                        try {
                                                            v0_2 = com.yunke.home.data.HBXDataRepository.i(v4_1, v5_8, 0, v7_5, 2, 0);
                                                            v9_0 = v7_5;
                                                        } catch (String v0_24) {
                                                            v9_0 = v7_5;
                                                            v6_7 = v1_13;
                                                            timber.log.Timber.a.s(v0_24);
                                                            String v0_27 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v6_7.c(), "数字人推流失败", 0, 4, 0);
                                                            v9_0.L$0 = 0;
                                                            v9_0.L$1 = 0;
                                                            v9_0.L$2 = 0;
                                                            v9_0.L$3 = 0;
                                                            v9_0.L$4 = 0;
                                                            v9_0.label = 7;
                                                            if (v2_12.emit(v0_27, v9_0) != v3_2) {
                                                                return d4.a.a(0);
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        }
                                                        if (v0_2 != v3_2) {
                                                            v6_7 = v1_13;
                                                            v1_14 = v4_1;
                                                            v5_9 = v14_0;
                                                            v4_10 = v15_2;
                                                            try {
                                                                String v0_30;
                                                                String v0_26 = ((com.yunke.home.model.response.HBRoomManageResponse) v0_2).getRoom_id();
                                                            } catch (String v0_24) {
                                                            }
                                                            if (v0_26 == null) {
                                                                v0_30 = v4_10.getRoomId();
                                                            } else {
                                                                v0_30 = v0_26.intValue();
                                                            }
                                                            v4_10.setRoomId(v0_30);
                                                            v15_2 = v4_10;
                                                            v14_0 = v5_9;
                                                            v4_1 = v1_14;
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    } catch (String v0_24) {
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v9_9 == 3) {
                                            v7_1.L$0 = v4_6;
                                            v7_1.L$1 = v14_0;
                                            v7_1.L$2 = v15_0;
                                            v7_1.L$3 = v8_7;
                                            v7_1.L$4 = v1_3;
                                            v7_1.I$0 = v6_6;
                                            v7_1.I$1 = 1;
                                            v7_1.label = 4;
                                            Object[] v5_5 = v1_3;
                                            v9_0 = v7_1;
                                            int v7_4 = v15_0;
                                            v0_2 = v4_6.u(v5_5, v6_6, v7_4, v8_7, v9_0);
                                            if (v0_2 != v3_2) {
                                                v2_1 = v6_6;
                                                v6_1 = v7_4;
                                                v1_1 = 1;
                                                v7_0 = v4_6;
                                                v4_1 = v5_5;
                                                v5_1 = v8_7;
                                                v8_1 = v14_0;
                                                String v0_17;
                                                String v0_15 = ((com.yunke.home.model.response.MergeWaitPhase) v0_2);
                                                if (v0_15 != null) {
                                                    v0_17 = com.yunke.home.data.checker.NewVideoChecker$a.a[v0_15.ordinal()];
                                                } else {
                                                    v0_17 = -1;
                                                }
                                                if (v0_17 == -1) {
                                                    return d4.a.a(0);
                                                } else {
                                                    if (v0_17 == 1) {
                                                        v15_2 = v6_1;
                                                        v14_0 = v8_1;
                                                        v1_1 = 0;
                                                    }
                                                }
                                            }
                                        } else {
                                            v5_3 = v1_3;
                                            v9_0 = v7_1;
                                            v7_2 = v15_0;
                                        }
                                    }
                                }
                                v2_1 = v6_6;
                                v15_2 = v7_2;
                                v1_1 = 1;
                                v7_0 = v4_6;
                                v4_1 = v5_3;
                            }
                            if (v0_2 != v3_2) {
                                v0_3 = ((com.yunke.home.model.response.HBScriptInfo) v0_2);
                                v4_6 = v1_0;
                                v1_3 = v6_4;
                                v6_6 = v4_5;
                            } else {
                                return v3_2;
                            }
                        } catch (String v0_1) {
                            v15_0 = p25;
                        }
                    } catch (String v0_1) {
                        v14_0 = p24;
                    }
                } else {
                    String v0_47 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.c(), "数字人剧本ID有误", 0, 4, 0);
                    v7_1.label = 1;
                    if (p26.emit(v0_47, v7_1) != v3_2) {
                    } else {
                        return v3_2;
                    }
                }
            case 1:
                kotlin.e.b(v0_2);
                break;
            case 2:
                int v1_2 = v7_1.I$0;
                String v2_3 = ((com.yunke.home.data.HBXDataRepository) v7_1.L$4);
                Object[] v4_3 = ((kotlinx.coroutines.flow.d) v7_1.L$3);
                String v6_3 = ((com.yunke.api.studio.model.DigitalPersonComponent) v7_1.L$2);
                Object[] v8_3 = ((com.yunke.api.live.model.LiveInfo) v7_1.L$1);
                String v9_4 = ((com.yunke.home.data.checker.NewVideoChecker) v7_1.L$0);
                try {
                    kotlin.e.b(v0_2);
                    v15_0 = v6_3;
                    v14_0 = v8_3;
                    v6_4 = v2_3;
                    v2_0 = v4_3;
                    v4_5 = v1_2;
                    v1_0 = v9_4;
                } catch (String v0_1) {
                    v15_0 = v6_4;
                    v14_0 = v8_3;
                    v6_4 = v2_0;
                    v2_0 = v4_5;
                    v4_5 = v1_0;
                    v1_0 = v9_4;
                }
                break;
            case 3:
                v1_1 = v7_1.I$1;
                v2_1 = v7_1.I$0;
                v4_1 = ((com.yunke.home.data.HBXDataRepository) v7_1.L$4);
                v5_1 = ((kotlinx.coroutines.flow.d) v7_1.L$3);
                v6_1 = ((com.yunke.api.studio.model.DigitalPersonComponent) v7_1.L$2);
                v8_1 = ((com.yunke.api.live.model.LiveInfo) v7_1.L$1);
                String v9_2 = ((com.yunke.home.data.checker.NewVideoChecker) v7_1.L$0);
                kotlin.e.b(v0_2);
                v0_0 = v9_2;
                v9_0 = v7_1;
                break;
            case 4:
                v1_1 = v7_1.I$1;
                v2_1 = v7_1.I$0;
                v4_1 = ((com.yunke.home.data.HBXDataRepository) v7_1.L$4);
                v5_1 = ((kotlinx.coroutines.flow.d) v7_1.L$3);
                v6_1 = ((com.yunke.api.studio.model.DigitalPersonComponent) v7_1.L$2);
                v8_1 = ((com.yunke.api.live.model.LiveInfo) v7_1.L$1);
                String v9_12 = ((com.yunke.home.data.checker.NewVideoChecker) v7_1.L$0);
                kotlin.e.b(v0_2);
                v9_0 = v7_1;
                v7_0 = v9_12;
                break;
            case 5:
                int v1_31 = v7_1.I$0;
                String v2_17 = ((com.yunke.home.data.HBXDataRepository) v7_1.L$4);
                Object[] v4_17 = ((kotlinx.coroutines.flow.d) v7_1.L$3);
                Object[] v5_20 = ((com.yunke.api.studio.model.DigitalPersonComponent) v7_1.L$2);
                String v6_15 = ((com.yunke.api.live.model.LiveInfo) v7_1.L$1);
                Object[] v8_11 = ((com.yunke.home.data.checker.NewVideoChecker) v7_1.L$0);
                kotlin.e.b(v0_2);
                v4_1 = v2_17;
                v2_12 = v4_17;
                v15_2 = v5_20;
                v14_0 = v6_15;
                v9_0 = v7_1;
                v5_8 = v1_31;
                v1_13 = v8_11;
                break;
            case 6:
                v1_14 = ((com.yunke.home.data.HBXDataRepository) v7_1.L$4);
                v2_12 = ((kotlinx.coroutines.flow.d) v7_1.L$3);
                v4_10 = ((com.yunke.api.studio.model.DigitalPersonComponent) v7_1.L$2);
                v5_9 = ((com.yunke.api.live.model.LiveInfo) v7_1.L$1);
                v6_7 = ((com.yunke.home.data.checker.NewVideoChecker) v7_1.L$0);
                try {
                    kotlin.e.b(v0_2);
                    v9_0 = v7_1;
                } catch (String v0_24) {
                    v9_0 = v7_1;
                }
                break;
            case 7:
                kotlin.e.b(v0_2);
                return d4.a.a(0);
            case 8:
                kotlin.e.b(v0_2);
                return d4.a.a(0);
            case 9:
                v1_9 = v7_1.I$0;
                v2_12 = ((kotlinx.coroutines.flow.d) v7_1.L$3);
                Object[] v4_12 = ((com.yunke.api.studio.model.DigitalPersonComponent) v7_1.L$2);
                Object[] v5_12 = ((com.yunke.api.live.model.LiveInfo) v7_1.L$1);
                v6_7 = ((com.yunke.home.data.checker.NewVideoChecker) v7_1.L$0);
                try {
                    kotlin.e.b(v0_2);
                    v15_2 = v4_12;
                    v4_9 = v5_12;
                    v9_0 = v7_1;
                } catch (String v0_38) {
                    v9_0 = v7_1;
                }
                break;
            case 10:
                kotlin.e.b(v0_2);
                return d4.a.a(0);
            case 11:
                kotlin.e.b(v0_2);
                return d4.a.a(0);
            case 12:
                v1_9 = v7_1.I$0;
                v2_11 = ((com.yunke.home.model.response.DigitalStreamInfoData) v7_1.L$2);
                v3_4 = ((com.yunke.api.studio.model.DigitalPersonComponent) v7_1.L$1);
                v4_9 = ((com.yunke.api.live.model.LiveInfo) v7_1.L$0);
                kotlin.e.b(v0_2);
                v3_4.setUrl(v2_11.getPull_url());
                v4_9.setHumanRoomId(String.valueOf(v1_9));
                v4_9.setComponentsContent(v4_9.syncComponentsToContent());
                return d4.a.a(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return d4.a.a(0);
    }

    public final Object t(com.yunke.api.live.model.LiveInfo p6, kotlinx.coroutines.flow.d p7, kotlin.coroutines.c p8)
    {
        if (p6.getTaskInfo().isLiveStudio()) {
            if (p6.getTimerTask()) {
                boolean v0_2 = p6.getComponents().iterator();
                do {
                    int v2_1;
                    com.yunke.api.studio.model.DigitalPersonComponent v3_0 = 0;
                    if (!v0_2.hasNext()) {
                        v2_1 = 0;
                        break;
                    } else {
                        v2_1 = v0_2.next();
                    }
                } while(!(((com.yunke.api.studio.model.BaseComponent) v2_1) instanceof com.yunke.api.studio.model.DigitalPersonComponent));
                if ((v2_1 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                    v3_0 = ((com.yunke.api.studio.model.DigitalPersonComponent) v2_1);
                }
                if (v3_0 == null) {
                    return d4.a.a(1);
                } else {
                    return this.s(p6, v3_0, p7, p8);
                }
            } else {
                return d4.a.a(1);
            }
        } else {
            return d4.a.a(1);
        }
    }

    public final Object u(com.yunke.home.data.HBXDataRepository p15, int p16, com.yunke.api.studio.model.DigitalPersonComponent p17, kotlinx.coroutines.flow.d p18, kotlin.coroutines.c p19)
    {
        int v4_1;
        int v3_0 = p16;
        if (!(p19 instanceof com.yunke.home.data.checker.NewVideoChecker$startMergeAndWaitPushable$1)) {
            v4_1 = new com.yunke.home.data.checker.NewVideoChecker$startMergeAndWaitPushable$1(this, p19);
        } else {
            v4_1 = ((com.yunke.home.data.checker.NewVideoChecker$startMergeAndWaitPushable$1) p19);
            Object v5_2 = ((com.yunke.home.data.checker.NewVideoChecker$startMergeAndWaitPushable$1) p19).label;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.checker.NewVideoChecker$startMergeAndWaitPushable$1) p19).label = (v5_2 - -2147483648);
            }
        }
        try {
            com.yunke.home.model.vo.LiveCheckVO$Companion v2_1;
            int v10_1;
            int v1_3;
            int v6_5;
            com.yunke.home.model.vo.LiveCheckVO$Companion v2_0;
            Object v0_1;
            int v10_2;
            int v6_3;
            com.yunke.home.model.vo.LiveCheckVO$Companion v2_3;
            int v1_1;
            int v3_1;
            int v10_4;
            int v3_2;
            Object v0_7 = v4_1.result;
            Object v5_1 = kotlin.coroutines.intrinsics.a.e();
            Object v9 = 0;
            switch (v4_1.label) {
                case 0:
                    kotlin.e.b(v0_7);
                    int v10_3 = new Object[0];
                    timber.log.Timber.a.a("百度数字人：先关闭推流", v10_3);
                    try {
                        v4_1.L$0 = this;
                        v4_1.L$1 = p15;
                        int v6_0 = p17;
                        try {
                            v4_1.L$2 = p17;
                            v10_2 = p18;
                            try {
                                v4_1.L$3 = p18;
                                v4_1.I$0 = p16;
                                v4_1.label = 1;
                            } catch (Object v0_2) {
                                int v1_0 = this;
                                v2_0 = p15;
                                timber.log.Timber.a.s(v0_2);
                                Object v0_6 = v1_0;
                                v1_1 = v3_0;
                                v3_1 = v6_0;
                                v4_1.L$0 = v0_6;
                                v4_1.L$1 = v2_0;
                                v4_1.L$2 = v3_1;
                                v4_1.L$3 = v10_2;
                                v4_1.I$0 = v1_1;
                                v4_1.label = 2;
                                if (kotlinx.coroutines.DelayKt.b(500, v4_1) != v5_1) {
                                    v6_3 = v2_0;
                                    v2_1 = v10_2;
                                    v10_4 = v0_6;
                                    String v12_0 = new Object[0];
                                    timber.log.Timber.a.a("百度数字人：开始合成", v12_0);
                                    Object v0_10 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v10_4.c(), "数字人剧本合成中...");
                                    v4_1.L$0 = v10_4;
                                    v4_1.L$1 = v6_3;
                                    v4_1.L$2 = v3_1;
                                    v4_1.L$3 = v2_1;
                                    v4_1.I$0 = v1_1;
                                    v4_1.label = 3;
                                    if (v2_1.emit(v0_10, v4_1) != v5_1) {
                                        v4_1.L$0 = v10_4;
                                        v4_1.L$1 = v6_3;
                                        v4_1.L$2 = v3_1;
                                        v4_1.L$3 = v2_1;
                                        v4_1.I$0 = v1_1;
                                        v4_1.label = 4;
                                        int v17_1 = v4_1;
                                        try {
                                            v0_7 = com.yunke.home.data.HBXDataRepository.k(v6_3, v1_1, 0, v17_1, 2, 0);
                                        } catch (Object v0_14) {
                                            v4_1 = v17_1;
                                            int v1_8 = v2_1;
                                            v2_1 = v10_4;
                                            timber.log.Timber.a.s(v0_14);
                                            Object v0_43 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v2_1.c(), "数字人合成失败", 0, 4, 0);
                                            v4_1.L$0 = 0;
                                            v4_1.L$1 = 0;
                                            v4_1.L$2 = 0;
                                            v4_1.L$3 = 0;
                                            v4_1.label = 6;
                                            if (v1_8.emit(v0_43, v4_1) != v5_1) {
                                                return 0;
                                            } else {
                                            }
                                        }
                                        if (v0_7 != v5_1) {
                                            Object v0_15 = ((com.yunke.base.model.HttpResult10000) v0_7);
                                            if (v0_15.isSuccess()) {
                                                Object v0_19;
                                                Object v0_18 = ((com.yunke.home.model.response.HBRoomManageResponse) v0_15.getData()).getRoom_id();
                                                if (v0_18 == null) {
                                                    v0_19 = 0;
                                                } else {
                                                    v0_19 = v0_18.intValue();
                                                }
                                                if (v0_19 == null) {
                                                    long v11_7 = ((long) v1_1);
                                                    v4_1.L$0 = v10_4;
                                                    v4_1.L$1 = v6_3;
                                                    v4_1.L$2 = v3_1;
                                                    v4_1.L$3 = v2_1;
                                                    v4_1.I$0 = v1_1;
                                                    v4_1.label = 7;
                                                    v0_7 = v6_3.d(v11_7, v4_1);
                                                    if (v0_7 != v5_1) {
                                                        Object v0_21 = ((com.yunke.home.model.response.HBScriptInfo) v0_7);
                                                        Object v0_23;
                                                        if (v0_21 == null) {
                                                            v0_23 = 0;
                                                        } else {
                                                            v0_23 = v0_21.getCarousel();
                                                        }
                                                        if (com.yunke.home.model.response.CarouselGenPolicy.INSTANCE.isCarouselEnabled(v0_23)) {
                                                            v4_1.L$0 = v10_4;
                                                            v4_1.L$1 = v6_3;
                                                            v4_1.L$2 = v2_1;
                                                            v4_1.L$3 = 0;
                                                            v4_1.I$0 = v1_1;
                                                            v4_1.label = 9;
                                                            int v15_2 = v6_3;
                                                            int v14_2 = v10_4;
                                                            v0_7 = v14_2.q(v15_2, v1_1, v3_1, v2_1, v4_1);
                                                            v6_5 = v14_2;
                                                            v3_2 = v15_2;
                                                            if (v0_7 != v5_1) {
                                                                if (((Boolean) v0_7).booleanValue()) {
                                                                    v10_4 = v6_5;
                                                                    Object v0_32 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(v10_4.c(), "数字人合成中...");
                                                                    v4_1.L$0 = v10_4;
                                                                    v4_1.L$1 = v3_2;
                                                                    v4_1.L$2 = v2_1;
                                                                    v4_1.L$3 = 0;
                                                                    v4_1.I$0 = v1_1;
                                                                    v4_1.label = 10;
                                                                    if (v2_1.emit(v0_32, v4_1) != v5_1) {
                                                                        v4_1.L$0 = v10_4;
                                                                        v4_1.L$1 = v2_1;
                                                                        v4_1.L$2 = 0;
                                                                        v4_1.label = 11;
                                                                        v0_7 = v10_4.r(v3_2, v1_1, v4_1);
                                                                        if (v0_7 != v5_1) {
                                                                            v1_3 = v2_1;
                                                                            v2_3 = v10_4;
                                                                            Object v0_35 = ((com.yunke.home.model.response.MergeWaitPhase) v0_7);
                                                                            if (com.yunke.home.data.checker.NewVideoChecker$a.a[v0_35.ordinal()] != 2) {
                                                                                v9 = v0_35;
                                                                                return v9;
                                                                            } else {
                                                                                Object v0_37 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v2_3.c(), "数字人合成失败", 0, 4, 0);
                                                                                v4_1.L$0 = 0;
                                                                                v4_1.L$1 = 0;
                                                                                v4_1.label = 12;
                                                                                if (v1_3.emit(v0_37, v4_1) != v5_1) {
                                                                                    return v9;
                                                                                } else {
                                                                                }
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            Object v0_29 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v10_4.c(), "数字人合成失败: 未获取到房间ID", 0, 4, 0);
                                                            v4_1.L$0 = 0;
                                                            v4_1.L$1 = 0;
                                                            v4_1.L$2 = 0;
                                                            v4_1.L$3 = 0;
                                                            v4_1.label = 8;
                                                            if (v2_1.emit(v0_29, v4_1) != v5_1) {
                                                                return 0;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    v3_1.setRoomId(v0_19);
                                                    v3_2 = v6_3;
                                                }
                                            } else {
                                                Object v0_40 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v10_4.c(), "数字人合成失败", 0, 4, 0);
                                                v4_1.L$0 = v10_4;
                                                v4_1.L$1 = v2_1;
                                                v4_1.L$2 = 0;
                                                v4_1.L$3 = 0;
                                                v4_1.label = 5;
                                                if (v2_1.emit(v0_40, v4_1) != v5_1) {
                                                    return 0;
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            }
                            if (p15.l(p16, v4_1) != v5_1) {
                                v2_0 = p15;
                                v1_1 = p16;
                                v3_1 = p17;
                                v0_1 = p18;
                                v10_1 = this;
                                v10_2 = v0_1;
                                v0_6 = v10_1;
                            } else {
                            }
                        } catch (Object v0_2) {
                            v10_2 = p18;
                        }
                    } catch (Object v0_2) {
                        v6_0 = p17;
                    }
                case 1:
                    v1_1 = v4_1.I$0;
                    com.yunke.home.model.vo.LiveCheckVO$Companion v2_16 = ((kotlinx.coroutines.flow.d) v4_1.L$3);
                    v3_1 = ((com.yunke.api.studio.model.DigitalPersonComponent) v4_1.L$2);
                    int v6_22 = ((com.yunke.home.data.HBXDataRepository) v4_1.L$1);
                    v10_1 = ((com.yunke.home.data.checker.NewVideoChecker) v4_1.L$0);
                    try {
                        kotlin.e.b(v0_7);
                        v0_1 = v2_16;
                        v2_0 = v6_22;
                    } catch (Object v0_2) {
                        v3_0 = v1_1;
                        v1_0 = v10_1;
                        v10_2 = v2_0;
                        v2_0 = v6_22;
                        v6_0 = v3_1;
                    }
                    break;
                case 2:
                    v1_1 = v4_1.I$0;
                    v2_1 = ((kotlinx.coroutines.flow.d) v4_1.L$3);
                    v3_1 = ((com.yunke.api.studio.model.DigitalPersonComponent) v4_1.L$2);
                    v6_3 = ((com.yunke.home.data.HBXDataRepository) v4_1.L$1);
                    v10_4 = ((com.yunke.home.data.checker.NewVideoChecker) v4_1.L$0);
                    kotlin.e.b(v0_7);
                    break;
                case 3:
                    v1_1 = v4_1.I$0;
                    v2_1 = ((kotlinx.coroutines.flow.d) v4_1.L$3);
                    v3_1 = ((com.yunke.api.studio.model.DigitalPersonComponent) v4_1.L$2);
                    v6_3 = ((com.yunke.home.data.HBXDataRepository) v4_1.L$1);
                    v10_4 = ((com.yunke.home.data.checker.NewVideoChecker) v4_1.L$0);
                    kotlin.e.b(v0_7);
                    break;
                case 4:
                    v1_1 = v4_1.I$0;
                    v2_1 = ((kotlinx.coroutines.flow.d) v4_1.L$3);
                    v3_1 = ((com.yunke.api.studio.model.DigitalPersonComponent) v4_1.L$2);
                    v6_3 = ((com.yunke.home.data.HBXDataRepository) v4_1.L$1);
                    v10_4 = ((com.yunke.home.data.checker.NewVideoChecker) v4_1.L$0);
                    kotlin.e.b(v0_7);
                    break;
                case 5:
                    v1_8 = ((kotlinx.coroutines.flow.d) v4_1.L$1);
                    v2_1 = ((com.yunke.home.data.checker.NewVideoChecker) v4_1.L$0);
                    try {
                        kotlin.e.b(v0_7);
                    } catch (Object v0_14) {
                    }
                    return 0;
                case 6:
                    kotlin.e.b(v0_7);
                    return 0;
                case 7:
                    v1_1 = v4_1.I$0;
                    v2_1 = ((kotlinx.coroutines.flow.d) v4_1.L$3);
                    v3_1 = ((com.yunke.api.studio.model.DigitalPersonComponent) v4_1.L$2);
                    v6_3 = ((com.yunke.home.data.HBXDataRepository) v4_1.L$1);
                    v10_4 = ((com.yunke.home.data.checker.NewVideoChecker) v4_1.L$0);
                    kotlin.e.b(v0_7);
                    break;
                case 8:
                    kotlin.e.b(v0_7);
                    return 0;
                case 9:
                    v1_1 = v4_1.I$0;
                    v2_1 = ((kotlinx.coroutines.flow.d) v4_1.L$2);
                    v3_2 = ((com.yunke.home.data.HBXDataRepository) v4_1.L$1);
                    v6_5 = ((com.yunke.home.data.checker.NewVideoChecker) v4_1.L$0);
                    kotlin.e.b(v0_7);
                    break;
                case 10:
                    v1_1 = v4_1.I$0;
                    v2_1 = ((kotlinx.coroutines.flow.d) v4_1.L$2);
                    v3_2 = ((com.yunke.home.data.HBXDataRepository) v4_1.L$1);
                    int v6_12 = ((com.yunke.home.data.checker.NewVideoChecker) v4_1.L$0);
                    kotlin.e.b(v0_7);
                    v10_4 = v6_12;
                    break;
                case 11:
                    v1_3 = ((kotlinx.coroutines.flow.d) v4_1.L$1);
                    v2_3 = ((com.yunke.home.data.checker.NewVideoChecker) v4_1.L$0);
                    kotlin.e.b(v0_7);
                    break;
                case 12:
                    kotlin.e.b(v0_7);
                    return v9;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v0_14) {
        } catch (Object v0_22) {
            int v8_1 = new Object[0];
            timber.log.Timber.a.t(v0_22, "百度数字人：合流未返回房间ID，查询剧本详情失败", v8_1);
            v0_21 = 0;
        }
        return v5_1;
    }
}
