package com.yunke;
public final class RecordingSessionStore {
    private static final String K_HEARTBEAT = "last_heartbeat_ms";
    private static final String K_LAST_SEQ = "last_segment_seq";
    private static final String K_PARAMS = "session_params";
    private static final String K_PENDING = "pending_segments";
    private static final String K_RECOVERY_ATTEMPTS = "recovery_attempts";
    private static final String K_RESUME_ENABLED = "resume_enabled";
    private static final String K_SESSION_ID = "session_id";
    private static final String K_STATE = "session_state";
    private static final String K_UPLOADED = "uploaded_segments";
    private static final String SP_NAME = "recording_session_state";
    public static final int STATE_IDLE = 0;
    public static final int STATE_RECORDING = 1;
    public static final int STATE_STOPPING = 2;
    private static final String TAG = "RecordingSessionStore";
    private static java.nio.channels.FileLock instanceLock;
    private static java.nio.channels.FileChannel instanceLockChannel;
    private final android.content.Context appContext;
    private final android.content.SharedPreferences sp;

    private RecordingSessionStore(android.content.Context p3)
    {
        android.content.SharedPreferences v3_1 = p3.getApplicationContext();
        this.appContext = v3_1;
        this.sp = v3_1.getSharedPreferences("recording_session_state", 0);
        return;
    }

    private void closeLockChannel()
    {
        try {
            Exception v2_0 = com.yunke.RecordingSessionStore.instanceLockChannel;
        } catch (Exception v2_1) {
            StringBuilder v4_1 = new StringBuilder("closeLockChannel: ");
            v4_1.append(v2_1.getMessage());
            com.yunkelib.common.utils.YunKeLog.e("RecordingSessionStore", v4_1.toString());
            com.yunke.RecordingSessionStore.instanceLockChannel = 0;
            return;
        } catch (String v0_3) {
            com.yunke.RecordingSessionStore.instanceLockChannel = 0;
            throw v0_3;
        }
        if (v2_0 == null) {
        } else {
            v2_0.close();
        }
    }

    public static com.yunke.RecordingSessionStore get(android.content.Context p1)
    {
        return new com.yunke.RecordingSessionStore(p1);
    }

    private java.util.Set getStringSet(String p3)
    {
        java.util.HashSet v3_1 = this.sp.getStringSet(p3, 0);
        if (v3_1 != null) {
            return new java.util.HashSet(v3_1);
        } else {
            return new java.util.HashSet();
        }
    }

    public static String segmentKey(String p1, int p2)
    {
        StringBuilder v0_1 = new StringBuilder();
        if (p1 == null) {
            p1 = "";
        }
        v0_1.append(p1);
        v0_1.append("#");
        v0_1.append(p2);
        return v0_1.toString();
    }

    public declared_synchronized boolean acquireInstanceLock()
    {
        try {
            int v1_0 = com.yunke.RecordingSessionStore.instanceLock;
        } catch (String v0_3) {
            throw v0_3;
        }
        if ((v1_0 == 0) || (!v1_0.isValid())) {
            try {
                String v3_0 = new java.io.File(this.appContext.getFilesDir(), "recording");
            } catch (String v2_1) {
                String v4_7 = new StringBuilder("acquireInstanceLock: 获取锁异常: ");
                v4_7.append(v2_1.getMessage());
                com.yunkelib.common.utils.YunKeLog.e("RecordingSessionStore", v4_7.toString());
                this.closeLockChannel();
                return 0;
            }
            if ((v3_0.exists()) || (v3_0.mkdirs())) {
                String v3_3 = new java.io.RandomAccessFile(new java.io.File(v3_0, ".session.lock"), "rw").getChannel();
                com.yunke.RecordingSessionStore.instanceLockChannel = v3_3;
                String v3_4 = v3_3.tryLock();
                com.yunke.RecordingSessionStore.instanceLock = v3_4;
                if (v3_4 != null) {
                    com.yunkelib.common.utils.YunKeLog.e("RecordingSessionStore", "acquireInstanceLock: 已获取录音实例锁");
                    return 1;
                } else {
                    com.yunke.RecordingSessionStore.instanceLockChannel.close();
                    com.yunke.RecordingSessionStore.instanceLockChannel = 0;
                    com.yunkelib.common.utils.YunKeLog.e("RecordingSessionStore", "acquireInstanceLock: 已有实例持有锁，放弃重复录音");
                    return 0;
                }
            } else {
                com.yunkelib.common.utils.YunKeLog.e("RecordingSessionStore", "acquireInstanceLock: 锁目录创建失败");
                return 0;
            }
        } else {
            return 1;
        }
    }

    public void clearPending(String p3)
    {
        java.util.Set v1 = this.getStringSet("pending_segments");
        if (v1.remove(p3)) {
            this.sp.edit().putStringSet("pending_segments", v1).commit();
        }
        return;
    }

    public void clearRecoveryAttempts()
    {
        this.sp.edit().remove("recovery_attempts").commit();
        return;
    }

    public void clearSession()
    {
        this.sp.edit().remove("session_id").remove("session_state").remove("session_params").remove("last_segment_seq").remove("last_heartbeat_ms").remove("pending_segments").remove("recovery_attempts").commit();
        com.yunkelib.common.utils.YunKeLog.e("RecordingSessionStore", "clearSession: 会话状态已清理（保留已上报账本）");
        return;
    }

    public long getLastHeartbeat()
    {
        return this.sp.getLong("last_heartbeat_ms", 0);
    }

    public java.util.Set getPendingKeys()
    {
        return this.getStringSet("pending_segments");
    }

    public int getRecoveryAttempts()
    {
        return this.sp.getInt("recovery_attempts", 0);
    }

    public String getSessionId()
    {
        return this.sp.getString("session_id", 0);
    }

    public int getState()
    {
        return this.sp.getInt("session_state", 0);
    }

    public declared_synchronized int incrementRecoveryAttempts()
    {
        try {
            Throwable v0_2 = (this.getRecoveryAttempts() + 1);
            this.sp.edit().putInt("recovery_attempts", v0_2).commit();
            return v0_2;
        } catch (Throwable v0_1) {
            throw v0_1;
        }
    }

    public boolean isLeaseExpired(long p7)
    {
        long v0 = this.getLastHeartbeat();
        int v3 = 1;
        if (v0 > 0) {
            if ((System.currentTimeMillis() - v0) <= p7) {
                v3 = 0;
            }
            return v3;
        } else {
            return 1;
        }
    }

    public boolean isResumeEnabled()
    {
        return this.sp.getBoolean("resume_enabled", 1);
    }

    public boolean isSessionActive()
    {
        int v0 = this.getState();
        int v1 = 1;
        if ((v0 != 1) && (v0 != 2)) {
            v1 = 0;
        }
        return v1;
    }

    public boolean isUploaded(String p2)
    {
        return this.getStringSet("uploaded_segments").contains(p2);
    }

    public com.yunke.RecordingSessionStore$SessionParams loadParams()
    {
        String v0_5 = this.sp.getString("session_params", 0);
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            try {
                return com.yunke.RecordingSessionStore$SessionParams.fromJson(new org.json.JSONObject(v0_5));
            } catch (String v0_2) {
                String v1_2 = new StringBuilder("loadParams: 参数解析失败: ");
                v1_2.append(v0_2.getMessage());
                com.yunkelib.common.utils.YunKeLog.e("RecordingSessionStore", v1_2.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public void markPending(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            java.util.Set v1 = this.getStringSet("pending_segments");
            v1.add(p3);
            this.sp.edit().putStringSet("pending_segments", v1).commit();
            return;
        } else {
            return;
        }
    }

    public void markUploaded(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            java.util.Set v1 = this.getStringSet("uploaded_segments");
            v1.add(p5);
            java.util.Set v3 = this.getStringSet("pending_segments");
            v3.remove(p5);
            this.sp.edit().putStringSet("uploaded_segments", v1).putStringSet("pending_segments", v3).commit();
            return;
        } else {
            return;
        }
    }

    public declared_synchronized int nextSegmentSeq()
    {
        try {
            Throwable v0_2 = this.sp.getInt("last_segment_seq", 0);
            this.sp.edit().putInt("last_segment_seq", (v0_2 + 1)).commit();
            return v0_2;
        } catch (Throwable v0_1) {
            throw v0_1;
        }
    }

    public int peekNextSegmentSeq()
    {
        return this.sp.getInt("last_segment_seq", 0);
    }

    public declared_synchronized void releaseInstanceLock()
    {
        try {
            java.nio.channels.FileLock v2_0 = com.yunke.RecordingSessionStore.instanceLock;
        } catch (java.nio.channels.FileLock v2_3) {
            StringBuilder v4_1 = new StringBuilder("releaseInstanceLock: 释放锁异常: ");
            v4_1.append(v2_3.getMessage());
            com.yunkelib.common.utils.YunKeLog.e("RecordingSessionStore", v4_1.toString());
            com.yunke.RecordingSessionStore.instanceLock = 0;
            this.closeLockChannel();
            return;
        } catch (Throwable v0_3) {
            com.yunke.RecordingSessionStore.instanceLock = 0;
            this.closeLockChannel();
            throw v0_3;
        } catch (Throwable v0_4) {
            throw v0_4;
        }
        if ((v2_0 != null) && (v2_0.isValid())) {
            com.yunke.RecordingSessionStore.instanceLock.release();
        }
        com.yunke.RecordingSessionStore.instanceLock = 0;
    }

    public void setLastSegmentSeq(int p3)
    {
        this.sp.edit().putInt("last_segment_seq", Math.max(0, p3)).commit();
        return;
    }

    public void setResumeEnabled(boolean p3)
    {
        this.sp.edit().putBoolean("resume_enabled", p3).commit();
        return;
    }

    public void setState(int p3)
    {
        this.sp.edit().putInt("session_state", p3).commit();
        return;
    }

    public String startSession(com.yunke.RecordingSessionStore$SessionParams p5)
    {
        StringBuilder v5_2;
        String v0_2 = com.google.android.datatransport.runtime.a.k(new java.text.SimpleDateFormat("yyyyMMdd_HHmmss_SSS", java.util.Locale.US));
        String v1_4 = this.sp.edit();
        v1_4.putString("session_id", v0_2);
        v1_4.putInt("session_state", 1);
        if (p5 != null) {
            v5_2 = p5.toJson().toString();
        } else {
            v5_2 = 0;
        }
        v1_4.putString("session_params", v5_2);
        v1_4.putInt("last_segment_seq", 0);
        v1_4.putLong("last_heartbeat_ms", System.currentTimeMillis());
        v1_4.remove("uploaded_segments");
        v1_4.remove("pending_segments");
        v1_4.remove("recovery_attempts");
        v1_4.commit();
        com.google.android.datatransport.runtime.a.w(new StringBuilder("startSession: 新会话已创建 sessionId="), v0_2, "RecordingSessionStore");
        return v0_2;
    }

    public void updateHeartbeat()
    {
        this.sp.edit().putLong("last_heartbeat_ms", System.currentTimeMillis()).commit();
        return;
    }
}
