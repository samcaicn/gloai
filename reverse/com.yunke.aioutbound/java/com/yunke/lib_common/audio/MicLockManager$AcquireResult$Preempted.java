package com.yunke.lib_common.audio;
public final class MicLockManager$AcquireResult$Preempted extends com.yunke.lib_common.audio.MicLockManager$AcquireResult {
    private final String previousOwnerId;

    public MicLockManager$AcquireResult$Preempted(String p2)
    {
        p2.getClass();
        super(0);
        super.previousOwnerId = p2;
        return;
    }

    public static synthetic com.yunke.lib_common.audio.MicLockManager$AcquireResult$Preempted copy$default(com.yunke.lib_common.audio.MicLockManager$AcquireResult$Preempted p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.previousOwnerId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.previousOwnerId;
    }

    public final com.yunke.lib_common.audio.MicLockManager$AcquireResult$Preempted copy(String p1)
    {
        p1.getClass();
        this = new com.yunke.lib_common.audio.MicLockManager$AcquireResult$Preempted;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_common.audio.MicLockManager$AcquireResult$Preempted)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.previousOwnerId, ((com.yunke.lib_common.audio.MicLockManager$AcquireResult$Preempted) p4).previousOwnerId)) {
                    return 1;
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

    public final String getPreviousOwnerId()
    {
        return this.previousOwnerId;
    }

    public int hashCode()
    {
        return this.previousOwnerId.hashCode();
    }

    public String toString()
    {
        return ee.i("Preempted(prev=", this.previousOwnerId, ")");
    }
}
