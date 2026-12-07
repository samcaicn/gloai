package com.yunke.lib_common.audio;
final class MicLockManager$CurrentOwner {
    private final long acquireAtMs;
    private final int audioSource;
    private final com.yunke.lib_common.audio.MicLockManager$MicOwner owner;

    public MicLockManager$CurrentOwner(com.yunke.lib_common.audio.MicLockManager$MicOwner p1, int p2, long p3)
    {
        p1.getClass();
        this.owner = p1;
        this.audioSource = p2;
        this.acquireAtMs = p3;
        return;
    }

    public static synthetic com.yunke.lib_common.audio.MicLockManager$CurrentOwner copy$default(com.yunke.lib_common.audio.MicLockManager$CurrentOwner p0, com.yunke.lib_common.audio.MicLockManager$MicOwner p1, int p2, long p3, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.owner;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.audioSource;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.acquireAtMs;
        }
        return p0.copy(p1, p2, p3);
    }

    public final com.yunke.lib_common.audio.MicLockManager$MicOwner component1()
    {
        return this.owner;
    }

    public final int component2()
    {
        return this.audioSource;
    }

    public final long component3()
    {
        return this.acquireAtMs;
    }

    public final com.yunke.lib_common.audio.MicLockManager$CurrentOwner copy(com.yunke.lib_common.audio.MicLockManager$MicOwner p1, int p2, long p3)
    {
        p1.getClass();
        this = new com.yunke.lib_common.audio.MicLockManager$CurrentOwner;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.lib_common.audio.MicLockManager$CurrentOwner)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.owner, ((com.yunke.lib_common.audio.MicLockManager$CurrentOwner) p6).owner)) {
                    if (this.audioSource == ((com.yunke.lib_common.audio.MicLockManager$CurrentOwner) p6).audioSource) {
                        if (this.acquireAtMs == ((com.yunke.lib_common.audio.MicLockManager$CurrentOwner) p6).acquireAtMs) {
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
            return 1;
        }
    }

    public final long getAcquireAtMs()
    {
        return this.acquireAtMs;
    }

    public final int getAudioSource()
    {
        return this.audioSource;
    }

    public final com.yunke.lib_common.audio.MicLockManager$MicOwner getOwner()
    {
        return this.owner;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.acquireAtMs) + s12.c(this.audioSource, (this.owner.hashCode() * 31), 31));
    }

    public String toString()
    {
        String v0_0 = this.owner;
        int v1 = this.audioSource;
        long v2 = this.acquireAtMs;
        String v5_2 = new StringBuilder;
        v5_2("CurrentOwner(owner=");
        v5_2.append(v0_0);
        v5_2.append(", audioSource=");
        v5_2.append(v1);
        v5_2.append(", acquireAtMs=");
        return ax3.q(v5_2, v2, ")");
    }
}
