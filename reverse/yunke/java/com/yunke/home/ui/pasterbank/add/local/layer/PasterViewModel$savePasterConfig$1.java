package com.yunke.home.ui.pasterbank.add.local.layer;
final class PasterViewModel$savePasterConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $canvasHeight;
    final synthetic int $canvasWidth;
    final synthetic long $groupId;
    final synthetic java.util.List $layerItems;
    final synthetic String $pasterName;
    final synthetic com.yunke.api.live.model.RatioType $ratioType;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel this$0;

    public PasterViewModel$savePasterConfig$1(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel p1, String p2, java.util.List p3, long p4, int p6, int p7, com.yunke.api.live.model.RatioType p8, kotlin.coroutines.c p9)
    {
        this.this$0 = p1;
        this.$pasterName = p2;
        this.$layerItems = p3;
        this.$groupId = p4;
        this.$canvasWidth = p6;
        this.$canvasHeight = p7;
        this.$ratioType = p8;
        super(2, p9);
        return;
    }

    public final kotlin.coroutines.c create(Object p11, kotlin.coroutines.c p12)
    {
        return new com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$savePasterConfig$1(this.this$0, this.$pasterName, this.$layerItems, this.$groupId, this.$canvasWidth, this.$canvasHeight, this.$ratioType, p12);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$savePasterConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p29)
    {
        Object v2_4;
        com.yunke.api.live.model.LayerConfigInfo v0_6;
        Object v2_1;
        com.yunke.api.live.model.LayerConfigInfo v0_8 = kotlin.coroutines.intrinsics.a.e();
        Object v2_13 = this.label;
        try {
            if (v2_13 == null) {
                kotlin.e.b(p29);
                Object v2_0 = com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.c(this.this$0);
                int v6_0 = this.$pasterName;
                this.label = 1;
                v2_1 = v2_0.j(v6_0, this);
                if (v2_1 != v0_8) {
                    if (!((Boolean) v2_1).booleanValue()) {
                        Object v2_12 = this.$layerItems;
                        int v6_4 = new java.util.ArrayList(kotlin.collections.p.t(v2_12, 10));
                        Object v2_14 = v2_12.iterator();
                        int v21_0 = 0;
                        while (v2_14.hasNext()) {
                            com.yunke.api.live.model.LayerConfigInfo v7_6 = v2_14.next();
                            int v27 = (v21_0 + 1);
                            if (v21_0 < 0) {
                                kotlin.collections.o.s();
                            }
                            String v12_6;
                            com.yunke.api.live.model.LayerConfigInfo v7_7 = ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) v7_6);
                            String v9_1 = v7_7;
                            boolean v10_2 = v7_7.d();
                            long v8_3 = v9_1.c();
                            String v11_2 = v9_1;
                            String v9_0 = v11_2.e();
                            if (!kotlin.text.StringsKt__StringsKt.K(v11_2.e(), "摄像头", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt__StringsKt.K(v11_2.e(), "背景", 0, 2, 0)) {
                                    if (!kotlin.text.StringsKt__StringsKt.K(v11_2.e(), "GIF", 0, 2, 0)) {
                                        v12_6 = "image";
                                    } else {
                                        v12_6 = "gif";
                                    }
                                } else {
                                    v12_6 = "background";
                                }
                            } else {
                                v12_6 = "camera";
                            }
                            float v15_1 = v11_2;
                            int v13_3;
                            int v22_1;
                            String v11_0 = v15_1.b();
                            float v16_0 = v10_2;
                            boolean v10_0 = v12_6;
                            String v12_7 = v16_0.getOriginalWidth();
                            float v17_0 = v16_0.getOriginalHeight();
                            float v18_0 = v16_0.getPositionX();
                            boolean v19_0 = v15_1;
                            float v15_2 = v16_0.getPositionY();
                            boolean v20_0 = v16_0;
                            float v16_1 = v20_0.getScaleWidth();
                            int v22_0 = v17_0;
                            float v17_1 = v20_0.getScaleHeight();
                            String v23_0 = v18_0;
                            float v18_1 = v20_0.getRotation();
                            int v24_0 = v19_0;
                            boolean v19_1 = v24_0.g();
                            int v3_1 = kotlin.text.StringsKt__StringsKt.K(v24_0.e(), "背景", 0, 2, 0);
                            if (v20_0.getGreenMattingType() == com.LanSongSDK.box.LSOGreenMattingType.NONE) {
                                v13_3 = v22_0;
                                v22_1 = 0;
                            } else {
                                v13_3 = v22_0;
                                v22_1 = 1;
                            }
                            v6_4.add(new com.yunke.api.live.model.LayerConfigInfo(v8_3, v9_0, v10_0, v11_0, v12_7, v13_3, v23_0, v15_2, v16_1, v17_1, v18_1, v19_1, v3_1, v21_0, v22_1, "NORMAL", 0, 65536, 0));
                            v21_0 = v27;
                        }
                        float v17_2;
                        int v13_4 = com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.b(this.this$0).toJson(v6_4);
                        boolean v10_1 = this.$pasterName;
                        String v11_1 = this.$groupId;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v13_4);
                        float v14_3 = this.$layerItems.size();
                        int v3_9 = com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$savePasterConfig$1$a.a[this.$ratioType.ordinal()];
                        if (v3_9 == 1) {
                            v17_2 = 0;
                        } else {
                            if (v3_9 == 2) {
                                v17_2 = 2;
                            } else {
                                if (v3_9 != 3) {
                                    throw new kotlin.NoWhenBranchMatchedException();
                                } else {
                                    v17_2 = 1;
                                }
                            }
                        }
                        com.yunke.api.live.model.LayerConfigInfo v7_5 = new com.yunke.home.model.db.table.PasterLayerConfigEntity(0, v10_1, v11_1, v13_4, v14_3, this.$canvasWidth, this.$canvasHeight, v17_2, "", new java.util.Date(), new java.util.Date(), 1, 0);
                        Object v2_20 = com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.c(this.this$0);
                        this.L$0 = v7_5;
                        this.label = 2;
                        v2_4 = v2_20.o(v7_5, this);
                        if (v2_4 != v0_8) {
                            v0_6 = v7_5;
                            Object v2_9 = ((Number) v2_4).longValue();
                            v0_6.setId(v2_9);
                            com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_6));
                            StringBuilder v4_5 = new StringBuilder();
                            v4_5.append("贴片配置保存成功，ID: ");
                            v4_5.append(v2_9);
                            int v3_5 = new Object[0];
                            timber.log.Timber.a.a(v4_5.toString(), v3_5);
                        } else {
                            return v0_8;
                        }
                    } else {
                        com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new Exception("贴片名称已存在，请使用其他名称")));
                        return kotlin.l.a;
                    }
                } else {
                    return v0_8;
                }
            } else {
                if (v2_13 == 1) {
                    kotlin.e.b(p29);
                    v2_1 = p29;
                } else {
                    if (v2_13 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_6 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) this.L$0);
                        kotlin.e.b(p29);
                        v2_4 = p29;
                    }
                }
            }
        } catch (com.yunke.api.live.model.LayerConfigInfo v0_7) {
            StringBuilder v4_1 = new Object[0];
            timber.log.Timber.a.f(v0_7, "保存贴片配置失败", v4_1);
            com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_7));
        }
        return kotlin.l.a;
    }
}
