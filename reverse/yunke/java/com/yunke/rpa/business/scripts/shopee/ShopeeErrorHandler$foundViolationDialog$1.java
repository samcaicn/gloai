package com.yunke.rpa.business.scripts.shopee;
final class ShopeeErrorHandler$foundViolationDialog$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $text;
    private synthetic Object L$0;
    int label;

    public ShopeeErrorHandler$foundViolationDialog$1(String p1, kotlin.coroutines.c p2)
    {
        this.$text = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.business.scripts.shopee.ShopeeErrorHandler$foundViolationDialog$1 v0_1 = new com.yunke.rpa.business.scripts.shopee.ShopeeErrorHandler$foundViolationDialog$1(this.$text, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.shopee.ShopeeErrorHandler$foundViolationDialog$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        long v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_4 = this.label;
        Long v2 = 0;
        try {
            if (v1_4 == 0) {
                kotlin.e.b(p11);
                String v11_7 = this.$text;
                int v5;
                int v1_2 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                if (v1_2 == 0) {
                    v5 = 0;
                } else {
                    v5 = v1_2.getRealRoomCode();
                }
                com.yunke.api.live.errlog.ErrorLogUploadRepository v3_1 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                com.yunke.base.YKAppContext v4_1 = com.yunke.base.YKAppContext.Companion.getContext();
                String v8_1 = new StringBuilder();
                v8_1.append("违规弹框：");
                v8_1.append(v11_7);
                String v8_2 = v8_1.toString();
                this.label = 1;
                if (v3_1.i(v4_1, v5, com.yunke.api.live.model.LivePlatform.SHOPEE, "platform_warning", v8_2, this) != v0_0) {
                    kotlin.l v10_4 = com.yunke.rpa.YKRpaService.Companion.getInstance();
                    String v11_2 = com.yunke.live.YKLiveService.Companion;
                    long v0_2 = v11_2.getInstance().getLivingInfo();
                    if (v0_2 != 0) {
                        long v0_3 = v0_2.getTaskInfo();
                        if (v0_3 != 0) {
                            v2 = d4.a.d(v0_3.getTaskId());
                        }
                    }
                    String v11_6;
                    String v11_4 = v11_2.getInstance().getLivingInfo();
                    if (v11_4 == null) {
                        v11_6 = "";
                    } else {
                        v11_6 = v11_4.getLiveTaskId();
                        if (v11_6 == null) {
                        }
                    }
                    v10_4.stopLive(v2, v11_6);
                    kotlin.Result.constructor-impl(kotlin.l.a);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_4 != 1) {
                    kotlin.l v10_2 = new IllegalStateException;
                    v10_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_2;
                } else {
                    kotlin.e.b(p11);
                }
            }
        } catch (long v0_5) {
            kotlin.Result.constructor-impl(kotlin.e.a(v0_5));
        }
        return kotlin.l.a;
    }
}
