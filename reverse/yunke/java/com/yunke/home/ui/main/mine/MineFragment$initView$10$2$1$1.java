package com.yunke.home.ui.main.mine;
final class MineFragment$initView$10$2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public MineFragment$initView$10$2$1$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.ui.main.mine.MineFragment$initView$10$2$1$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineFragment$initView$10$2$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p7);
            com.yunke.home.model.MaterialDownloadManager.INSTANCE.cancelAll();
            com.yunke.api.home.DigitalPersonConfigManager.a.c();
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
            }
        }
        kotlin.l v6_5 = com.yunke.base.utils.TaskFileDirUtil.a.c().listFiles();
        if (v6_5 != null) {
            int v7_3;
            if (v6_5.length != 0) {
                v7_3 = 0;
            } else {
                v7_3 = 1;
            }
            if ((v7_3 ^ 1) == 1) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
                int v7_5 = v6_5.length;
                int v1_1 = 0;
                while (v1_1 < v7_5) {
                    Throwable v2_1 = v6_5[v1_1];
                    if (!v2_1.isFile()) {
                        if (v2_1.isDirectory()) {
                            try {
                                Throwable v2_2 = v2_1.listFiles();
                            } catch (Throwable v2_3) {
                                timber.log.Timber.a.s(v2_3);
                            }
                            if (v2_2 != null) {
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
                                int v3_3 = v2_2.length;
                                int v4 = 0;
                                while (v4 < v3_3) {
                                    v2_2[v4].delete();
                                    v4++;
                                }
                            }
                        }
                    } else {
                        v2_1.delete();
                    }
                    v1_1++;
                }
            }
        }
        return kotlin.l.a;
    }
}
