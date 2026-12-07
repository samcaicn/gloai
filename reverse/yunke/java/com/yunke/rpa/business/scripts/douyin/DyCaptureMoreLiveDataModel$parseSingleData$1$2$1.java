package com.yunke.rpa.business.scripts.douyin;
final class DyCaptureMoreLiveDataModel$parseSingleData$1$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $basicDetailData;
    final synthetic android.graphics.Bitmap $bitmap;
    int label;

    public DyCaptureMoreLiveDataModel$parseSingleData$1$2$1(android.graphics.Bitmap p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.coroutines.c p3)
    {
        this.$bitmap = p1;
        this.$basicDetailData = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseSingleData$1$2$1(this.$bitmap, this.$basicDetailData, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseSingleData$1$2$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            String v4_5 = new com.yunke.rpa.data.h();
            String v1_2 = this.$bitmap;
            this.label = 1;
            p4 = v4_5.k("抓取图片内的数据，以纯json字符串返回，包括：营收指标、流量指标、互动指标大项下的所有数据，不包括‘较近7场’。", v1_2, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        this.$basicDetailData.element = ((String) p4);
        kotlin.l v3_4 = timber.log.Timber.a.v("DY");
        Object[] v0_3 = new StringBuilder();
        v0_3.append("解析单场数据：");
        v0_3.append(((String) p4));
        Object[] v0_5 = new Object[0];
        v3_4.a(v0_3.toString(), v0_5);
        return kotlin.l.a;
    }
}
