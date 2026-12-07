package com.yunke.rpa.business.newinteraction.model;
public final class InteractionTask implements java.lang.Comparable {
    public static final com.yunke.rpa.business.newinteraction.model.InteractionTask$Companion Companion = None;
    private static final int MAX_TIME_WEIGHT = 80;
    private long createTime;
    private long expireAt;
    private final String id;
    private final boolean isRepeatable;
    private final Object payload;
    private final int priority;
    private final com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType taskSubType;
    private final com.yunke.rpa.business.newinteraction.model.RPAInteractionType taskType;

    static InteractionTask()
    {
        com.yunke.rpa.business.newinteraction.model.InteractionTask.Companion = new com.yunke.rpa.business.newinteraction.model.InteractionTask$Companion(0);
        return;
    }

    public InteractionTask(String p2, com.yunke.rpa.business.newinteraction.model.RPAInteractionType p3, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p4, int p5, long p6, boolean p8, long p9, Object p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskSubType");
        this.id = p2;
        this.taskType = p3;
        this.taskSubType = p4;
        this.priority = p5;
        this.expireAt = p6;
        this.isRepeatable = p8;
        this.createTime = p9;
        this.payload = p11;
        return;
    }

    public synthetic InteractionTask(String p3, com.yunke.rpa.business.newinteraction.model.RPAInteractionType p4, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p5, int p6, long p7, boolean p9, long p10, Object p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p3 = String.valueOf(System.currentTimeMillis());
        }
        if ((p13 & 4) != 0) {
            p5 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.NONE;
        }
        if ((p13 & 8) != 0) {
            p6 = ((p4.getPriority() * 10) + p5.getPriority());
        }
        if ((p13 & 32) != 0) {
            p9 = 1;
        }
        if ((p13 & 64) != 0) {
            p10 = System.currentTimeMillis();
        }
        this(p3, p4, p5, p6, p7, p9, p10, p12);
        return;
    }

    public static synthetic com.yunke.rpa.business.newinteraction.model.InteractionTask copy$default(com.yunke.rpa.business.newinteraction.model.InteractionTask p0, String p1, com.yunke.rpa.business.newinteraction.model.RPAInteractionType p2, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p3, int p4, long p5, boolean p7, long p8, Object p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.taskType;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.taskSubType;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.priority;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.expireAt;
        }
        if ((p11 & 32) != 0) {
            p7 = p0.isRepeatable;
        }
        if ((p11 & 64) != 0) {
            p8 = p0.createTime;
        }
        if ((p11 & 128) != 0) {
            p10 = p0.payload;
        }
        return p0.copy(p1, p2, p3, p4, p5, p7, p8, p10);
    }

    public final int calculatePriority()
    {
        return ((this.priority * 100) + ((int) kotlin.ranges.a.e((((long) 80) - ((System.currentTimeMillis() - this.createTime) / ((long) 1000))), 0)));
    }

    public int compareTo(com.yunke.rpa.business.newinteraction.model.InteractionTask p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "other");
        long v0_2 = (p3.priority - this.priority);
        if (v0_2 != 0) {
            return v0_2;
        } else {
            return ((int) (this.createTime - p3.createTime));
        }
    }

    public bridge synthetic int compareTo(Object p1)
    {
        return this.compareTo(((com.yunke.rpa.business.newinteraction.model.InteractionTask) p1));
    }

    public final String component1()
    {
        return this.id;
    }

    public final com.yunke.rpa.business.newinteraction.model.RPAInteractionType component2()
    {
        return this.taskType;
    }

    public final com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType component3()
    {
        return this.taskSubType;
    }

    public final int component4()
    {
        return this.priority;
    }

    public final long component5()
    {
        return this.expireAt;
    }

    public final boolean component6()
    {
        return this.isRepeatable;
    }

    public final long component7()
    {
        return this.createTime;
    }

    public final Object component8()
    {
        return this.payload;
    }

    public final com.yunke.rpa.business.newinteraction.model.InteractionTask copy(String p12, com.yunke.rpa.business.newinteraction.model.RPAInteractionType p13, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p14, int p15, long p16, boolean p18, long p19, Object p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskSubType");
        return new com.yunke.rpa.business.newinteraction.model.InteractionTask(p12, p13, p14, p15, p16, p18, p19, p21);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.rpa.business.newinteraction.model.InteractionTask)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.rpa.business.newinteraction.model.InteractionTask) p8).id)) {
                    if (this.taskType == ((com.yunke.rpa.business.newinteraction.model.InteractionTask) p8).taskType) {
                        if (this.taskSubType == ((com.yunke.rpa.business.newinteraction.model.InteractionTask) p8).taskSubType) {
                            if (this.priority == ((com.yunke.rpa.business.newinteraction.model.InteractionTask) p8).priority) {
                                if (this.expireAt == ((com.yunke.rpa.business.newinteraction.model.InteractionTask) p8).expireAt) {
                                    if (this.isRepeatable == ((com.yunke.rpa.business.newinteraction.model.InteractionTask) p8).isRepeatable) {
                                        if (this.createTime == ((com.yunke.rpa.business.newinteraction.model.InteractionTask) p8).createTime) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.payload, ((com.yunke.rpa.business.newinteraction.model.InteractionTask) p8).payload)) {
                                                return 1;
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final long getExpireAt()
    {
        return this.expireAt;
    }

    public final String getId()
    {
        return this.id;
    }

    public final Object getPayload()
    {
        return this.payload;
    }

    public final int getPriority()
    {
        return this.priority;
    }

    public final com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType getTaskSubType()
    {
        return this.taskSubType;
    }

    public final com.yunke.rpa.business.newinteraction.model.RPAInteractionType getTaskType()
    {
        return this.taskType;
    }

    public int hashCode()
    {
        int v5_2;
        int v1 = 31;
        int v0_8 = com.yunke.live.business.avsync.j.a(this.createTime, ((Boolean.hashCode(this.isRepeatable) + com.yunke.live.business.avsync.j.a(this.expireAt, com.yunke.live.business.avsync.i.a(this.priority, ((this.taskSubType.hashCode() + ((this.taskType.hashCode() + (this.id.hashCode() * 31)) * v1)) * v1), v1), 31)) * v1), 31);
        int v5_1 = this.payload;
        if (v5_1 != 0) {
            v5_2 = v5_1.hashCode();
        } else {
            v5_2 = 0;
        }
        return (v0_8 + v5_2);
    }

    public final boolean isRepeatable()
    {
        return this.isRepeatable;
    }

    public final void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setExpireAt(long p1)
    {
        this.expireAt = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v1 = this.taskType;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v2 = this.taskSubType;
        int v3 = this.priority;
        long v4 = this.expireAt;
        boolean v6 = this.isRepeatable;
        long v7 = this.createTime;
        String v11_3 = this.payload;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("InteractionTask(id=");
        v9_1.append(v0_0);
        v9_1.append(", taskType=");
        v9_1.append(v1);
        v9_1.append(", taskSubType=");
        v9_1.append(v2);
        v9_1.append(", priority=");
        v9_1.append(v3);
        v9_1.append(", expireAt=");
        v9_1.append(v4);
        v9_1.append(", isRepeatable=");
        v9_1.append(v6);
        v9_1.append(", createTime=");
        v9_1.append(v7);
        v9_1.append(", payload=");
        v9_1.append(v11_3);
        v9_1.append(")");
        return v9_1.toString();
    }
}
