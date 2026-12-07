package com.yunke.live.data;
final class UploadLogRepository$uploadLog$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.live.model.info.UploadLogParam $uploadLogParam;
    int label;
    final synthetic com.yunke.live.data.UploadLogRepository this$0;

    public UploadLogRepository$uploadLog$2(com.yunke.live.model.info.UploadLogParam p1, com.yunke.live.data.UploadLogRepository p2, kotlin.coroutines.c p3)
    {
        this.$uploadLogParam = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.data.UploadLogRepository$uploadLog$2(this.$uploadLogParam, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.data.UploadLogRepository$uploadLog$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p19)
    {
        Object[] v1_3 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v2_8 = this.label;
        if (v2_8 == null) {
            kotlin.e.b(p19);
            java.util.List v2_0 = this.$uploadLogParam.getLogFolderPath();
            String v5_2 = new java.io.File(v2_0);
            Object[] v6_2 = new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", java.util.Locale.getDefault()).format(new java.util.Date());
            kotlin.jvm.internal.Ref$ObjectRef v7_4 = new StringBuilder();
            v7_4.append(v2_0);
            v7_4.append(v6_2);
            v7_4.append(".zip");
            Object[] v6_4 = v7_4.toString();
            if (v5_2.exists()) {
                if (!v5_2.isDirectory()) {
                    if (!v5_2.isFile()) {
                        Object[] v1_5 = new Object[0];
                        timber.log.Timber.a.v(com.yunke.live.data.UploadLogRepository.b(this.this$0)).a("folder not directory or not file", v1_5);
                        return kotlin.l.a;
                    } else {
                        Object[] v6_7 = new Object[0];
                        timber.log.Timber.a.v(com.yunke.live.data.UploadLogRepository.b(this.this$0)).a("getLogFile 单文件直接上传", v6_7);
                        String v5_11 = this.this$0;
                        this.label = 2;
                        if (v5_11.d(v2_0, 0, this) != v1_3) {
                            return kotlin.l.a;
                        }
                    }
                } else {
                    java.util.List v2_1;
                    java.util.List v2_11 = this.$uploadLogParam.getStartDate();
                    if ((v2_11 != null) && (v2_11.length() != 0)) {
                        java.util.List v2_14 = this.$uploadLogParam.getEndDate();
                        if ((v2_14 != null) && (v2_14.length() != 0)) {
                            java.util.List v2_18 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.ROOT);
                            Object[] v3_10 = new kotlin.jvm.internal.Ref$ObjectRef();
                            kotlin.jvm.internal.Ref$ObjectRef v7_10 = new kotlin.jvm.internal.Ref$ObjectRef();
                            try {
                                v3_10.element = v2_18.parse(this.$uploadLogParam.getStartDate());
                                v7_10.element = v2_18.parse(this.$uploadLogParam.getEndDate());
                            } catch (Exception) {
                            }
                            if (v3_10.element != null) {
                                if (v7_10.element != null) {
                                    String v5_0 = v5_2.listFiles();
                                    if (v5_0 == null) {
                                        v2_1 = 0;
                                    } else {
                                        java.util.ArrayList v9_1 = new java.util.ArrayList();
                                        int v10 = v5_0.length;
                                        int v11 = 0;
                                    }
                                    if ((v2_1 != null) && (!v2_1.isEmpty())) {
                                        if (v2_1.size() > 1) {
                                            kotlin.collections.s.w(v2_1, new com.yunke.live.data.UploadLogRepository$uploadLog$2$a());
                                        }
                                        Object[] v3_5;
                                        if (v2_1.size() <= 5) {
                                            v3_5 = 0;
                                        } else {
                                            v3_5 = 0;
                                            v2_1 = v2_1.subList(0, 5);
                                        }
                                        com.yunke.live.data.UploadLogRepository.c(this.this$0, v2_1, v6_4);
                                        Object[] v3_6 = new Object[v3_5];
                                        timber.log.Timber.a.v(com.yunke.live.data.UploadLogRepository.b(this.this$0)).a("getLogFile 准备上传", v3_6);
                                        java.util.List v2_6 = this.this$0;
                                        this.label = 1;
                                        if (v2_6.d(v6_4, 1, this) != v1_3) {
                                            return kotlin.l.a;
                                        }
                                    } else {
                                        Object[] v1_1 = new Object[0];
                                        timber.log.Timber.a.v(com.yunke.live.data.UploadLogRepository.b(this.this$0)).a("folder is null or emptyy", v1_1);
                                        return kotlin.l.a;
                                    }
                                    return v1_3;
                                }
                            }
                            java.util.List v2_2 = v5_2.listFiles();
                            if (v2_2 == null) {
                            } else {
                                v2_1 = kotlin.collections.i.a0(v2_2);
                            }
                        } else {
                            java.util.List v2_3 = v5_2.listFiles();
                            if (v2_3 == null) {
                            } else {
                                v2_1 = kotlin.collections.i.a0(v2_3);
                            }
                        }
                    }
                }
                return v1_3;
            }
        } else {
            if ((v2_8 != 1) && (v2_8 != 2)) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p19);
            }
        }
        return kotlin.l.a;
    }
}
