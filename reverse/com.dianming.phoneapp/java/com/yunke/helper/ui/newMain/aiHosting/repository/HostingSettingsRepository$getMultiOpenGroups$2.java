package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$getMultiOpenGroups$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository b;

    HostingSettingsRepository$getMultiOpenGroups$2(com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getMultiOpenGroups$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getMultiOpenGroups$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p20)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p20);
            String v2_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
            IllegalStateException v1_1 = com.yunke.repository.db.AppDB.Companion.get(v2_0).getAppInstanceDao();
            String v2_1 = com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.c();
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v3_1 = this.b;
            java.util.ArrayList v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_1, 10));
            String v2_2 = v2_1.iterator();
            while (v2_2.hasNext()) {
                int v6_3 = ((kotlin.Pair) v2_2.next());
                String v7_1 = ((String) v6_3.component1());
                int v6_6 = ((Number) v6_3.component2()).intValue();
                com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel v8_0 = v1_1.getAccountsByCategory(v7_1);
                if (v8_0 == null) {
                    v8_0 = kotlin.collections.CollectionsKt.emptyList();
                }
                int v9 = 0;
                if ((v8_0 == null) || (!v8_0.isEmpty())) {
                    com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel v10_3 = v8_0.iterator();
                    while (v10_3.hasNext()) {
                        if (((com.yunke.repository.db.table.AppInstanceModel) v10_3.next()).getSelect()) {
                            v9++;
                            if (v9 < 0) {
                                kotlin.collections.CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel v8_2;
                if (!v8_0.isEmpty()) {
                    com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel v10_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_0, 10));
                    com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel v8_1 = v8_0.iterator();
                    while (v8_1.hasNext()) {
                        com.yunke.repository.db.table.AppInstanceModel v11_7 = ((com.yunke.repository.db.table.AppInstanceModel) v8_1.next());
                        v10_6.add(new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel(v11_7.getId(), com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.a(v3_1, v11_7), v11_7.getAvatarUrl(), v11_7.getSelect(), v11_7.getErrorType(), 0));
                    }
                    v8_2 = v10_6;
                } else {
                    v8_2 = kotlin.collections.CollectionsKt.listOf(com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.d(v3_1, v7_1));
                }
                v4_1.add(new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel(v7_1, v6_6, v9, v8_2));
            }
            return v4_1;
        }
    }
}
