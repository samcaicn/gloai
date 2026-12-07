package com.yunke.util;
final class WechatFileUtil$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic android.content.Context c;
    final synthetic com.yunke.util.WechatFileUtil$FileType d;

    WechatFileUtil$b(String p1, android.content.Context p2, com.yunke.util.WechatFileUtil$FileType p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.util.WechatFileUtil$b(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.WechatFileUtil$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p24)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p24);
            if (android.os.Build$VERSION.SDK_INT >= 29) {
                long v12_3 = new java.util.ArrayList();
                java.io.Closeable v6_3 = new java.util.ArrayList();
                v12_3.add("(_data LIKE ? OR _data LIKE ?)");
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "企微")) {
                    v6_3.add("%Pictures/WeiXin%");
                    v6_3.add("%Download/WeiXin%");
                    v6_3.add("%DCIM/WeiXin%");
                } else {
                    v6_3.add("%Pictures/WeixinWork%");
                    v6_3.add("%DCIM/WeixinWork%");
                    v6_3.add("%Download/WeixinWork%");
                }
                v12_3.add("_size <= ?");
                v6_3.add("52428800");
                java.util.Locale v9_7 = ((System.currentTimeMillis() - 30000) / ((long) 1000));
                v12_3.add("date_modified >= ?");
                v6_3.add(String.valueOf(v9_7));
                java.util.Date v7_29 = new String[0];
                java.io.Closeable v6_6 = this.c.getContentResolver().query(android.provider.MediaStore$Files.getContentUri("external"), new String[] {"_id", "_display_name", "_data", "date_modified", "_size"}), kotlin.collections.CollectionsKt.joinToString$default(v12_3, " AND ", 0, 0, 0, 0, 0, 62, 0), ((String[]) v6_3.toArray(v7_29)), "date_modified DESC LIMIT 1");
                if (v6_6 != null) {
                    java.io.Closeable v6_7 = ((java.io.Closeable) v6_6);
                    java.util.Date v7_30 = this.d;
                    try {
                        java.util.Locale v9_11 = ((android.database.Cursor) v6_7);
                    } catch (kotlin.Pair v0_22) {
                        String v2_6 = v0_22;
                        try {
                            throw v2_6;
                        } catch (kotlin.Pair v0_23) {
                            kotlin.io.CloseableKt.closeFinally(v6_7, v2_6);
                            throw v0_23;
                        }
                    }
                    if (v9_11.moveToFirst()) {
                        String v3_3 = v9_11.getColumnIndexOrThrow("_data");
                        String v4_11 = v9_11.getColumnIndexOrThrow("_display_name");
                        kotlin.Pair v0_1 = v9_11.getColumnIndexOrThrow("_size");
                        String v2_1 = v9_11.getColumnIndexOrThrow("date_modified");
                        String v3_0 = v9_11.getString(v3_3);
                        String v4_0 = v9_11.getString(v4_11);
                        long v10_0 = v9_11.getLong(v0_1);
                        long v12_0 = v9_11.getLong(v2_1);
                        if (v3_0 != null) {
                            if (v3_0.length() != 0) {
                                if (new java.io.File(v3_0).exists()) {
                                    long v14_0;
                                    kotlin.Pair v0_7 = com.yunke.util.WechatFileUtil.a;
                                    java.util.Locale v9_0 = "";
                                    if (v4_0 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "fileName ?: \"\"");
                                        v14_0 = v4_0;
                                    } else {
                                        v14_0 = "";
                                    }
                                    if (com.yunke.util.WechatFileUtil.f(v0_7, v14_0, v7_30)) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, com.yunke.util.WechatFileUtil.c())) {
                                            if (v4_0 != null) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "fileName ?: \"\"");
                                                v9_0 = v4_0;
                                            }
                                            String v2_3 = com.yunke.util.WechatFileUtil.b(v0_7, v9_0);
                                            long v12_1 = (v12_0 * ((long) 1000));
                                            long v14_3 = ((System.currentTimeMillis() - v12_1) / ((long) 1000));
                                            java.util.Date v7_4 = new StringBuilder();
                                            v7_4.append("协程MediaStore找到微信文件: ");
                                            v7_4.append(v3_0);
                                            com.yunke.util.j.a("文件路径", v7_4.toString());
                                            java.util.Date v7_8 = new StringBuilder();
                                            v7_8.append("文件名: ");
                                            v7_8.append(v4_0);
                                            v7_8.append(", 大小: ");
                                            v7_8.append(v10_0);
                                            v7_8.append(" bytes (");
                                            v7_8.append(com.yunke.util.WechatFileUtil.a(v0_7, v10_0));
                                            v7_8.append(41);
                                            com.yunke.util.j.a("文件路径", v7_8.toString());
                                            kotlin.Pair v0_12 = new StringBuilder();
                                            v0_12.append("文件年龄: ");
                                            v0_12.append(v14_3);
                                            v0_12.append(31186);
                                            com.yunke.util.j.a("文件路径", v0_12.toString());
                                            kotlin.Pair v0_15 = new StringBuilder();
                                            v0_15.append("修改时间: ");
                                            v0_15.append(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date(v12_1)));
                                            com.yunke.util.j.a("文件路径", v0_15.toString());
                                            com.yunke.util.WechatFileUtil.g(v3_0);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "filePath");
                                            kotlin.Pair v0_18 = new kotlin.Pair(v3_0, v2_3);
                                            kotlin.io.CloseableKt.closeFinally(v6_7, 0);
                                            return v0_18;
                                        } else {
                                            kotlin.Pair v0_20 = new StringBuilder();
                                            v0_20.append("与上次返回的文件相同，跳过: ");
                                            v0_20.append(v3_0);
                                            com.yunke.util.j.a("文件路径", v0_20.toString());
                                            kotlin.io.CloseableKt.closeFinally(v6_7, 0);
                                            return 0;
                                        }
                                    }
                                }
                            } else {
                            }
                        }
                    }
                    kotlin.io.CloseableKt.closeFinally(v6_7, 0);
                }
                com.yunke.util.j.a("文件路径", "协程MediaStore未找到1分钟内的指定类型微信文件");
                return 0;
            } else {
                return 0;
            }
        }
    }
}
