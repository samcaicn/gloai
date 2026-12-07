package com.yunke.home.ui.pasterbank.add.local.layer;
final class AddPasterLayerNewFragment$loadExistingConfig$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.PasterLayerConfigEntity $config;
    final synthetic java.util.List $layerConfigs;
    int I$0;
    int I$1;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment this$0;

    public AddPasterLayerNewFragment$loadExistingConfig$2(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1, java.util.List p2, com.yunke.home.model.db.table.PasterLayerConfigEntity p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$layerConfigs = p2;
        this.$config = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$loadExistingConfig$2(this.this$0, this.$layerConfigs, this.$config, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$loadExistingConfig$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        StringBuilder v1_0;
        int v3;
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            v3 = 0;
            this.this$0.showLoadingDialog("正在加载贴片配置...", 0);
            v1_0 = this.$layerConfigs.size();
        } else {
            if (v1_1 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                v1_0 = this.I$1;
                v3 = this.I$0;
                kotlin.e.b(p7);
                v3++;
            }
        }
        if (v3 >= v1_0) {
            this.this$0.dismissLoadingDialog();
            android.content.Context v0_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
            kotlin.l v6_3 = this.$config.getPasterName();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("已加载配置：");
            v1_4.append(v6_3);
            com.android.lib.base.utils.l.a.d(v0_2, v1_4.toString());
            return kotlin.l.a;
        } else {
            Object v7_8 = ((com.yunke.api.live.model.LayerConfigInfo) this.$layerConfigs.get(v3));
            if (!v7_8.isCamera()) {
                long v4_2 = com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.K(this.this$0);
                if (v4_2 != 0) {
                    v4_2.n(v7_8);
                }
            } else {
                long v4_4 = com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.K(this.this$0);
                if (v4_4 != 0) {
                    v4_4.l(((int) v7_8.getScaleWidth()), ((int) v7_8.getScaleHeight()));
                }
            }
            this.I$0 = v3;
            this.I$1 = v1_0;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(500, this) != v0_0) {
            } else {
                return v0_0;
            }
        }
    }
}
