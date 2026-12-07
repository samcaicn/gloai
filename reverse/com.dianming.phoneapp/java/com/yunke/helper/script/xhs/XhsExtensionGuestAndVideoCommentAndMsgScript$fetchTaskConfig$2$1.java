package com.yunke.helper.script.xhs;
public final class XhsExtensionGuestAndVideoCommentAndMsgScript$fetchTaskConfig$2$1 implements retrofit2.Callback {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    XhsExtensionGuestAndVideoCommentAndMsgScript$fetchTaskConfig$2$1(kotlinx.coroutines.CancellableContinuation p1)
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
        v3_5.append("taskConfigInfo 网络异常：");
        v3_5.append(v2_6);
        com.yunke.util.j.c("XhsCombinedScript", v3_5.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void onResponse(retrofit2.Call p4, retrofit2.Response p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "response");
        if (p5.isSuccessful()) {
            Object v5_1;
            kotlinx.coroutines.CancellableContinuation v4_2 = ((com.yunke.entity.DataEntity) p5.body());
            if (v4_2 == null) {
                v5_1 = 0;
            } else {
                v5_1 = ((com.yunke.repository.model.TiktokTaskConfigModel) v4_2.getData());
            }
            if (v5_1 != null) {
                if (this.a.isActive()) {
                    this.a.resumeWith(kotlin.Result.constructor-impl(v5_1));
                }
            } else {
                kotlinx.coroutines.CancellableContinuation v4_7;
                if (v4_2 == null) {
                    v4_7 = 0;
                } else {
                    v4_7 = v4_2.getMessage();
                }
                Object v5_5 = new StringBuilder();
                v5_5.append("taskConfigInfo 业务失败：");
                v5_5.append(v4_7);
                com.yunke.util.j.c("XhsCombinedScript", v5_5.toString());
                if (this.a.isActive()) {
                    this.a.resumeWith(kotlin.Result.constructor-impl(0));
                    return;
                }
            }
        } else {
            kotlinx.coroutines.CancellableContinuation v4_13 = p5.code();
            Object v5_8 = new StringBuilder();
            v5_8.append("taskConfigInfo HTTP 失败：code=");
            v5_8.append(v4_13);
            com.yunke.util.j.c("XhsCombinedScript", v5_8.toString());
            if (this.a.isActive()) {
                this.a.resumeWith(kotlin.Result.constructor-impl(0));
                return;
            }
        }
        return;
    }
}
