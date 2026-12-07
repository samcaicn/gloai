package com.yunke.rpa.business.newinteraction.model;
public final class RPATaskPriorityBlockingQueue {
    private final java.util.concurrent.PriorityBlockingQueue queue;

    public RPATaskPriorityBlockingQueue()
    {
        this.queue = new java.util.concurrent.PriorityBlockingQueue(11, new com.yunke.rpa.business.newinteraction.model.b(com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue$queue$1.INSTANCE));
        return;
    }

    public static synthetic int a(j4.p p0, Object p1, Object p2)
    {
        return com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue.queue$lambda$0(p0, p1, p2);
    }

    private final boolean checkRepeatable(com.yunke.rpa.business.newinteraction.model.InteractionTask p6)
    {
        if (!p6.isRepeatable()) {
            int v5_4 = this.queue.iterator();
            while (v5_4.hasNext()) {
                com.yunke.rpa.business.newinteraction.model.InteractionTask v0_1 = v5_4.next();
                com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v2_1 = ((com.yunke.rpa.business.newinteraction.model.InteractionTask) v0_1);
                if ((v2_1.getTaskType() == p6.getTaskType()) && (v2_1.getTaskSubType() == p6.getTaskSubType())) {
                }
                com.yunke.rpa.business.newinteraction.model.InteractionTask v0_2 = ((com.yunke.rpa.business.newinteraction.model.InteractionTask) v0_1);
                if (v0_2 != null) {
                    v0_2.setExpireAt(p6.getExpireAt());
                    return 0;
                } else {
                    return 1;
                }
            }
            v0_1 = 0;
        } else {
            return 1;
        }
    }

    private final void notifyExpired(com.yunke.rpa.business.newinteraction.model.InteractionTask p3)
    {
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("task-queue");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("task expired：");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        v2_1.k(v0_4.toString(), v0_2);
        return;
    }

    private static final int queue$lambda$0(j4.p p1, Object p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        return ((Number) p1.invoke(p2, p3)).intValue();
    }

    private final void removeExpiredTask()
    {
        java.util.Iterator v0_1 = this.queue.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "iterator(...)");
        while (v0_1.hasNext()) {
            com.yunke.rpa.business.newinteraction.model.InteractionTask v1_1 = ((com.yunke.rpa.business.newinteraction.model.InteractionTask) v0_1.next());
            if (System.currentTimeMillis() > v1_1.getExpireAt()) {
                this.queue.remove(v1_1);
            }
        }
        return;
    }

    public final java.util.concurrent.PriorityBlockingQueue getQueue()
    {
        return this.queue;
    }

    public final boolean offer(com.yunke.rpa.business.newinteraction.model.InteractionTask p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "task");
        if (System.currentTimeMillis() < p5.getExpireAt()) {
            if (this.checkRepeatable(p5)) {
                String v2_1 = new StringBuilder();
                v2_1.append("入队：");
                v2_1.append(p5);
                Object[] v1_0 = new Object[0];
                timber.log.Timber.a.a(v2_1.toString(), v1_0);
                return this.queue.offer(p5);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.rpa.business.newinteraction.model.InteractionTask poll()
    {
        while(true) {
            this.removeExpiredTask();
            com.yunke.rpa.business.newinteraction.model.InteractionTask v0_2 = ((com.yunke.rpa.business.newinteraction.model.InteractionTask) this.queue.poll());
            if (v0_2 != null) {
                if (System.currentTimeMillis() < v0_2.getExpireAt()) {
                    break;
                }
                this.notifyExpired(v0_2);
            } else {
                return 0;
            }
        }
        return v0_2;
    }

    public final com.yunke.rpa.business.newinteraction.model.InteractionTask take()
    {
        this.removeExpiredTask();
        com.yunke.rpa.business.newinteraction.model.InteractionTask v0_2 = ((com.yunke.rpa.business.newinteraction.model.InteractionTask) this.queue.take());
        if (System.currentTimeMillis() >= v0_2.getExpireAt()) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            this.notifyExpired(v0_2);
            return 0;
        } else {
            return v0_2;
        }
    }
}
