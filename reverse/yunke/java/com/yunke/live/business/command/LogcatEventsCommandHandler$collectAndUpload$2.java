package com.yunke.live.business.command;
final class LogcatEventsCommandHandler$collectAndUpload$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;

    public LogcatEventsCommandHandler$collectAndUpload$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.business.command.LogcatEventsCommandHandler$collectAndUpload$2;
        this(p2);
        this.L$0 = p1;
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.command.LogcatEventsCommandHandler$collectAndUpload$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p11);
            com.yunke.live.data.UploadLogRepository v11_7 = com.yunke.base.YKAppContext.Companion.getContext().getCacheDir();
            String v3_0 = System.currentTimeMillis();
            String v5_4 = new StringBuilder();
            v5_4.append("logcat_events_");
            v5_4.append(v3_0);
            v5_4.append(".txt");
            String v1_4 = new java.io.File(v11_7, v5_4.toString());
            if (!com.yunke.base.utils.RootUtils.h()) {
                try {
                    com.yunke.live.business.command.LogcatEventsCommandHandler.b(com.yunke.live.business.command.LogcatEventsCommandHandler.a, v1_4);
                    com.yunke.live.data.UploadLogRepository v11_14 = kotlin.Result.constructor-impl(kotlin.l.a);
                } catch (com.yunke.live.data.UploadLogRepository v11_15) {
                    v11_14 = kotlin.Result.constructor-impl(kotlin.e.a(v11_15));
                }
                com.yunke.live.data.UploadLogRepository v11_17 = kotlin.Result.exceptionOrNull-impl(v11_14);
                if (v11_17 != null) {
                    Object[] v7_0 = new Object[0];
                    timber.log.Timber.a.v("LogcatEventsCommandHandler").t(v11_17, "非 root 采集 logcat events 失败", v7_0);
                }
            } else {
                long v6_5 = v1_4.getAbsolutePath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "getAbsolutePath(...)");
                com.yunke.live.data.UploadLogRepository v11_19 = com.yunke.live.business.command.LogcatEventsCommandHandler.c(com.yunke.live.business.command.LogcatEventsCommandHandler.a, v6_5);
                long v6_7 = new StringBuilder();
                v6_7.append("rm -f ");
                v6_7.append(v11_19);
                com.yunke.base.utils.RootUtils.i(v6_7.toString());
                long v6_10 = new StringBuilder();
                v6_10.append("/system/bin/logcat -b events -d > ");
                v6_10.append(v11_19);
                v6_10.append(" 2>&1");
                com.yunke.base.utils.RootUtils.i(v6_10.toString());
                long v6_12 = android.os.Process.myUid();
                Object[] v7_4 = android.os.Process.myUid();
                StringBuilder v8_5 = new StringBuilder();
                v8_5.append("chmod 666 ");
                v8_5.append(v11_19);
                v8_5.append(" && chown ");
                v8_5.append(v6_12);
                v8_5.append(":");
                v8_5.append(v7_4);
                v8_5.append(" ");
                v8_5.append(v11_19);
                com.yunke.base.utils.RootUtils.i(v8_5.toString());
            }
            if ((v1_4.exists()) && (v1_4.length() != 0)) {
                com.yunke.live.data.UploadLogRepository v11_4 = timber.log.Timber.a.v("LogcatEventsCommandHandler");
                String v5_0 = v1_4.getAbsolutePath();
                long v6_1 = v1_4.length();
                StringBuilder v8_2 = new StringBuilder();
                v8_2.append("logcat events 就绪: ");
                v8_2.append(v5_0);
                v8_2.append(", size=");
                v8_2.append(v6_1);
                Object[] v4_0 = new Object[0];
                v11_4.k(v8_2.toString(), v4_0);
                com.yunke.live.data.UploadLogRepository v11_6 = new com.yunke.live.data.UploadLogRepository();
                String v1_1 = v1_4.getAbsolutePath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getAbsolutePath(...)");
                this.label = 1;
                if (v11_6.d(v1_1, 1, this) == v0_0) {
                    return v0_0;
                }
            } else {
                Object v10_3 = timber.log.Timber.a.v("LogcatEventsCommandHandler");
                com.yunke.live.data.UploadLogRepository v11_8 = v1_4.getAbsolutePath();
                Object[] v0_2 = new StringBuilder();
                v0_2.append("logcat events 文件缺失或为空: ");
                v0_2.append(v11_8);
                Object[] v0_3 = new Object[0];
                v10_3.r(v0_2.toString(), v0_3);
                return kotlin.l.a;
            }
        } else {
            if (v1_3 != 1) {
                Object v10_5 = new IllegalStateException;
                v10_5("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_5;
            } else {
                kotlin.e.b(p11);
            }
        }
        return kotlin.l.a;
    }
}
