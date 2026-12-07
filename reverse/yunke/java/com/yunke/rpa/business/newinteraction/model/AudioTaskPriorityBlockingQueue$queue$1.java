package com.yunke.rpa.business.newinteraction.model;
final class AudioTaskPriorityBlockingQueue$queue$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    public static final com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue$queue$1 INSTANCE;

    static AudioTaskPriorityBlockingQueue$queue$1()
    {
        com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue$queue$1.INSTANCE = new com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue$queue$1();
        return;
    }

    public AudioTaskPriorityBlockingQueue$queue$1()
    {
        super(2);
        return;
    }

    public final Integer invoke(com.yunke.rpa.business.newinteraction.model.InteractionTask p1, com.yunke.rpa.business.newinteraction.model.InteractionTask p2)
    {
        return Integer.valueOf((p1.calculatePriority() - p2.calculatePriority()));
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((com.yunke.rpa.business.newinteraction.model.InteractionTask) p1), ((com.yunke.rpa.business.newinteraction.model.InteractionTask) p2));
    }
}
