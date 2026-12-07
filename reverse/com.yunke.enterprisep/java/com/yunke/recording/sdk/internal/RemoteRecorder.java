package com.yunke.recording.sdk.internal;
public class RemoteRecorder {
    private static final String[] CLIPS_PROJECTION;
    private Runnable asrCleanupRunnable;
    private boolean asrEnabled;
    private volatile boolean asrSessionActive;
    private volatile boolean asrSessionDone;
    private final android.os.Handler audioHandler;
    private com.yunke.recording.sdk.OnAudioDataListener audioListener;
    private String authority;
    private com.yunke.recording.sdk.RecordingCallback callback;
    private final android.os.Messenger clientMessenger;
    private android.database.ContentObserver clipObserver;
    private android.content.Context context;
    private String currentExtraData;
    private android.database.ContentObserver eventObserver;
    private int lastClipId;
    private int lastEventId;
    private final android.os.Handler mainHandler;
    private boolean messageAudioEnabled;
    private Runnable recordingDrainRunnable;
    private volatile boolean recordingStoppedReceived;
    private android.os.Messenger serviceMessenger;
    private volatile boolean stopRequested;

    public static RemoteRecorder()
    {
        String v2 = "start_time";
        String v4 = "duration";
        com.yunke.recording.sdk.internal.RemoteRecorder.CLIPS_PROJECTION = new String[] {"_id", "extra_data"});
        return;
    }

    public RemoteRecorder(android.content.Context p4)
    {
        this.lastClipId = 0;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.lastEventId = 0;
        this.asrEnabled = 0;
        this.asrSessionDone = 0;
        this.asrSessionActive = 0;
        this.stopRequested = 0;
        this.messageAudioEnabled = 0;
        com.yunke.recording.sdk.internal.RemoteRecorder$1 v0_2 = new com.yunke.recording.sdk.internal.RemoteRecorder$1(this, android.os.Looper.getMainLooper());
        this.audioHandler = v0_2;
        this.clientMessenger = new android.os.Messenger(v0_2);
        this.context = p4.getApplicationContext();
        this.authority = "com.yunke.enterprisep.recording.provider";
        return;
    }

    public static synthetic void a(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        p0.lambda$resumeRecording$6();
        return;
    }

    public static synthetic void b(com.yunke.recording.sdk.internal.RemoteRecorder p0, String p1)
    {
        p0.lambda$queryEvents$7(p1);
        return;
    }

    public static synthetic void c(com.yunke.recording.sdk.RecordingCallback p0, String p1, String p2)
    {
        com.yunke.recording.sdk.internal.RemoteRecorder.lambda$queryEvents$10(p0, p1, p2);
        return;
    }

    private void cancelAsrTimeout()
    {
        int v0_0 = this.asrCleanupRunnable;
        if (v0_0 != 0) {
            this.mainHandler.removeCallbacks(v0_0);
            this.asrCleanupRunnable = 0;
        }
        return;
    }

    private void cancelRecordingDrain()
    {
        int v0_0 = this.recordingDrainRunnable;
        if (v0_0 != 0) {
            this.mainHandler.removeCallbacks(v0_0);
            this.recordingDrainRunnable = 0;
        }
        return;
    }

    public static synthetic void d(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        p0.lambda$pauseRecording$5();
        return;
    }

    private void dispatchSegmentComplete(com.yunke.recording.sdk.RecordingCallback p18, String p19, String p20, long p21, long p23, long p25, int p27, String p28)
    {
        if (p18 != null) {
            String v2_4 = androidx.constraintlayout.core.motion.utils.a.u("source=", p19, ", file=", p20, ", index=");
            v2_4.append(p27);
            v2_4.append(", duration=");
            v2_4.append(p25);
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("onSegmentComplete", "分段回调调用前", v2_4.toString());
            try {
                p18.onSegmentComplete(p20, p21, p23, p25, p27, p28);
                String v3_4 = new StringBuilder("source=");
                v3_4.append(p19);
                v3_4.append(", file=");
                v3_4.append(p20);
                v3_4.append(", index=");
                v3_4.append(p27);
                String v3_5 = "onSegmentComplete";
                try {
                    com.yunke.recording.sdk.internal.RecordingFileLogger.info("onSegmentComplete", "分段回调调用后", v3_4.toString());
                    return;
                } catch (RuntimeException v0_2) {
                    com.yunke.recording.sdk.internal.RecordingFileLogger.error(v3_5, "分段回调异常", g.l("source=", p19, ", file=", p20), v0_2);
                    throw v0_2;
                }
            } catch (RuntimeException v0_2) {
                v3_5 = "onSegmentComplete";
            }
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("onSegmentComplete", "分段回调调用后", v3_4.toString());
            return;
        } else {
            RuntimeException v0_4 = new StringBuilder("source=");
            v0_4.append(p19);
            v0_4.append(", reason=callback-null");
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("onSegmentComplete", "分段回调丢弃", v0_4.toString());
            return;
        }
    }

    public static synthetic void e(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        p0.lambda$onRecordingStoppedConfirmed$4();
        return;
    }

    public static synthetic void f(com.yunke.recording.sdk.RecordingCallback p0, int p1, String p2)
    {
        com.yunke.recording.sdk.internal.RemoteRecorder.lambda$queryEvents$8(p0, p1, p2);
        return;
    }

    private void finalizeAsrSession(String p5, String p6)
    {
        if (this.stopRequested) {
            if (!this.asrSessionDone) {
                this.asrSessionDone = 1;
                this.asrSessionActive = 0;
                this.cancelAsrTimeout();
                if ((this.asrEnabled) && (this.callback != null)) {
                    this.mainHandler.post(new com.yunke.recording.sdk.internal.d(this, p5, 2));
                }
                this.unregisterEventObserver();
                String v5_2 = new StringBuilder("trigger=");
                v5_2.append(p6);
                v5_2.append(", recordingGroupUntouched=true");
                com.yunke.recording.sdk.internal.RecordingFileLogger.info("finalizeAsrSession", "ASR组收尾完成", v5_2.toString());
                return;
            } else {
                return;
            }
        } else {
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("finalizeAsrSession", "忽略ASR完成信号", "stopRequested=false, asrGroup=retained");
            return;
        }
    }

    public static synthetic void g(com.yunke.recording.sdk.RecordingCallback p0, String p1)
    {
        com.yunke.recording.sdk.internal.RemoteRecorder.lambda$onRecordingStoppedConfirmed$3(p0, p1);
        return;
    }

    public static synthetic void h(com.yunke.recording.sdk.internal.RemoteRecorder p0, com.yunke.recording.sdk.RecordingCallback p1, String p2, long p3, long p5, long p7, int p9, String p10)
    {
        p0.lambda$queryLatestClip$12(p1, p2, p3, p5, p7, p9, p10);
        return;
    }

    public static synthetic void i(com.yunke.recording.sdk.internal.RemoteRecorder p0, String p1)
    {
        p0.lambda$queryEvents$11(p1);
        return;
    }

    public static synthetic void j(com.yunke.recording.sdk.internal.RemoteRecorder p0, String p1)
    {
        p0.lambda$finalizeAsrSession$2(p1);
        return;
    }

    public static synthetic void k(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        p0.lambda$scheduleAsrTimeoutIfNeeded$0();
        return;
    }

    public static synthetic void l(com.yunke.recording.sdk.RecordingCallback p0, String p1)
    {
        com.yunke.recording.sdk.internal.RemoteRecorder.lambda$queryEvents$9(p0, p1);
        return;
    }

    private synthetic void lambda$finalizeAsrSession$2(String p2)
    {
        this.callback.onAsrComplete(p2);
        return;
    }

    private static synthetic void lambda$onRecordingStoppedConfirmed$3(com.yunke.recording.sdk.RecordingCallback p0, String p1)
    {
        p0.onRecordingStopped(p1);
        p0.onStateChanged(0);
        return;
    }

    private synthetic void lambda$onRecordingStoppedConfirmed$4()
    {
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("recordingDrain", "录音组排空完成，注销录音组监听", "delay=30000ms");
        this.unregisterRecordingChannels();
        this.unregisterAudioMessenger();
        return;
    }

    private synthetic void lambda$pauseRecording$5()
    {
        this.callback.onStateChanged(2);
        return;
    }

    private static synthetic void lambda$queryEvents$10(com.yunke.recording.sdk.RecordingCallback p0, String p1, String p2)
    {
        p0.onAsrError(p1, p2);
        return;
    }

    private synthetic void lambda$queryEvents$11(String p2)
    {
        this.finalizeAsrSession(p2, "provider");
        return;
    }

    private synthetic void lambda$queryEvents$7(String p1)
    {
        this.queryLatestClip();
        this.onRecordingStoppedConfirmed(p1);
        return;
    }

    private static synthetic void lambda$queryEvents$8(com.yunke.recording.sdk.RecordingCallback p0, int p1, String p2)
    {
        p0.onError(p1, p2);
        return;
    }

    private static synthetic void lambda$queryEvents$9(com.yunke.recording.sdk.RecordingCallback p0, String p1)
    {
        p0.onTextReceived(p1);
        return;
    }

    private synthetic void lambda$queryLatestClip$12(com.yunke.recording.sdk.RecordingCallback p13, String p14, long p15, long p17, long p19, int p21, String p22)
    {
        this.dispatchSegmentComplete(p13, "provider", p14, p15, p17, p19, p21, p22);
        return;
    }

    private synthetic void lambda$resumeRecording$6()
    {
        this.callback.onStateChanged(1);
        return;
    }

    private synthetic void lambda$scheduleAsrTimeoutIfNeeded$0()
    {
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("asrTimeout", "ASR完成等待超时", "timeout=10000ms, group=asr-only");
        this.finalizeAsrSession(0, "timeout");
        return;
    }

    private synthetic void lambda$scheduleRecordingReleaseTimeout$1()
    {
        if (!this.recordingStoppedReceived) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("recordingReleaseTimeout", "未收到stopped事件，录音组监听绝对释放", "timeout=60000ms, callbacksSuppressed=true");
        }
        this.unregisterRecordingChannels();
        this.unregisterAudioMessenger();
        return;
    }

    public static synthetic void m(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        p0.lambda$scheduleRecordingReleaseTimeout$1();
        return;
    }

    public static bridge synthetic boolean n(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        return p0.asrSessionActive;
    }

    public static bridge synthetic com.yunke.recording.sdk.OnAudioDataListener o(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        return p0.audioListener;
    }

    private void onRecordingStoppedConfirmed(String p6)
    {
        if (!this.recordingStoppedReceived) {
            this.recordingStoppedReceived = 1;
            long v2_1 = this.callback;
            if (v2_1 != 0) {
                this.mainHandler.post(new com.yunke.recording.sdk.internal.e(1, p6, v2_1));
            }
            this.cancelRecordingDrain();
            String v6_2 = new com.yunke.recording.sdk.internal.c(this, 3);
            this.recordingDrainRunnable = v6_2;
            this.mainHandler.postDelayed(v6_2, 30000);
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("onRecordingStoppedConfirmed", "录音停止已确认", "stateCallback=event-driven, drainScheduled=30000ms");
            return;
        } else {
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("onRecordingStoppedConfirmed", "重复stopped事件已拦截", "dedupe=true");
            return;
        }
    }

    public static bridge synthetic com.yunke.recording.sdk.RecordingCallback p(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        return p0.callback;
    }

    public static bridge synthetic android.os.Handler q(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        return p0.mainHandler;
    }

    private void queryEvents()
    {
        try {
            androidx.camera.core.processing.a v6_9 = new StringBuilder("content://");
            v6_9.append(this.authority);
            v6_9.append("/events");
            Exception v5_1 = this.context.getContentResolver().query(android.net.Uri.parse(v6_9.toString()), 0, 0, 0, 0);
        } catch (android.os.Handler v0_3) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("queryEvents", "事件查询失败", v0_3.getMessage(), v0_3);
            if (v5_1 == null) {
                return;
            } else {
                v5_1.close();
                return;
            }
        } catch (android.os.Handler v0_4) {
            android.os.Handler v4_11 = v0_4;
            if (v5_1 != null) {
                try {
                    v5_1.close();
                } catch (android.os.Handler v0_5) {
                    Exception v5_0 = v0_5;
                    com.yunke.recording.sdk.internal.RecordingFileLogger.error("queryEvents", "事件Cursor关闭失败", v5_0.getMessage(), v5_0);
                }
            }
            throw v4_11;
        } catch (android.os.Handler v0_8) {
            android.os.Handler v4_12 = v0_8;
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("queryEvents", "事件Cursor关闭失败", v4_12.getMessage(), v4_12);
            return;
        }
        if (v5_1 == null) {
            if (v5_1 != null) {
                try {
                    v5_1.close();
                } catch (android.os.Handler v0_10) {
                    android.os.Handler v4_13 = v0_10;
                    com.yunke.recording.sdk.internal.RecordingFileLogger.error("queryEvents", "事件Cursor关闭失败", v4_13.getMessage(), v4_13);
                }
            }
            return;
        }
        while (v5_1.moveToNext()) {
            android.os.Handler v4_14 = v5_1.getInt(0);
            int v7_5 = v5_1.getString(1);
            String v9_1 = v5_1.getString(2);
            String v11_1 = v5_1.getString(3);
            int v13 = v5_1.getInt(4);
            if (v4_14 > this.lastEventId) {
                this.lastEventId = v4_14;
                StringBuilder v15_1 = new StringBuilder();
                v15_1.append("id=");
                v15_1.append(v4_14);
                v15_1.append(", kind=");
                v15_1.append(v7_5);
                com.yunke.recording.sdk.internal.RecordingFileLogger.info("queryEvents", "事件分发", v15_1.toString());
                android.os.Handler v0_18 = this.callback;
                if (v0_18 != null) {
                    android.os.Handler v4_16;
                    if (v7_5 == 0) {
                        v4_16 = "";
                    } else {
                        v4_16 = v7_5;
                    }
                    android.os.Handler v4_18;
                    switch (v4_16.hashCode()) {
                        case -1884319283:
                            if (!v4_16.equals("stopped")) {
                                v4_18 = -1;
                            } else {
                                v4_18 = 0;
                            }
                        case -407366772:
                            if (!v4_16.equals("asr_text")) {
                            } else {
                                v4_18 = 2;
                            }
                            break;
                        case 96784904:
                            if (!v4_16.equals("error")) {
                            } else {
                                v4_18 = 1;
                            }
                            break;
                        case 243060617:
                            if (!v4_16.equals("asr_error")) {
                            } else {
                                v4_18 = 3;
                            }
                            break;
                        case 2003482648:
                            if (!v4_16.equals("asr_complete")) {
                            } else {
                                v4_18 = 4;
                            }
                            break;
                        default:
                    }
                    if (v4_18 == null) {
                        this.mainHandler.post(new com.yunke.recording.sdk.internal.d(this, v9_1, 0));
                    } else {
                        if (v4_18 == 1) {
                            this.mainHandler.post(new com.google.android.exoplayer2.util.b(v0_18, v13, v9_1, 1));
                        } else {
                            if (v4_18 == 2) {
                                if ((this.asrSessionActive) && (v9_1 != null)) {
                                    this.mainHandler.post(new com.yunke.recording.sdk.internal.e(0, v9_1, v0_18));
                                }
                            } else {
                                if (v4_18 == 3) {
                                    if ((this.asrSessionActive) && (v9_1 != null)) {
                                        this.mainHandler.post(new androidx.camera.core.processing.a(v0_18, 15, v9_1, v11_1));
                                    }
                                } else {
                                    if (v4_18 == 4) {
                                        this.mainHandler.post(new com.yunke.recording.sdk.internal.d(this, v9_1, 1));
                                    } else {
                                        android.os.Handler v4_8 = new StringBuilder();
                                        v4_8.append("kind=");
                                        v4_8.append(v7_5);
                                        com.yunke.recording.sdk.internal.RecordingFileLogger.info("queryEvents", "未知事件kind忽略", v4_8.toString());
                                    }
                                }
                            }
                        }
                    }
                } else {
                }
            } else {
            }
        }
        v5_1.close();
        return;
    }

    private void queryLatestClip()
    {
        android.os.Handler v13_0 = this;
        android.database.Cursor v16 = 0;
        try {
            com.yunke.recording.sdk.RecordingCallback v3_10 = new StringBuilder("content://");
            v3_10.append(this.authority);
            v3_10.append("/clips?v=2");
            String v12 = this.context.getContentResolver().query(android.net.Uri.parse(v3_10.toString()), com.yunke.recording.sdk.internal.RemoteRecorder.CLIPS_PROJECTION, 0, 0, 0);
            try {
                Throwable v0_15;
                com.yunke.recording.sdk.internal.RemoteRecorder v2_7 = new StringBuilder("cursor=");
                try {
                    if (v12 == null) {
                        v0_15 = "null";
                    } else {
                        v0_15 = "non-null";
                    }
                } catch (Throwable v0_2) {
                    v16 = v12;
                    com.yunke.recording.sdk.internal.RecordingFileLogger.error("queryLatestClip", "录音分段查询失败", v0_2.getMessage(), v0_2);
                    if (v16 == null) {
                        return;
                    } else {
                        v16.close();
                        return;
                    }
                } catch (Throwable v0_4) {
                    com.yunke.recording.sdk.internal.f v1_13 = v0_4;
                    v16 = v12;
                    if (v16 != null) {
                        try {
                            v16.close();
                        } catch (Throwable v0_6) {
                            com.yunke.recording.sdk.internal.RemoteRecorder v2_5 = v0_6;
                            com.yunke.recording.sdk.internal.RecordingFileLogger.error("queryLatestClip", "录音分段Cursor关闭失败", v2_5.getMessage(), v2_5);
                        }
                    }
                    throw v1_13;
                }
                com.yunke.recording.sdk.RecordingCallback v3_6;
                v2_7.append(v0_15);
                v2_7.append(", rowCount=");
                if (v12 == null) {
                    v3_6 = 0;
                } else {
                    v3_6 = v12.getCount();
                }
                v2_7.append(v3_6);
                com.yunke.recording.sdk.internal.RecordingFileLogger.info("queryLatestClip", "录音分段查询", v2_7.toString());
                if (v12 != null) {
                    int v11_1 = this.callback;
                    if (v11_1 != 0) {
                        int v17;
                        com.yunke.recording.sdk.internal.f v1_22 = v12.getColumnIndex("_id");
                        com.yunke.recording.sdk.internal.RemoteRecorder v2_11 = v12.getColumnIndex("file_path");
                        com.yunke.recording.sdk.RecordingCallback v3_8 = v12.getColumnIndex("start_time");
                        int v4_2 = v12.getColumnIndex("stop_time");
                        long v5_2 = v12.getColumnIndex("duration");
                        int v6_0 = v12.getColumnIndex("segment_index");
                        long v7_0 = v12.getColumnIndex("extra_data");
                        if ((v1_22 < null) && (v12.getColumnCount() < 7)) {
                            v17 = 0;
                        } else {
                            v17 = 1;
                        }
                        if ((v1_22 >= null) || (v17 == 0)) {
                            long v9_1 = v1_22;
                        } else {
                            v9_1 = 0;
                        }
                        int v10_0;
                        if (v2_11 >= null) {
                            v10_0 = v2_11;
                        } else {
                            v10_0 = v17;
                        }
                        if (v3_8 < null) {
                            if (v17 == 0) {
                                v3_8 = 1;
                            } else {
                                v3_8 = 2;
                            }
                        }
                        int v8_0 = v3_8;
                        if (v4_2 < 0) {
                            if (v17 == 0) {
                                v4_2 = 2;
                            } else {
                                v4_2 = 3;
                            }
                        }
                        if (v5_2 < 0) {
                            if (v17 == 0) {
                                v5_2 = 3;
                            } else {
                                v5_2 = 4;
                            }
                        }
                        if (v6_0 < 0) {
                            if (v17 == 0) {
                                v6_0 = 4;
                            } else {
                                v6_0 = 5;
                            }
                        }
                        if (v7_0 < 0) {
                            if (v17 == 0) {
                                v7_0 = 5;
                            } else {
                                v7_0 = 6;
                            }
                        }
                        while (v12.moveToNext()) {
                            if ((v17 == 0) || (v9_1 < 0)) {
                                if ((v10_0 < 0) || (v10_0 >= v12.getColumnCount())) {
                                    int v18_0 = 0;
                                } else {
                                    v18_0 = v12.getString(v10_0);
                                }
                                long v19_0;
                                com.yunke.recording.sdk.internal.f v1_6 = 0;
                                if ((v8_0 < 0) || (v8_0 >= v12.getColumnCount())) {
                                    v19_0 = 0;
                                } else {
                                    v19_0 = v12.getLong(v8_0);
                                }
                                if ((v4_2 < 0) || (v4_2 >= v12.getColumnCount())) {
                                    int v21_0 = 0;
                                } else {
                                    v21_0 = v12.getLong(v4_2);
                                }
                                if ((v5_2 >= 0) && (v5_2 < v12.getColumnCount())) {
                                    v1_6 = v12.getLong(v5_2);
                                }
                                if ((v6_0 < 0) || (v6_0 >= v12.getColumnCount())) {
                                    int v25 = 0;
                                } else {
                                    v25 = v12.getInt(v6_0);
                                }
                                if ((v7_0 < 0) || (v7_0 >= v12.getColumnCount())) {
                                    String v26 = 0;
                                } else {
                                    v26 = v12.getString(v7_0);
                                }
                                com.yunke.recording.sdk.internal.RemoteRecorder v2_1 = new com.yunke.recording.sdk.internal.f;
                                Throwable v0_0 = v2_1;
                                android.os.Handler v13_1 = v13_0.mainHandler;
                                int v27 = v4_2;
                                int v18_1 = v5_2;
                                int v28 = v6_0;
                                long v19_1 = v7_0;
                                int v20 = v8_0;
                                int v21_1 = v9_1;
                                int v22 = v10_0;
                                com.yunke.recording.sdk.RecordingCallback v23_1 = v11_1;
                                android.database.Cursor v24_1 = v12;
                                v12 = v26;
                                try {
                                    v2_1(this, v11_1, v18_0, v19_0, v21_0, v1_6, v25, v12);
                                    v13_1.post(v0_0);
                                } catch (Throwable v0_2) {
                                    v16 = v24_1;
                                } catch (Throwable v0_1) {
                                    v1_13 = v0_1;
                                    v16 = v24_1;
                                }
                            } else {
                                com.yunke.recording.sdk.internal.f v1_2 = v12.getInt(v9_1);
                                if ((v1_2 <= null) || (v1_2 > v13_0.lastClipId)) {
                                    if (v1_2 <= null) {
                                    } else {
                                        v13_0.lastClipId = v1_2;
                                    }
                                } else {
                                    v27 = v4_2;
                                    v18_1 = v5_2;
                                    v28 = v6_0;
                                    v19_1 = v7_0;
                                    v20 = v8_0;
                                    v21_1 = v9_1;
                                    v22 = v10_0;
                                    v23_1 = v11_1;
                                    v24_1 = v12;
                                }
                            }
                            v13_0 = this;
                            v5_2 = v18_1;
                            v7_0 = v19_1;
                            v8_0 = v20;
                            v9_1 = v21_1;
                            v10_0 = v22;
                            v11_1 = v23_1;
                            v12 = v24_1;
                            v4_2 = v27;
                            v6_0 = v28;
                        }
                        v12.close();
                        return;
                    } else {
                        com.yunke.recording.sdk.internal.RecordingFileLogger.info("queryLatestClip", "录音分段查询丢弃", "reason=callback-null");
                        try {
                            v12.close();
                        } catch (Throwable v0_10) {
                            com.yunke.recording.sdk.internal.f v1_17 = v0_10;
                            com.yunke.recording.sdk.internal.RecordingFileLogger.error("queryLatestClip", "录音分段Cursor关闭失败", v1_17.getMessage(), v1_17);
                        }
                        return;
                    }
                } else {
                    if (v12 != null) {
                        try {
                            v12.close();
                        } catch (Throwable v0_12) {
                            com.yunke.recording.sdk.internal.f v1_19 = v0_12;
                            com.yunke.recording.sdk.internal.RecordingFileLogger.error("queryLatestClip", "录音分段Cursor关闭失败", v1_19.getMessage(), v1_19);
                        }
                    }
                    return;
                }
            } catch (Throwable v0_2) {
                v24_1 = v12;
            } catch (Throwable v0_1) {
                v24_1 = v12;
            }
        } catch (Throwable v0_2) {
        } catch (Throwable v0_5) {
            v1_13 = v0_5;
        } catch (Throwable v0_8) {
            com.yunke.recording.sdk.internal.f v1_16 = v0_8;
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("queryLatestClip", "录音分段Cursor关闭失败", v1_16.getMessage(), v1_16);
            return;
        }
    }

    public static bridge synthetic void r(com.yunke.recording.sdk.internal.RemoteRecorder p1, String p2)
    {
        p1.finalizeAsrSession(p2, "messenger");
        return;
    }

    private void registerAudioMessenger()
    {
        try {
            int v3_2 = new android.os.Bundle();
            v3_2.putBinder("messenger", this.clientMessenger.getBinder());
            String v4_1 = this.context.getContentResolver();
            StringBuilder v5_1 = new StringBuilder("content://");
            v5_1.append(this.authority);
            String v2_4 = v4_1.call(android.net.Uri.parse(v5_1.toString()), "registerMessenger", 0, v3_2);
            int v3_0 = 0;
        } catch (String v1_4) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("registerAudioMessenger", "音频Messenger注册失败", v1_4.getMessage(), v1_4);
            return;
        }
        if (v2_4 != null) {
            v3_0 = v2_4.getInt("code", 0);
        }
        String v1_2;
        StringBuilder v5_4 = new StringBuilder("code=");
        v5_4.append(v3_0);
        v5_4.append(", msg=");
        if (v2_4 == null) {
            v1_2 = "null";
        } else {
            v1_2 = v2_4.getString("message");
        }
        v5_4.append(v1_2);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("registerAudioMessenger", "音频Messenger注册结果", v5_4.toString());
        return;
    }

    private void registerClipObserver()
    {
        String v0_2 = new StringBuilder("content://");
        v0_2.append(this.authority);
        v0_2.append("/clips");
        String v0_1 = android.net.Uri.parse(v0_2.toString());
        this.clipObserver = new com.yunke.recording.sdk.internal.RemoteRecorder$2(this, this.mainHandler);
        this.context.getContentResolver().registerContentObserver(v0_1, 1, this.clipObserver);
        String v1_6 = new StringBuilder("uri=");
        v1_6.append(v0_1);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("registerClipObserver", "录音分段Observer注册", v1_6.toString());
        return;
    }

    private void registerEventObserver()
    {
        String v0_2 = new StringBuilder("content://");
        v0_2.append(this.authority);
        v0_2.append("/events");
        String v0_1 = android.net.Uri.parse(v0_2.toString());
        this.eventObserver = new com.yunke.recording.sdk.internal.RemoteRecorder$3(this, this.mainHandler);
        this.context.getContentResolver().registerContentObserver(v0_1, 1, this.eventObserver);
        String v1_6 = new StringBuilder("uri=");
        v1_6.append(v0_1);
        v1_6.append(", lastEventId=");
        v1_6.append(this.lastEventId);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("registerEventObserver", "事件Observer注册", v1_6.toString());
        return;
    }

    public static bridge synthetic void s(com.yunke.recording.sdk.internal.RemoteRecorder p0, String p1)
    {
        p0.onRecordingStoppedConfirmed(p1);
        return;
    }

    private void scheduleAsrTimeoutIfNeeded()
    {
        if ((this.asrEnabled) && ((!this.asrSessionDone) && (this.asrCleanupRunnable == null))) {
            com.yunke.recording.sdk.internal.c v0_4 = new com.yunke.recording.sdk.internal.c(this, 1);
            this.asrCleanupRunnable = v0_4;
            this.mainHandler.postDelayed(v0_4, 10000);
        }
        return;
    }

    private void scheduleRecordingReleaseTimeout()
    {
        this.cancelRecordingDrain();
        com.yunke.recording.sdk.internal.c v0_1 = new com.yunke.recording.sdk.internal.c(this, 4);
        this.recordingDrainRunnable = v0_1;
        this.mainHandler.postDelayed(v0_1, 60000);
        return;
    }

    private void sendStopSignal()
    {
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("sendStopSignal", "远端停止信号调用", "before send");
        try {
            String v1_3 = this.context.getContentResolver();
            String v2_4 = new StringBuilder("content://");
            v2_4.append(this.authority);
            v1_3.call(android.net.Uri.parse(v2_4.toString()), "stopRecording", 0, 0);
        } catch (Exception v0_4) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("sendStopSignal", "远端Provider停止失败", "noFallback=provider-only", v0_4);
        }
        return;
    }

    private void syncClipCursor()
    {
        try {
            int v5_7 = new StringBuilder("content://");
            v5_7.append(this.authority);
            v5_7.append("/clips?v=2");
            String v4_0 = this.context.getContentResolver().query(android.net.Uri.parse(v5_7.toString()), com.yunke.recording.sdk.internal.RemoteRecorder.CLIPS_PROJECTION, 0, 0, 0);
        } catch (Exception v2_6) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("syncClipCursor", "分段游标同步失败", v2_6.getMessage(), v2_6);
            if (v4_0 == null) {
                return;
            } else {
                v4_0.close();
                return;
            }
        } catch (Exception v2_7) {
            if (v4_0 != null) {
                try {
                    v4_0.close();
                } catch (int v3_8) {
                    com.yunke.recording.sdk.internal.RecordingFileLogger.error("syncClipCursor", "Cursor关闭失败", v3_8.getMessage(), v3_8);
                }
            }
            throw v2_7;
        } catch (Exception v2_8) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("syncClipCursor", "Cursor关闭失败", v2_8.getMessage(), v2_8);
            return;
        }
        if (v4_0 != null) {
            Exception v2_4 = v4_0.getColumnIndex("_id");
            if ((v2_4 < null) && (v4_0.getColumnCount() >= 7)) {
                v2_4 = 0;
            }
            if (v2_4 >= null) {
                while (v4_0.moveToNext()) {
                    int v3_6 = v4_0.getInt(v2_4);
                    if (v3_6 > this.lastClipId) {
                        this.lastClipId = v3_6;
                    }
                }
            }
            int v3_4 = new StringBuilder();
            v3_4.append("lastClipId=");
            v3_4.append(this.lastClipId);
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("syncClipCursor", "分段游标已对齐", v3_4.toString());
            v4_0.close();
            return;
        } else {
            if (v4_0 != null) {
                try {
                    v4_0.close();
                } catch (Exception v2_9) {
                    com.yunke.recording.sdk.internal.RecordingFileLogger.error("syncClipCursor", "Cursor关闭失败", v2_9.getMessage(), v2_9);
                }
            }
            return;
        }
    }

    private void syncEventCursor()
    {
        try {
            int v5_5 = new StringBuilder("content://");
            v5_5.append(this.authority);
            v5_5.append("/events");
            String v4_0 = this.context.getContentResolver().query(android.net.Uri.parse(v5_5.toString()), 0, 0, 0, 0);
        } catch (Exception v2_7) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("syncEventCursor", "事件游标同步失败", v2_7.getMessage(), v2_7);
            if (v4_0 == null) {
                return;
            } else {
                v4_0.close();
                return;
            }
        } catch (Exception v2_8) {
            if (v4_0 != null) {
                try {
                    v4_0.close();
                } catch (Exception v3_6) {
                    com.yunke.recording.sdk.internal.RecordingFileLogger.error("syncEventCursor", "Cursor关闭失败", v3_6.getMessage(), v3_6);
                }
            }
            throw v2_8;
        } catch (Exception v2_9) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("syncEventCursor", "Cursor关闭失败", v2_9.getMessage(), v2_9);
            return;
        }
        if (v4_0 == null) {
            if (v4_0 != null) {
                try {
                    v4_0.close();
                } catch (Exception v2_10) {
                    com.yunke.recording.sdk.internal.RecordingFileLogger.error("syncEventCursor", "Cursor关闭失败", v2_10.getMessage(), v2_10);
                }
            }
            return;
        }
        while (v4_0.moveToNext()) {
            Exception v2_6 = v4_0.getInt(0);
            if (v2_6 > this.lastEventId) {
                this.lastEventId = v2_6;
            }
        }
        Exception v3_1 = new StringBuilder();
        v3_1.append("lastEventId=");
        v3_1.append(this.lastEventId);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("syncEventCursor", "事件游标已对齐", v3_1.toString());
        v4_0.close();
        return;
    }

    public static bridge synthetic void t(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        p0.queryEvents();
        return;
    }

    public static bridge synthetic void u(com.yunke.recording.sdk.internal.RemoteRecorder p0)
    {
        p0.queryLatestClip();
        return;
    }

    private void unregisterAudioMessenger()
    {
        if (this.messageAudioEnabled) {
            try {
                String v1_3 = new android.os.Bundle();
                v1_3.putBinder("messenger", this.clientMessenger.getBinder());
                String v2_1 = this.context.getContentResolver();
                String v3_1 = new StringBuilder("content://");
                v3_1.append(this.authority);
                v2_1.call(android.net.Uri.parse(v3_1.toString()), "unregisterMessenger", 0, v1_3);
            } catch (int v0_4) {
                com.yunke.recording.sdk.internal.RecordingFileLogger.error("unregisterAudioMessenger", "音频Messenger注销失败", v0_4.getMessage(), v0_4);
            }
            this.messageAudioEnabled = 0;
            return;
        } else {
            return;
        }
    }

    private void unregisterEventObserver()
    {
        if (this.eventObserver != null) {
            try {
                this.context.getContentResolver().unregisterContentObserver(this.eventObserver);
            } catch (Exception) {
            }
            this.eventObserver = 0;
            String v0_1 = new StringBuilder("lastEventId=");
            v0_1.append(this.lastEventId);
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("unregisterEventObserver", "事件Observer注销", v0_1.toString());
        }
        return;
    }

    private void unregisterRecordingChannels()
    {
        android.database.ContentObserver v1_4;
        int v0_4 = new StringBuilder("clipObserver=");
        if (this.clipObserver == null) {
            v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        v0_4.append(v1_4);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("unregisterRecordingChannels", "录音组监听注销", v0_4.toString());
        if (this.clipObserver != null) {
            this.context.getContentResolver().unregisterContentObserver(this.clipObserver);
            this.clipObserver = 0;
        }
        return;
    }

    public int getState()
    {
        try {
            String v2_2 = this.context.getContentResolver();
            String v3_2 = new StringBuilder("content://");
            v3_2.append(this.authority);
            int v0_3 = v2_2.call(android.net.Uri.parse(v3_2.toString()), "getState", 0, 0);
        } catch (Exception) {
            return 0;
        }
        if (v0_3 == 0) {
            return 0;
        } else {
            return v0_3.getInt("state", 0);
        }
    }

    public int init()
    {
        try {
            String v3_3 = this.context.getContentResolver();
            String v4_3 = new StringBuilder("content://");
            v4_3.append(this.authority);
            Exception v1_3 = v3_3.call(android.net.Uri.parse(v4_3.toString()), "init", 0, 0);
        } catch (Exception v1_4) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("init", "远端Provider初始化失败", v1_4.getMessage(), v1_4);
            return -6;
        }
        if (v1_3 == null) {
            return -6;
        } else {
            return v1_3.getInt("code", -6);
        }
    }

    public void pauseRecording()
    {
        try {
            int v2_3 = this.context.getContentResolver();
            String v3_3 = new StringBuilder("content://");
            v3_3.append(this.authority);
            v2_3.call(android.net.Uri.parse(v3_3.toString()), "pauseRecording", 0, 0);
        } catch (com.yunke.recording.sdk.internal.c v1_3) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("pauseRecording", "远端暂停失败", "noFallback=provider-only", v1_3);
        }
        if (this.callback != null) {
            this.mainHandler.post(new com.yunke.recording.sdk.internal.c(this, 2));
        }
        return;
    }

    public void release()
    {
        this.cancelAsrTimeout();
        this.cancelRecordingDrain();
        this.unregisterAudioMessenger();
        this.unregisterRecordingChannels();
        this.unregisterEventObserver();
        this.callback = 0;
        this.audioListener = 0;
        this.currentExtraData = 0;
        this.asrSessionDone = 0;
        this.asrSessionActive = 0;
        this.recordingStoppedReceived = 0;
        this.asrEnabled = 0;
        this.stopRequested = 0;
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("release", "远端模式释放", "done");
        return;
    }

    public void resumeRecording()
    {
        try {
            int v2_3 = this.context.getContentResolver();
            String v3_3 = new StringBuilder("content://");
            v3_3.append(this.authority);
            v2_3.call(android.net.Uri.parse(v3_3.toString()), "resumeRecording", 0, 0);
        } catch (com.yunke.recording.sdk.internal.c v1_3) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("resumeRecording", "远端恢复失败", "noFallback=provider-only", v1_3);
        }
        if (this.callback != null) {
            this.mainHandler.post(new com.yunke.recording.sdk.internal.c(this, 0));
        }
        return;
    }

    public void setAudioStreamListener(com.yunke.recording.sdk.OnAudioDataListener p1)
    {
        this.audioListener = p1;
        return;
    }

    public void startRecording(com.yunke.recording.sdk.RecordConfig p7, com.yunke.recording.sdk.RecordingCallback p8)
    {
        this.callback = p8;
        this.messageAudioEnabled = p7.isMessageAudioStreamEnabled();
        this.asrEnabled = p7.isAsrEnabled();
        this.asrSessionDone = 0;
        this.asrSessionActive = p7.isAsrEnabled();
        this.recordingStoppedReceived = 0;
        this.stopRequested = 0;
        this.currentExtraData = p7.getExtraData();
        this.lastClipId = 0;
        this.cancelAsrTimeout();
        this.cancelRecordingDrain();
        String v2_3 = new StringBuilder("segmentDuration=");
        v2_3.append(p7.getSegmentDuration());
        v2_3.append(", messageAudio=");
        v2_3.append(p7.isMessageAudioStreamEnabled());
        v2_3.append(", asr=");
        v2_3.append(p7.isAsrEnabled());
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("startRecording", "远端模式开始", v2_3.toString());
        if (this.clipObserver == null) {
            this.registerClipObserver();
        }
        if (this.eventObserver == null) {
            this.registerEventObserver();
        }
        this.syncClipCursor();
        this.syncEventCursor();
        String v2_7 = p7.toBundle();
        v2_7.putString("caller_package", this.context.getPackageName());
        try {
            int v5_4;
            String v4_4 = this.context.getContentResolver();
            int v5_2 = new StringBuilder("content://");
            v5_2.append(this.authority);
            android.os.Bundle v1_4 = v4_4.call(android.net.Uri.parse(v5_2.toString()), "startRecording", 0, v2_7);
            String v4_6 = new StringBuilder("result=");
            v4_6.append(v1_4);
            v4_6.append(", code=");
        } catch (boolean v7_1) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("startRecording", "远端Provider启动失败", v7_1.getMessage(), v7_1);
            return;
        }
        if (v1_4 == null) {
            v5_4 = -1;
        } else {
            v5_4 = v1_4.getInt("code", 0);
        }
        v4_6.append(v5_4);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("startRecording", "远端Provider启动结果", v4_6.toString());
        if ((v1_4 == null) || (v1_4.getInt("code", 0) != 1)) {
            return;
        } else {
            if ((this.messageAudioEnabled) && ((this.audioListener != null) || (p7.isAsrEnabled()))) {
                this.registerAudioMessenger();
            }
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("startRecording", "远端录音启动成功", "channel=provider");
            return;
        }
    }

    public void stopRecording()
    {
        this.stopRequested = 1;
        this.sendStopSignal();
        this.scheduleAsrTimeoutIfNeeded();
        this.scheduleRecordingReleaseTimeout();
        String v0_3 = new StringBuilder("stopRequested=true, asr=");
        v0_3.append(this.asrEnabled);
        v0_3.append(", decoupled=true");
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("stopRecording", "远端录音停止", v0_3.toString());
        return;
    }
}
