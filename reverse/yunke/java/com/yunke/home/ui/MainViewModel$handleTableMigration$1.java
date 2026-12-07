package com.yunke.home.ui;
final class MainViewModel$handleTableMigration$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public MainViewModel$handleTableMigration$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.ui.MainViewModel$handleTableMigration$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainViewModel$handleTableMigration$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        try {
            if (v1 == 0) {
                kotlin.e.b(p4);
                timber.log.Timber$a v4_4 = new com.yunke.home.data.InteractionMaterialRepository();
                this.label = 1;
                if (v4_4.i(this) == v0) {
                    return v0;
                }
            } else {
                if (v1 != 1) {
                    kotlin.l v3_2 = new IllegalStateException;
                    v3_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_2;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (kotlin.l v3_3) {
            timber.log.Timber.a.s(v3_3);
        }
        return kotlin.l.a;
    }
}
