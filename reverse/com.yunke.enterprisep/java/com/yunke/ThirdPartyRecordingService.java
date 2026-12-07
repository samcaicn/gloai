package com.yunke;
public class ThirdPartyRecordingService extends android.app.Service {
    public static final String ACTION_RECORDING_ERROR = "com.immotors.assistancesales.action.RECORDING_ERROR";
    private static final long ASR_HEALTH_CHECK_INTERVAL_MS = 10000;
    private static final long ASR_HEALTH_CHECK_STALE_MS = 30000;
    private static final String CHANNEL_ID = "third_party_recording_channel";
    private static final String CHANNEL_NAME = "三方录音服务";
    private static final long HEARTBEAT_INTERVAL_MS = 30000;
    private static final long HELPER_ACTIVITY_KEEP_MS = 15000;
    private static final int NOTIFICATION_ID = 1200;
    private static final long RECOVERY_HELPER_WARMUP_MS = 800;
    private static final int RECOVERY_MAX_ATTEMPTS = 3;
    private static final long RENT_LEASE_MS = 300000;
    private static final String TAG = "ThirdPartyRecordingService";
    private static final String TEMP_DIR;
    private static com.yunke.ThirdPartyRecordingService sInstance;
    private boolean asrEnabled;
    private final Runnable asrHealthCheckRunnable;
    private com.yunke.tingwuasr.sdk.TingwuListener asrListener;
    private String asrPhraseId;
    private volatile long asrProbeStartTime;
    private int audioSource;
    private com.yunkelib.third.recorderlib.segment.AudioStreamManager audioStreamManager;
    private int bitRate;
    private com.yunkelib.third.recorderlib.segment.ClipBroadcaster broadcaster;
    private String callerPackage;
    private int channels;
    private int currentSegmentIndex;
    private boolean enableMessageAudioStream;
    private String extraData;
    private com.yunkelib.third.recorderlib.segment.ClipFileManager fileManager;
    private String fileSavePath;
    private final Runnable heartbeatRunnable;
    private boolean initialized;
    private volatile boolean keepSessionOnDestroy;
    private volatile long lastAsrCallbackTime;
    private final com.yunke.ThirdPartyRecordingService$LocalBinder localBinder;
    private final android.os.Handler mainHandler;
    private String notificationText;
    private String notificationTitle;
    private android.telephony.PhoneStateListener phoneStateListener;
    private volatile boolean recovering;
    private boolean released;
    private int sampleRate;
    private long segmentDurationMs;
    private com.yunkelib.third.recorderlib.segment.SegmentRecorder segmentRecorder;
    private String sessionId;
    private final Runnable startPipelineRunnable;
    private long stopRecordTime;
    private final Runnable stopTimeChecker;
    private android.telephony.TelephonyManager telephonyManager;

    public static ThirdPartyRecordingService()
    {
        com.yunke.ThirdPartyRecordingService.TEMP_DIR = com.google.android.datatransport.runtime.a.j(new StringBuilder(), "/VoiceLive/third_party/");
        return;
    }

    public ThirdPartyRecordingService()
    {
        this.released = 0;
        this.currentSegmentIndex = 0;
        this.recovering = 0;
        this.keepSessionOnDestroy = 0;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.initialized = 0;
        this.heartbeatRunnable = new com.yunke.ThirdPartyRecordingService$1(this);
        this.lastAsrCallbackTime = 0;
        this.asrProbeStartTime = 0;
        this.startPipelineRunnable = new com.yunke.d(this, 0);
        this.asrHealthCheckRunnable = new com.yunke.d(this, 1);
        this.localBinder = new com.yunke.ThirdPartyRecordingService$LocalBinder(this);
        this.stopTimeChecker = new com.yunke.ThirdPartyRecordingService$5(this);
        return;
    }

    public static synthetic void a(com.yunke.ThirdPartyRecordingService p0, java.io.File p1, long p2, long p4)
    {
        p0.lambda$startRecording$1(p1, p2, p4);
        return;
    }

    public static synthetic void b(com.yunke.ThirdPartyRecordingService p0)
    {
        p0.beginRecordingPipeline();
        return;
    }

    private void beginRecordingPipeline()
    {
        if (!this.released) {
            if (this.recovering) {
                if (com.yunke.RecordingSessionStore.get(this).getState() == 1) {
                    if ((this.stopRecordTime > 0) && (System.currentTimeMillis() >= this.stopRecordTime)) {
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "beginRecordingPipeline: 已超过停止时间，取消续录启动");
                        com.yunke.ThirdPartyRecordingService.releaseAudioFocusHelpers();
                        this.stopAndCleanup();
                        return;
                    }
                } else {
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "beginRecordingPipeline: 恢复会话已结束，取消延迟启动");
                    com.yunke.ThirdPartyRecordingService.releaseAudioFocusHelpers();
                    return;
                }
            }
            this.startRecording();
            if ((this.segmentRecorder != null) && ((!this.released) && (!this.keepSessionOnDestroy))) {
                com.yunke.RecordingSessionStore.get(this).clearRecoveryAttempts();
                this.mainHandler.removeCallbacks(this.heartbeatRunnable);
                this.mainHandler.post(this.heartbeatRunnable);
                this.initAsrIfNeeded();
                this.startPhoneStateListener();
                this.mainHandler.removeCallbacks(this.stopTimeChecker);
                this.mainHandler.post(this.stopTimeChecker);
                return;
            } else {
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "beginRecordingPipeline: 录音引擎未就绪，跳过心跳与ASR");
                return;
            }
        } else {
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "beginRecordingPipeline: 服务已释放，忽略延迟启动");
            return;
        }
    }

    private android.app.Notification buildNotification()
    {
        android.app.Notification v0_5 = android.app.PendingIntent.getActivity(this, 0, new android.content.Intent(), 201326592);
        android.app.Notification$Builder v1_2 = new android.app.Notification$Builder(this, "third_party_recording_channel");
        int v2_0 = this.notificationTitle;
        if (v2_0 == 0) {
            v2_0 = "销售助手";
        }
        int v2_1 = v1_2.setContentTitle(v2_0);
        int v3_0 = this.notificationText;
        if (v3_0 == 0) {
            v3_0 = "销售助手运行中";
        }
        v2_1.setContentText(v3_0).setSmallIcon(17301659).setContentIntent(v0_5).setOngoing(1).setPriority(-1);
        return v1_2.build();
    }

    private com.yunke.RecordingSessionStore$SessionParams buildSessionParams()
    {
        com.yunke.RecordingSessionStore$SessionParams v0_1 = new com.yunke.RecordingSessionStore$SessionParams();
        v0_1.recordDuration = this.segmentDurationMs;
        v0_1.stopRecordTime = this.stopRecordTime;
        v0_1.fileSavePath = this.fileSavePath;
        v0_1.sampleRate = this.sampleRate;
        v0_1.bitRate = this.bitRate;
        v0_1.channels = this.channels;
        v0_1.audioSource = this.audioSource;
        v0_1.enableMessageAudioStream = this.enableMessageAudioStream;
        v0_1.asrEnabled = this.asrEnabled;
        v0_1.asrPhraseId = this.asrPhraseId;
        v0_1.notificationTitle = this.notificationTitle;
        v0_1.notificationText = this.notificationText;
        v0_1.callerPackage = this.callerPackage;
        v0_1.extraData = this.extraData;
        return v0_1;
    }

    public static synthetic void c(com.yunke.ThirdPartyRecordingService p0, byte[] p1, int p2, long p3)
    {
        p0.lambda$initAsrIfNeeded$4(p1, p2, p3);
        return;
    }

    private com.yunke.tingwuasr.sdk.TingwuListener createAsrListener()
    {
        return new com.yunke.ThirdPartyRecordingService$3(this);
    }

    private void createNotificationChannel()
    {
        android.app.NotificationChannel v0_1 = new android.app.NotificationChannel("third_party_recording_channel", "三方录音服务", 2);
        v0_1.setDescription("三方App录音服务通知");
        v0_1.setShowBadge(0);
        android.app.NotificationManager v1_2 = ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager));
        if (v1_2 != null) {
            v1_2.createNotificationChannel(v0_1);
        }
        return;
    }

    public static synthetic void d(android.content.Context p0, android.content.Intent p1)
    {
        com.yunke.ThirdPartyRecordingService.lambda$postResumeStart$3(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.ThirdPartyRecordingService p0)
    {
        p0.lambda$stopAndCleanup$5();
        return;
    }

    public static synthetic void f(com.yunke.ThirdPartyRecordingService p0, int p1, String p2)
    {
        p0.lambda$startRecording$2(p1, p2);
        return;
    }

    public static synthetic void g(com.yunke.ThirdPartyRecordingService p0)
    {
        p0.lambda$new$0();
        return;
    }

    private long getDefaultStopTime()
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.set(11, 22);
        v0_0.set(12, 0);
        v0_0.set(13, 0);
        v0_0.set(14, 0);
        return v0_0.getTimeInMillis();
    }

    public static com.yunke.ThirdPartyRecordingService getInstance()
    {
        return com.yunke.ThirdPartyRecordingService.sInstance;
    }

    public static bridge synthetic com.yunkelib.third.recorderlib.segment.AudioStreamManager h(com.yunke.ThirdPartyRecordingService p0)
    {
        return p0.audioStreamManager;
    }

    private void handleSegmentComplete(java.io.File p29, long p30, long p32)
    {
        if ((p29 != null) && (p29.exists())) {
            int v9_3 = com.yunke.ThirdPartyRecordingService.parseSegmentSeq(p29, this.currentSegmentIndex);
            int v8_0 = com.yunke.RecordingSessionStore.segmentKey(this.sessionId, v9_3);
            long v6_0 = com.yunke.RecordingSessionStore.get(this);
            String v0_2 = new StringBuilder("handleSegmentComplete: 源文件=");
            v0_2.append(p29.getAbsolutePath());
            v0_2.append(", 文件大小=");
            v0_2.append(p29.length());
            v0_2.append("bytes, 存在=");
            v0_2.append(p29.exists());
            v0_2.append(", 目标目录=");
            v0_2.append(this.fileSavePath);
            v0_2.append(", sessionId=");
            v0_2.append(this.sessionId);
            v0_2.append(", seq=");
            v0_2.append(v9_3);
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_2.toString());
            if (!v6_0.isUploaded(v8_0)) {
                v6_0.markPending(v8_0);
                String v0_16 = new java.io.File(this.fileSavePath);
                long v1_28 = new StringBuilder("handleSegmentComplete: 目标目录状态 -> exists=");
                v1_28.append(v0_16.exists());
                v1_28.append(", isDirectory=");
                v1_28.append(v0_16.isDirectory());
                v1_28.append(", canWrite=");
                v1_28.append(v0_16.canWrite());
                v1_28.append(", usableSpace=");
                v1_28.append(((v0_16.getUsableSpace() / 1024) / 1024));
                v1_28.append("MB");
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v1_28.toString());
                if (!v0_16.exists()) {
                    String v0_18 = v0_16.mkdirs();
                    long v1_32 = new StringBuilder("handleSegmentComplete: 目标目录不存在，尝试创建 -> ");
                    v1_32.append(v0_18);
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v1_32.toString());
                }
                long v1_3;
                String v0_21 = this.fileManager.copyToTarget(p29, this.fileSavePath);
                if ((v0_21 == null) || ((!v0_21.exists()) || (v0_21.length() != p29.length()))) {
                    v1_3 = 0;
                } else {
                    v1_3 = 1;
                }
                long v3_2;
                String v2_1 = new StringBuilder("handleSegmentComplete: 拷贝结果 -> destFile=");
                if (v0_21 == null) {
                    v3_2 = "null";
                } else {
                    v3_2 = v0_21.getAbsolutePath();
                }
                long v3_4;
                v2_1.append(v3_2);
                v2_1.append(", 目标文件大小=");
                if (v0_21 == null) {
                    v3_4 = -1;
                } else {
                    v3_4 = v0_21.length();
                }
                long v14_0;
                String v16;
                v2_1.append(v3_4);
                v2_1.append("bytes, 源文件存在=");
                v2_1.append(p29.exists());
                v2_1.append(", segmentIndex=");
                v2_1.append(v9_3);
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_1.toString());
                if (v1_3 == 0) {
                    v14_0 = v6_0;
                    v16 = v9_3;
                    long v1_5 = new StringBuilder("handleSegmentComplete: 拷贝失败或目标文件无效，不上报路径，保留临时文件 -> ");
                    v1_5.append(p29.getAbsolutePath());
                    v1_5.append(", 源文件存在=");
                    v1_5.append(p29.exists());
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v1_5.toString());
                    if ((v0_21 != null) && ((v0_21.exists()) && (v0_21.length() == 0))) {
                        v0_21.delete();
                    }
                } else {
                    long v26 = (p32 - p30);
                    this.broadcaster.sendClipBroadcast(v0_21.getAbsolutePath(), p30, p32, v26, v9_3, this.extraData, this.sessionId, v9_3);
                    v14_0 = v6_0;
                    String v15_1 = v8_0;
                    v16 = v9_3;
                    com.yunke.ThirdPartyRecordingProvider.publishClip(this, v0_21.getAbsolutePath(), p30, p32, v26, v9_3, this.extraData);
                    v14_0.markUploaded(v15_1);
                    if (p29.exists()) {
                        String v0_5 = p29.delete();
                        long v1_15 = new StringBuilder("handleSegmentComplete: 删除临时文件 -> ");
                        v1_15.append(p29.getName());
                        v1_15.append(", success=");
                        v1_15.append(v0_5);
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v1_15.toString());
                    }
                }
                int v9_1 = (v16 + 1);
                this.currentSegmentIndex = v9_1;
                v14_0.setLastSegmentSeq(v9_1);
                return;
            } else {
                String v0_8 = new StringBuilder("handleSegmentComplete: 片段已上报，跳过重复处理 -> ");
                v0_8.append(v8_0);
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_8.toString());
                if (p29.exists()) {
                    p29.delete();
                }
                int v9_2 = (v9_3 + 1);
                this.currentSegmentIndex = v9_2;
                v6_0.setLastSegmentSeq(v9_2);
                return;
            }
        } else {
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "handleSegmentComplete: 片段文件不存在，跳过");
            return;
        }
    }

    public static bridge synthetic android.os.Handler i(com.yunke.ThirdPartyRecordingService p0)
    {
        return p0.mainHandler;
    }

    private void initAsrIfNeeded()
    {
        com.yunke.tingwuasr.sdk.TingwuLog v2_9 = new StringBuilder("initAsrIfNeeded: asrEnabled=");
        v2_9.append(this.asrEnabled);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_9.toString());
        if (this.asrEnabled) {
            try {
                com.yunke.ThirdPartyRecordingService$2 v4_3;
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "ASR初始化开始...");
                this.audioStreamManager.setPcmCallback(new com.yunke.c(this));
                com.yunke.tingwuasr.sdk.TingwuLog v2_3 = this.asrPhraseId;
            } catch (String v0_1) {
                com.google.android.datatransport.runtime.a.r(v0_1, new StringBuilder("ASR初始化失败: "), "ThirdPartyRecordingService");
                this.asrEnabled = 0;
                return;
            }
            if (v2_3 == null) {
                v4_3 = new com.yunke.tingwuasr.sdk.TingwuConfig();
            } else {
                v4_3 = new com.yunke.tingwuasr.sdk.TingwuConfig(v2_3);
            }
            com.yunke.tingwuasr.sdk.TingwuLog v2_6 = new StringBuilder("ASR配置: phraseId=");
            v2_6.append(this.asrPhraseId);
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_6.toString());
            StringBuilder v1_3 = com.yunke.tingwuasr.sdk.TingwuSdk.INSTANCE;
            v1_3.init(this, v4_3);
            if (this.asrListener == null) {
                this.asrListener = this.createAsrListener();
            }
            v1_3.setListener(this.asrListener);
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.setCallback(new com.yunke.ThirdPartyRecordingService$2(this));
            v1_3.start();
            StringBuilder v1_7 = new StringBuilder("ASR引擎已启动, phraseId=");
            v1_7.append(this.asrPhraseId);
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v1_7.toString());
            this.startAsrHealthCheck();
            return;
        } else {
            return;
        }
    }

    private static boolean isAudioInputOccupied(android.content.Context p5)
    {
        try {
            int v5_8 = ((android.media.AudioManager) p5.getSystemService("audio"));
        } catch (int v5_7) {
            String v2_6 = new StringBuilder("检测活跃录音客户端失败（按未占用处理）: ");
            v2_6.append(v5_7.getMessage());
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_6.toString());
            return 0;
        }
        if (v5_8 != 0) {
            int v5_11 = v5_8.getActiveRecordingConfigurations();
            if (v5_11 != 0) {
                if (!v5_11.isEmpty()) {
                    String v2_2 = new StringBuilder();
                    int v5_1 = v5_11.iterator();
                    while (v5_1.hasNext()) {
                        int v3_3 = ((android.media.AudioRecordingConfiguration) v5_1.next());
                        if (v2_2.length() > 0) {
                            v2_2.append(44);
                        }
                        v2_2.append("src=");
                        v2_2.append(com.google.android.exoplayer2.source.mediaparser.a.c(v3_3));
                    }
                    int v5_3 = new StringBuilder();
                    v5_3.append("检测到活跃录音客户端[");
                    v5_3.append(v2_2);
                    v5_3.append("]，本轮跳过续录避免抢占麦克风");
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v5_3.toString());
                    return 1;
                } else {
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private static boolean isCallActive(android.content.Context p3)
    {
        int v0 = 0;
        try {
            int v3_2 = ((android.telephony.TelephonyManager) p3.getSystemService("phone"));
        } catch (Throwable) {
            return v0;
        }
        if (v3_2 == 0) {
            return v0;
        } else {
            int v3_3 = v3_2.getCallState();
            if ((v3_3 != 1) && (v3_3 != 2)) {
                return v0;
            } else {
                v0 = 1;
                return v0;
            }
        }
    }

    public static bridge synthetic com.yunkelib.third.recorderlib.segment.SegmentRecorder j(com.yunke.ThirdPartyRecordingService p0)
    {
        return p0.segmentRecorder;
    }

    public static bridge synthetic long k(com.yunke.ThirdPartyRecordingService p2)
    {
        return p2.stopRecordTime;
    }

    public static bridge synthetic void l(com.yunke.ThirdPartyRecordingService p0, long p1)
    {
        p0.lastAsrCallbackTime = p1;
        return;
    }

    private synthetic void lambda$initAsrIfNeeded$4(byte[] p1, int p2, long p3)
    {
        if (this.asrEnabled) {
            com.yunke.tingwuasr.sdk.TingwuSdk.INSTANCE.feedAudio(p1);
        }
        return;
    }

    private synthetic void lambda$new$0()
    {
        this.runAsrHealthCheck();
        return;
    }

    private static synthetic void lambda$postResumeStart$3(android.content.Context p3, android.content.Intent p4)
    {
        if (com.yunke.RecordingSessionStore.get(p3).getState() == 1) {
            String v0_8 = com.yunke.ThirdPartyRecordingService.sInstance;
            if (v0_8 != null) {
                String v0_9 = v0_8.segmentRecorder;
                if ((v0_9 != null) && ((v0_9.isRecording()) || (com.yunke.ThirdPartyRecordingService.sInstance.segmentRecorder.isPaused()))) {
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "resumeIfNeeded: 延迟启动前已在录音或处于暂停中，取消重复启动");
                    return;
                }
            }
            if (!com.yunke.ThirdPartyRecordingService.isCallActive(p3)) {
                try {
                    p3.startForegroundService(p4);
                } catch (Exception v3_1) {
                    com.google.android.datatransport.runtime.a.r(v3_1, new StringBuilder("resumeIfNeeded: 启动恢复失败: "), "ThirdPartyRecordingService");
                }
                return;
            } else {
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "resumeIfNeeded: 延迟启动前检测到通话中，取消续录");
                return;
            }
        } else {
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "resumeIfNeeded: 延迟启动前会话已结束，取消续录");
            return;
        }
    }

    private synthetic void lambda$startRecording$1(java.io.File p1, long p2, long p4)
    {
        this.handleSegmentComplete(p1, p2, p4);
        return;
    }

    private synthetic void lambda$startRecording$2(int p4, String p5)
    {
        String v0_5 = new StringBuilder("录音错误: code=");
        v0_5.append(p4);
        v0_5.append(", msg=");
        v0_5.append(p5);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_5.toString());
        if ((!this.recovering) || ((p4 != -1) && ((p4 != -2) && (p4 != -3)))) {
            this.sendErrorBroadcast(p4, p5);
            this.stopAndCleanup();
            return;
        } else {
            String v5_1 = com.yunke.RecordingSessionStore.get(this);
            if (v5_1.getRecoveryAttempts() < 3) {
                String v4_1 = g.t("恢复录音初始化失败，保留会话等待下次心跳重试: code=", p4, ", attempt=");
                v4_1.append(v5_1.getRecoveryAttempts());
                v4_1.append("/3");
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v4_1.toString());
                this.releaseForRetry();
                return;
            } else {
                String v4_4 = new StringBuilder("恢复录音已连续失败");
                v4_4.append(v5_1.getRecoveryAttempts());
                v4_4.append("次，放弃续录并释放音频焦点，避免影响其它应用录音");
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v4_4.toString());
                com.yunke.ThirdPartyRecordingService.releaseAudioFocusHelpers();
                this.mainHandler.removeCallbacks(this.heartbeatRunnable);
                this.mainHandler.removeCallbacks(this.stopTimeChecker);
                this.mainHandler.removeCallbacks(this.startPipelineRunnable);
                this.stopForeground(1);
                this.stopSelf();
                return;
            }
        }
    }

    private synthetic void lambda$stopAndCleanup$5()
    {
        if (!this.released) {
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "ASR完成超时(10s)，强制释放资源");
            this.releaseAndStop();
        }
        return;
    }

    public static bridge synthetic void m(com.yunke.ThirdPartyRecordingService p0)
    {
        p0.releaseAndStop();
        return;
    }

    public static bridge synthetic void n(com.yunke.ThirdPartyRecordingService p0, String p1)
    {
        p0.sendAsrCompleteBroadcast(p1);
        return;
    }

    public static bridge synthetic void o(com.yunke.ThirdPartyRecordingService p0, String p1, String p2)
    {
        p0.sendAsrErrorBroadcast(p1, p2);
        return;
    }

    public static bridge synthetic void p(com.yunke.ThirdPartyRecordingService p0, String p1)
    {
        p0.sendTextBroadcast(p1);
        return;
    }

    private static int parseSegmentSeq(java.io.File p2, int p3)
    {
        if (p2 != 0) {
            int v2_3 = p2.getName();
            int v0_1 = v2_3.indexOf("_clip_");
            if (v0_1 >= 0) {
                int v0_2 = (v0_1 + 6);
                int v1_0 = v2_3.indexOf(46, v0_2);
                if (v1_0 < 0) {
                    v1_0 = v2_3.length();
                }
                try {
                    return Integer.parseInt(v2_3.substring(v0_2, v1_0));
                } catch (NumberFormatException) {
                    return p3;
                }
            } else {
                return p3;
            }
        } else {
            return p3;
        }
    }

    private static void postResumeStart(android.content.Context p3, android.content.Intent p4, long p5)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.e(p3, p4, 1), p5);
        return;
    }

    public static bridge synthetic void q(com.yunke.ThirdPartyRecordingService p0)
    {
        p0.startAsrHealthCheck();
        return;
    }

    public static bridge synthetic void r(com.yunke.ThirdPartyRecordingService p0)
    {
        p0.stopAndCleanup();
        return;
    }

    private void releaseAndStop()
    {
        if (!this.released) {
            this.released = 1;
            this.asrEnabled = 0;
            this.mainHandler.removeCallbacks(this.asrHealthCheckRunnable);
            this.mainHandler.removeCallbacks(this.heartbeatRunnable);
            this.audioStreamManager.setPcmCallback(0);
            this.audioStreamManager.release();
            com.yunke.RecordingSessionStore v2_2 = com.yunke.RecordingSessionStore.get(this);
            v2_2.setState(0);
            v2_2.clearSession();
            v2_2.releaseInstanceLock();
            this.stopForeground(1);
            this.stopSelf();
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "录音服务资源已释放");
            return;
        } else {
            return;
        }
    }

    private static void releaseAudioFocusHelpers()
    {
        try {
            com.yunkelib.service.VoiceRecordActivity.dismissHelper();
            try {
                com.yunkelib.service.LockScreenAudioFocusOverlay.getInstance().hide();
            } catch (String v1_2) {
                StringBuilder v2_1 = new StringBuilder("移除音频焦点悬浮窗失败: ");
                v2_1.append(v1_2.getMessage());
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_1.toString());
            }
            return;
        } catch (String v1_3) {
            StringBuilder v2_3 = new StringBuilder("关闭辅助 Activity 失败: ");
            v2_3.append(v1_3.getMessage());
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_3.toString());
        }
    }

    private void releaseForRetry()
    {
        this.keepSessionOnDestroy = 1;
        this.mainHandler.removeCallbacks(this.heartbeatRunnable);
        this.mainHandler.removeCallbacks(this.stopTimeChecker);
        this.stopCurrentRecording();
        this.stopForeground(1);
        this.stopSelf();
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "releaseForRetry: 已释放资源，保留会话等待下次心跳重试");
        return;
    }

    private void restartAsrEngine()
    {
        try {
            com.yunke.tingwuasr.sdk.TingwuListener v3_5;
            StringBuilder v2_2 = this.asrPhraseId;
        } catch (String v1_1) {
            com.google.android.datatransport.runtime.a.r(v1_1, new StringBuilder("ASR引擎重启失败: "), "ThirdPartyRecordingService");
            return;
        }
        if (v2_2 == null) {
            v3_5 = new com.yunke.tingwuasr.sdk.TingwuConfig();
        } else {
            v3_5 = new com.yunke.tingwuasr.sdk.TingwuConfig(v2_2);
        }
        StringBuilder v2_5 = com.yunke.tingwuasr.sdk.TingwuSdk.INSTANCE;
        v2_5.init(this, v3_5);
        if (this.asrListener == null) {
            this.asrListener = this.createAsrListener();
        }
        v2_5.setListener(this.asrListener);
        v2_5.start();
        StringBuilder v2_4 = new StringBuilder("ASR引擎重启完成, phraseId=");
        v2_4.append(this.asrPhraseId);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_4.toString());
        return;
    }

    public static void resumeIfNeeded(android.content.Context p8)
    {
        String v8_1 = p8.getApplicationContext();
        android.content.Intent v0_0 = com.yunke.RecordingSessionStore.get(v8_1);
        if (v0_0.isResumeEnabled()) {
            if (v0_0.getState() == 1) {
                long v1_2 = com.yunke.ThirdPartyRecordingService.sInstance;
                if (v1_2 != 0) {
                    long v1_3 = v1_2.segmentRecorder;
                    if ((v1_3 != 0) && ((v1_3.isRecording()) || (com.yunke.ThirdPartyRecordingService.sInstance.segmentRecorder.isPaused()))) {
                        return;
                    }
                }
                if (!com.yunke.ThirdPartyRecordingService.isCallActive(v8_1)) {
                    long v1_9 = v0_0.loadParams();
                    if (v1_9 != 0) {
                        if (System.currentTimeMillis() < v1_9.stopRecordTime) {
                            if (!v0_0.isLeaseExpired(300000)) {
                                if (v0_0.getRecoveryAttempts() < 3) {
                                    if (!com.yunke.ThirdPartyRecordingService.isAudioInputOccupied(v8_1)) {
                                        int v4_5 = v0_0.incrementRecoveryAttempts();
                                        StringBuilder v5_2 = new StringBuilder("resumeIfNeeded: 恢复录音 sessionId=");
                                        v5_2.append(v0_0.getSessionId());
                                        v5_2.append(", lastHeartbeat=");
                                        v5_2.append(v0_0.getLastHeartbeat());
                                        v5_2.append(", nextSeq=");
                                        v5_2.append(v0_0.peekNextSegmentSeq());
                                        v5_2.append(", attempt=");
                                        v5_2.append(v4_5);
                                        v5_2.append("/3");
                                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v5_2.toString());
                                        com.yunkelib.service.VoiceRecordActivity.tryStartHelperActivity(v8_1, 15000);
                                        android.content.Intent v0_5 = v1_9.toIntent(v8_1);
                                        v0_5.putExtra("from_recovery", 1);
                                        com.yunke.ThirdPartyRecordingService.postResumeStart(v8_1, v0_5, 800);
                                        return;
                                    } else {
                                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "resumeIfNeeded: 麦克风被其它应用占用，跳过本轮续录");
                                        return;
                                    }
                                } else {
                                    String v8_6 = new StringBuilder("resumeIfNeeded: 恢复次数已达上限(");
                                    v8_6.append(v0_0.getRecoveryAttempts());
                                    v8_6.append("/3)，放弃续录并释放音频焦点");
                                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v8_6.toString());
                                    v0_0.setState(2);
                                    v0_0.clearSession();
                                    v0_0.releaseInstanceLock();
                                    com.yunke.ThirdPartyRecordingService.releaseAudioFocusHelpers();
                                    return;
                                }
                            } else {
                                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "resumeIfNeeded: 会话租约过期，结算旧会话不续录");
                                v0_0.setState(2);
                                com.yunke.HeartBeatReceiver.recoverRecordingFiles(v8_1);
                                v0_0.clearSession();
                                return;
                            }
                        } else {
                            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "resumeIfNeeded: 已超过停止时间，结束会话");
                            v0_0.setState(2);
                            com.yunke.HeartBeatReceiver.recoverRecordingFiles(v8_1);
                            v0_0.clearSession();
                            return;
                        }
                    } else {
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "resumeIfNeeded: 持久化参数缺失，清理会话");
                        v0_0.clearSession();
                        return;
                    }
                } else {
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "resumeIfNeeded: 当前处于通话中，跳过本轮续录避免抢占麦克风");
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private void runAsrHealthCheck()
    {
        if ((this.asrEnabled) && (!this.released)) {
            String v0_9 = this.segmentRecorder;
            if ((v0_9 != null) && (v0_9.isRecording())) {
                String v2_1 = (android.os.SystemClock.elapsedRealtime() - this.lastAsrCallbackTime);
                if ((this.lastAsrCallbackTime <= 0) || (v2_1 >= 30000)) {
                    String v0_5 = new StringBuilder("ASR探活: ");
                    v0_5.append((v2_1 / 1000));
                    v0_5.append("秒内未收到任何SDK回调，判定引擎假死，重新启动ASR");
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_5.toString());
                    this.restartAsrEngine();
                    this.lastAsrCallbackTime = android.os.SystemClock.elapsedRealtime();
                    this.scheduleAsrHealthCheck();
                    return;
                } else {
                    String v0_10 = new StringBuilder("ASR探活: 引擎存活（");
                    v0_10.append(v2_1);
                    v0_10.append("ms 内有SDK回调）");
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_10.toString());
                    this.scheduleAsrHealthCheck();
                    return;
                }
            } else {
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "ASR探活: 录音未在运行，跳过本轮检查");
                this.scheduleAsrHealthCheck();
            }
        }
        return;
    }

    public static bridge synthetic String s(com.yunke.ThirdPartyRecordingService p0, com.yunke.tingwuasr.sdk.TranscriptResult p1)
    {
        return p0.toAsrJson(p1);
    }

    private void scheduleAsrHealthCheck()
    {
        this.mainHandler.removeCallbacks(this.asrHealthCheckRunnable);
        this.mainHandler.postDelayed(this.asrHealthCheckRunnable, 10000);
        return;
    }

    private void sendAsrCompleteBroadcast(String p6)
    {
        com.yunke.ThirdPartyRecordingProvider.publishEvent(this, "asr_complete", p6, 0, 0);
        String v2_5 = new android.content.Intent("com.immotors.assistancesales.action.ACTION_ASR_COMPLETE");
        v2_5.addFlags(268435456);
        if (p6 != null) {
            v2_5.putExtra("asr_last_task_id", p6);
        }
        String v3_1 = this.callerPackage;
        if (v3_1 == null) {
            v3_1 = "com.immotors.assistancesales";
        }
        v2_5.setPackage(v3_1);
        try {
            this.sendBroadcast(v2_5);
            String v2_2 = new StringBuilder("ASR完成广播已发送, lastStreamTaskId=");
            v2_2.append(p6);
            v2_2.append(", targetPackage=");
            String v6_2 = this.callerPackage;
        } catch (String v6_3) {
            com.google.android.datatransport.runtime.a.r(v6_3, new StringBuilder("发送ASR完成广播失败: "), "ThirdPartyRecordingService");
            return;
        }
        if (v6_2 == null) {
            v6_2 = "default";
        } else {
        }
        v2_2.append(v6_2);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_2.toString());
        return;
    }

    private void sendAsrErrorBroadcast(String p3, String p4)
    {
        com.yunke.ThirdPartyRecordingProvider.publishEvent(this, "asr_error", p3, p4, 0);
        String v0_4 = new android.content.Intent("com.immotors.assistancesales.action.ACTION_ASR_ERROR");
        v0_4.putExtra("asr_error_code", p3);
        v0_4.putExtra("asr_error_msg", p4);
        v0_4.setPackage("com.immotors.assistancesales");
        try {
            this.sendBroadcast(v0_4);
        } catch (Exception v3_2) {
            com.google.android.datatransport.runtime.a.r(v3_2, new StringBuilder("发送ASR错误广播失败: "), "ThirdPartyRecordingService");
        }
        return;
    }

    private void sendErrorBroadcast(int p5, String p6)
    {
        com.yunke.ThirdPartyRecordingProvider.publishEvent(this, "error", p6, 0, p5);
        StringBuilder v2_4 = new android.content.Intent("com.immotors.assistancesales.action.RECORDING_ERROR");
        v2_4.putExtra("error_code", p5);
        v2_4.putExtra("error_message", p6);
        try {
            this.sendBroadcast(v2_4);
            StringBuilder v2_1 = new StringBuilder("已发送错误广播: code=");
            v2_1.append(p5);
            v2_1.append(", msg=");
            v2_1.append(p6);
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_1.toString());
        } catch (Exception v5_3) {
            com.google.android.datatransport.runtime.a.r(v5_3, new StringBuilder("发送错误广播失败: "), "ThirdPartyRecordingService");
        }
        return;
    }

    private void sendStoppedBroadcast()
    {
        this.audioStreamManager.distributeRecordingStopped(this.extraData);
        int v5 = 0;
        com.yunke.ThirdPartyRecordingProvider.publishEvent(this, "stopped", this.extraData, 0, 0);
        StringBuilder v2_1 = new android.content.Intent("com.immotors.assistancesales.action.ACTION_RECORDING_STOPPED");
        v2_1.addFlags(268435456);
        String v3_2 = this.extraData;
        if (v3_2 != null) {
            v2_1.putExtra("extra_data", v3_2);
        }
        String v3_3 = this.callerPackage;
        if (v3_3 == null) {
            v3_3 = "com.immotors.assistancesales";
        }
        v2_1.setPackage(v3_3);
        try {
            this.sendBroadcast(v2_1);
            StringBuilder v2_4 = new StringBuilder("RECORDING_STOPPED广播已发送, hasExtraData=");
        } catch (String v1_2) {
            com.google.android.datatransport.runtime.a.r(v1_2, new StringBuilder("发送RECORDING_STOPPED广播失败: "), "ThirdPartyRecordingService");
            return;
        }
        if (this.extraData != null) {
            v5 = 1;
        }
        v2_4.append(v5);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_4.toString());
        return;
    }

    private void sendTextBroadcast(String p4)
    {
        com.yunke.ThirdPartyRecordingProvider.publishEvent(this, "asr_text", p4, 0, 0);
        StringBuilder v0_4 = new android.content.Intent("com.immotors.assistancesales.action.ACTION_TEXT_RECEIVED");
        v0_4.putExtra("asr_json", p4);
        v0_4.setPackage("com.immotors.assistancesales");
        try {
            this.sendBroadcast(v0_4);
        } catch (Exception v4_1) {
            com.google.android.datatransport.runtime.a.r(v4_1, new StringBuilder("发送文字广播失败: "), "ThirdPartyRecordingService");
        }
        return;
    }

    private void startAsrHealthCheck()
    {
        if (this.asrEnabled) {
            this.mainHandler.removeCallbacks(this.asrHealthCheckRunnable);
            String v0_4 = android.os.SystemClock.elapsedRealtime();
            if (this.lastAsrCallbackTime <= 0) {
                this.lastAsrCallbackTime = v0_4;
            }
            this.asrProbeStartTime = v0_4;
            this.mainHandler.postDelayed(this.asrHealthCheckRunnable, 10000);
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "ASR探活已启动: 每10秒检查一次，30秒无回调则重启引擎");
            return;
        } else {
            return;
        }
    }

    private void startPhoneStateListener()
    {
        if (this.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            com.yunke.ThirdPartyRecordingService$4 v0_9 = ((android.telephony.TelephonyManager) this.getSystemService("phone"));
            this.telephonyManager = v0_9;
            if (v0_9 != null) {
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "startPhoneStateListener: 通话状态监听已启动");
                com.yunke.ThirdPartyRecordingService$4 v0_3 = new com.yunke.ThirdPartyRecordingService$4(this);
                this.phoneStateListener = v0_3;
                this.telephonyManager.listen(v0_3, 32);
                return;
            } else {
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "startPhoneStateListener: TelephonyManager 为空，通话检测功能不可用");
                return;
            }
        } else {
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "startPhoneStateListener: 缺少 READ_PHONE_STATE 权限，通话检测功能不可用");
            return;
        }
    }

    private void startRecording()
    {
        com.yunkelib.third.recorderlib.segment.SegmentRecorder v0_1 = new StringBuilder("startRecording: 开始创建录音引擎 -> sampleRate=");
        v0_1.append(this.sampleRate);
        v0_1.append(", channels=");
        v0_1.append(this.channels);
        v0_1.append(", bitRate=");
        v0_1.append(this.bitRate);
        v0_1.append(", audioSource=");
        v0_1.append(this.audioSource);
        v0_1.append(", segmentDurationMs=");
        v0_1.append(this.segmentDurationMs);
        v0_1.append(", TEMP_DIR=");
        String v5 = com.yunke.ThirdPartyRecordingService.TEMP_DIR;
        v0_1.append(v5);
        v0_1.append(", fileSavePath=");
        v0_1.append(this.fileSavePath);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_1.toString());
        com.yunkelib.third.recorderlib.segment.SegmentRecorder v0_4 = new com.yunkelib.third.recorderlib.segment.SegmentRecorder(this.sampleRate, this.channels, this.bitRate, this.audioSource);
        this.segmentRecorder = v0_4;
        v0_4.setAudioStreamManager(this.audioStreamManager);
        this.segmentRecorder.setOnSegmentCompleteListener(new com.yunke.c(this));
        this.segmentRecorder.setOnRecorderErrorListener(new com.yunke.c(this));
        this.segmentRecorder.startRecording(this.segmentDurationMs, v5, this.fileSavePath, this.sessionId, this.currentSegmentIndex);
        return;
    }

    private void stopAndCleanup()
    {
        com.yunke.RecordingSessionStore.get(this).setState(2);
        this.stopCurrentRecording();
        this.sendStoppedBroadcast();
        if (!this.asrEnabled) {
            this.stopAsr();
            this.releaseAndStop();
        } else {
            this.stopAsr();
            this.mainHandler.postDelayed(new com.yunke.d(this, 2), 10000);
        }
        return;
    }

    private void stopAsr()
    {
        if (this.asrEnabled) {
            try {
                com.yunke.tingwuasr.sdk.TingwuSdk.INSTANCE.stop();
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "ASR引擎已停止，等待 onComplete 回调");
            } catch (Exception v1_3) {
                com.google.android.datatransport.runtime.a.r(v1_3, new StringBuilder("ASR停止失败: "), "ThirdPartyRecordingService");
            }
            return;
        } else {
            return;
        }
    }

    private boolean stopCurrentRecording()
    {
        int v0_2;
        if (this.segmentRecorder == null) {
            v0_2 = "null";
        } else {
            v0_2 = "存在";
        }
        int v0_1;
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "stopCurrentRecording: 当前录音引擎状态 -> segmentRecorder=".concat(v0_2));
        int v0_4 = this.segmentRecorder;
        if (v0_4 == 0) {
            v0_1 = 1;
        } else {
            v0_1 = v0_4.stopRecording();
            this.segmentRecorder = 0;
        }
        String v2_2 = new StringBuilder("stopCurrentRecording: 完成, finished=");
        v2_2.append(v0_1);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_2.toString());
        return v0_1;
    }

    private void stopPhoneStateListener()
    {
        String v0_0 = this.telephonyManager;
        if (v0_0 != null) {
            String v1_0 = this.phoneStateListener;
            if (v1_0 != null) {
                v0_0.listen(v1_0, 0);
                this.phoneStateListener = 0;
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "stopPhoneStateListener: 通话状态监听已停止");
            }
        }
        return;
    }

    private String toAsrJson(com.yunke.tingwuasr.sdk.TranscriptResult p5)
    {
        try {
            StringBuilder v0_1 = new org.json.JSONObject();
            v0_1.put("text", p5.getText());
            v0_1.put("speakerId", p5.getSpeakerId());
            v0_1.put("startTime", p5.getStartTime());
            v0_1.put("endTime", p5.getEndTime());
            v0_1.put("streamTaskId", p5.getStreamTaskId());
            String v5_1 = v0_1.toString();
            return v5_1;
        } catch (StringBuilder v0_2) {
            String v1_5 = new StringBuilder("ASR JSON构建失败: ");
            v1_5.append(v0_2.getMessage());
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v1_5.toString());
            StringBuilder v0_6 = new StringBuilder("{\"text\":\"");
            v0_6.append(v5_1.getText());
            v0_6.append("\"}");
            return v0_6.toString();
        }
    }

    public com.yunkelib.third.recorderlib.segment.AudioStreamManager getAudioStreamManager()
    {
        return this.audioStreamManager;
    }

    public String getExtraData()
    {
        return this.extraData;
    }

    public int getRecordingState()
    {
        int v0_0 = this.segmentRecorder;
        if (v0_0 != 0) {
            if (!v0_0.isRecording()) {
                if (!this.segmentRecorder.isPaused()) {
                    return 0;
                } else {
                    return 2;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return this.localBinder;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.ThirdPartyRecordingService.sInstance = this;
        this.fileManager = new com.yunkelib.third.recorderlib.segment.ClipFileManager(com.yunke.ThirdPartyRecordingService.TEMP_DIR);
        this.audioStreamManager = new com.yunkelib.third.recorderlib.segment.AudioStreamManager();
        this.createNotificationChannel();
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "Service onCreate");
        return;
    }

    public void onDestroy()
    {
        this.mainHandler.removeCallbacks(this.stopTimeChecker);
        this.mainHandler.removeCallbacks(this.heartbeatRunnable);
        this.mainHandler.removeCallbacks(this.startPipelineRunnable);
        this.stopPhoneStateListener();
        if (!this.keepSessionOnDestroy) {
            this.stopAndCleanup();
        } else {
            this.stopCurrentRecording();
            com.yunke.RecordingSessionStore.get(this).releaseInstanceLock();
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onDestroy: 保留会话状态等待重试");
        }
        com.yunke.ThirdPartyRecordingService.sInstance = 0;
        super.onDestroy();
        return;
    }

    public int onStartCommand(android.content.Intent p20, int p21, int p22)
    {
        if (p20 != null) {
            if (this.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                this.startForeground(1200, this.buildNotification());
                long v5_1 = com.yunke.RecordingSessionStore.get(this);
                int v7 = 0;
                boolean v6_2 = p20.getBooleanExtra("from_recovery", 0);
                this.recovering = v6_2;
                this.keepSessionOnDestroy = 0;
                StringBuilder v8_19 = com.yunke.RecordingSessionStore$SessionParams.fromIntent(p20);
                if ((!v6_2) && ((v5_1.getState() == 1) && (this.segmentRecorder != null))) {
                    if (!v8_19.sameSessionAs(v5_1.loadParams())) {
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onStartCommand: 启动参数变化，先停止旧会话");
                        if (this.stopCurrentRecording()) {
                            v5_1.clearSession();
                        } else {
                            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onStartCommand: 旧录音线程未结束，拒绝启动新会话以避免重复录音");
                            this.stopSelf();
                            return 2;
                        }
                    } else {
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onStartCommand: 重复的启动请求，已忽略（幂等）");
                        v5_1.updateHeartbeat();
                        return 2;
                    }
                }
                if (v5_1.acquireInstanceLock()) {
                    this.segmentDurationMs = p20.getLongExtra("record_duration", 0);
                    this.stopRecordTime = p20.getLongExtra("stop_record_time", 0);
                    this.fileSavePath = p20.getStringExtra("file_save_path");
                    this.sampleRate = p20.getIntExtra("sample_rate", 16000);
                    this.bitRate = p20.getIntExtra("bit_rate", 64000);
                    this.channels = p20.getIntExtra("channels", 1);
                    this.audioSource = p20.getIntExtra("audio_source", 1);
                    this.enableMessageAudioStream = p20.getBooleanExtra("enable_message_audio_stream", 0);
                    this.asrEnabled = p20.getBooleanExtra("enable_asr", 0);
                    this.released = 0;
                    this.asrPhraseId = p20.getStringExtra("asr_phrase_id");
                    this.notificationTitle = p20.getStringExtra("notification_title");
                    this.notificationText = p20.getStringExtra("notification_text");
                    this.callerPackage = p20.getStringExtra("caller_package");
                    this.extraData = p20.getStringExtra("extra_data");
                    this.broadcaster = new com.yunkelib.third.recorderlib.segment.ClipBroadcaster(this, this.callerPackage);
                    android.os.Handler v0_5 = new StringBuilder("onStartCommand: callerPackage=");
                    v0_5.append(this.callerPackage);
                    v0_5.append(", clipBroadcastTarget=");
                    StringBuilder v8_6 = this.callerPackage;
                    if (v8_6 == null) {
                        v8_6 = "default";
                    }
                    com.google.android.datatransport.runtime.a.w(v0_5, v8_6, "ThirdPartyRecordingService");
                    if (this.stopRecordTime <= System.currentTimeMillis()) {
                        this.stopRecordTime = this.getDefaultStopTime();
                        android.os.Handler v0_8 = new StringBuilder("stopRecordTime未传或已过期，使用默认值: ");
                        v0_8.append(this.stopRecordTime);
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_8.toString());
                    }
                    android.os.Handler v0_10 = this.fileSavePath;
                    if ((v0_10 == null) || (v0_10.isEmpty())) {
                        this.fileSavePath = com.google.android.datatransport.runtime.a.j(new StringBuilder(), "/recordings/");
                        com.google.android.datatransport.runtime.a.w(new StringBuilder("onStartCommand: file_save_path为空，使用默认路径: "), this.fileSavePath, "ThirdPartyRecordingService");
                    }
                    this.getSharedPreferences("recording_boot_recovery", 0).edit().putString("last_target_dir", this.fileSavePath).apply();
                    android.os.Handler v0_22 = new java.io.File(this.fileSavePath);
                    StringBuilder v8_14 = new StringBuilder("onStartCommand: file_save_path=");
                    v8_14.append(this.fileSavePath);
                    v8_14.append(", exists=");
                    v8_14.append(v0_22.exists());
                    v8_14.append(", isDirectory=");
                    v8_14.append(v0_22.isDirectory());
                    v8_14.append(", canWrite=");
                    v8_14.append(v0_22.canWrite());
                    v8_14.append(", canRead=");
                    v8_14.append(v0_22.canRead());
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v8_14.toString());
                    if (!v0_22.exists()) {
                        StringBuilder v8_17 = v0_22.mkdirs();
                        String v13_5 = new StringBuilder("onStartCommand: 目标目录不存在，尝试创建 -> ");
                        v13_5.append(v8_17);
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v13_5.toString());
                        if (v8_17 == null) {
                            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onStartCommand: 目标目录创建失败！请检查存储权限和路径有效性");
                        }
                    }
                    try {
                        String v13_7 = v0_22.getFreeSpace();
                        long v15_0 = v0_22.getUsableSpace();
                        android.os.Handler v0_24 = new StringBuilder("onStartCommand: 存储空间 -> freeSpace=");
                        long v17 = 1024;
                        v0_24.append(((v13_7 / 1024) / 1024));
                        v0_24.append("MB, usableSpace=");
                        v0_24.append(((v15_0 / v17) / v17));
                        v0_24.append("MB");
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_24.toString());
                    } catch (android.os.Handler v0_26) {
                        com.google.android.datatransport.runtime.a.r(v0_26, new StringBuilder("onStartCommand: 获取存储空间失败: "), "ThirdPartyRecordingService");
                    }
                    Runnable v2_5 = com.yunke.ThirdPartyRecordingService.TEMP_DIR;
                    android.os.Handler v0_28 = new java.io.File(v2_5);
                    StringBuilder v8_22 = new StringBuilder("onStartCommand: duration=");
                    v8_22.append(this.segmentDurationMs);
                    v8_22.append(", sampleRate=");
                    v8_22.append(this.sampleRate);
                    v8_22.append(", bitRate=");
                    v8_22.append(this.bitRate);
                    v8_22.append(", channels=");
                    v8_22.append(this.channels);
                    v8_22.append(", enableMessageAudioStream=");
                    v8_22.append(this.enableMessageAudioStream);
                    v8_22.append(", enableAsr=");
                    v8_22.append(this.asrEnabled);
                    v8_22.append("， 临时目录=");
                    v8_22.append(v2_5);
                    v8_22.append(", exists=");
                    v8_22.append(v0_28.exists());
                    v8_22.append(", canWrite=");
                    v8_22.append(v0_28.canWrite());
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v8_22.toString());
                    this.audioStreamManager.setMessageEnabled(this.enableMessageAudioStream);
                    if ((this.segmentRecorder == null) || (this.stopCurrentRecording())) {
                        if ((v6_2) && ((v5_1.getState() == 1) && (v5_1.getSessionId() != null))) {
                            v7 = 1;
                        }
                        if (v7 == 0) {
                            this.sessionId = v5_1.startSession(this.buildSessionParams());
                            this.currentSegmentIndex = v5_1.peekNextSegmentSeq();
                            com.google.android.datatransport.runtime.a.w(new StringBuilder("onStartCommand: 新会话 sessionId="), this.sessionId, "ThirdPartyRecordingService");
                        } else {
                            this.sessionId = v5_1.getSessionId();
                            this.currentSegmentIndex = v5_1.peekNextSegmentSeq();
                            android.os.Handler v0_44 = new StringBuilder("onStartCommand: 恢复会话 sessionId=");
                            v0_44.append(this.sessionId);
                            v0_44.append(", startSeq=");
                            v0_44.append(this.currentSegmentIndex);
                            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_44.toString());
                        }
                        if (v7 == 0) {
                            this.beginRecordingPipeline();
                        } else {
                            com.yunkelib.service.VoiceRecordActivity.tryStartHelperActivity(this.getApplicationContext(), 15000);
                            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onStartCommand: 恢复会话，等待辅助窗口就绪后再创建 AudioRecord");
                            this.mainHandler.postDelayed(this.startPipelineRunnable, 800);
                        }
                        return 2;
                    } else {
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onStartCommand: 旧录音线程未结束，拒绝启动新会话以避免重复录音");
                        this.stopSelf();
                        return 2;
                    }
                } else {
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onStartCommand: 未获取到录音实例锁，放弃本次启动");
                    this.stopSelf();
                    return 2;
                }
            } else {
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onStartCommand: 缺少录音权限，停止服务");
                this.stopSelf();
                return 2;
            }
        } else {
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "onStartCommand: intent为空，按持久化状态尝试恢复录音");
            com.yunke.ThirdPartyRecordingService.resumeIfNeeded(this);
            this.stopSelf();
            return 2;
        }
    }

    public int performInit()
    {
        if (this.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            if (android.media.AudioRecord.getMinBufferSize(16000, 16, 2) > 0) {
                int v0_2 = new java.io.File(com.yunke.ThirdPartyRecordingService.TEMP_DIR);
                if ((v0_2.exists()) || (v0_2.mkdirs())) {
                    if (v0_2.canWrite()) {
                        this.initialized = 1;
                        return 1;
                    } else {
                        return -3;
                    }
                } else {
                    return -3;
                }
            } else {
                return -2;
            }
        } else {
            return -1;
        }
    }

    public void registerMessenger(android.os.Messenger p2)
    {
        this.audioStreamManager.registerMessenger(p2);
        String v2_2 = new StringBuilder("registerMessenger: Messenger已注册, messageEnabled=");
        v2_2.append(this.enableMessageAudioStream);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v2_2.toString());
        return;
    }

    public void unregisterMessenger(android.os.Messenger p2)
    {
        this.audioStreamManager.unregisterMessenger(p2);
        return;
    }
}
