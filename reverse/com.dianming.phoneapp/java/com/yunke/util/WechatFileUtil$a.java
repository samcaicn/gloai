package com.yunke.util;
final class WechatFileUtil$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.util.WechatFileUtil$FileType b;
    final synthetic android.content.Context c;
    final synthetic String d;

    WechatFileUtil$a(com.yunke.util.WechatFileUtil$FileType p1, android.content.Context p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.util.WechatFileUtil$a(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.WechatFileUtil$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_17 = this.a;
        try {
            if (v1_17 == null) {
                kotlin.ResultKt.throwOnFailure(p14);
                String v1_0 = new StringBuilder();
                v1_0.append("协程版本开始执行，当前线程: ");
                v1_0.append(Thread.currentThread().getName());
                v1_0.append(", 指定文件类型: ");
                v1_0.append(this.b);
                com.yunke.util.LogUtils.a.c(v1_0.toString());
                if (android.os.Build$VERSION.SDK_INT < 29) {
                    kotlin.Pair v14_25 = com.yunke.util.WechatFileUtil.e(com.yunke.util.WechatFileUtil.a, this.b, this.d).iterator();
                    while (v14_25.hasNext()) {
                        String v0_16 = ((String) v14_25.next());
                        String v1_41 = new StringBuilder();
                        v1_41.append("检查路径: ");
                        v1_41.append(v0_16);
                        com.yunke.util.j.a("文件路径", v1_41.toString());
                        String v1_44 = new java.io.File(v0_16);
                        if (v1_44.exists()) {
                            if (v1_44.isDirectory()) {
                                if (v1_44.canRead()) {
                                    long v5_14 = System.currentTimeMillis();
                                    try {
                                        Object v2_3;
                                        String v1_45 = v1_44.listFiles();
                                    } catch (String v1_1) {
                                        Object v2_2 = new StringBuilder();
                                        v2_2.append("遍历文件时出错: ");
                                        v2_2.append(v1_1.getMessage());
                                        com.yunke.util.j.a("文件路径", v2_2.toString());
                                        v2_3 = 0;
                                        if (v2_3 == null) {
                                            String v1_5 = new StringBuilder();
                                            v1_5.append("路径为空或无法访问: ");
                                            v1_5.append(v0_16);
                                            com.yunke.util.j.a("文件路径", v1_5.toString());
                                        } else {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getAbsolutePath(), com.yunke.util.WechatFileUtil.c())) {
                                                kotlin.Pair v14_3 = com.yunke.util.WechatFileUtil.a;
                                                String v0_3 = v2_3.getName();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "latestFile.name");
                                                String v0_4 = com.yunke.util.WechatFileUtil.b(v14_3, v0_3);
                                                long v5_4 = ((v5_14 - v2_3.lastModified()) / ((long) 1000));
                                                String v1_9 = new StringBuilder();
                                                v1_9.append("找到微信文件: ");
                                                v1_9.append(v2_3.getAbsolutePath());
                                                com.yunke.util.j.a("文件路径", v1_9.toString());
                                                String v1_12 = new StringBuilder();
                                                v1_12.append("文件大小: ");
                                                v1_12.append(v2_3.length());
                                                v1_12.append(" bytes (");
                                                v1_12.append(com.yunke.util.WechatFileUtil.a(v14_3, v2_3.length()));
                                                v1_12.append(41);
                                                com.yunke.util.j.a("文件路径", v1_12.toString());
                                                String v1_15 = new StringBuilder();
                                                v1_15.append("文件类型: ");
                                                v1_15.append(v0_4);
                                                com.yunke.util.j.a("文件路径", v1_15.toString());
                                                String v1_19 = new StringBuilder();
                                                v1_19.append("文件年龄: ");
                                                v1_19.append(v5_4);
                                                v1_19.append(31186);
                                                com.yunke.util.j.a("文件路径", v1_19.toString());
                                                String v1_22 = new StringBuilder();
                                                v1_22.append("最后修改时间: ");
                                                v1_22.append(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date(v2_3.lastModified())));
                                                com.yunke.util.j.a("文件路径", v1_22.toString());
                                                if (v2_3.length() <= 52428800) {
                                                    com.yunke.util.WechatFileUtil.g(v2_3.getAbsolutePath());
                                                    return new kotlin.Pair(v2_3.getAbsolutePath(), v0_4);
                                                } else {
                                                    String v1_28 = new StringBuilder();
                                                    v1_28.append("文件大小超过限制(");
                                                    v1_28.append(com.yunke.util.WechatFileUtil.a(v14_3, 52428800));
                                                    v1_28.append(")，返回空路径");
                                                    com.yunke.util.j.a("文件路径", v1_28.toString());
                                                    return new kotlin.Pair(0, v0_4);
                                                }
                                            } else {
                                                kotlin.Pair v14_14 = new StringBuilder();
                                                v14_14.append("与上次返回的文件相同，跳过: ");
                                                v14_14.append(v2_3.getAbsolutePath());
                                                com.yunke.util.j.a("文件路径", v14_14.toString());
                                                return 0;
                                            }
                                        }
                                    }
                                    if (v1_45 == null) {
                                    } else {
                                        String v1_46 = kotlin.collections.ArraysKt.asSequence(v1_45);
                                        if (v1_46 == null) {
                                        } else {
                                            String v1_48 = kotlin.sequences.SequencesKt.filter(v1_46, new com.yunke.util.WechatFileUtil$a$a(this.b, v5_14));
                                            if (v1_48 == null) {
                                            } else {
                                                Object v2_0;
                                                String v1_49 = v1_48.iterator();
                                                if (v1_49.hasNext()) {
                                                    v2_0 = v1_49.next();
                                                    if (v1_49.hasNext()) {
                                                        long v7_3 = ((java.io.File) v2_0).lastModified();
                                                        do {
                                                            boolean v9_0 = v1_49.next();
                                                            long v10_2 = ((java.io.File) v9_0).lastModified();
                                                            if (v7_3 < v10_2) {
                                                                v2_0 = v9_0;
                                                                v7_3 = v10_2;
                                                            }
                                                        } while(v1_49.hasNext());
                                                    } else {
                                                    }
                                                } else {
                                                    v2_0 = 0;
                                                }
                                                v2_3 = ((java.io.File) v2_0);
                                            }
                                        }
                                    }
                                } else {
                                    String v1_31 = new StringBuilder();
                                    v1_31.append("无读取权限: ");
                                    v1_31.append(v0_16);
                                    com.yunke.util.j.a("文件路径", v1_31.toString());
                                }
                            } else {
                                String v1_33 = new StringBuilder();
                                v1_33.append("不是目录: ");
                                v1_33.append(v0_16);
                                com.yunke.util.j.a("文件路径", v1_33.toString());
                            }
                        } else {
                            String v1_35 = new StringBuilder();
                            v1_35.append("路径不存在: ");
                            v1_35.append(v0_16);
                            com.yunke.util.j.a("文件路径", v1_35.toString());
                        }
                    }
                    com.yunke.util.j.a("文件路径", "未找到1分钟内的指定类型微信文件");
                } else {
                    String v1_36 = this.c;
                    long v5_13 = this.b;
                    java.util.Date v6_3 = this.d;
                    this.a = 1;
                    p14 = com.yunke.util.WechatFileUtil.d(com.yunke.util.WechatFileUtil.a, v1_36, v5_13, v6_3, this);
                    if (p14 != v0_0) {
                        if (((kotlin.Pair) p14) == null) {
                        } else {
                            com.yunke.util.j.a("文件路径", "通过MediaStore找到微信文件");
                            return ((kotlin.Pair) p14);
                        }
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_17 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p14);
                }
            }
        } catch (kotlin.Pair v14_17) {
            String v1_38 = new StringBuilder();
            v1_38.append("获取微信文件失败: ");
            v1_38.append(v14_17.getMessage());
            com.yunke.util.LogUtils.a.c(v1_38.toString());
        }
        return 0;
    }
}
