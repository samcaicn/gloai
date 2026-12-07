package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onFoundRoomCenterDialog$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.scripts.douyin.b this$0;

    public DYErrorHandler$onFoundRoomCenterDialog$3(com.yunke.rpa.business.scripts.douyin.b p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRoomCenterDialog$3(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRoomCenterDialog$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p4);
            String v4_2 = this.this$0;
            this.label = 1;
            if (com.yunke.rpa.business.scripts.douyin.b.b(v4_2, this) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        return kotlin.l.a;
    }
}
