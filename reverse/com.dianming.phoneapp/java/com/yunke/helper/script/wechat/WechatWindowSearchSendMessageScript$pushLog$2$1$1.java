package com.yunke.helper.script.wechat;
public final class WechatWindowSearchSendMessageScript$pushLog$2$1$1 extends com.yunke.net.a {
    final synthetic Boolean a;
    final synthetic com.yunke.common.net.request.AutoReplyMatchingContentBody b;
    final synthetic kotlinx.coroutines.CancellableContinuation c;

    WechatWindowSearchSendMessageScript$pushLog$2$1$1(Boolean p1, com.yunke.common.net.request.AutoReplyMatchingContentBody p2, kotlinx.coroutines.CancellableContinuation p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p4)
    {
        super.onError(p4);
        kotlinx.coroutines.CancellableContinuation v4_5 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("---pushLog--onError--");
        v1_2.append(v4_5);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        if (!this.c.isCompleted()) {
            this.c.resumeWith(kotlin.Result.constructor-impl(""));
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.LogUtils.a.c("---pushLog--onFailure--");
        if (!this.c.isCompleted()) {
            this.c.resumeWith(kotlin.Result.constructor-impl(""));
        }
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        String v1_3 = com.yunke.util.GsonUtils.a.d(p5);
        String v2_2 = new StringBuilder();
        v2_2.append("---pushLog--onSuccess--");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v0_1 = this.a;
        if ((v0_1 == null) || (!v0_1.booleanValue())) {
            if (!this.c.isCompleted()) {
                this.c.resumeWith(kotlin.Result.constructor-impl(""));
            }
        } else {
            String v5_3;
            if (p5 == null) {
                v5_3 = 0;
            } else {
                String v5_2 = ((com.yunke.common.net.entity.GetBackId) p5.getData());
                if (v5_2 == null) {
                } else {
                    v5_3 = v5_2.getId();
                }
            }
            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v0_4 = new StringBuilder();
            v0_4.append("postHyyLogHistory--发送记录成功---");
            v0_4.append(v5_3);
            com.yunke.util.j.d(v0_4.toString());
            if ((!android.text.TextUtils.isEmpty(v5_3)) && (v5_3 != null)) {
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.updateTaskNetworkId(this.b.getAppLocalityId(), v5_3, "AUTO_REPLY");
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
