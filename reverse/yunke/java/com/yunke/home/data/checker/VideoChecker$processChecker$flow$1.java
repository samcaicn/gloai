package com.yunke.home.data.checker;
final class VideoChecker$processChecker$flow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $chooseDigital;
    final synthetic boolean $needDownload;
    final synthetic com.yunke.api.live.model.TaskInfo $taskInfo;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.data.checker.VideoChecker this$0;

    public VideoChecker$processChecker$flow$1(com.yunke.api.live.model.TaskInfo p1, com.yunke.home.data.checker.VideoChecker p2, boolean p3, boolean p4, kotlin.coroutines.c p5)
    {
        this.$taskInfo = p1;
        this.this$0 = p2;
        this.$chooseDigital = p3;
        this.$needDownload = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        com.yunke.home.data.checker.VideoChecker$processChecker$flow$1 v0_1 = new com.yunke.home.data.checker.VideoChecker$processChecker$flow$1(this.$taskInfo, this.this$0, this.$chooseDigital, this.$needDownload, p8);
        v0_1.L$0 = p7;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.VideoChecker$processChecker$flow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlinx.coroutines.flow.d v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        switch (this.label) {
            case 0:
                kotlin.e.b(p11);
                v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                if (!this.$taskInfo.isLiveStudio()) {
                    if (((!this.$taskInfo.isLiveVideo()) && ((!this.$taskInfo.isLiveMix()) && (!this.$taskInfo.isLiveGreen()))) || (this.$taskInfo.hasVideo())) {
                        if (!this.$chooseDigital) {
                            if (this.$needDownload) {
                                Object v11_31 = this.this$0;
                                java.util.List v4_11 = this.$taskInfo;
                                this.L$0 = v1_1;
                                this.label = 8;
                                p11 = com.yunke.home.data.checker.VideoChecker.k(v11_31, v4_11, v1_1, this);
                                if (p11 != v0) {
                                    if (((Boolean) p11).booleanValue()) {
                                        Object v11_10 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播视频准备就绪");
                                        this.L$0 = 0;
                                        this.label = 9;
                                        if (v1_1.emit(v11_10, this) != v0) {
                                            return kotlin.l.a;
                                        } else {
                                            return v0;
                                        }
                                    } else {
                                        return kotlin.l.a;
                                    }
                                } else {
                                    return v0;
                                }
                            } else {
                                java.util.List v4_15;
                                Object v11_34 = this.this$0;
                                java.util.List v4_13 = this.$taskInfo.getLiveVideoLayerConfig();
                                if (v4_13 == null) {
                                    v4_15 = 0;
                                } else {
                                    java.util.List v4_14 = v4_13.getVideoLayerItemInfo();
                                    if (v4_14 == null) {
                                    } else {
                                        v4_15 = v4_14.getVideoInfos();
                                    }
                                }
                                this.L$0 = v1_1;
                                this.label = 4;
                                p11 = com.yunke.home.data.checker.VideoChecker.h(v11_34, v4_15, v1_1, this);
                                if (p11 != v0) {
                                    if (((Boolean) p11).booleanValue()) {
                                        java.util.List v4_19;
                                        Object v11_37 = this.this$0;
                                        java.util.List v4_17 = this.$taskInfo.getLiveMixLayerConfig();
                                        if (v4_17 == null) {
                                            v4_19 = 0;
                                        } else {
                                            java.util.List v4_18 = v4_17.getVideoLayerItemInfo();
                                            if (v4_18 == null) {
                                            } else {
                                                v4_19 = v4_18.getVideoInfos();
                                            }
                                        }
                                        this.L$0 = v1_1;
                                        this.label = 5;
                                        p11 = com.yunke.home.data.checker.VideoChecker.h(v11_37, v4_19, v1_1, this);
                                        if (p11 != v0) {
                                            if (((Boolean) p11).booleanValue()) {
                                                java.util.List v4_3;
                                                Object v11_3 = this.this$0;
                                                java.util.List v4_1 = this.$taskInfo.getLiveGreenLayerConfig();
                                                if (v4_1 == null) {
                                                    v4_3 = 0;
                                                } else {
                                                    java.util.List v4_2 = v4_1.getFrontVideoLayerItemInfo();
                                                    if (v4_2 == null) {
                                                    } else {
                                                        v4_3 = v4_2.getVideoInfos();
                                                    }
                                                }
                                                this.L$0 = v1_1;
                                                this.label = 6;
                                                p11 = com.yunke.home.data.checker.VideoChecker.h(v11_3, v4_3, v1_1, this);
                                                if (p11 != v0) {
                                                    if (((Boolean) p11).booleanValue()) {
                                                        java.util.List v4_7;
                                                        Object v11_6 = this.this$0;
                                                        java.util.List v4_5 = this.$taskInfo.getLiveGreenLayerConfig();
                                                        if (v4_5 == null) {
                                                            v4_7 = 0;
                                                        } else {
                                                            java.util.List v4_6 = v4_5.getBackgroundLayerItemInfo();
                                                            if (v4_6 == null) {
                                                            } else {
                                                                v4_7 = v4_6.getVideoInfos();
                                                            }
                                                        }
                                                        this.L$0 = v1_1;
                                                        this.label = 7;
                                                        p11 = com.yunke.home.data.checker.VideoChecker.h(v11_6, v4_7, v1_1, this);
                                                        if (p11 != v0) {
                                                            if (((Boolean) p11).booleanValue()) {
                                                            } else {
                                                                return kotlin.l.a;
                                                            }
                                                        } else {
                                                            return v0;
                                                        }
                                                    } else {
                                                        return kotlin.l.a;
                                                    }
                                                } else {
                                                    return v0;
                                                }
                                            } else {
                                                return kotlin.l.a;
                                            }
                                        } else {
                                            return v0;
                                        }
                                    } else {
                                        return kotlin.l.a;
                                    }
                                } else {
                                    return v0;
                                }
                            }
                        } else {
                            Object v11_12 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播视频准备就绪");
                            this.label = 3;
                            if (v1_1.emit(v11_12, this) != v0) {
                                return kotlin.l.a;
                            } else {
                                return v0;
                            }
                        }
                    } else {
                        Object v11_14 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "未配置视频，无法开播", 0, 4, 0);
                        this.label = 2;
                        if (v1_1.emit(v11_14, this) != v0) {
                            return kotlin.l.a;
                        } else {
                            return v0;
                        }
                    }
                } else {
                    Object v11_16 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播视频准备就绪");
                    this.label = 1;
                    if (v1_1.emit(v11_16, this) != v0) {
                    } else {
                        return v0;
                    }
                }
            case 1:
                kotlin.e.b(p11);
                break;
            case 2:
                kotlin.e.b(p11);
                return kotlin.l.a;
            case 3:
                kotlin.e.b(p11);
                return kotlin.l.a;
            case 4:
                v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p11);
                break;
            case 5:
                v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p11);
                break;
            case 6:
                v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p11);
                break;
            case 7:
                v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p11);
                break;
            case 8:
                v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p11);
                break;
            case 9:
                kotlin.e.b(p11);
                return kotlin.l.a;
            default:
                Object v10_13 = new IllegalStateException;
                v10_13("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_13;
        }
        return kotlin.l.a;
    }
}
