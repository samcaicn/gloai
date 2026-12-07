package com.yunke.live.business;
final class HeadsetDetectionManager$onHeadsetPlugChanged$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isPlugIn;
    int label;

    public HeadsetDetectionManager$onHeadsetPlugChanged$2(boolean p1, kotlin.coroutines.c p2)
    {
        this.$isPlugIn = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.HeadsetDetectionManager$onHeadsetPlugChanged$2(this.$isPlugIn, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.HeadsetDetectionManager$onHeadsetPlugChanged$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.l v1_2;
            kotlin.e.b(p2);
            com.yunke.base.YKAppContext vtmp2 = com.yunke.base.YKAppContext.Companion.getContext();
            if (!this.$isPlugIn) {
                v1_2 = "内录器(耳机)已断开";
            } else {
                v1_2 = "内录器(耳机)已连接";
            }
            com.android.lib.base.utils.l.a.d(vtmp2, v1_2);
            return kotlin.l.a;
        }
    }
}
