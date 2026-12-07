package com.yunke.home.ui.pasterbank.add.local.new;
final class LocalPasterTabNewViewModel$deleteMaterial$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $configs;
    final synthetic long $id;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel this$0;

    public LocalPasterTabNewViewModel$deleteMaterial$1(String p1, com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel p2, long p3, kotlin.coroutines.c p5)
    {
        this.$configs = p1;
        this.this$0 = p2;
        this.$id = p3;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$deleteMaterial$1(this.$configs, this.this$0, this.$id, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$deleteMaterial$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        boolean v1_0 = this.label;
        if (!v1_0) {
            kotlin.e.b(p6);
            try {
                com.yunke.home.data.PasterLayerConfigRepository v6_2 = ((java.util.List) new com.google.gson.Gson().fromJson(this.$configs, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$deleteMaterial$1$layerConfigs$1().getType()));
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2);
                com.yunke.home.data.PasterLayerConfigRepository v6_3 = v6_2.iterator();
            } catch (com.yunke.home.data.PasterLayerConfigRepository v6_4) {
                java.io.File v3_7 = new Object[0];
                timber.log.Timber.a.t(v6_4, "Failed to parse layer configs", v3_7);
                com.yunke.home.data.PasterLayerConfigRepository v6_6 = com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel.a(this.this$0);
                java.io.File v3_8 = this.$id;
                this.label = 1;
                if (v6_6.d(v3_8, this) == v0) {
                    return v0;
                }
            }
            while (v6_3.hasNext()) {
                boolean v1_3 = ((com.yunke.api.live.model.LayerConfigInfo) v6_3.next());
                java.io.File v3_2 = v1_3.getFilePath();
                if ((v3_2 != null) && (v3_2.length() > 0)) {
                    boolean v1_4 = v1_3.getFilePath();
                    if (v1_4) {
                        java.io.File v3_5 = new java.io.File(v1_4);
                        if (v3_5.exists()) {
                            v3_5.delete();
                        }
                    } else {
                    }
                }
            }
        } else {
            if (v1_0 != 1) {
                Object v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
