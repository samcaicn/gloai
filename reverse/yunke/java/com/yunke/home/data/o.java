package com.yunke.home.data;
public final class o {

    public o()
    {
        return;
    }

    public final java.util.List a(com.yunke.api.studio.model.NewShopCarRuleVO p6)
    {
        int v5_0 = p6.getComponentId();
        if ((v5_0 != 0) && (v5_0.length() != 0)) {
            StringBuilder v3_1;
            java.util.ArrayList v2_2 = new java.util.ArrayList();
            StringBuilder v3_0 = p6.getProductAudioComponent();
            if (v3_0 == null) {
                v3_1 = 0;
            } else {
                v3_1 = v3_0.getComponentId();
            }
            int v5_3;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1, v5_0)) {
                StringBuilder v3_4;
                StringBuilder v3_3 = p6.getProductComponent1();
                if (v3_3 == null) {
                    v3_4 = 0;
                } else {
                    v3_4 = v3_3.getComponentId();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_4, v5_0)) {
                    StringBuilder v3_7;
                    StringBuilder v3_6 = p6.getProductComponent2();
                    if (v3_6 == null) {
                        v3_7 = 0;
                    } else {
                        v3_7 = v3_6.getComponentId();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_7, v5_0)) {
                        StringBuilder v3_10;
                        StringBuilder v3_9 = p6.getProductComponent3();
                        if (v3_9 == null) {
                            v3_10 = 0;
                        } else {
                            v3_10 = v3_9.getComponentId();
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_10, v5_0)) {
                            StringBuilder v3_13 = new StringBuilder();
                            v3_13.append("buildByMaterialsList: no component matched with componentId=");
                            v3_13.append(v5_0);
                            Object[] v0_2 = new Object[0];
                            timber.log.Timber.a.r(v3_13.toString(), v0_2);
                            v5_3 = 0;
                        } else {
                            v5_3 = p6.getProductComponent3();
                        }
                    } else {
                        v5_3 = p6.getProductComponent2();
                    }
                } else {
                    v5_3 = p6.getProductComponent1();
                }
            } else {
                v5_3 = p6.getProductAudioComponent();
            }
            if (v5_3 != 0) {
                int v5_4 = v5_3.getVo();
                if (v5_4 != 0) {
                    int v5_5 = v5_4.iterator();
                    while (v5_5.hasNext()) {
                        Object[] v0_4;
                        com.yunke.api.rpa.model.ShopCarByMaterial v6_9 = ((com.yunke.api.studio.model.ShopCarProductComponentVO) v5_5.next());
                        Object[] v0_3 = v6_9.getAudio();
                        if (v0_3 == null) {
                            Object[] v0_5 = v6_9.getVideo();
                            if (v0_5 == null) {
                                v0_4 = 0;
                            } else {
                                v0_4 = v0_5.getId();
                            }
                        } else {
                            v0_4 = v0_3.getId();
                            if (v0_4 == null) {
                            }
                        }
                        StringBuilder v3_14;
                        com.yunke.api.rpa.model.ShopCarByMaterial v6_10 = v6_9.index2List();
                        if (v6_10 == null) {
                            v3_14 = 0;
                        } else {
                            v3_14 = new java.util.ArrayList();
                            com.yunke.api.rpa.model.ShopCarByMaterial v6_1 = v6_10.iterator();
                            while (v6_1.hasNext()) {
                                Integer v4_3 = kotlin.text.s.l(((String) v6_1.next()));
                                if (v4_3 != null) {
                                    v3_14.add(v4_3);
                                }
                                if (v2_2.isEmpty()) {
                                    return 0;
                                } else {
                                    return v2_2;
                                }
                            }
                        }
                        if ((v0_4 != null) && ((v3_14 != null) && (!v3_14.isEmpty()))) {
                            v2_2.add(new com.yunke.api.rpa.model.ShopCarByMaterial(v0_4, v3_14));
                        }
                    }
                }
            }
        } else {
            Object[] v0_0 = new Object[0];
            timber.log.Timber.a.r("buildByMaterialsList: componentId is null or empty", v0_0);
            return 0;
        }
    }

    public final com.yunke.api.live.model.TaskInfo b(long p35, com.yunke.api.live.model.LivePlatform p37, com.yunke.api.live.model.LiveType p38, int p39, int p40, int p41, String p42, String p43, com.yunke.api.live.model.RatioType p44)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "ratioType");
        String v3_0 = java.util.Calendar.getInstance();
        v3_0.setTime(new java.util.Date(p35));
        String v7_2 = com.yunke.api.live.model.TaskInfo.Companion;
        String v3_3 = v7_2.getDateFormat().format(v3_0.getTime());
        String v8_3 = v7_2.getDateFormat().format(Long.valueOf((p35 + ((long) (p39 * 1000)))));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "format(...)");
        long v5_0 = System.currentTimeMillis();
        long v9_1 = (1000 * ((long) p39));
        timber.log.Timber$a v0_8 = (((float) kotlin.ranges.a.l(p41, 0, 100)) / 1120403456);
        String v15 = a3.k.d(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
        com.yunke.api.live.model.TaskInfo v4_2 = new com.yunke.api.live.model.TaskInfo(v5_0, v3_3, v8_3, v9_1, p40, Float.valueOf(v0_8), 0, 0, v15, 1, p37, p42, p43, p38, 0, 0, 0, 0, 0, 0, 0, 0, p44, 0, 0, 29343936, 0);
        v4_2.setRenderFormat(com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE.getRequestSizeByLivePlatform(v4_2.getRatioType()));
        String v2_7 = new StringBuilder();
        v2_7.append("taskInfo=");
        v2_7.append(v4_2);
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v2_7.toString(), v1_1);
        return v4_2;
    }

    public final com.yunke.api.rpa.model.ShopCarRule c(com.yunke.api.studio.model.NewShopCarRuleVO p18)
    {
        timber.log.Timber$a v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "newShopCarRuleVO");
        timber.log.Timber$a v0_6 = p18.getByMaterialType();
        if ((v0_6 == null) || (v0_6.intValue() != 0)) {
            if ((v0_6 == null) || (v0_6.intValue() != 1)) {
                if ((v0_6 == null) || (v0_6.intValue() != 2)) {
                    v0_1 = com.yunke.api.rpa.model.MaterialType.BACK;
                } else {
                    v0_1 = com.yunke.api.rpa.model.MaterialType.AUDIO;
                }
            } else {
                v0_1 = com.yunke.api.rpa.model.MaterialType.FRONT;
            }
        } else {
            v0_1 = com.yunke.api.rpa.model.MaterialType.BACK;
        }
        Object[] v3_4 = v0_1;
        timber.log.Timber$a v0_5;
        if (!p18.getByMaterialsOpen()) {
            v0_5 = 0;
        } else {
            v0_5 = this.a(p18);
        }
        java.util.List v4_0;
        if (!p18.getByKeywordOpen()) {
            v4_0 = 0;
        } else {
            java.util.List v4_2 = p18.getByKeywords();
            if ((v4_2 != null) && (!v4_2.isEmpty())) {
                java.util.List v4_4 = p18.getByKeywords();
                if (v4_4 == null) {
                } else {
                    java.util.Iterator v5_7 = new java.util.ArrayList();
                    java.util.List v4_5 = v4_4.iterator();
                    while (v4_5.hasNext()) {
                        long v8_10;
                        com.yunke.api.rpa.model.ShopCarByKeyword v6_5 = ((com.yunke.api.studio.model.ShopCarKeywordVO) v4_5.next());
                        com.yunke.api.studio.model.ShopCarTimeVO v7_6 = v6_5.index2List();
                        if (v7_6 == null) {
                            v8_10 = 0;
                        } else {
                            v8_10 = new java.util.ArrayList();
                            com.yunke.api.studio.model.ShopCarTimeVO v7_7 = v7_6.iterator();
                            while (v7_7.hasNext()) {
                                Object v9_9 = kotlin.text.s.l(((String) v7_7.next()));
                                if (v9_9 != null) {
                                    v8_10.add(v9_9);
                                }
                            }
                        }
                        com.yunke.api.rpa.model.ShopCarByKeyword v6_6 = v6_5.getKeywords();
                        com.yunke.api.studio.model.ShopCarTimeVO v7_9 = new java.util.ArrayList();
                        com.yunke.api.rpa.model.ShopCarByKeyword v6_7 = v6_6.iterator();
                        while (v6_7.hasNext()) {
                            Object v9_6 = v6_7.next();
                            if (!kotlin.text.StringsKt__StringsKt.W(((String) v9_6))) {
                                v7_9.add(v9_6);
                            }
                        }
                        if ((v8_10 == 0) || ((v8_10.isEmpty()) || (v7_9.isEmpty()))) {
                            com.yunke.api.rpa.model.ShopCarByKeyword v6_11 = 0;
                        } else {
                            v6_11 = new com.yunke.api.rpa.model.ShopCarByKeyword(v7_9, v8_10);
                        }
                        if (v6_11 != null) {
                            v5_7.add(v6_11);
                        }
                    }
                    v4_0 = v5_7;
                }
            }
        }
        java.util.Iterator v5_5;
        if (!p18.getByTimeOpen()) {
            v5_5 = 0;
        } else {
            java.util.Iterator v5_1 = p18.getByTime();
            if ((v5_1 != null) && (!v5_1.isEmpty())) {
                java.util.Iterator v5_3 = p18.getByTime();
                if (v5_3 == null) {
                } else {
                    com.yunke.api.rpa.model.ShopCarByKeyword v6_1 = new java.util.ArrayList();
                    java.util.Iterator v5_4 = v5_3.iterator();
                    while (v5_4.hasNext()) {
                        Object v16;
                        com.yunke.api.studio.model.ShopCarTimeVO v7_2 = ((com.yunke.api.studio.model.ShopCarTimeVO) v5_4.next());
                        long v8_0 = v7_2.index2List();
                        if (v8_0 == 0) {
                            v16 = 0;
                        } else {
                            Object v9_1 = new java.util.ArrayList();
                            long v8_1 = v8_0.iterator();
                            while (v8_1.hasNext()) {
                                int v10_4 = kotlin.text.s.l(((String) v8_1.next()));
                                if (v10_4 != 0) {
                                    v9_1.add(v10_4);
                                }
                            }
                            v16 = v9_1;
                        }
                        if ((v16 != null) && (!v16.isEmpty())) {
                            com.yunke.api.rpa.model.ShopCarByTime v11_1 = new com.yunke.api.rpa.model.ShopCarByTime((v7_2.getStartTime() * ((long) 1000)), (v7_2.getEndTime() * ((long) 1000)), v16);
                        } else {
                            v11_1 = 0;
                        }
                        if (v11_1 != null) {
                            v6_1.add(v11_1);
                        }
                    }
                    v5_5 = v6_1;
                }
            }
        }
        com.yunke.api.studio.model.ShopCarTimeVO v7_5;
        com.yunke.api.rpa.model.ShopCarByKeyword v6_2 = p18.getType();
        if (!p18.getByDigitalGoodsOpen()) {
            v7_5 = 0;
        } else {
            boolean v1_1 = p18.getDigitalGoodsBindings();
            if (!v1_1) {
            } else {
                v7_5 = new java.util.ArrayList(kotlin.collections.p.t(v1_1, 10));
                boolean v1_2 = v1_1.iterator();
                while (v1_2.hasNext()) {
                    v7_5.add(com.yunke.api.rpa.model.DigitalGoodsBinding.copy$default(((com.yunke.api.rpa.model.DigitalGoodsBinding) v1_2.next()), 0, 0, 0, 0, 15, 0));
                }
                if (v7_5.isEmpty()) {
                }
            }
        }
        boolean v1_5 = new com.yunke.api.rpa.model.ShopCarRule(v0_5, v3_4, v4_0, v5_5, v6_2, v7_5);
        String v2_4 = new StringBuilder();
        v2_4.append("buildShopCarRule:");
        v2_4.append(v1_5);
        Object[] v3_3 = new Object[0];
        timber.log.Timber.a.a(v2_4.toString(), v3_3);
        return v1_5;
    }
}
