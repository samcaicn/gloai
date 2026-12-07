package com.yunke.live.business.director.directorlistener;
final class RandomEnvAudioManager$startRandomPlayTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.live.business.director.directorlistener.RandomEnvAudioManager this$0;

    public RandomEnvAudioManager$startRandomPlayTask$1(com.yunke.live.business.director.directorlistener.RandomEnvAudioManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.live.business.director.directorlistener.RandomEnvAudioManager$startRandomPlayTask$1 v0_1 = new com.yunke.live.business.director.directorlistener.RandomEnvAudioManager$startRandomPlayTask$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.directorlistener.RandomEnvAudioManager$startRandomPlayTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        String v1_1;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p14);
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                long v7_0 = com.yunke.live.business.director.directorlistener.RandomEnvAudioManager.d(this.this$0);
                Object[] v9_1 = (v7_0 / ((long) 1000));
                String v11_1 = new StringBuilder();
                v11_1.append("RandomEnvAudioManager: 首次播放等待时间: ");
                v11_1.append(v9_1);
                v11_1.append("秒");
                Object[] v10 = new Object[0];
                timber.log.Timber.a.a(v11_1.toString(), v10);
                this.L$0 = v1_1;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(v7_0, this) != v0_0) {
                    while (kotlinx.coroutines.n0.e(v1_1)) {
                        Object v14_8 = com.yunke.live.business.director.directorlistener.RandomEnvAudioManager.e(this.this$0);
                        if (v14_8 != null) {
                            v14_8.stopPlay();
                        }
                        com.yunke.live.business.director.directorlistener.RandomEnvAudioManager.g(this.this$0, 0);
                        com.yunke.live.business.director.directorlistener.RandomEnvAudioManager.f(this.this$0);
                        long v7_1 = com.yunke.live.business.director.directorlistener.RandomEnvAudioManager.d(this.this$0);
                        Object[] v9_4 = (v7_1 / ((long) 1000));
                        String v5_3 = new StringBuilder();
                        v5_3.append("RandomEnvAudioManager: 下次播放等待时间: ");
                        v5_3.append(v9_4);
                        v5_3.append("秒");
                        Object[] v9_5 = new Object[0];
                        timber.log.Timber.a.a(v5_3.toString(), v9_5);
                        this.L$0 = v1_1;
                        this.label = 2;
                        if (kotlinx.coroutines.DelayKt.b(v7_1, this) == v0_0) {
                            return v0_0;
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 == 1) {
                    v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                } else {
                    if (v1_2 != 2) {
                        kotlin.l v13_1 = new IllegalStateException;
                        v13_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v13_1;
                    } else {
                        v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                    }
                }
                kotlin.e.b(p14);
            }
        } catch (java.util.concurrent.CancellationException) {
            Object v14_10 = new Object[0];
            timber.log.Timber.a.a("RandomEnvAudioManager: 随机播放任务被取消", v14_10);
        } catch (kotlin.l v13_2) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.f(v13_2, "RandomEnvAudioManager: 随机播放任务执行异常", v0_1);
        }
        return kotlin.l.a;
    }
}
