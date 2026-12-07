package com.yunke.lib_common.log;
public final class ProcessExitRecorder {
    public static final com.yunke.lib_common.log.ProcessExitRecorder INSTANCE = None;
    private static final String KEY_LAST_BINDER_LOCAL = "process_watch_last_binder_local";
    private static final String KEY_LAST_BINDER_PROXY = "process_watch_last_proxy";
    private static final String KEY_LAST_HEARTBEAT = "process_watch_last_heartbeat";
    private static final String KEY_LAST_PID = "process_watch_last_pid";
    private static final String KEY_LAST_SCENE = "process_watch_last_scene";
    private static final String TAG = "ProcessExitRecorder";
    private static volatile long lastSceneAtMs;

    static ProcessExitRecorder()
    {
        com.yunke.lib_common.log.ProcessExitRecorder.INSTANCE = new com.yunke.lib_common.log.ProcessExitRecorder();
        return;
    }

    private ProcessExitRecorder()
    {
        return;
    }

    public static synthetic kotlin.Unit a(int p0, int p1, android.content.SharedPreferences$Editor p2)
    {
        return com.yunke.lib_common.log.ProcessExitRecorder.saveBinderCounts$lambda$0(p0, p1, p2);
    }

    private final void logExitTrace(android.app.ApplicationExitInfo p5)
    {
        try {
            String v5_1 = c6.x(p5);
        } catch (String v5_2) {
            ec4.w("读取 exit trace 失败: ", v5_2.getMessage(), "ProcessExitRecorder");
            return;
        }
        if (v5_1 == null) {
            return;
        } else {
            Throwable v1_2 = kotlin.text.StringsKt.take(kotlin.io.TextStreamsKt.readText(new java.io.BufferedReader(new java.io.InputStreamReader(v5_1, kotlin.text.Charsets.UTF_8), 8192)), 4000);
            if (!kotlin.text.StringsKt.isBlank(v1_2)) {
                StringBuilder v2_3 = new StringBuilder("exit trace:\n");
                v2_3.append(v1_2);
                com.yunke.lib_common.util.LogUtil.w("ProcessExitRecorder", v2_3.toString());
            }
            kotlin.io.CloseableKt.closeFinally(v5_1, 0);
            return;
        }
    }

    private final void logFromApplicationExitInfo(android.content.Context p10)
    {
        int v0_5 = p10.getSystemService("activity");
        v0_5.getClass();
        android.app.ApplicationExitInfo v10_5 = c6.n(((android.app.ActivityManager) v0_5), p10.getPackageName());
        v10_5.getClass();
        if (!v10_5.isEmpty()) {
            android.app.ApplicationExitInfo v10_3 = c6.e(kotlin.collections.CollectionsKt.first(v10_5));
            int v0_6 = new StringBuilder("检测到上次进程退出 | ");
            String v2_6 = com.yunke.lib_common.log.ProcessExitRecorder.INSTANCE.reasonToString(c6.C(v10_3));
            StringBuilder v3_4 = new StringBuilder("reason=");
            v3_4.append(v2_6);
            v3_4.append(" ");
            v0_6.append(v3_4.toString());
            StringBuilder v3_6 = c6.z(v10_3);
            String v4_12 = new StringBuilder("status=");
            v4_12.append(v3_6);
            v4_12.append(" ");
            v0_6.append(v4_12.toString());
            StringBuilder v3_8 = c6.D(v10_3);
            String v4_14 = new StringBuilder("importance=");
            v4_14.append(v3_8);
            v4_14.append(" ");
            v0_6.append(v4_14.toString());
            StringBuilder v3_10 = c6.u(v10_3);
            int v5_7 = c6.A(v10_3);
            StringBuilder v3_11 = ec4.f(v3_10, "pss=", "KB rss=");
            v3_11.append(v5_7);
            v3_11.append("KB ");
            v0_6.append(v3_11.toString());
            StringBuilder v3_13 = c6.l(v10_3);
            String v4_17 = new StringBuilder("desc=");
            v4_17.append(v3_13);
            v4_17.append(" ");
            v0_6.append(v4_17.toString());
            StringBuilder v3_15 = c6.d(v10_3);
            int v5_10 = new StringBuilder("timestamp=");
            v5_10.append(v3_15);
            v5_10.append(" ");
            v0_6.append(v5_10.toString());
            StringBuilder v3_17 = com.yunke.lib_common.util.SharedManage.INSTANCE;
            String v4_19 = v3_17.getString("process_watch_last_scene", "");
            int v5_13 = new StringBuilder("prevScene=");
            v5_13.append(v4_19);
            v5_13.append(" ");
            v0_6.append(v5_13.toString());
            String v4_2 = v3_17.getInt("process_watch_last_pid", 0);
            int v5_2 = new StringBuilder("prevPid=");
            v5_2.append(v4_2);
            v5_2.append(" ");
            v0_6.append(v5_2.toString());
            String v4_5 = v3_17.getLong("process_watch_last_heartbeat", 0);
            StringBuilder v6_2 = new StringBuilder("prevHeartbeat=");
            v6_2.append(v4_5);
            v6_2.append(" ");
            v0_6.append(v6_2.toString());
            String v4_8 = v3_17.getInt("process_watch_last_proxy", -1);
            StringBuilder v6_4 = new StringBuilder("prevBinderProxy=");
            v6_4.append(v4_8);
            v6_4.append(" ");
            v0_6.append(v6_4.toString());
            String v2_2 = v3_17.getInt("process_watch_last_binder_local", -1);
            StringBuilder v3_1 = new StringBuilder("prevBinderLocal=");
            v3_1.append(v2_2);
            v0_6.append(v3_1.toString());
            com.yunke.lib_common.util.LogUtil.w("ProcessExitRecorder", v0_6.toString());
            if (c6.t(v10_3) != 1) {
                this.logExitTrace(v10_3);
            }
            this.logHeartbeatGapOnly();
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("ProcessExitRecorder", "无历史退出记录（可能是首次安装或系统已清理）");
            this.logHeartbeatGapOnly();
            return;
        }
    }

    private final void logHeartbeatGapOnly()
    {
        String v7_0 = com.yunke.lib_common.util.SharedManage.INSTANCE;
        String v3_2 = v7_0.getLong("process_watch_last_heartbeat", 0);
        String v0_4 = v7_0.getInt("process_watch_last_pid", 0);
        int v5_0 = android.os.Process.myPid();
        if ((v0_4 > null) && (v0_4 != v5_0)) {
            String v1_1;
            if (v3_2 <= 0) {
                v1_1 = -1;
            } else {
                v1_1 = (System.currentTimeMillis() - v3_2);
            }
            String v7_1 = v7_0.getString("process_watch_last_scene", "");
            String v0_1 = ee.o("心跳检测到进程已换 pid=", v5_0, v0_4, " prevPid=", " gapMs=");
            v0_1.append(v1_1);
            v0_1.append(" prevScene=");
            v0_1.append(v7_1);
            com.yunke.lib_common.util.LogUtil.w("ProcessExitRecorder", v0_1.toString());
        }
        return;
    }

    private final void logPreviousExitIfAny(android.content.Context p3)
    {
        if (android.os.Build$VERSION.SDK_INT < 30) {
            this.logHeartbeatGapOnly();
            return;
        } else {
            this.logFromApplicationExitInfo(p3);
            return;
        }
    }

    private final String reasonToString(int p4)
    {
        switch (p4) {
            case 1:
                return "EXIT_SELF";
            case 2:
                return "SIGNALED";
            case 3:
                return "LOW_MEMORY";
            case 4:
                return "CRASH";
            case 5:
                return "CRASH_NATIVE";
            case 6:
                return "ANR";
            case 7:
            default:
                if (android.os.Build$VERSION.SDK_INT < 31) {
                    return qq0.f(p4, "UNKNOWN(", ")");
                } else {
                    switch (p4) {
                        case 14:
                            return "FREEZER";
                        case 15:
                            return "PACKAGE_STATE_CHANGE";
                        case 16:
                            return "PACKAGE_UPDATED";
                        default:
                            return qq0.f(p4, "UNKNOWN(", ")");
                    }
                }
            case 8:
                return "PERMISSION_CHANGE";
            case 9:
                return "EXCESSIVE_RESOURCE";
            case 10:
                return "USER_REQUESTED";
            case 11:
                return "USER_STOPPED";
            case 12:
                return "DEPENDENCY_DIED";
            case 13:
                return "OTHER";
        }
    }

    private static final kotlin.Unit saveBinderCounts$lambda$0(int p1, int p2, android.content.SharedPreferences$Editor p3)
    {
        p3.getClass();
        p3.putInt("process_watch_last_proxy", p1);
        p3.putInt("process_watch_last_binder_local", p2);
        return kotlin.Unit.INSTANCE;
    }

    private final void saveHeartbeat(String p3)
    {
        if ((p3 != null) && (!kotlin.text.StringsKt.isBlank(p3))) {
            com.yunke.lib_common.util.SharedManage.INSTANCE.putString("process_watch_last_scene", p3);
        }
        com.yunke.lib_common.util.SharedManage v2_2 = com.yunke.lib_common.util.SharedManage.INSTANCE;
        v2_2.putInt("process_watch_last_pid", android.os.Process.myPid());
        v2_2.putLong("process_watch_last_heartbeat", System.currentTimeMillis());
        return;
    }

    public static synthetic void touchHeartbeat$default(com.yunke.lib_common.log.ProcessExitRecorder p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.touchHeartbeat(p1);
        return;
    }

    public final long msSinceLastScene()
    {
        long v0_0 = com.yunke.lib_common.log.ProcessExitRecorder.lastSceneAtMs;
        if (v0_0 > 0) {
            return (android.os.SystemClock.elapsedRealtime() - v0_0);
        } else {
            return 9223372036854775807;
        }
    }

    public final void onColdStart(android.content.Context p1)
    {
        p1.getClass();
        this.logPreviousExitIfAny(p1);
        this.saveHeartbeat("cold_start");
        return;
    }

    public final void onTrimMemory(int p5)
    {
        s12.s("onTrimMemory level=", p5, " scene=", com.yunke.lib_common.util.SharedManage.INSTANCE.getString("process_watch_last_scene", ""), "ProcessExitRecorder");
        this.saveHeartbeat(0);
        return;
    }

    public final void saveBinderCounts(int p2, int p3)
    {
        com.yunke.lib_common.util.SharedManage.INSTANCE.edit(new hf3(p2, p3));
        return;
    }

    public final void touchHeartbeat(String p5)
    {
        if ((p5 != null) && (!kotlin.text.StringsKt.isBlank(p5))) {
            com.yunke.lib_common.util.SharedManage.INSTANCE.putString("process_watch_last_scene", p5);
        }
        com.yunke.lib_common.util.SharedManage v1_3 = com.yunke.lib_common.log.BinderDiagnostics.INSTANCE.proxyCount();
        if (v1_3 >= 1500) {
            if (p5 == null) {
                p5 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("process_watch_last_scene", "");
            }
            s12.s("binderProxy=", v1_3, " 接近上限 scene=", p5, "ProcessExitRecorder");
        }
        this.saveHeartbeat(0);
        return;
    }

    public final void updateScene(String p3)
    {
        p3.getClass();
        com.yunke.lib_common.log.ProcessExitRecorder.lastSceneAtMs = android.os.SystemClock.elapsedRealtime();
        com.yunke.lib_common.util.SharedManage.INSTANCE.putString("process_watch_last_scene", p3);
        this.saveHeartbeat(0);
        return;
    }
}
