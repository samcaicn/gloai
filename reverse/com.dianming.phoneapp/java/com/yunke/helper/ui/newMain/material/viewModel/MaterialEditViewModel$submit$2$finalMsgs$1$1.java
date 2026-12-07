package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$submit$2$finalMsgs$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel b;
    final synthetic java.util.List c;
    final synthetic java.util.List d;

    MaterialEditViewModel$submit$2$finalMsgs$1$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, java.util.List p2, java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$finalMsgs$1$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$finalMsgs$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        IllegalStateException v2_3;
        String v1_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        IllegalStateException v2_6 = this.a;
        String v3_6 = 1;
        if (v2_6 == null) {
            kotlin.ResultKt.throwOnFailure(p18);
            IllegalStateException v2_17 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.d(this.b);
            String v4_0 = this.c;
            this.a = 1;
            v2_3 = v2_17.m(v4_0, this);
            if (v2_3 == v1_5) {
                return v1_5;
            }
        } else {
            if (v2_6 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p18);
                v2_3 = p18;
            }
        }
        IllegalStateException v2_5 = ((java.util.List) v2_3);
        if (v2_5.size() != this.c.size()) {
            v3_6 = 0;
        }
        String v1_7 = this.c;
        if (v3_6 == null) {
            IllegalStateException v2_7 = v2_5.size();
            String v1_8 = v1_7.size();
            String v3_8 = new StringBuilder();
            v3_8.append("部分文件上传失败（");
            v3_8.append(v2_7);
            v3_8.append("/");
            v3_8.append(v1_8);
            v3_8.append("）");
            throw new IllegalStateException(v3_8.toString().toString());
        } else {
            String v4_6 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_5, 10)), 16));
            IllegalStateException v2_11 = v2_5.iterator();
            while (v2_11.hasNext()) {
                String v3_2 = ((com.yunke.common.net.entity.UploadProbeEntity) v2_11.next());
                String v3_4 = kotlin.TuplesKt.to(v3_2.getOriginName(), v3_2.getUrl());
                v4_6.put(v3_4.getFirst(), v3_4.getSecond());
            }
            IllegalStateException v2_12 = this.d;
            String v3_14 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_12, 10));
            String v1_14 = v2_12.iterator();
            while (v1_14.hasNext()) {
                IllegalStateException v2_16 = ((kotlin.Pair) v1_14.next());
                com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity v6_0 = ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) v2_16.component1());
                IllegalStateException v2_19 = ((String) v2_16.component2());
                if (v2_19 != null) {
                    Object v5_3 = v4_6.get(v2_19);
                    if (v5_3 == null) {
                        String v1_0 = new StringBuilder();
                        v1_0.append("「");
                        v1_0.append(v2_19);
                        v1_0.append("」上传结果缺失");
                        throw new IllegalStateException(v1_0.toString().toString());
                    } else {
                        v6_0 = com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity.copy$default(v6_0, 0, 0, 0, 0, 0, ((String) v5_3), 0, 0, 223, 0);
                    }
                }
                v3_14.add(v6_0);
            }
            return kotlin.collections.CollectionsKt.plus(v3_14, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.b(this.b));
        }
    }
}
