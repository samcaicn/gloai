package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$getMultiOpenPlatforms$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    HostingSettingsRepository$getMultiOpenPlatforms$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getMultiOpenPlatforms$2(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getMultiOpenPlatforms$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p8);
            String v0_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "mContext");
            IllegalStateException v8_2 = com.yunke.repository.db.AppDB.Companion.get(v0_4).getAppInstanceDao();
            String v0_1 = com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.c();
            java.util.ArrayList v1_2 = new java.util.ArrayList();
            String v0_2 = v0_1.iterator();
            while (v0_2.hasNext()) {
                com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel v2_2 = ((kotlin.Pair) v0_2.next());
                String v3_1 = ((String) v2_2.component1());
                com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel v2_5 = ((Number) v2_2.component2()).intValue();
                com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel v4_0 = v8_2.getAccountsByCategorySelect(v3_1);
                if (v4_0 == null) {
                    v4_0 = kotlin.collections.CollectionsKt.emptyList();
                }
                com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel v2_6;
                if (!v4_0.isEmpty()) {
                    java.util.ArrayList v5_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_0, 10));
                    com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel v4_1 = v4_0.iterator();
                    while (v4_1.hasNext()) {
                        v5_2.add(((com.yunke.repository.db.table.AppInstanceModel) v4_1.next()).getAvatarUrl());
                    }
                    v2_6 = new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel(v3_1, v3_1, v2_5, v5_2);
                } else {
                    v2_6 = 0;
                }
                if (v2_6 != null) {
                    v1_2.add(v2_6);
                }
            }
            return v1_2;
        }
    }
}
