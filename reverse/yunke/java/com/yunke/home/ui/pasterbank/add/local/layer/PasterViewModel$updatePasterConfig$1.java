package com.yunke.home.ui.pasterbank.add.local.layer;
final class PasterViewModel$updatePasterConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $canvasHeight;
    final synthetic int $canvasWidth;
    final synthetic com.yunke.home.model.db.table.PasterLayerConfigEntity $configEntity;
    final synthetic java.util.List $layerItems;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel this$0;

    public PasterViewModel$updatePasterConfig$1(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel p1, com.yunke.home.model.db.table.PasterLayerConfigEntity p2, java.util.List p3, int p4, int p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$configEntity = p2;
        this.$layerItems = p3;
        this.$canvasWidth = p4;
        this.$canvasHeight = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$updatePasterConfig$1(this.this$0, this.$configEntity, this.$layerItems, this.$canvasWidth, this.$canvasHeight, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$updatePasterConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p29)
    {
        com.yunke.home.model.db.table.PasterLayerConfigEntity v2_2;
        com.yunke.home.model.db.table.PasterLayerConfigEntity v0_6;
        com.yunke.home.model.db.table.PasterLayerConfigEntity v0_9 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.db.table.PasterLayerConfigEntity v2_12 = this.label;
        try {
            if (v2_12 == null) {
                kotlin.e.b(p29);
                com.yunke.home.model.db.table.PasterLayerConfigEntity v2_0 = com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.c(this.this$0);
                String v6_1 = this.$configEntity.getPasterName();
                this.label = 1;
                v2_2 = v2_0.f(v6_1, this);
                if (v2_2 != v0_9) {
                    com.yunke.home.model.db.table.PasterLayerConfigEntity v2_9 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) v2_2);
                    if ((v2_9 == null) || (v2_9.getId() == this.$configEntity.getId())) {
                        com.yunke.home.model.db.table.PasterLayerConfigEntity v2_13 = this.$layerItems;
                        String v6_5 = new java.util.ArrayList(kotlin.collections.p.t(v2_13, 10));
                        com.yunke.home.model.db.table.PasterLayerConfigEntity v2_14 = v2_13.iterator();
                        int v21_0 = 0;
                        while (v2_14.hasNext()) {
                            com.yunke.api.live.model.LayerConfigInfo v7_5 = v2_14.next();
                            int v27 = (v21_0 + 1);
                            if (v21_0 < 0) {
                                kotlin.collections.o.s();
                            }
                            String v12_4;
                            com.yunke.api.live.model.LayerConfigInfo v7_6 = ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) v7_5);
                            String v9_0 = v7_6;
                            boolean v10_2 = v7_6.d();
                            String v8_3 = v9_0.c();
                            String v11_2 = v9_0;
                            String v9_1 = v11_2.e();
                            if (!kotlin.text.StringsKt__StringsKt.K(v11_2.e(), "摄像头", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt__StringsKt.K(v11_2.e(), "背景", 0, 2, 0)) {
                                    if (!kotlin.text.StringsKt__StringsKt.K(v11_2.e(), "GIF", 0, 2, 0)) {
                                        v12_4 = "image";
                                    } else {
                                        v12_4 = "gif";
                                    }
                                } else {
                                    v12_4 = "background";
                                }
                            } else {
                                v12_4 = "camera";
                            }
                            float v15_1 = v11_2;
                            int v22_1;
                            int v13_2;
                            String v11_0 = v15_1.b();
                            float v16_0 = v10_2;
                            boolean v10_0 = v12_4;
                            String v12_5 = v16_0.getOriginalWidth();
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
                            int v3_1 = kotlin.text.t.F(v24_0.e(), "背景", 0, 2, 0);
                            if (v20_0.getGreenMattingType() == com.LanSongSDK.box.LSOGreenMattingType.NONE) {
                                v13_2 = v22_0;
                                v22_1 = 0;
                            } else {
                                v13_2 = v22_0;
                                v22_1 = 1;
                            }
                            v6_5.add(new com.yunke.api.live.model.LayerConfigInfo(v8_3, v9_1, v10_0, v11_0, v12_5, v13_2, v23_0, v15_2, v16_1, v17_1, v18_1, v19_1, v3_1, v21_0, v22_1, "NORMAL", 0, 65536, 0));
                            v21_0 = v27;
                        }
                        int v13_3 = com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.b(this.this$0).toJson(v6_5);
                        com.yunke.api.live.model.LayerConfigInfo v7_4 = this.$configEntity;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v13_3);
                        com.yunke.home.model.db.table.PasterLayerConfigEntity v2_19 = com.yunke.home.model.db.table.PasterLayerConfigEntity.copy$default(v7_4, 0, 0, 0, v13_3, this.$layerItems.size(), this.$canvasWidth, this.$canvasHeight, 0, 0, 0, new java.util.Date(), 903, 0);
                        int v3_11 = com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.c(this.this$0);
                        this.L$0 = v2_19;
                        this.label = 2;
                        if (v3_11.q(v2_19, this) != v0_9) {
                            v0_6 = v2_19;
                            com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_6));
                            int v3_7 = v0_6.getId();
                            com.yunke.home.model.db.table.PasterLayerConfigEntity v0_11 = new StringBuilder();
                            v0_11.append("贴片配置更新成功，ID: ");
                            v0_11.append(v3_7);
                            int v3_8 = new Object[0];
                            timber.log.Timber.a.a(v0_11.toString(), v3_8);
                        } else {
                            return v0_9;
                        }
                    } else {
                        com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new Exception("贴片名称已存在，请使用其他名称")));
                        return kotlin.l.a;
                    }
                } else {
                    return v0_9;
                }
            } else {
                if (v2_12 == 1) {
                    kotlin.e.b(p29);
                    v2_2 = p29;
                } else {
                    if (v2_12 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_6 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) this.L$0);
                        kotlin.e.b(p29);
                    }
                }
            }
        } catch (com.yunke.home.model.db.table.PasterLayerConfigEntity v0_7) {
            String v4_1 = new Object[0];
            timber.log.Timber.a.f(v0_7, "更新贴片配置失败", v4_1);
            com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_7));
        }
        return kotlin.l.a;
    }
}
