package com.yunke.rpa.business.scripts.douyin;
final class DyCaptureMoreLiveDataModel$captureMoreLiveData$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.Pair $basicDataPair;
    final synthetic String $currentLiveTaskId;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $goodsDataPair;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $singleDataPair;
    Object L$0;
    int label;

    public DyCaptureMoreLiveDataModel$captureMoreLiveData$2(kotlin.Pair p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$ObjectRef p3, String p4, kotlin.coroutines.c p5)
    {
        this.$basicDataPair = p1;
        this.$singleDataPair = p2;
        this.$goodsDataPair = p3;
        this.$currentLiveTaskId = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$captureMoreLiveData$2(this.$basicDataPair, this.$singleDataPair, this.$goodsDataPair, this.$currentLiveTaskId, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$captureMoreLiveData$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p29)
    {
        java.util.List v13;
        java.util.List v12;
        Object v7 = kotlin.coroutines.intrinsics.a.e();
        Object v0_13 = this.label;
        try {
            if (v0_13 == null) {
                Object v0_6;
                kotlin.e.b(p29);
                Object v0_1 = this.$basicDataPair;
                if (v0_1 == null) {
                    v0_6 = 0;
                } else {
                    v0_6 = ((String) v0_1.getFirst());
                }
                com.yunke.api.live.model.LivePlatform v2_8;
                com.yunke.api.live.model.LivePlatform v2_7 = ((kotlin.Pair) this.$singleDataPair.element);
                if (v2_7 == null) {
                    v2_8 = 0;
                } else {
                    v2_8 = ((String) v2_7.getFirst());
                }
                String v3_11;
                String v3_10 = ((kotlin.Pair) this.$goodsDataPair.element);
                if (v3_10 == null) {
                    v3_11 = 0;
                } else {
                    v3_11 = ((String) v3_10.getFirst());
                }
                v12 = kotlin.collections.o.n(new String[] {v0_6, v2_8, v3_11}));
                Object v0_15 = this.$basicDataPair;
                if (v0_15 == null) {
                    Object v0_25 = ((kotlin.Pair) this.$singleDataPair.element);
                    if (v0_25 == null) {
                        Object v0_34 = ((kotlin.Pair) this.$goodsDataPair.element);
                        if (v0_34 != null) {
                            String v5_5 = ((String) v0_34.getFirst());
                            if (v5_5 != null) {
                                kotlin.l v1_20 = this.$currentLiveTaskId;
                                Object v0_37 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                                this.L$0 = v12;
                                this.label = 3;
                                if (v0_37.j(v1_20, com.yunke.api.live.model.LivePlatform.DY, "others", "直播结束页面-商品数据", v5_5, this) == v7) {
                                    return v7;
                                }
                            }
                        }
                        v13 = v12;
                        Object v0_5 = new org.json.JSONObject();
                        kotlin.l v1_0 = this.$basicDataPair;
                        try {
                            if (v1_0 != null) {
                                kotlin.l v1_2 = ((String) v1_0.getSecond());
                                if (v1_2 != null) {
                                    v0_5.put("basicData", new org.json.JSONObject(v1_2));
                                }
                            }
                        } catch (Exception) {
                        }
                        kotlin.l v1_5 = ((kotlin.Pair) this.$singleDataPair.element);
                        try {
                            if (v1_5 != null) {
                                kotlin.l v1_7 = ((String) v1_5.getSecond());
                                if (v1_7 != null) {
                                    v0_5.put("basicDetailData", new org.json.JSONObject(v1_7));
                                }
                            }
                        } catch (Exception) {
                        }
                        kotlin.l v1_10 = ((kotlin.Pair) this.$goodsDataPair.element);
                        if (v1_10 != null) {
                            kotlin.l v1_12 = ((String) v1_10.getSecond());
                            if (v1_12 != null) {
                                v0_5.put("goodsDetailData", new org.json.JSONObject(v1_12));
                            }
                        }
                        kotlin.l v1_14 = new com.yunke.rpa.data.h();
                        com.yunke.rpa.model.TaskReportRequest v14_2 = new com.yunke.rpa.model.TaskReportRequest(this.$currentLiveTaskId, kotlin.collections.CollectionsKt___CollectionsKt.k0(v13, ",", 0, 0, 0, 0, 0, 62, 0), v0_5.toString(), 0, 0, 0, 0, 0, 0, 0, 0, 2040, 0);
                        this.L$0 = 0;
                        this.label = 4;
                        if (v1_14.d(v14_2, this) == v7) {
                            return v7;
                        }
                    } else {
                        String v5_3 = ((String) v0_25.getFirst());
                        if (v5_3 == null) {
                        } else {
                            kotlin.l v1_19 = this.$currentLiveTaskId;
                            Object v0_28 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                            this.L$0 = v12;
                            this.label = 2;
                            if (v0_28.j(v1_19, com.yunke.api.live.model.LivePlatform.DY, "others", "直播结束页面-单场数据", v5_3, this) != v7) {
                            }
                        }
                    }
                } else {
                    String v5_1 = ((String) v0_15.getFirst());
                    if (v5_1 == null) {
                    } else {
                        com.yunke.api.live.model.LivePlatform v2_10 = this.$currentLiveTaskId;
                        Object v0_19 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                        String v3_13 = v2_10;
                        this.L$0 = v12;
                        this.label = 1;
                        if (v0_19.j(v3_13, com.yunke.api.live.model.LivePlatform.DY, "others", "直播结束页面-基础数据", v5_1, this) != v7) {
                        }
                    }
                }
            } else {
                if (v0_13 == 1) {
                    Object v0_22 = ((java.util.List) this.L$0);
                    kotlin.e.b(p29);
                    v12 = v0_22;
                } else {
                    if (v0_13 == 2) {
                        Object v0_31 = ((java.util.List) this.L$0);
                        kotlin.e.b(p29);
                        v12 = v0_31;
                    } else {
                        if (v0_13 == 3) {
                            Object v0_3 = ((java.util.List) this.L$0);
                            kotlin.e.b(p29);
                            v13 = v0_3;
                        } else {
                            if (v0_13 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.e.b(p29);
                            }
                        }
                    }
                }
            }
        } catch (Object v0_11) {
            timber.log.Timber.a.s(v0_11);
        }
        com.yunke.rpa.business.d.h();
        return kotlin.l.a;
    }
}
