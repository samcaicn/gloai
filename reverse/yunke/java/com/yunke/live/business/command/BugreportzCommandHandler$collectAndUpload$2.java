package com.yunke.live.business.command;
final class BugreportzCommandHandler$collectAndUpload$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public BugreportzCommandHandler$collectAndUpload$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.business.command.BugreportzCommandHandler$collectAndUpload$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.command.BugreportzCommandHandler$collectAndUpload$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_6 = this.label;
        if (v1_6 == null) {
            kotlin.e.b(p13);
            if (com.yunke.base.utils.RootUtils.h()) {
                com.yunke.live.data.UploadLogRepository v13_6 = com.yunke.base.YKAppContext.Companion.getContext();
                StringBuilder v4_3 = timber.log.Timber.a;
                String v6_2 = new Object[0];
                v4_3.v("BugreportzCommandHandler").k("开始执行 bugreportz", v6_2);
                java.io.File v5_2 = com.yunke.base.utils.RootUtils.i("bugreportz");
                StringBuilder v4_4 = v4_3.v("BugreportzCommandHandler");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2);
                String v6_4 = kotlin.text.v.d1(v5_2, 800);
                String v7_2 = new StringBuilder();
                v7_2.append("bugreportz 输出(截断): ");
                v7_2.append(v6_4);
                String v7_3 = new Object[0];
                v4_4.a(v7_2.toString(), v7_3);
                StringBuilder v4_7 = kotlin.sequences.SequencesKt___SequencesKt.w(kotlin.text.StringsKt__StringsKt.d0(v5_2), com.yunke.live.business.command.BugreportzCommandHandler$collectAndUpload$2$zipLine$1.INSTANCE).iterator();
                do {
                    String v7_4 = 0;
                    if (v4_7.hasNext()) {
                        String v6_8 = v4_7.next();
                    }
                    String v7_6 = ((String) v7_4);
                    if (v7_6 != null) {
                        StringBuilder v4_10 = kotlin.text.StringsKt__StringsKt.T0(kotlin.text.StringsKt__StringsKt.m0(v7_6, "OK:")).toString();
                        if (v4_10.length() != 0) {
                            com.yunke.live.data.UploadLogRepository v13_18 = v13_6.getCacheDir();
                            String v6_9 = System.currentTimeMillis();
                            long v8_5 = new StringBuilder();
                            v8_5.append("bugreportz_");
                            v8_5.append(v6_9);
                            v8_5.append(".zip");
                            java.io.File v5_5 = new java.io.File(v13_18, v8_5.toString());
                            com.yunke.live.data.UploadLogRepository v13_19 = com.yunke.live.business.command.BugreportzCommandHandler.a;
                            StringBuilder v4_11 = com.yunke.live.business.command.BugreportzCommandHandler.b(v13_19, v4_10);
                            String v6_12 = v5_5.getAbsolutePath();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_12, "getAbsolutePath(...)");
                            com.yunke.live.data.UploadLogRepository v13_20 = com.yunke.live.business.command.BugreportzCommandHandler.b(v13_19, v6_12);
                            String v6_13 = android.os.Process.myUid();
                            long v8_6 = android.os.Process.myUid();
                            StringBuilder v9_4 = new StringBuilder();
                            v9_4.append("mv ");
                            v9_4.append(v4_11);
                            v9_4.append(" ");
                            v9_4.append(v13_20);
                            v9_4.append(" && chmod 666 ");
                            v9_4.append(v13_20);
                            v9_4.append(" && chown ");
                            v9_4.append(v6_13);
                            v9_4.append(":");
                            v9_4.append(v8_6);
                            v9_4.append(" ");
                            v9_4.append(v13_20);
                            com.yunke.base.utils.RootUtils.i(v9_4.toString());
                            if ((v5_5.exists()) && (v5_5.length() != 0)) {
                                com.yunke.live.data.UploadLogRepository v13_7 = timber.log.Timber.a.v("BugreportzCommandHandler");
                                String v1_0 = v5_5.getAbsolutePath();
                                long v8_1 = v5_5.length();
                                StringBuilder v4_2 = new StringBuilder();
                                v4_2.append("bugreportz zip 就绪: ");
                                v4_2.append(v1_0);
                                v4_2.append(", size=");
                                v4_2.append(v8_1);
                                Object[] v3_0 = new Object[0];
                                v13_7.k(v4_2.toString(), v3_0);
                                com.yunke.live.data.UploadLogRepository v13_9 = new com.yunke.live.data.UploadLogRepository();
                                String v1_3 = v5_5.getAbsolutePath();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getAbsolutePath(...)");
                                this.label = 1;
                                if (v13_9.d(v1_3, 1, this) == v0_0) {
                                    return v0_0;
                                }
                            } else {
                                Object v12_3 = timber.log.Timber.a.v("BugreportzCommandHandler");
                                com.yunke.live.data.UploadLogRepository v13_10 = v5_5.getAbsolutePath();
                                Object[] v0_2 = new StringBuilder();
                                v0_2.append("mv zip 失败: ");
                                v0_2.append(v13_10);
                                Object[] v0_3 = new Object[0];
                                v12_3.r(v0_2.toString(), v0_3);
                                return kotlin.l.a;
                            }
                        } else {
                            com.yunke.live.data.UploadLogRepository v13_12 = new Object[0];
                            timber.log.Timber.a.v("BugreportzCommandHandler").r("OK: 后路径为空", v13_12);
                            return kotlin.l.a;
                        }
                    } else {
                        Object v12_9 = timber.log.Timber.a.v("BugreportzCommandHandler");
                        com.yunke.live.data.UploadLogRepository v13_13 = v5_2.length();
                        Object[] v0_6 = new StringBuilder();
                        v0_6.append("未解析到 OK: 行，可能失败。全文长度=");
                        v0_6.append(v13_13);
                        Object[] v0_7 = new Object[0];
                        v12_9.r(v0_6.toString(), v0_7);
                        return kotlin.l.a;
                    }
                } while(!kotlin.text.t.F(((String) v6_8), "OK:", 0, 2, 0));
                v7_4 = v6_8;
            } else {
                com.yunke.live.data.UploadLogRepository v13_15 = new Object[0];
                timber.log.Timber.a.v("BugreportzCommandHandler").r("无 root，跳过 bugreportz", v13_15);
                return kotlin.l.a;
            }
        } else {
            if (v1_6 != 1) {
                Object v12_14 = new IllegalStateException;
                v12_14("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_14;
            } else {
                kotlin.e.b(p13);
            }
        }
        return kotlin.l.a;
    }
}
