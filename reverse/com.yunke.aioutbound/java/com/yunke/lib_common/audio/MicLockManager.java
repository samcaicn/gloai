package com.yunke.lib_common.audio;
public final class MicLockManager {
    public static final com.yunke.lib_common.audio.MicLockManager INSTANCE = None;
    private static final String TAG = "MicLockManager";
    private static volatile com.yunke.lib_common.audio.MicLockManager$CurrentOwner current;
    private static final java.util.concurrent.locks.ReentrantLock lock;

    static MicLockManager()
    {
        com.yunke.lib_common.audio.MicLockManager.INSTANCE = new com.yunke.lib_common.audio.MicLockManager();
        com.yunke.lib_common.audio.MicLockManager.lock = new java.util.concurrent.locks.ReentrantLock();
        return;
    }

    private MicLockManager()
    {
        return;
    }

    public static final com.yunke.lib_common.audio.MicLockManager$AcquireResult acquire(com.yunke.lib_common.audio.MicLockManager$MicOwner p14, int p15)
    {
        p14.getClass();
        String v0_0 = com.yunke.lib_common.audio.MicLockManager.lock;
        v0_0.lock();
        com.yunke.lib_common.audio.MicLockManager$AcquireResult$Preempted v2_3;
        String v1_4;
        String v1_3 = com.yunke.lib_common.audio.MicLockManager.current;
        if (v1_3 != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getOwner().getOwnerId(), p14.getOwnerId())) {
                com.yunke.lib_common.audio.MicLockManager.current = new com.yunke.lib_common.audio.MicLockManager$CurrentOwner(p14, p15, System.currentTimeMillis());
                v2_3 = new com.yunke.lib_common.audio.MicLockManager$AcquireResult$Preempted(v1_3.getOwner().getOwnerId());
            } else {
                com.yunke.lib_common.audio.MicLockManager.current = new com.yunke.lib_common.audio.MicLockManager$CurrentOwner(p14, p15, System.currentTimeMillis());
                v1_4 = com.yunke.lib_common.audio.MicLockManager$AcquireResult$AlreadyHeld.INSTANCE;
                v2_3 = v1_4;
                v1_3 = 0;
            }
        } else {
            com.yunke.lib_common.audio.MicLockManager.current = new com.yunke.lib_common.audio.MicLockManager$CurrentOwner(p14, p15, System.currentTimeMillis());
            v1_4 = com.yunke.lib_common.audio.MicLockManager$AcquireResult$Granted.INSTANCE;
        }
        v0_0.unlock();
        if (v1_3 != null) {
            String v3_8 = (System.currentTimeMillis() - v1_3.getAcquireAtMs());
            String v5_3 = ax3.q(ec4.h("preempted by ", p15, p14.getOwnerId(), " (newSource=", ", heldMs="), v3_8, ")");
            StringBuilder v7_2 = v1_3.getOwner().getOwnerId();
            int v9 = v1_3.getAudioSource();
            String v10 = p14.getOwnerId();
            StringBuilder v7_3 = ec4.h("强占释放 prev=", v9, v7_2, "(src=", ", heldMs=");
            v7_3.append(v3_8);
            v7_3.append(") -> new=");
            v7_3.append(v10);
            v7_3.append("(src=");
            v7_3.append(p15);
            v7_3.append(")");
            com.yunke.lib_common.util.LogUtil.w("MicLockManager", v7_3.toString());
            try {
                v1_3.getOwner().onForceReleased(p14.getOwnerId(), v5_3);
            } catch (String v3_14) {
                s12.v("旧 owner ", v1_3.getOwner().getOwnerId(), " onForceReleased 异常: ", v3_14.getMessage(), "MicLockManager");
            }
        }
        String v14_2 = ec4.h("acquire owner=", p15, p14.getOwnerId(), " source=", " result=");
        v14_2.append(v2_3);
        com.yunke.lib_common.util.LogUtil.w("MicLockManager", v14_2.toString());
        return v2_3;
    }

    public static final String currentOwnerId()
    {
        String v0_0 = com.yunke.lib_common.audio.MicLockManager.current;
        if (v0_0 != null) {
            String v0_1 = v0_0.getOwner();
            if (v0_1 != null) {
                return v0_1.getOwnerId();
            }
        }
        return 0;
    }

    public static final String currentOwnerInfo()
    {
        String v0_0 = com.yunke.lib_common.audio.MicLockManager.current;
        if (v0_0 != null) {
            String v1_1 = v0_0.getOwner().getOwnerId();
            int v2 = v0_0.getAudioSource();
            long v3_0 = (System.currentTimeMillis() - v0_0.getAcquireAtMs());
            String v0_2 = ec4.h("owner=", v2, v1_1, ", source=", ", heldMs=");
            v0_2.append(v3_0);
            return v0_2.toString();
        } else {
            return 0;
        }
    }

    public static final boolean isHeld()
    {
        if (com.yunke.lib_common.audio.MicLockManager.current == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final boolean release(String p9)
    {
        p9.getClass();
        java.util.concurrent.locks.ReentrantLock v3 = com.yunke.lib_common.audio.MicLockManager.lock;
        v3.lock();
        long v4_1 = com.yunke.lib_common.audio.MicLockManager.current;
        int v5 = 0;
        if (v4_1 != 0) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_1.getOwner().getOwnerId(), p9)) {
                long v7_1 = (System.currentTimeMillis() - v4_1.getAcquireAtMs());
                StringBuilder v0_5 = new StringBuilder("release ok. owner=");
                v0_5.append(p9);
                v0_5.append(", heldMs=");
                v0_5.append(v7_1);
                com.yunke.lib_common.util.LogUtil.w("MicLockManager", v0_5.toString());
                com.yunke.lib_common.audio.MicLockManager.current = 0;
                v5 = 1;
            } else {
                StringBuilder v0_7 = v4_1.getOwner().getOwnerId();
                StringBuilder v1_2 = new StringBuilder("release ignored: not current owner. current=");
                v1_2.append(v0_7);
                v1_2.append(", caller=");
                v1_2.append(p9);
                com.yunke.lib_common.util.LogUtil.w("MicLockManager", v1_2.toString());
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("MicLockManager", "release ignored: no current owner. caller=".concat(p9));
        }
        v3.unlock();
        return v5;
    }
}
