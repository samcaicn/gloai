package com.yunke.home.ui.main.mine;
final class MineFragment$showDeviceInfoDialog$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public MineFragment$showDeviceInfoDialog$1$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.ui.main.mine.MineFragment$showDeviceInfoDialog$1$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineFragment$showDeviceInfoDialog$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            String v3_5 = new IllegalStateException;
            v3_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_5;
        } else {
            String v1;
            kotlin.e.b(p4);
            String v3_2 = com.yunke.base.data.d.a.l();
            String v0 = 0;
            if (v3_2 == null) {
                v1 = 0;
            } else {
                v1 = v3_2.getUserId();
            }
            String v2 = "";
            if (v1 == null) {
                v1 = "";
            }
            if (v3_2 != null) {
                v0 = v3_2.getCompany();
            }
            if (v0 != null) {
                v2 = v0;
            }
            return new kotlin.Triple(v1, v2, com.yunke.base.utils.j.a.d());
        }
    }
}
