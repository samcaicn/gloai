package com.yunke.rpa.business.scripts.xhs;
final class XHSScript$captureLiveData2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveTaskId;
    int label;

    public XHSScript$captureLiveData2$1$1(String p1, kotlin.coroutines.c p2)
    {
        this.$liveTaskId = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.xhs.XHSScript$captureLiveData2$1$1(this.$liveTaskId, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.xhs.XHSScript$captureLiveData2$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.errlog.ErrorLogUploadRepository v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p9);
            com.yunke.api.live.errlog.ErrorLogUploadRepository v1_2 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
            String v9_1 = com.yunke.base.YKAppContext.Companion.getContext();
            String v3 = this.$liveTaskId;
            this.label = 1;
            if (v1_2.i(v9_1, v3, com.yunke.api.live.model.LivePlatform.XHS, "others", "直播结束页面", this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v8_2 = new IllegalStateException;
                v8_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_2;
            } else {
                kotlin.e.b(p9);
            }
        }
        return kotlin.l.a;
    }
}
