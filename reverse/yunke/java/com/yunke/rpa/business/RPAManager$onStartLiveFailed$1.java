package com.yunke.rpa.business;
final class RPAManager$onStartLiveFailed$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $errorText;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;

    public RPAManager$onStartLiveFailed$1(com.yunke.api.live.model.LiveInfo p1, String p2, kotlin.coroutines.c p3)
    {
        this.$liveInfo = p1;
        this.$errorText = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.RPAManager$onStartLiveFailed$1(this.$liveInfo, this.$errorText, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$onStartLiveFailed$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlin.l v9;
        Throwable v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p11);
            Throwable v11_7 = this.$liveInfo;
            int v1_3 = this.$errorText;
            try {
                com.yunke.rpa.business.RPAManager$showOrHideWindow$1 v3_3 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                int v4_1 = com.yunke.base.YKAppContext.Companion.getContext();
                int v5_0 = v11_7.getRealRoomCode();
                com.yunke.api.live.model.LivePlatform v6 = v11_7.getTaskInfo().getLivePlatform();
                Throwable v11_3 = new StringBuilder();
                v11_3.append("开播失败：");
                v11_3.append(v1_3);
                String v8_1 = v11_3.toString();
                this.label = 1;
                v9 = this;
                try {
                    if (v3_3.i(v4_1, v5_0, v6, "script_error", v8_1, this) == v0_0) {
                        return v0_0;
                    }
                } catch (Throwable v0_1) {
                    Throwable v11_4 = v0_1;
                    timber.log.Timber.a.s(v11_4);
                }
            } catch (Throwable v0_1) {
                v9 = this;
            }
        } else {
            if (v1_0 != 1) {
                timber.log.Timber$a v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                try {
                    kotlin.e.b(p11);
                    v9 = this;
                } catch (Throwable v0_2) {
                    v11_4 = v0_2;
                    v9 = this;
                }
            }
        }
        com.yunke.rpa.business.d.h();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.RPAManager$showOrHideWindow$1(0, v9.$liveInfo, v9.$errorText, 0), 3, 0);
        return kotlin.l.a;
    }
}
