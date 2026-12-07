package com.yunke.home.ui.videobank.add.cloud;
final class CloudVideoViewModel$onFailure$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    int label;

    public CloudVideoViewModel$onFailure$1(String p1, kotlin.coroutines.c p2)
    {
        this.$name = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel$onFailure$1(this.$name, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel$onFailure$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_5 = new IllegalStateException;
            v2_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_5;
        } else {
            kotlin.e.b(p3);
            com.yunke.base.YKAppContext v0_1 = com.yunke.base.YKAppContext.Companion.getContext();
            IllegalStateException v2_1 = this.$name;
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v2_1);
            v1_1.append(" 下载失败");
            com.android.lib.base.utils.l.a.d(v0_1, v1_1.toString());
            return kotlin.l.a;
        }
    }
}
