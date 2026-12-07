package com.yunke.helper.script.wechat;
public final class WechatWindowSearchSendMessageScript$getFriendInfo$2$1$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    WechatWindowSearchSendMessageScript$getFriendInfo$2$1$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        kotlinx.coroutines.CancellableContinuation v3_5 = com.yunke.util.GsonUtils.a.d(p3);
        Object v0_5 = new StringBuilder();
        v0_5.append("onError:  ");
        v0_5.append(v3_5);
        com.yunke.util.j.c("getFriendInfo", v0_5.toString());
        if (!this.a.isCompleted()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(""));
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c("getFriendInfo", "onFailure:  网络异常");
        if (!this.a.isCompleted()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(""));
        }
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        Object v4_4;
        kotlinx.coroutines.CancellableContinuation v0_1 = com.yunke.util.GsonUtils.a.d(p4);
        kotlin.Result$Companion v1_2 = new StringBuilder();
        v1_2.append("entity:  ");
        v1_2.append(v0_1);
        com.yunke.util.j.c("getFriendInfo", v1_2.toString());
        if (p4 == null) {
            v4_4 = 0;
        } else {
            Object v4_2 = ((com.yunke.common.net.entity.ShenLanWxInfoEntity) p4.getData());
            if (v4_2 == null) {
            } else {
                Object v4_3 = v4_2.getWechat();
                if (v4_3 == null) {
                } else {
                    v4_4 = v4_3.getCustomerWechatId();
                }
            }
        }
        if (v4_4 == null) {
            v4_4 = "";
        }
        if (!this.a.isCompleted()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(v4_4));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
