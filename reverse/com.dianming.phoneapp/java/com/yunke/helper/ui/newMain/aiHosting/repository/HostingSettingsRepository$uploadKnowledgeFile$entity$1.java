package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$uploadKnowledgeFile$entity$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository c;
    final synthetic java.io.File d;
    final synthetic String e;

    HostingSettingsRepository$uploadKnowledgeFile$entity$1(String p1, com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository p2, java.io.File p3, String p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$entity$1(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$entity$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "5")) {
                Object v8_5;
                Object v8_3 = com.yunke.common.i.d().getUserCompanyId();
                if ((v8_3 != null) && (v8_3.length() != 0)) {
                    v8_5 = "2";
                } else {
                    v8_5 = "3";
                }
                String v1_1 = okhttp3.RequestBody.Companion;
                okhttp3.MultipartBody$Part v3_0 = okhttp3.MediaType.Companion;
                Object v8_10 = com.yunke.common.net.d.witchNewWxz().u1(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("type", v1_1.create("1", v3_0.parse("multipart/form-data"))), kotlin.TuplesKt.to("source", v1_1.create(v8_5, v3_0.parse("multipart/form-data")))})), com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.b(this.c, this.d, this.e));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_10, "witchNewWxz().uploadBatc…filePart(file, fileName))");
                this.a = 2;
                p8 = com.yunke.helper.utils.CallAwaitKt.awaitBody(v8_10, this);
                if (p8 != v0_0) {
                    return ((com.yunke.entity.YunkeGetDataEntity) p8);
                }
            } else {
                Object v8_12 = com.yunke.common.net.d.E().r(com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.b(this.c, this.d, this.e));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_12, "withPhone().uploadFileFo…filePart(file, fileName))");
                this.a = 1;
                p8 = com.yunke.helper.utils.CallAwaitKt.awaitBody(v8_12, this);
                if (p8 != v0_0) {
                    return ((com.yunke.entity.YunkeGetDataEntity) p8);
                }
            }
            return v0_0;
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(p8);
                return ((com.yunke.entity.YunkeGetDataEntity) p8);
            } else {
                if (v1_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        }
        return ((com.yunke.entity.YunkeGetDataEntity) p8);
    }
}
