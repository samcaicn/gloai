package com.yunke.helper.utils;
final class AddMaterialNewsUtil$upDateFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic java.util.List c;

    AddMaterialNewsUtil$upDateFile$2(java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.utils.AddMaterialNewsUtil$upDateFile$2(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.AddMaterialNewsUtil$upDateFile$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_2 = this.b;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p15);
            Object v15_7 = this.c;
            this.a = v15_7;
            this.b = 1;
            Object v1_0 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v1_0.initCancellability();
            com.yunke.helper.utils.AddMaterialNewsUtil$upDateFile$2$1$2 v3_3 = new okhttp3.MultipartBody$Builder(0, 1, 0).setType(okhttp3.MultipartBody.FORM);
            java.util.Iterator v5_1 = v15_7.iterator();
            String v7_3 = 0;
            while (v5_1.hasNext()) {
                String v9_16;
                String v8_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v5_1.next());
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_3.getType(), "2")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_3.getType(), "3")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_3.getType(), "5")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v8_3.getType(), "6"))))) {
                    v9_16 = 0;
                } else {
                    String v9_14 = v8_3.getContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_14, "item.content");
                    if (kotlin.text.StringsKt.contains$default(v9_14, "http", 0, 2, 0)) {
                    } else {
                        v9_16 = 1;
                    }
                }
                String v12_2 = new StringBuilder();
                v12_2.append("---needUpload--");
                v12_2.append(v9_16);
                com.yunke.util.LogUtils.a.c(v12_2.toString());
                if (v9_16 != null) {
                    String v7_1 = new java.io.File(v8_3.getContent());
                    if (v7_1.exists()) {
                        String v8_0;
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_3.getType(), "5")) {
                            v8_0 = v7_1.getName();
                        } else {
                            v8_0 = v8_3.getFileName();
                        }
                        v3_3.addFormDataPart("files", v8_0, okhttp3.RequestBody.Companion.create(v7_1, okhttp3.MediaType.Companion.parse("multipart/form-data")));
                        v7_3 = 1;
                    } else {
                        com.yunke.helper.utils.AddMaterialNewsUtil.a.h("文件不存在");
                        v1_0.resumeWith(kotlin.Result.constructor-impl(0));
                    }
                }
                Object v15_3 = v1_0.getResult();
                if (v15_3 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (v15_3 != v0_0) {
                    return v15_3;
                } else {
                    return v0_0;
                }
            }
            if (v7_3 != null) {
                com.yunke.util.LogUtils.a.c("--需要上传文件，准备上传---");
                String v2_4 = com.yunke.common.net.d.witchNewWxz().e0(v3_3.build().parts());
                v1_0.invokeOnCancellation(new com.yunke.helper.utils.AddMaterialNewsUtil$upDateFile$2$a(v2_4));
                v2_4.enqueue(new com.yunke.helper.utils.AddMaterialNewsUtil$upDateFile$2$1$2(v15_7, v1_0));
            } else {
                com.yunke.util.LogUtils.a.c("--没有需要上传的文件，直接返回原数据--");
                v1_0.resumeWith(kotlin.Result.constructor-impl(v15_7));
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p15);
                return p15;
            }
        }
    }
}
