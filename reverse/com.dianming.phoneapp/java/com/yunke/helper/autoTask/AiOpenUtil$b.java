package com.yunke.helper.autoTask;
final class AiOpenUtil$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    AiOpenUtil$b(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.autoTask.AiOpenUtil$b(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiOpenUtil$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p9);
            try {
                String v0_4 = android.os.Environment.getExternalStorageDirectory().toString();
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append(v0_4);
                v1_4.append("/.yunke_log/autoDownload");
                StringBuilder v1_9 = new java.io.File(v1_4.toString());
            } catch (String v0_2) {
                String v0_3 = v0_2.getMessage();
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("---checkFileEx---异常--");
                v1_1.append(v0_3);
                com.yunke.util.j.d(v1_1.toString());
                com.yunke.helper.autoTask.AiOpenUtil.a().set(0);
                return kotlin.Unit.INSTANCE;
            } catch (String v0_6) {
                com.yunke.helper.autoTask.AiOpenUtil.a().set(0);
                throw v0_6;
            }
            if (v1_9.exists()) {
                com.yunke.util.j.d("---checkFileEx---当前目录已存在---");
                String v2_4 = (System.currentTimeMillis() - kotlin.time.Duration.getInWholeMilliseconds-impl(kotlin.time.DurationKt.toDuration(3, kotlin.time.DurationUnit.DAYS)));
                String v0_17 = new kotlin.jvm.internal.Ref$IntRef();
                String v2_6 = kotlin.sequences.SequencesKt.filter(kotlin.io.FilesKt.walkTopDown(v1_9), new com.yunke.helper.autoTask.AiOpenUtil$b$a(v2_4)).iterator();
                while (v2_6.hasNext()) {
                    String v3_12 = ((java.io.File) v2_6.next());
                    try {
                        if (v3_12.delete()) {
                            v0_17.element = (v0_17.element + 1);
                        }
                    } catch (StringBuilder v5_0) {
                        String v3_0 = v3_12.getName();
                        StringBuilder v5_1 = v5_0.getMessage();
                        String v6_1 = new StringBuilder();
                        v6_1.append("---checkFileEx---删除文件异常--");
                        v6_1.append(v3_0);
                        v6_1.append("--");
                        v6_1.append(v5_1);
                        com.yunke.util.j.d(v6_1.toString());
                    }
                }
                StringBuilder v1_11 = kotlin.sequences.SequencesKt.filter(kotlin.io.FilesKt.walkBottomUp(v1_9), new com.yunke.helper.autoTask.AiOpenUtil$b$b(v1_9)).iterator();
                while (v1_11.hasNext()) {
                    String v2_11 = ((java.io.File) v1_11.next());
                    try {
                        if (v2_11.delete()) {
                            v0_17.element = (v0_17.element + 1);
                        }
                    } catch (String v3_7) {
                        String v2_12 = v2_11.getName();
                        String v3_8 = v3_7.getMessage();
                        StringBuilder v5_7 = new StringBuilder();
                        v5_7.append("---checkFileEx---删除目录异常--");
                        v5_7.append(v2_12);
                        v5_7.append("--");
                        v5_7.append(v3_8);
                        com.yunke.util.j.d(v5_7.toString());
                    }
                }
                String v0_19 = v0_17.element;
                StringBuilder v1_13 = new StringBuilder();
                v1_13.append("---checkFileEx---清理完成---删除文件/空目录数：");
                v1_13.append(v0_19);
                com.yunke.util.j.d(v1_13.toString());
            } else {
                String v0_8 = v1_9.mkdirs();
                StringBuilder v1_5 = v1_9.getAbsolutePath();
                String v2_2 = new StringBuilder();
                v2_2.append("---checkFileEx---目录创建：");
                v2_2.append(v1_5);
                v2_2.append("---结果：");
                v2_2.append(v0_8);
                com.yunke.util.j.d(v2_2.toString());
                com.yunke.helper.autoTask.AiOpenUtil.a().set(0);
                return kotlin.Unit.INSTANCE;
            }
        }
    }
}
