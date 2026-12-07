package com.yunke.helper.ui.wxWindows;
final class WechatHomeWindowActivity$getWechatInfo$1$onSuccess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.common.net.entity.ShenLanWxInfoEntity b;
    final synthetic com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity c;
    final synthetic String d;

    WechatHomeWindowActivity$getWechatInfo$1$onSuccess$1(com.yunke.common.net.entity.ShenLanWxInfoEntity p1, com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$getWechatInfo$1$onSuccess$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$getWechatInfo$1$onSuccess$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p7);
                if (!android.text.TextUtils.isEmpty(this.b.getCode())) {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v7_3 = kotlinx.coroutines.Dispatchers.getIO();
                    String v3_1 = new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$getWechatInfo$1$onSuccess$1$1(this.b, 0);
                    this.a = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v7_3, v3_1, this) != v0_0) {
                        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v7_13 = this.b.getWechat();
                        if ((v7_13 == null) || ((android.text.TextUtils.isEmpty(v7_13.getCustomerWechat())) && (android.text.TextUtils.isEmpty(v7_13.getCustomerWechatId())))) {
                            com.yunke.util.j.c("getWxInfoByNickName", "信息不完整或者异常，去脚本获取");
                            com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v7_17 = this.c;
                            com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v0_7 = this.d;
                            String v1_3 = this.b.getCode();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "data.code");
                            v7_17.q0(v0_7, v1_3);
                        } else {
                            com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v0_8 = this.c;
                            String v1_4 = this.d;
                            com.yunke.common.net.entity.ShenLanWxInfoEntity v2_4 = this.b;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "data");
                            com.yunke.helper.ui.task.TaskDataUtils.a.Q(v0_8, v1_4, v2_4);
                            this.c.finish();
                        }
                    }
                } else {
                    com.yunke.util.j.c("getWxInfoByNickName", "----当前接口code有问题");
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v7_6 = kotlinx.coroutines.Dispatchers.getIO();
                    com.yunke.common.net.entity.ShenLanWxInfoEntity v2_1 = new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$getWechatInfo$1$onSuccess$1$slCode$1(0);
                    this.a = 1;
                    p7 = kotlinx.coroutines.BuildersKt.withContext(v7_6, v2_1, this);
                    if (p7 != v0_0) {
                        if (android.text.TextUtils.isEmpty(((String) p7))) {
                            com.yunke.common.util.a.b(this.c, "获取授权码异常");
                            return kotlin.Unit.INSTANCE;
                        } else {
                            this.b.setCode(((String) p7));
                        }
                    } else {
                    }
                }
                return v0_0;
            } else {
                if (v1_1 == 1) {
                    kotlin.ResultKt.throwOnFailure(p7);
                } else {
                    if (v1_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p7);
                    }
                }
            }
        } catch (com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v7_21) {
            com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v7_22 = v7_21.getMessage();
            com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v0_10 = new StringBuilder();
            v0_10.append("处理数据异常: ");
            v0_10.append(v7_22);
            com.yunke.util.j.c("getWxInfoByNickName", v0_10.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
