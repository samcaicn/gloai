package com.yunke.rpa.business.scripts.douyin;
final class DyCaptureMoreLiveDataModel$parseBasicData$basicDataUrl$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public DyCaptureMoreLiveDataModel$parseBasicData$basicDataUrl$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseBasicData$basicDataUrl$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseBasicData$basicDataUrl$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.YKAppContext v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p4);
            String v4_3 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
            com.yunke.base.YKAppContext v1_0 = com.yunke.base.YKAppContext.Companion.getContext();
            this.label = 1;
            IllegalStateException v3_1 = v4_3.e(v1_0, this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
