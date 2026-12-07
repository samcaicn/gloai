package com.yunke.helper.autoTask;
final class AutoTaskQueueService$postImgAsync$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService b;

    AutoTaskQueueService$postImgAsync$1(com.yunke.helper.autoTask.AutoTaskQueueService p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.AutoTaskQueueService$postImgAsync$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AutoTaskQueueService$postImgAsync$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p19)
    {
        Exception v0_17 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        okhttp3.MediaType v2_14 = this.a;
        String v3_10 = 1;
        try {
            if (v2_14 == null) {
                kotlin.ResultKt.throwOnFailure(p19);
                com.yunke.util.j.a("AutoTaskQueueService", "开始上传截图");
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_17) {
                    Exception v0_33 = com.yunke.common.utils.b0.h("key_error_url_all", "");
                    if (!android.text.TextUtils.isEmpty(v0_33)) {
                        java.util.List v11_1 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_33, new com.yunke.helper.autoTask.AutoTaskQueueService$postImgAsync$1$errorUrlsList$1().getType()));
                        if (v11_1 != null) {
                            if (!v11_1.isEmpty()) {
                                okhttp3.MediaType v2_16 = v11_1.size();
                                com.yunke.helper.autoTask.AutoTaskQueueService$postImgAsync$1$1$3 v4_12 = new StringBuilder();
                                v4_12.append("开始上传错误截图，共 ");
                                v4_12.append(v2_16);
                                v4_12.append(" 个文件");
                                com.yunke.util.j.a("AutoTaskQueueService", v4_12.toString());
                                int v12 = v11_1.size();
                                java.util.ArrayList v8_1 = new java.util.ArrayList();
                                kotlin.jvm.internal.Ref$IntRef v9_1 = new kotlin.jvm.internal.Ref$IntRef();
                                com.yunke.helper.autoTask.AutoTaskQueueService v10 = this.b;
                                okhttp3.MediaType v2_7 = v11_1.iterator();
                                while (v2_7.hasNext()) {
                                    String v16;
                                    okhttp3.MediaType v19_1;
                                    String v6_1 = ((String) v2_7.next());
                                    java.io.File v5_4 = new java.io.File(v6_1);
                                    if ((v5_4.exists()) && (v5_4.isFile())) {
                                        try {
                                            String v15_3 = v3_10;
                                            okhttp3.MediaType v19_2 = v5_4.getName();
                                            try {
                                                okhttp3.MultipartBody$Part$Companion v13_6 = (v5_4.length() / ((long) 1024));
                                                java.io.File v7_5 = new StringBuilder();
                                                v16 = v15_3;
                                            } catch (Exception v0_7) {
                                                v19_1 = v2_7;
                                                v16 = v15_3;
                                                Exception v0_14 = v0_7.getMessage();
                                                okhttp3.MediaType v2_5 = new StringBuilder();
                                                v2_5.append("上传文件异常: ");
                                                v2_5.append(v0_14);
                                                com.yunke.util.j.c("AutoTaskQueueService", v2_5.toString());
                                                Exception v0_18 = (v9_1.element + 1);
                                                v9_1.element = v0_18;
                                                com.yunke.helper.autoTask.AutoTaskQueueService.a(v10, v11_1, v8_1, v12, v0_18);
                                            }
                                            v7_5.append("开始压缩文件: ");
                                            v7_5.append(v19_2);
                                            v7_5.append("，原始大小: ");
                                            v7_5.append(v13_6);
                                            v7_5.append("KB");
                                            com.yunke.util.j.a("AutoTaskQueueService", v7_5.toString());
                                            java.io.File v7_2 = new java.io.File(com.yunke.helper.autoTask.AutoTaskQueueService.b(v10, v6_1, 200));
                                            if (v7_2.exists()) {
                                                okhttp3.MultipartBody$Part$Companion v13_3 = (v7_2.length() / ((long) 1024));
                                                String v3_1 = new StringBuilder();
                                                v3_1.append("图片压缩完成，压缩后大小: ");
                                                v3_1.append(v13_3);
                                                v3_1.append("KB");
                                                com.yunke.util.j.a("AutoTaskQueueService", v3_1.toString());
                                                v19_1 = v2_7;
                                                try {
                                                    ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v7_2.getName(), okhttp3.RequestBody.Companion.create(v7_2, okhttp3.MediaType.Companion.parse("*/*")))).enqueue(new com.yunke.helper.autoTask.AutoTaskQueueService$postImgAsync$1$1$3(v5_4, v6_1, v7_2, v8_1, v9_1, v10, v11_1, v12));
                                                } catch (Exception v0_7) {
                                                }
                                            } else {
                                                String v3_7 = new StringBuilder();
                                                v3_7.append("图片压缩失败，跳过上传: ");
                                                v3_7.append(v6_1);
                                                com.yunke.util.j.c("AutoTaskQueueService", v3_7.toString());
                                                Exception v0_11 = (v9_1.element + 1);
                                                v9_1.element = v0_11;
                                                com.yunke.helper.autoTask.AutoTaskQueueService.a(v10, v11_1, v8_1, v12, v0_11);
                                                v19_1 = v2_7;
                                            }
                                        } catch (Exception v0_7) {
                                            v19_1 = v2_7;
                                            v16 = ((long) 1024);
                                        }
                                    } else {
                                        v19_1 = v2_7;
                                        v16 = v3_10;
                                        okhttp3.MultipartBody$Part v1_6 = new StringBuilder();
                                        v1_6.append("文件不存在或尚未生成，跳过本次上传: ");
                                        v1_6.append(v6_1);
                                        com.yunke.util.j.a("AutoTaskQueueService", v1_6.toString());
                                        Exception v0_22 = (v9_1.element + 1);
                                        v9_1.element = v0_22;
                                        com.yunke.helper.autoTask.AutoTaskQueueService.a(v10, v11_1, v8_1, v12, v0_22);
                                    }
                                    v2_7 = v19_1;
                                    v3_10 = v16;
                                }
                            } else {
                            }
                        }
                        com.yunke.util.j.a("AutoTaskQueueService", "错误截图路径列表为空");
                        return kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.util.j.a("AutoTaskQueueService", "没有待上传的错误截图");
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return v0_17;
                }
            } else {
                if (v2_14 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p19);
                }
            }
        } catch (Exception v0_29) {
            Exception v0_30 = v0_29.getMessage();
            okhttp3.MediaType v2_11 = new StringBuilder();
            v2_11.append("postImgAsync执行异常: ");
            v2_11.append(v0_30);
            com.yunke.util.j.c("AutoTaskQueueService", v2_11.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
