package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onFoundRoomCenterDialog$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $text;
    int label;
    final synthetic com.yunke.rpa.business.scripts.douyin.b this$0;

    public DYErrorHandler$onFoundRoomCenterDialog$4(com.yunke.rpa.business.scripts.douyin.b p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$text = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRoomCenterDialog$4(this.this$0, this.$text, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRoomCenterDialog$4) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlin.l v11;
        Object v1 = kotlin.coroutines.intrinsics.a.e();
        Throwable v0_3 = this.label;
        try {
            if (v0_3 == null) {
                kotlin.e.b(p13);
                int v13_5 = this.$text;
                try {
                    Throwable v0_2;
                    Throwable v0_1 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                } catch (Throwable v0_7) {
                    v11 = this;
                    int v13_1 = v0_7;
                    timber.log.Timber.a.s(v13_1);
                    int v13_3 = new Object[0];
                    timber.log.Timber.a.a("10秒后关闭弹框", v13_3);
                    v11.label = 2;
                    if (kotlinx.coroutines.DelayKt.b(10000, v11) != v1) {
                        Object v12_6 = v11.this$0;
                        v11.label = 3;
                        if (com.yunke.rpa.business.scripts.douyin.b.b(v12_6, v11) == v1) {
                            return v1;
                        }
                    }
                }
                if (v0_1 == null) {
                    v0_2 = 0;
                } else {
                    v0_2 = v0_1.getRealRoomCode();
                }
                int v7 = v0_2;
                com.yunke.api.live.errlog.ErrorLogUploadRepository v5_1 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                com.yunke.base.YKAppContext v6 = com.yunke.base.YKAppContext.Companion.getContext();
                Throwable v0_6 = new StringBuilder();
                v0_6.append("弹框提醒：");
                v0_6.append(v13_5);
                String v10_1 = v0_6.toString();
                this.label = 1;
                v11 = this;
                try {
                    if (v5_1.i(v6, v7, com.yunke.api.live.model.LivePlatform.DY, "others", v10_1, this) != v1) {
                    }
                } catch (Throwable v0_7) {
                }
            } else {
                if (v0_3 == 1) {
                    kotlin.e.b(p13);
                    v11 = this;
                } else {
                    if (v0_3 == 2) {
                        kotlin.e.b(p13);
                        v11 = this;
                    } else {
                        if (v0_3 != 3) {
                            Object v12_8 = new IllegalStateException;
                            v12_8("call to \'resume\' before \'invoke\' with coroutine");
                            throw v12_8;
                        } else {
                            kotlin.e.b(p13);
                        }
                    }
                }
            }
        } catch (Throwable v0_8) {
            v13_1 = v0_8;
            v11 = this;
        }
        return kotlin.l.a;
    }
}
