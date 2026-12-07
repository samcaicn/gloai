package com.yunke;
public class ThirdPartyRecordingProvider extends android.content.ContentProvider {
    private static final java.util.List CLIP_REGISTRY = None;
    private static int CLIP_SEQ = 0;
    private static final java.util.List EVENT_REGISTRY = None;
    private static int EVENT_SEQ = 0;
    private static final int MAX_CLIP_REGISTRY = 50;
    private static final int MAX_EVENT_REGISTRY = 100;
    private static final String TAG = "ThirdPartyRecordingProvider";
    private static final String TEMP_DIR;
    private static com.yunke.ThirdPartyRecordingProvider sInstance;
    private final android.os.Handler mainHandler;

    public static ThirdPartyRecordingProvider()
    {
        com.yunke.ThirdPartyRecordingProvider.CLIP_REGISTRY = new java.util.ArrayList();
        com.yunke.ThirdPartyRecordingProvider.CLIP_SEQ = ((int) (System.currentTimeMillis() / 1000));
        com.yunke.ThirdPartyRecordingProvider.EVENT_REGISTRY = new java.util.ArrayList();
        com.yunke.ThirdPartyRecordingProvider.EVENT_SEQ = ((int) (System.currentTimeMillis() / 1000));
        com.yunke.ThirdPartyRecordingProvider.TEMP_DIR = com.google.android.datatransport.runtime.a.j(new StringBuilder(), "/VoiceLive/third_party/");
        return;
    }

    public ThirdPartyRecordingProvider()
    {
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic boolean a(java.io.File p0, String p1)
    {
        return com.yunke.ThirdPartyRecordingProvider.lambda$openClipFile$0(p0, p1);
    }

    private String getAuthority()
    {
        String v0_1;
        String v0_0 = this.getContext();
        if (v0_0 == null) {
            v0_1 = "com.yunke.enterprisep.recording.provider";
        } else {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v0_0.getPackageName());
            v1_1.append(".recording.provider");
            v0_1 = v1_1.toString();
        }
        return v0_1;
    }

    public static com.yunke.ThirdPartyRecordingProvider getInstance()
    {
        return com.yunke.ThirdPartyRecordingProvider.sInstance;
    }

    private android.os.Bundle handleGetState()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        String v1_2 = com.yunke.ThirdPartyRecordingService.getInstance();
        if (v1_2 == null) {
            v0_1.putInt("state", 0);
        } else {
            v0_1.putInt("state", v1_2.getRecordingState());
        }
        v0_1.putLong("elapsed_ms", 0);
        v0_1.putInt("segment_index", 0);
        return v0_1;
    }

    private android.os.Bundle handleInit()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        String v1_7 = this.getContext();
        if (v1_7 != null) {
            if (v1_7.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                if (android.media.AudioRecord.getMinBufferSize(16000, 16, 2) > 0) {
                    String v1_3 = new java.io.File(com.yunke.ThirdPartyRecordingProvider.TEMP_DIR);
                    if ((v1_3.exists()) || (v1_3.mkdirs())) {
                        v0_1.putInt("code", 1);
                        v0_1.putString("message", "成功");
                        return v0_1;
                    } else {
                        v0_1.putInt("code", -3);
                        v0_1.putString("message", "存储空间不足");
                        return v0_1;
                    }
                } else {
                    v0_1.putInt("code", -2);
                    v0_1.putString("message", "AudioRecord初始化失败");
                    return v0_1;
                }
            } else {
                v0_1.putInt("code", -1);
                v0_1.putString("message", "录音权限未授予");
                return v0_1;
            }
        } else {
            v0_1.putInt("code", -6);
            v0_1.putString("message", "Context为空");
            return v0_1;
        }
    }

    private android.os.Bundle handleRegisterMessenger(android.os.Bundle p6)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        if (p6 != null) {
            String v6_6 = p6.getBinder("messenger");
            if (v6_6 != null) {
                com.yunke.ThirdPartyRecordingService v1_0 = com.yunke.ThirdPartyRecordingService.getInstance();
                if (v1_0 != null) {
                    v1_0.registerMessenger(new android.os.Messenger(v6_6));
                    v0_1.putInt("code", 1);
                    v0_1.putString("message", "Messenger注册成功");
                    return v0_1;
                } else {
                    v0_1.putInt("code", -6);
                    v0_1.putString("message", "录音服务未运行，请先调用 startRecording");
                    return v0_1;
                }
            } else {
                v0_1.putInt("code", -5);
                v0_1.putString("message", "messenger为空");
                return v0_1;
            }
        } else {
            v0_1.putInt("code", -5);
            return v0_1;
        }
    }

    private android.os.Bundle handleStartRecording(android.os.Bundle p12)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        long v1_4 = this.getContext();
        if ((v1_4 != 0) && (p12 != null)) {
            Class v5_0 = p12.getString("file_save_path");
            if ((v5_0 != null) && (!v5_0.isEmpty())) {
                String v2_2 = g.w("handleStartRecording(Provider): 收到录音请求 -> file_save_path=", v5_0, ", record_duration=");
                v2_2.append(p12.getLong("record_duration", 0));
                v2_2.append(", stop_record_time=");
                v2_2.append(p12.getLong("stop_record_time", 0));
                v2_2.append(", sample_rate=");
                v2_2.append(p12.getInt("sample_rate", 16000));
                v2_2.append(", bit_rate=");
                v2_2.append(p12.getInt("bit_rate", 64000));
                v2_2.append(", channels=");
                v2_2.append(p12.getInt("channels", 1));
                v2_2.append(", audio_source=");
                v2_2.append(p12.getInt("audio_source", -1));
                v2_2.append(", enable_message_audio_stream=");
                int v8_0 = 0;
                v2_2.append(p12.getBoolean("enable_message_audio_stream", 0));
                v2_2.append(", enable_asr=");
                v2_2.append(p12.getBoolean("enable_asr", 0));
                v2_2.append(", caller_package=");
                v2_2.append(p12.getString("caller_package"));
                v2_2.append(", notification_title=");
                v2_2.append(p12.getString("notification_title"));
                v2_2.append(", notification_text=");
                v2_2.append(p12.getString("notification_text"));
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingProvider", v2_2.toString());
                String v2_6 = new android.content.Intent(v1_4, com.yunke.ThirdPartyRecordingService);
                v2_6.putExtras(p12);
                try {
                    v1_4.startForegroundService(v2_6);
                } catch (String v12_3) {
                    v0_1.putInt("code", -6);
                    long v1_3 = new StringBuilder("启动Service失败: ");
                    v1_3.append(v12_3.getMessage());
                    v0_1.putString("message", v1_3.toString());
                    return v0_1;
                }
                while ((v8_0 < 20) && (com.yunke.ThirdPartyRecordingService.getInstance() == null)) {
                    Thread.sleep(100);
                    v8_0++;
                }
                v0_1.putInt("code", 1);
                v0_1.putString("message", "录音已启动");
                return v0_1;
            } else {
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingProvider", "handleStartRecording(Provider): file_save_path为空，拒绝请求");
                v0_1.putInt("code", -5);
                v0_1.putString("message", "file_save_path为空");
                return v0_1;
            }
        } else {
            v0_1.putInt("code", -5);
            v0_1.putString("message", "参数无效");
            return v0_1;
        }
    }

    private android.os.Bundle handleStopRecording()
    {
        android.os.Bundle v1_1 = new android.os.Bundle();
        String v2_5 = this.getContext();
        if (v2_5 != null) {
            try {
                v2_5.stopService(new android.content.Intent(v2_5, com.yunke.ThirdPartyRecordingService));
                v1_1.putInt("code", 1);
                v1_1.putString("message", "录音已停止");
            } catch (String v2_2) {
                v1_1.putInt("code", -6);
                StringBuilder v3_1 = new StringBuilder("停止失败: ");
                v3_1.append(v2_2.getMessage());
                v1_1.putString("message", v3_1.toString());
            }
            return v1_1;
        } else {
            v1_1.putInt("code", -6);
            return v1_1;
        }
    }

    private android.os.Bundle handleUnregisterMessenger(android.os.Bundle p6)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        if (p6 != null) {
            String v6_4 = p6.getBinder("messenger");
            if (v6_4 != null) {
                com.yunke.ThirdPartyRecordingService v1_0 = com.yunke.ThirdPartyRecordingService.getInstance();
                if (v1_0 != null) {
                    v1_0.unregisterMessenger(new android.os.Messenger(v6_4));
                }
                v0_1.putInt("code", 1);
                v0_1.putString("message", "Messenger注销成功");
                return v0_1;
            } else {
                v0_1.putInt("code", -5);
                v0_1.putString("message", "messenger为空");
                return v0_1;
            }
        } else {
            v0_1.putInt("code", -5);
            return v0_1;
        }
    }

    private android.os.Bundle handleWriteSdkLog(android.os.Bundle p11)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        if (p11 != null) {
            String v3_3 = p11.getString("caller_package", "");
            String v5_0 = p11.getString("log_level", "");
            String v6_1 = p11.getString("log_method", "");
            String v7_1 = p11.getString("log_event", "");
            String v11_1 = p11.getString("log_detail", "");
            String v3_0 = androidx.constraintlayout.core.motion.utils.a.u("callerPackage=", v3_3, ", level=", v5_0, ", method=");
            androidx.constraintlayout.core.motion.utils.a.z(v3_0, v6_1, ", event=", v7_1, ", detail=");
            v3_0.append(v11_1);
            com.yunkelib.common.utils.YunKeLog.e("三方录音SDK", v3_0.toString());
            v0_1.putInt("code", 1);
            v0_1.putString("message", "日志已写入");
            return v0_1;
        } else {
            v0_1.putInt("code", -5);
            v0_1.putString("message", "日志参数无效");
            return v0_1;
        }
    }

    private static synthetic boolean lambda$openClipFile$0(java.io.File p0, String p1)
    {
        return p1.endsWith(".mp3");
    }

    private android.os.ParcelFileDescriptor openClipFile(String p4)
    {
        try {
            String v0_5 = Integer.parseInt(p4.substring(6));
            int v1_0 = new java.io.File(com.yunke.ThirdPartyRecordingProvider.TEMP_DIR).listFiles(new com.yunke.b());
        } catch (Exception) {
            throw new java.io.FileNotFoundException(g.j("片段文件不存在: ", p4));
        }
        if ((v1_0 == 0) || ((v0_5 < null) || (v0_5 >= v1_0.length))) {
        } else {
            return android.os.ParcelFileDescriptor.open(v1_0[v0_5], 268435456);
        }
    }

    public static void publishClip(android.content.Context p9, String p10, long p11, long p13, long p15, int p17, String p18)
    {
        android.net.Uri v2_1 = 1;
        if ((p9 != null) && (p10 != null)) {
            try {
            } catch (String v0_5) {
                com.google.android.datatransport.runtime.a.r(v0_5, new StringBuilder("publishClip: 发布片段失败(仅影响Observer通道) -> "), "ThirdPartyRecordingProvider");
                return;
            }
            String v5_9 = (com.yunke.ThirdPartyRecordingProvider.CLIP_SEQ + 1);
            com.yunke.ThirdPartyRecordingProvider.CLIP_SEQ = v5_9;
            int v6_1 = new Object[7];
            v6_1[0] = Long.valueOf(((long) v5_9));
            v6_1[1] = p10;
            v6_1[2] = Long.valueOf(p11);
            v6_1[3] = Long.valueOf(p13);
            v6_1[4] = Long.valueOf(p15);
            v6_1[5] = Long.valueOf(((long) p17));
            v6_1[6] = p18;
            com.yunke.ThirdPartyRecordingProvider.CLIP_REGISTRY.add(v6_1);
            while(true) {
                android.net.Uri v2_6 = com.yunke.ThirdPartyRecordingProvider.CLIP_REGISTRY;
                if (v2_6.size() <= 50) {
                    break;
                }
                v2_6.remove(0);
            }
            android.net.Uri v2_8 = android.net.Uri.parse("content://com.yunke.enterprisep.recording.provider/clips");
            p9.getContentResolver().notifyChange(v2_8, 0);
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append("publishClip: 片段已发布 -> file=");
            v4_2.append(p10);
            v4_2.append(", index=");
            v4_2.append(p17);
            v4_2.append(", uri=");
            v4_2.append(v2_8);
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingProvider", v4_2.toString());
            return;
        } else {
            StringBuilder v4_5 = new StringBuilder("publishClip: 参数无效，跳过 -> ctx=");
            if (p9 == null) {
                v2_1 = 0;
            }
            v4_5.append(v2_1);
            v4_5.append(", filePath=");
            v4_5.append(p10);
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingProvider", v4_5.toString());
            return;
        }
    }

    public static void publishEvent(android.content.Context p7, String p8, String p9, String p10, int p11)
    {
        if ((p7 != null) && (p8 != null)) {
            try {
            } catch (String v7_4) {
                com.google.android.datatransport.runtime.a.r(v7_4, new StringBuilder("publishEvent: 发布事件失败 -> "), "ThirdPartyRecordingProvider");
                return;
            }
            int v1_0 = Math.max((com.yunke.ThirdPartyRecordingProvider.EVENT_SEQ + 1), ((int) (System.currentTimeMillis() / 1000)));
            com.yunke.ThirdPartyRecordingProvider.EVENT_SEQ = v1_0;
            Object[] v3_2 = new Object[5];
            v3_2[0] = Long.valueOf(((long) v1_0));
            v3_2[1] = p8;
            v3_2[2] = p9;
            v3_2[3] = p10;
            v3_2[4] = Long.valueOf(((long) p11));
            com.yunke.ThirdPartyRecordingProvider.EVENT_REGISTRY.add(v3_2);
            while(true) {
                StringBuilder v9_4 = com.yunke.ThirdPartyRecordingProvider.EVENT_REGISTRY;
                if (v9_4.size() <= 100) {
                    break;
                }
                v9_4.remove(0);
            }
            p7.getContentResolver().notifyChange(android.net.Uri.parse("content://com.yunke.enterprisep.recording.provider/events"), 0);
            StringBuilder v9_8 = new StringBuilder();
            v9_8.append("publishEvent: 事件已发布 -> id=");
            v9_8.append(v1_0);
            v9_8.append(", kind=");
            v9_8.append(p8);
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingProvider", v9_8.toString());
            return;
        } else {
            com.google.android.datatransport.runtime.a.u("publishEvent: 参数无效，跳过 -> kind=", p8, "ThirdPartyRecordingProvider");
            return;
        }
    }

    private android.database.Cursor queryClips(android.net.Uri p10, String[] p11)
    {
        if ((p10 == null) || (!"1".equals(p10.getQueryParameter("v")))) {
            Throwable v10_1 = 0;
        } else {
            v10_1 = 1;
        }
        if (v10_1 == null) {
            java.util.Iterator v2 = "start_time";
            int v4 = "duration";
            Throwable v10_3 = new android.database.MatrixCursor(new String[] {"_id", "extra_data"}));
            try {
                java.util.Iterator v0_2 = com.yunke.ThirdPartyRecordingProvider.CLIP_REGISTRY.iterator();
            } catch (Throwable v10_4) {
                throw v10_4;
            }
            while (v0_2.hasNext()) {
                v10_3.addRow(((Object[]) v0_2.next()));
            }
            return v10_3;
        } else {
            Object v3 = "stop_time";
            Object[] v5 = "segment_index";
            Throwable v10_6 = new android.database.MatrixCursor(new String[] {"file_path", "extra_data"}));
            try {
                java.util.Iterator v2_1 = com.yunke.ThirdPartyRecordingProvider.CLIP_REGISTRY.iterator();
            } catch (Throwable v10_8) {
                throw v10_8;
            }
            while (v2_1.hasNext()) {
                Object v3_2 = ((Object[]) v2_1.next());
                if (v3_2.length >= 7) {
                    Object[] v5_1 = new Object[6];
                    v5_1[0] = v3_2[1];
                    v5_1[1] = v3_2[2];
                    v5_1[2] = v3_2[3];
                    v5_1[3] = v3_2[4];
                    v5_1[4] = v3_2[5];
                    v5_1[5] = v3_2[6];
                    v10_6.addRow(v5_1);
                }
            }
            return v10_6;
        }
    }

    private android.database.Cursor queryEvents()
    {
        Throwable v0_2 = new android.database.MatrixCursor(new String[] {"_id", "kind", "str1", "str2", "int1"}));
        try {
            java.util.Iterator v2_0 = com.yunke.ThirdPartyRecordingProvider.EVENT_REGISTRY.iterator();
        } catch (Throwable v0_1) {
            throw v0_1;
        }
        while (v2_0.hasNext()) {
            v0_2.addRow(((Object[]) v2_0.next()));
        }
        return v0_2;
    }

    private android.database.Cursor queryState()
    {
        android.database.MatrixCursor v0_1 = new android.database.MatrixCursor(new String[] {"state", "elapsed_ms", "segment_index"}));
        Object[] v1_3 = new Object[3];
        Integer v3_0 = Integer.valueOf(0);
        v1_3[0] = v3_0;
        v1_3[1] = Long.valueOf(0);
        v1_3[2] = v3_0;
        v0_1.addRow(v1_3);
        return v0_1;
    }

    public android.os.Bundle call(String p3, String p4, android.os.Bundle p5)
    {
        if (!"writeSdkLog".equals(p3)) {
            com.yunkelib.service.VoiceRecordActivity.tryStartHelperActivity(com.yunkelib.YunApp.mContext);
            try {
                Thread.sleep(300);
            } catch (InterruptedException) {
                Thread.currentThread().interrupt();
            }
            p3.getClass();
            int v0_0 = -1;
            switch (p3.hashCode()) {
                case -1018136561:
                    if (p3.equals("stopRecording")) {
                        v0_0 = 0;
                    } else {
                    }
                    break;
                case -7113808:
                    if (p3.equals("registerMessenger")) {
                        v0_0 = 1;
                    } else {
                    }
                    break;
                case 3237136:
                    if (p3.equals("init")) {
                        v0_0 = 2;
                    } else {
                    }
                    break;
                case 639215535:
                    if (p3.equals("startRecording")) {
                        v0_0 = 3;
                    } else {
                    }
                    break;
                case 1965115959:
                    if (p3.equals("unregisterMessenger")) {
                        v0_0 = 4;
                    } else {
                    }
                    break;
                case 1965583067:
                    if (p3.equals("getState")) {
                        v0_0 = 5;
                    } else {
                    }
                    break;
                default:
            }
            switch (v0_0) {
                case 0:
                    return this.handleStopRecording();
                case 1:
                    return this.handleRegisterMessenger(p5);
                case 2:
                    return this.handleInit();
                case 3:
                    return this.handleStartRecording(p5);
                case 4:
                    return this.handleUnregisterMessenger(p5);
                case 5:
                    return this.handleGetState();
                default:
                    android.os.Bundle v4_17 = new android.os.Bundle();
                    v4_17.putInt("code", -6);
                    v4_17.putString("message", "未知方法: ".concat(p3));
                    return v4_17;
            }
        } else {
            return this.handleWriteSdkLog(p5);
        }
    }

    public int delete(android.net.Uri p1, String p2, String[] p3)
    {
        return 0;
    }

    public String getType(android.net.Uri p1)
    {
        return 0;
    }

    public android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        return 0;
    }

    public boolean onCreate()
    {
        com.yunke.ThirdPartyRecordingProvider.sInstance = this;
        return 1;
    }

    public android.os.ParcelFileDescriptor openFile(android.net.Uri p3, String p4)
    {
        java.io.FileNotFoundException v4_0 = p3.getPath();
        if ((v4_0 == null) || (!v4_0.startsWith("/clip/"))) {
            StringBuilder v0_0 = new StringBuilder("未知URI: ");
            v0_0.append(p3);
            throw new java.io.FileNotFoundException(v0_0.toString());
        } else {
            return this.openClipFile(v4_0);
        }
    }

    public int performInit()
    {
        return this.handleInit().getInt("code", -6);
    }

    public android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        int v3_0 = p1.getPath();
        if ((v3_0 == 0) || (!v3_0.endsWith("/clips"))) {
            if ((v3_0 == 0) || (!v3_0.endsWith("/state"))) {
                if ((v3_0 == 0) || (!v3_0.endsWith("/events"))) {
                    return new android.database.MatrixCursor(new String[] {"error"}), 0);
                } else {
                    return this.queryEvents();
                }
            } else {
                return this.queryState();
            }
        } else {
            return this.queryClips(p1, p2);
        }
    }

    public int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        return 0;
    }
}
