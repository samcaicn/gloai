package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$uploadUnknownPage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $className;
    final synthetic String $text;
    int label;

    public DYErrorHandler$uploadUnknownPage$1(String p1, String p2, kotlin.coroutines.c p3)
    {
        this.$text = p1;
        this.$className = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$uploadUnknownPage$1(this.$text, this.$className, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$uploadUnknownPage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Throwable v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p12);
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1000, this) != v0_0) {
                    String v12_2 = this.$text;
                    String v1_0 = this.$className;
                    StringBuilder v3_3;
                    StringBuilder v3_2 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                    if (v3_2 == null) {
                        v3_3 = 0;
                    } else {
                        v3_3 = v3_2.getRealRoomCode();
                    }
                    int v6 = v3_3;
                    com.yunke.api.live.errlog.ErrorLogUploadRepository v4_1 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                    com.yunke.base.YKAppContext v5 = com.yunke.base.YKAppContext.Companion.getContext();
                    StringBuilder v3_6 = new StringBuilder();
                    v3_6.append(v12_2);
                    v3_6.append("-");
                    v3_6.append(v1_0);
                    String v9 = v3_6.toString();
                    this.label = 2;
                    if (v4_1.i(v5, v6, com.yunke.api.live.model.LivePlatform.DY, "platform_unknown_page", v9, this) == v0_0) {
                        return v0_0;
                    }
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p12);
                } else {
                    if (v1_1 != 2) {
                        Object v11_2 = new IllegalStateException;
                        v11_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_2;
                    } else {
                        kotlin.e.b(p12);
                    }
                }
            }
        } catch (Throwable v0_1) {
            timber.log.Timber.a.s(v0_1);
        }
        return kotlin.l.a;
    }
}
