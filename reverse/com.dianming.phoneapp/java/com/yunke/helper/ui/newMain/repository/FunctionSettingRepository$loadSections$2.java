package com.yunke.helper.ui.newMain.repository;
final class FunctionSettingRepository$loadSections$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic com.yunke.helper.ui.newMain.repository.FunctionSettingRepository c;

    FunctionSettingRepository$loadSections$2(String p1, com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$loadSections$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$loadSections$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p13);
            com.yunke.helper.ui.newMain.repository.FunctionSettingRepository v13_9 = this.b;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_9, "setting");
            com.yunke.helper.ui.newMain.repository.FunctionSettingRepository v13_4 = com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.b(this.c, com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.f(this.c, com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.a(this.c, com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.c(this.c, v13_9))));
            String v0_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v13_4, 10));
            com.yunke.helper.ui.newMain.repository.FunctionSettingRepository v13_5 = v13_4.iterator();
            while (v13_5.hasNext()) {
                com.yunke.helper.ui.newMain.model.WorkSection v2_4 = ((com.yunke.repository.model.FunctionGroup) v13_5.next());
                java.util.List v3_4 = v2_4.getModuleName();
                com.yunke.helper.ui.newMain.model.WorkSection v2_5 = v2_4.getFunctions();
                java.util.ArrayList v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_5, 10));
                com.yunke.helper.ui.newMain.model.WorkSection v2_6 = v2_5.iterator();
                while (v2_6.hasNext()) {
                    com.yunke.repository.model.HomeFunctionItem v11_1 = ((com.yunke.repository.model.HomeFunctionItem) v2_6.next());
                    v4_1.add(new com.yunke.helper.ui.newMain.model.WorkTool(v11_1.getId(), v11_1.getName(), v11_1.getIconId(), (kotlin.jvm.internal.Intrinsics.areEqual(v11_1.getValue(), "0") ^ 1), v11_1));
                }
                v0_6.add(new com.yunke.helper.ui.newMain.model.WorkSection(v3_4, 2131231934, v4_1));
            }
            com.yunke.helper.ui.newMain.repository.FunctionSettingRepository v13_7 = this.c;
            java.util.ArrayList v1_2 = new java.util.ArrayList();
            com.yunke.helper.ui.newMain.model.WorkSection v2_2 = v0_6.iterator();
            while (v2_2.hasNext()) {
                kotlin.collections.CollectionsKt.addAll(v1_2, ((com.yunke.helper.ui.newMain.model.WorkSection) v2_2.next()).h());
            }
            com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.d(v13_7, v1_2);
            return v0_6;
        }
    }
}
