package com.yunke.tts;
final class TTSSynthesisScheduler$schedulePreload$job$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $segmentId;
    final synthetic com.yunke.tts.TTSSynthesisScheduler$b $task;
    int label;
    final synthetic com.yunke.tts.TTSSynthesisScheduler this$0;

    public TTSSynthesisScheduler$schedulePreload$job$1(com.yunke.tts.TTSSynthesisScheduler p1, String p2, com.yunke.tts.TTSSynthesisScheduler$b p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$segmentId = p2;
        this.$task = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.tts.TTSSynthesisScheduler$schedulePreload$job$1(this.this$0, this.$segmentId, this.$task, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.TTSSynthesisScheduler$schedulePreload$job$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        java.util.concurrent.ConcurrentHashMap v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p5);
                com.yunke.tts.TTSSynthesisScheduler.f(this.this$0).setValue(new com.yunke.tts.TTSSynthesisScheduler$a$d(this.$segmentId));
                java.util.concurrent.ConcurrentHashMap v5_1 = this.this$0;
                String v1_1 = this.$task;
                this.label = 1;
                p5 = com.yunke.tts.TTSSynthesisScheduler.g(v5_1, v1_1, this);
                if (p5 != v0_0) {
                    com.yunke.tts.TTSSynthesisScheduler.e(this.this$0).put(this.$segmentId, ((com.yunke.tts.TTSSynthesisScheduler$c) p5));
                    com.yunke.tts.TTSSynthesisScheduler.f(this.this$0).setValue(new com.yunke.tts.TTSSynthesisScheduler$a$a(this.$segmentId, ((com.yunke.tts.TTSSynthesisScheduler$c) p5)));
                    java.util.concurrent.ConcurrentHashMap v0_6 = com.yunke.tts.TTSSynthesisScheduler.c(this.this$0);
                    if (v0_6 != null) {
                        v0_6.invoke(this.$segmentId, ((com.yunke.tts.TTSSynthesisScheduler$c) p5));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (java.util.concurrent.ConcurrentHashMap v5_6) {
            throw v5_6;
        } catch (java.util.concurrent.ConcurrentHashMap v5_4) {
            String v1_7 = this.$segmentId;
            String v2_3 = new StringBuilder();
            v2_3.append("预加载失败: ");
            v2_3.append(v1_7);
            String v2_5 = new Object[0];
            timber.log.Timber.a.f(v5_4, v2_3.toString(), v2_5);
            com.yunke.tts.TTSSynthesisScheduler.f(this.this$0).setValue(new com.yunke.tts.TTSSynthesisScheduler$a$b(this.$segmentId, v5_4));
            java.util.concurrent.ConcurrentHashMap v0_11 = com.yunke.tts.TTSSynthesisScheduler.d(this.this$0);
            if (v0_11 != null) {
                v0_11.invoke(this.$segmentId, v5_4);
            }
        } catch (java.util.concurrent.ConcurrentHashMap v5_7) {
            com.yunke.tts.TTSSynthesisScheduler.a(this.this$0).remove(this.$segmentId);
            throw v5_7;
        }
        com.yunke.tts.TTSSynthesisScheduler.a(this.this$0).remove(this.$segmentId);
        return kotlin.l.a;
    }
}
