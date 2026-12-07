package com.yunke.helper.autoTask;
public final class AiAutoDBUtil$fetchChooseRobot$2$1 implements retrofit2.Callback {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    AiAutoDBUtil$fetchChooseRobot$2$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        kotlinx.coroutines.CancellableContinuation v2_6 = p3.getMessage();
        Object v3_5 = new StringBuilder();
        v3_5.append("getWorkInfo 网络异常：");
        v3_5.append(v2_6);
        com.yunke.util.j.c("AiAutoDBUtil", v3_5.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void onResponse(retrofit2.Call p5, retrofit2.Response p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "response");
        if (p6.isSuccessful()) {
            Object v6_1;
            kotlinx.coroutines.CancellableContinuation v5_2 = ((com.yunke.entity.DataEntity) p6.body());
            if (v5_2 == null) {
                v6_1 = 0;
            } else {
                v6_1 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v5_2.getData());
            }
            StringBuilder v2_0;
            if (v5_2 == null) {
                v2_0 = 0;
            } else {
                v2_0 = v5_2.getCode();
            }
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "10000")) && ((v6_1 != null) && (v6_1.getRobotId().length() != 0))) {
                if (this.a.isActive()) {
                    this.a.resumeWith(kotlin.Result.constructor-impl(v6_1));
                    return;
                }
            } else {
                Object v6_4;
                if (v5_2 == null) {
                    v6_4 = 0;
                } else {
                    v6_4 = v5_2.getCode();
                }
                kotlinx.coroutines.CancellableContinuation v5_7;
                if (v5_2 == null) {
                    v5_7 = 0;
                } else {
                    v5_7 = v5_2.getMessage();
                }
                StringBuilder v2_5 = new StringBuilder();
                v2_5.append("getWorkInfo 业务失败：code=");
                v2_5.append(v6_4);
                v2_5.append(" msg=");
                v2_5.append(v5_7);
                com.yunke.util.j.c("AiAutoDBUtil", v2_5.toString());
                if (this.a.isActive()) {
                    this.a.resumeWith(kotlin.Result.constructor-impl(0));
                }
            }
        } else {
            kotlinx.coroutines.CancellableContinuation v5_13 = p6.code();
            Object v6_8 = new StringBuilder();
            v6_8.append("getWorkInfo HTTP 失败：code=");
            v6_8.append(v5_13);
            com.yunke.util.j.c("AiAutoDBUtil", v6_8.toString());
            if (this.a.isActive()) {
                this.a.resumeWith(kotlin.Result.constructor-impl(0));
                return;
            }
        }
        return;
    }
}
