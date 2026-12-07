package com.yunke.live.business.director.lanso.paster;
final class RemotePasterLayerPlayer$show$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $pasterSceneDetailList;
    int I$0;
    int I$1;
    int label;
    final synthetic com.yunke.live.business.director.lanso.paster.b this$0;

    public RemotePasterLayerPlayer$show$1(java.util.List p1, com.yunke.live.business.director.lanso.paster.b p2, kotlin.coroutines.c p3)
    {
        this.$pasterSceneDetailList = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.lanso.paster.RemotePasterLayerPlayer$show$1(this.$pasterSceneDetailList, 0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.paster.RemotePasterLayerPlayer$show$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        int v4;
        String v1_0;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p11);
            v1_0 = this.$pasterSceneDetailList.size();
            v4 = 0;
        } else {
            if (v1_1 != 1) {
                kotlin.l v10_1 = new IllegalStateException;
                v10_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_1;
            } else {
                v1_0 = this.I$1;
                v4 = this.I$0;
                kotlin.e.b(p11);
                v4++;
            }
        }
        if (v4 >= v1_0) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.a("展示结束", v0_1);
            com.yunke.live.business.director.lanso.paster.b.d(0);
            return kotlin.l.a;
        } else {
            long v5_2 = ((com.yunke.api.live.model.PasterSceneDetail) this.$pasterSceneDetailList.get(v4));
            String v6_0 = v5_2.getUrl();
            if ((v6_0 != null) && (v6_0.length() != 0)) {
                long v7_0 = v5_2.getUrl();
                Object[] v8_1 = new StringBuilder();
                v8_1.append("showPaster: index = ");
                v8_1.append(v4);
                v8_1.append(", ");
                v8_1.append(v7_0);
                Object[] v8_2 = new Object[0];
                timber.log.Timber.a.a(v8_1.toString(), v8_2);
                String v6_3 = v5_2.getUrl();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3);
                com.yunke.live.business.director.lanso.paster.b.e(0, v6_3);
                long v5_4 = (((long) v5_2.getDuration()) * 1000);
                this.I$0 = v4;
                this.I$1 = v1_0;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(v5_4, this) != v0_0) {
                } else {
                    return v0_0;
                }
            } else {
            }
        }
    }
}
