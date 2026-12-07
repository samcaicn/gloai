package com.yunke.home.data.checker;
final class PasterChecker$processChecker$flow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.data.checker.a $request;
    int I$0;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.home.data.checker.PasterChecker this$0;

    public PasterChecker$processChecker$flow$1(com.yunke.home.data.checker.a p1, com.yunke.home.data.checker.PasterChecker p2, kotlin.coroutines.c p3)
    {
        this.$request = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.home.data.checker.PasterChecker$processChecker$flow$1 v0_1 = new com.yunke.home.data.checker.PasterChecker$processChecker$flow$1(this.$request, this.this$0, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.PasterChecker$processChecker$flow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p22)
    {
        java.util.ArrayList v13_23;
        boolean v12_49;
        boolean v12_40;
        String v14_26;
        boolean v12_45;
        java.util.ArrayList v13_20;
        Object[] v11_2;
        Object[] v11_7;
        int v2_1;
        int v2_2;
        Object[] v11_4;
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        int v2_3 = this.label;
        String v6_3 = 3;
        if (v2_3 == 0) {
            kotlin.e.b(p22);
            v2_1 = ((kotlinx.coroutines.flow.d) this.L$0);
            Object[] v11_1 = new java.util.ArrayList();
            boolean v12_42 = this.$request.a().getTaskInfo().getPasterLayerConfigs();
            if (v12_42) {
                boolean v12_43 = v12_42.iterator();
                while (v12_43.hasNext()) {
                    java.util.ArrayList v13_17 = ((com.yunke.api.live.model.LayerConfigScene) v12_43.next()).getList().iterator();
                    while (v13_17.hasNext()) {
                        String v14_24 = ((com.yunke.api.live.model.LayerConfigInfo) v13_17.next()).getFilePath();
                        if (v14_24 != null) {
                            v11_1.add(v14_24);
                        }
                        return kotlin.l.a;
                    }
                }
            }
            boolean v12_54 = this.$request.a().getTaskInfo().getPasterMaterialMap();
            if (v12_54) {
                boolean v12_56 = v12_54.entrySet().iterator();
                while (v12_56.hasNext()) {
                    java.util.ArrayList v13_13 = ((Iterable) ((java.util.Map$Entry) v12_56.next()).getValue()).iterator();
                    while (v13_13.hasNext()) {
                        String v14_20 = ((com.yunke.api.live.model.LayerConfigScene) v13_13.next()).getList().iterator();
                        while (v14_20.hasNext()) {
                            int v15_3 = ((com.yunke.api.live.model.LayerConfigInfo) v14_20.next()).getFilePath();
                            if (v15_3 != 0) {
                                v11_1.add(v15_3);
                            }
                            return kotlin.l.a;
                        }
                    }
                }
            }
            boolean v12_60 = this.$request.a().getTaskInfo().getLiveVideoLayerConfig();
            if (v12_60) {
                boolean v12_61 = v12_60.getPasterLayerItemInfo();
                if (v12_61) {
                    boolean v12_62 = v12_61.getImgPathList();
                    if (v12_62) {
                        d4.a.a(v11_1.addAll(v12_62));
                    }
                }
            }
            boolean v12_67 = this.$request.a().getTaskInfo().getLiveActionLayerConfig();
            if (v12_67) {
                boolean v12_68 = v12_67.getPasterLayerItemInfo();
                if (v12_68) {
                    boolean v12_69 = v12_68.getImgPathList();
                    if (v12_69) {
                        d4.a.a(v11_1.addAll(v12_69));
                    }
                }
            }
            boolean v12_74 = this.$request.a().getTaskInfo().getLiveMixLayerConfig();
            if (v12_74) {
                boolean v12_75 = v12_74.getPasterLayerItemInfo();
                if (v12_75) {
                    boolean v12_76 = v12_75.getImgPathList();
                    if (v12_76) {
                        d4.a.a(v11_1.addAll(v12_76));
                    }
                }
            }
            boolean v12_1 = this.$request.a().getTaskInfo().getLiveGreenLayerConfig();
            if (v12_1) {
                boolean v12_2 = v12_1.getPasterLayerItemInfo();
                if (v12_2) {
                    boolean v12_3 = v12_2.getImgPathList();
                    if (v12_3) {
                        d4.a.a(v11_1.addAll(v12_3));
                    }
                }
            }
            boolean v12_8 = this.$request.a().getTaskInfo().getLiveVideoLayerConfig();
            if (v12_8) {
                boolean v12_9 = v12_8.getPasterLayerItemInfo();
                if (v12_9) {
                    boolean v12_10 = v12_9.getPasterSceneDetails();
                    if (v12_10) {
                        java.util.ArrayList v13_1 = new java.util.ArrayList();
                        boolean v12_11 = v12_10.iterator();
                        while (v12_11.hasNext()) {
                            String v14_15 = ((com.yunke.api.live.model.PasterSceneDetail) v12_11.next()).getUrl();
                            if (v14_15 != null) {
                                v13_1.add(v14_15);
                            }
                        }
                        d4.a.a(v11_1.addAll(v13_1));
                    }
                }
            }
            boolean v12_16 = this.$request.a().getTaskInfo().getLiveActionLayerConfig();
            if (v12_16) {
                boolean v12_17 = v12_16.getPasterLayerItemInfo();
                if (v12_17) {
                    boolean v12_18 = v12_17.getPasterSceneDetails();
                    if (v12_18) {
                        java.util.ArrayList v13_3 = new java.util.ArrayList();
                        boolean v12_19 = v12_18.iterator();
                        while (v12_19.hasNext()) {
                            String v14_12 = ((com.yunke.api.live.model.PasterSceneDetail) v12_19.next()).getUrl();
                            if (v14_12 != null) {
                                v13_3.add(v14_12);
                            }
                        }
                        d4.a.a(v11_1.addAll(v13_3));
                    }
                }
            }
            boolean v12_24 = this.$request.a().getTaskInfo().getLiveMixLayerConfig();
            if (v12_24) {
                boolean v12_25 = v12_24.getPasterLayerItemInfo();
                if (v12_25) {
                    boolean v12_26 = v12_25.getPasterSceneDetails();
                    if (v12_26) {
                        java.util.ArrayList v13_5 = new java.util.ArrayList();
                        boolean v12_27 = v12_26.iterator();
                        while (v12_27.hasNext()) {
                            String v14_9 = ((com.yunke.api.live.model.PasterSceneDetail) v12_27.next()).getUrl();
                            if (v14_9 != null) {
                                v13_5.add(v14_9);
                            }
                        }
                        d4.a.a(v11_1.addAll(v13_5));
                    }
                }
            }
            boolean v12_33 = this.$request.a().getTaskInfo().getLiveGreenLayerConfig();
            if (v12_33) {
                boolean v12_34 = v12_33.getPasterLayerItemInfo();
                if (v12_34) {
                    boolean v12_35 = v12_34.getPasterSceneDetails();
                    if (v12_35) {
                        java.util.ArrayList v13_7 = new java.util.ArrayList();
                        boolean v12_37 = v12_35.iterator();
                        while (v12_37.hasNext()) {
                            String v14_6 = ((com.yunke.api.live.model.PasterSceneDetail) v12_37.next()).getUrl();
                            if (v14_6 != null) {
                                v13_7.add(v14_6);
                            }
                        }
                        d4.a.a(v11_1.addAll(v13_7));
                    }
                }
            }
            java.util.ArrayList v13_8 = new Object[0];
            timber.log.Timber.a.a("贴片下载中", v13_8);
            v12_40 = v11_1.size();
            v11_2 = v11_1.iterator();
            while (v11_2.hasNext()) {
                java.util.ArrayList v13_27 = ((String) v11_2.next());
                if (com.yunke.base.utils.u.a.a(v13_27)) {
                    if (this.this$0.e(v13_27)) {
                        v12_40--;
                        v6_3 = 3;
                    } else {
                        String v14_36 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.this$0.c(), "贴片下载中");
                        this.L$0 = v2_1;
                        this.L$1 = v11_2;
                        this.L$2 = v13_27;
                        this.I$0 = v12_40;
                        this.label = 2;
                        if (v2_1.emit(v14_36, this) != v1_0) {
                            v13_20 = v2_1;
                            v2_2 = v12_40;
                            v12_45 = v11_2;
                            v11_4 = v13_27;
                            this.L$0 = v13_20;
                            this.L$1 = v12_45;
                            this.L$2 = v11_4;
                            this.I$0 = v2_2;
                            this.label = v6_3;
                            v14_26 = com.yunke.home.data.CheckerHelper.a.b(v11_4, this);
                            if (v14_26 != v1_0) {
                                v11_7 = v2_2;
                                v2_1 = v13_20;
                                v13_23 = v12_45;
                                v12_49 = v11_4;
                                if (!((Boolean) v14_26).booleanValue()) {
                                    String v6_0 = new Object[0];
                                    timber.log.Timber.a.a("下载失败", v6_0);
                                    com.yunke.home.model.vo.LiveCheckVO v3_2 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "贴片下载失败", 0, 4, 0);
                                    this.L$0 = 0;
                                    this.L$1 = 0;
                                    this.L$2 = 0;
                                    this.label = 4;
                                    if (v2_1.emit(v3_2, this) != v1_0) {
                                        return kotlin.l.a;
                                    } else {
                                        return v1_0;
                                    }
                                } else {
                                    Object[] v11_9 = (v11_7 - 1);
                                    int v15_6 = new StringBuilder();
                                    v15_6.append("下载成功：");
                                    v15_6.append(v12_49);
                                    boolean v12_53 = new Object[0];
                                    timber.log.Timber.a.a(v15_6.toString(), v12_53);
                                    v12_40 = v11_9;
                                    v11_2 = v13_23;
                                }
                            }
                        }
                    }
                } else {
                    if (w.b.a(new java.io.File(v13_27))) {
                        v12_40--;
                    } else {
                        com.yunke.home.model.vo.LiveCheckVO v3_7 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "贴片获取失败", 0, 4, 0);
                        this.L$0 = 0;
                        this.L$1 = 0;
                        this.L$2 = 0;
                        this.label = 1;
                        if (v2_1.emit(v3_7, this) != v1_0) {
                            return kotlin.l.a;
                        }
                    }
                }
            }
            if (v12_40) {
                com.yunke.home.model.vo.LiveCheckVO v3_4 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "贴片准备就绪");
                this.L$0 = 0;
                this.L$1 = 0;
                this.L$2 = 0;
                this.label = 5;
                if (v2_1.emit(v3_4, this) == v1_0) {
                    return v1_0;
                }
            }
        } else {
            if (v2_3 == 1) {
                kotlin.e.b(p22);
                return kotlin.l.a;
            } else {
                if (v2_3 == 2) {
                    v2_2 = this.I$0;
                    v11_4 = ((String) this.L$2);
                    v12_45 = ((java.util.Iterator) this.L$1);
                    v13_20 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p22);
                } else {
                    if (v2_3 == 3) {
                        int v2_4 = this.I$0;
                        Object[] v11_6 = ((String) this.L$2);
                        boolean v12_47 = ((java.util.Iterator) this.L$1);
                        java.util.ArrayList v13_22 = ((kotlinx.coroutines.flow.d) this.L$0);
                        kotlin.e.b(p22);
                        v11_7 = v2_4;
                        v2_1 = v13_22;
                        v13_23 = v12_47;
                        v12_49 = v11_6;
                        v14_26 = p22;
                    } else {
                        if (v2_3 == 4) {
                            kotlin.e.b(p22);
                            return kotlin.l.a;
                        } else {
                            if (v2_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.e.b(p22);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
