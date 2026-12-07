package com.yunke.helper.ui.mine;
final class ProblemFeedbackActivity$collectAndUploadLogsAsync$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.mine.ProblemFeedbackActivity b;

    ProblemFeedbackActivity$collectAndUploadLogsAsync$1(com.yunke.helper.ui.mine.ProblemFeedbackActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.mine.ProblemFeedbackActivity$collectAndUploadLogsAsync$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.mine.ProblemFeedbackActivity$collectAndUploadLogsAsync$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.yunke.helper.ui.mine.ProblemFeedbackActivity v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p7);
                kotlin.Unit v7_10 = kotlinx.coroutines.Dispatchers.getIO();
                String v1_0 = new com.yunke.helper.ui.mine.ProblemFeedbackActivity$collectAndUploadLogsAsync$1$logFile$1(this.b, 0);
                this.a = 1;
                p7 = kotlinx.coroutines.BuildersKt.withContext(v7_10, v1_0, this);
                if (p7 != v0_0) {
                    if (!this.b.isFinishing()) {
                        if (!this.b.isDestroyed()) {
                            if ((((java.io.File) p7) == null) || (!((java.io.File) p7).exists())) {
                                com.yunke.helper.ui.mine.ProblemFeedbackActivity.P(this.b, 0);
                                com.yunke.helper.ui.mine.ProblemFeedbackActivity v0_7 = new Object[0];
                                com.blankj.utilcode.util.ToastUtils.S("未找到可上传的日志", v0_7);
                            } else {
                                com.yunke.helper.ui.mine.ProblemFeedbackActivity.O(this.b, ((java.io.File) p7));
                            }
                        } else {
                        }
                    }
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p7);
                }
            }
        } catch (kotlin.Unit v7_6) {
            String v1_2 = v7_6.getMessage();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("---------云客log 文件收集异常=");
            v2_2.append(v1_2);
            com.yunke.util.LogUtils.a.c(v2_2.toString());
            if (!this.b.isFinishing()) {
                if (!this.b.isDestroyed()) {
                    com.yunke.helper.ui.mine.ProblemFeedbackActivity.P(this.b, 0);
                    kotlin.Unit v7_7 = v7_6.getMessage();
                    if (v7_7 == null) {
                        v7_7 = "";
                    }
                    com.yunke.helper.ui.mine.ProblemFeedbackActivity v0_16 = new StringBuilder();
                    v0_16.append("日志收集失败");
                    v0_16.append(v7_7);
                    com.yunke.helper.ui.mine.ProblemFeedbackActivity v0_17 = new Object[0];
                    com.blankj.utilcode.util.ToastUtils.S(v0_16.toString(), v0_17);
                }
            }
            return kotlin.Unit.INSTANCE;
        }
        return kotlin.Unit.INSTANCE;
    }
}
