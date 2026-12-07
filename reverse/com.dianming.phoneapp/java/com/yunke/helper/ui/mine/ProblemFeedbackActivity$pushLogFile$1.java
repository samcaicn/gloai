package com.yunke.helper.ui.mine;
public final class ProblemFeedbackActivity$pushLogFile$1 implements retrofit2.Callback {
    final synthetic com.yunke.helper.ui.mine.ProblemFeedbackActivity a;

    ProblemFeedbackActivity$pushLogFile$1(com.yunke.helper.ui.mine.ProblemFeedbackActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.mine.ProblemFeedbackActivity p0)
    {
        com.yunke.helper.ui.mine.ProblemFeedbackActivity$pushLogFile$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.mine.ProblemFeedbackActivity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if ((!p4.isFinishing()) && (!p4.isDestroyed())) {
            com.yunke.helper.ui.mine.ProblemFeedbackActivity.P(p4, 0);
            Object[] v2_0 = com.yunke.common.utils.e.r();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getToday()");
            com.yunke.helper.utils.CrashLogUploadSyncManager.a.i(p4, v2_0, 1);
            Object[] v2_1 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.S("反馈成功", v2_1);
            com.yunke.helper.ui.mine.ProblemFeedbackActivity.L(p4, p4.X());
            if (!com.yunke.helper.ui.mine.ProblemFeedbackActivity.M(p4)) {
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            } else {
                p4.finish();
                return;
            }
        } else {
            return;
        }
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        if ((!this.a.isFinishing()) && (!this.a.isDestroyed())) {
            com.yunke.helper.ui.mine.ProblemFeedbackActivity.P(this.a, 0);
            com.yunke.util.LogUtils.a.c(p4.getMessage());
            com.yunke.helper.ui.mine.ProblemFeedbackActivity v3_5 = p4.getMessage();
            String v4_2 = new StringBuilder();
            v4_2.append("反馈失败");
            v4_2.append(v3_5);
            String v4_3 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.S(v4_2.toString(), v4_3);
            com.yunke.helper.ui.mine.ProblemFeedbackActivity v3_7 = this.a;
            com.yunke.helper.ui.mine.ProblemFeedbackActivity.L(v3_7, v3_7.X());
        }
        return;
    }

    public void onResponse(retrofit2.Call p5, retrofit2.Response p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "response");
        com.yunke.helper.ui.mine.ProblemFeedbackActivity v5_8 = ((com.yunke.entity.YunkeStatusEntity) p6.body());
        String v0_1 = 0;
        if (p6.isSuccessful()) {
            String v6_1;
            if (v5_8 == null) {
                v6_1 = 0;
            } else {
                v6_1 = v5_8.getCode();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "10000")) {
                new android.os.Handler().postDelayed(new com.yunke.helper.ui.mine.e(this.a), 3000);
                return;
            }
        }
        if ((!this.a.isFinishing()) && (!this.a.isDestroyed())) {
            String v6_8;
            com.yunke.helper.ui.mine.ProblemFeedbackActivity.P(this.a, 0);
            if (v5_8 == null) {
                if (v5_8 == null) {
                    v6_8 = 0;
                } else {
                    v6_8 = v5_8.getMessage();
                }
                if (v6_8 == null) {
                    v6_8 = "服务器返回异常";
                }
            } else {
                v6_8 = v5_8.getMsg();
                if (v6_8 == null) {
                }
            }
            if (v5_8 != null) {
                v0_1 = v5_8.getCode();
            }
            com.yunke.helper.ui.mine.ProblemFeedbackActivity v5_3 = new StringBuilder();
            v5_3.append("---------云客log 上传失败 code=");
            v5_3.append(v0_1);
            v5_3.append(" msg=");
            v5_3.append(v6_8);
            com.yunke.util.LogUtils.a.c(v5_3.toString());
            com.yunke.helper.ui.mine.ProblemFeedbackActivity v5_7 = new StringBuilder();
            v5_7.append("反馈失败");
            v5_7.append(v6_8);
            String v6_9 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.S(v5_7.toString(), v6_9);
            com.yunke.helper.ui.mine.ProblemFeedbackActivity v5_10 = this.a;
            com.yunke.helper.ui.mine.ProblemFeedbackActivity.L(v5_10, v5_10.X());
        }
        return;
    }
}
