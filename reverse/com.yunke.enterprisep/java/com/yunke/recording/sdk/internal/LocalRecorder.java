package com.yunke.recording.sdk.internal;
public class LocalRecorder {
    private com.yunke.recording.sdk.OnAudioDataListener audioListener;
    private com.yunke.recording.sdk.RecordingCallback callback;
    private final android.os.Handler mainHandler;
    private Object segmentRecorder;
    private Runnable stopTimeRunnable;

    public LocalRecorder()
    {
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic void a(com.yunke.recording.sdk.internal.LocalRecorder p0)
    {
        p0.lambda$startRecording$2();
        return;
    }

    public static synthetic void b(com.yunke.recording.sdk.internal.LocalRecorder p0, java.io.File p1, long p2, long p4)
    {
        p0.lambda$startRecording$0(p1, p2, p4);
        return;
    }

    public static synthetic void c(com.yunke.recording.sdk.RecordingCallback p0)
    {
        com.yunke.recording.sdk.internal.LocalRecorder.lambda$pauseRecording$5(p0);
        return;
    }

    public static synthetic Object d(com.yunke.recording.sdk.internal.LocalRecorder p0, com.yunke.recording.sdk.RecordingCallback p1, Object p2, reflect.Method p3, Object[] p4)
    {
        return p0.lambda$startRecording$1(p1, p2, p3, p4);
    }

    private void dispatchSegmentComplete(String p18, String p19, long p20, long p22, long p24, int p26, String p27)
    {
        String v2_1 = this.callback;
        if (v2_1 != null) {
            String v3_0 = androidx.constraintlayout.core.motion.utils.a.u("source=", p18, ", file=", p19, ", index=");
            v3_0.append(p26);
            v3_0.append(", duration=");
            v3_0.append(p24);
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("onSegmentComplete", "分段回调调用前", v3_0.toString());
            try {
                v2_1.onSegmentComplete(p19, p20, p22, p24, p26, p27);
                String v3_4 = new StringBuilder("source=");
                v3_4.append(p18);
                v3_4.append(", file=");
                v3_4.append(p19);
                v3_4.append(", index=");
                v3_4.append(p26);
                String v3_5 = "onSegmentComplete";
                try {
                    com.yunke.recording.sdk.internal.RecordingFileLogger.info("onSegmentComplete", "分段回调调用后", v3_4.toString());
                    return;
                } catch (RuntimeException v0_2) {
                    com.yunke.recording.sdk.internal.RecordingFileLogger.error(v3_5, "分段回调异常", g.l("source=", p18, ", file=", p19), v0_2);
                    throw v0_2;
                }
            } catch (RuntimeException v0_2) {
                v3_5 = "onSegmentComplete";
            }
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("onSegmentComplete", "分段回调调用后", v3_4.toString());
            return;
        } else {
            RuntimeException v0_4 = new StringBuilder("source=");
            v0_4.append(p18);
            v0_4.append(", reason=callback-null");
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("onSegmentComplete", "分段回调丢弃", v0_4.toString());
            return;
        }
    }

    public static synthetic void e(com.yunke.recording.sdk.RecordingCallback p0)
    {
        com.yunke.recording.sdk.internal.LocalRecorder.lambda$resumeRecording$6(p0);
        return;
    }

    public static synthetic void f(com.yunke.recording.sdk.RecordingCallback p0)
    {
        com.yunke.recording.sdk.internal.LocalRecorder.lambda$stopRecording$4(p0);
        return;
    }

    public static synthetic void g(com.yunke.recording.sdk.RecordingCallback p0)
    {
        com.yunke.recording.sdk.internal.LocalRecorder.lambda$startRecording$3(p0);
        return;
    }

    public static boolean isAvailable()
    {
        return 1;
    }

    private static synthetic void lambda$pauseRecording$5(com.yunke.recording.sdk.RecordingCallback p1)
    {
        p1.onStateChanged(2);
        return;
    }

    private static synthetic void lambda$resumeRecording$6(com.yunke.recording.sdk.RecordingCallback p1)
    {
        p1.onStateChanged(1);
        return;
    }

    private synthetic void lambda$startRecording$0(java.io.File p12, long p13, long p15)
    {
        this.dispatchSegmentComplete("local", p12.getAbsolutePath(), p13, p15, (p15 - p13), 0, 0);
        return;
    }

    private synthetic Object lambda$startRecording$1(com.yunke.recording.sdk.RecordingCallback p16, Object p17, reflect.Method p18, Object[] p19)
    {
        if (("onSegmentComplete".equals(p18.getName())) && (p19 != null)) {
            if (p19.length >= 3) {
                com.yunke.recording.sdk.internal.LocalRecorder v1_1 = p19[0];
                if ((v1_1 instanceof java.io.File)) {
                    long v4_3 = p19[1];
                    if (((v4_3 instanceof Long)) && ((p19[2] instanceof Long))) {
                        com.yunke.recording.sdk.internal.LocalRecorder v1_8;
                        java.io.File v9_1 = ((java.io.File) v1_1);
                        long v11 = ((Long) v4_3).longValue();
                        long v13 = ((Long) p19[2]).longValue();
                        android.os.Handler v0_6 = new StringBuilder("file=");
                        v0_6.append(v9_1.getName());
                        v0_6.append(", duration=");
                        v0_6.append((v13 - v11));
                        v0_6.append(", callback=");
                        if (p16 == null) {
                            v1_8 = "null";
                        } else {
                            v1_8 = "non-null";
                        }
                        v0_6.append(v1_8);
                        com.yunke.recording.sdk.internal.RecordingFileLogger.info("onSegmentComplete", "本地底层分段回调", v0_6.toString());
                        if (p16 == null) {
                            return 0;
                        } else {
                            android.os.Handler v0_8 = this.mainHandler;
                            com.google.android.exoplayer2.audio.d v2_1 = new com.google.android.exoplayer2.audio.d;
                            v2_1(this, v9_1, 2, v11, v13);
                            v0_8.post(v2_1);
                            return 0;
                        }
                    }
                }
            }
            long v4_5 = new StringBuilder("argCount=");
            v4_5.append(p19.length);
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("onSegmentComplete", "本地底层分段回调参数异常", v4_5.toString(), 0);
        }
        return 0;
    }

    private synthetic void lambda$startRecording$2()
    {
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("stopRecording", "本地录音到期", "自动停止");
        this.stopRecording();
        return;
    }

    private static synthetic void lambda$startRecording$3(com.yunke.recording.sdk.RecordingCallback p1)
    {
        p1.onStateChanged(1);
        return;
    }

    private static synthetic void lambda$stopRecording$4(com.yunke.recording.sdk.RecordingCallback p1)
    {
        p1.onStateChanged(0);
        return;
    }

    public int getState()
    {
        int v0_0 = this.segmentRecorder;
        if (v0_0 != 0) {
            try {
                Object[] v3_3 = new Class[0];
                int v0_11 = v0_0.getClass().getMethod("isRecording", v3_3);
                Object[] v4_0 = new Class[0];
                reflect.Method vtmp4 = this.segmentRecorder.getClass().getMethod("isPaused", v4_0);
                Object[] v4_1 = new Object[0];
            } catch (Exception) {
                return 0;
            }
            if (!((Boolean) v0_11.invoke(this.segmentRecorder, v4_1)).booleanValue()) {
                Object[] v3_2 = new Object[0];
                if (!((Boolean) vtmp4.invoke(this.segmentRecorder, v3_2)).booleanValue()) {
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

    public int init()
    {
        try {
            Class.forName("android.media.AudioRecord");
            return 1;
        } catch (Exception) {
            return -2;
        }
    }

    public void pauseRecording()
    {
        Exception v1_0 = this.segmentRecorder;
        if (v1_0 != null) {
            try {
                com.yunke.recording.sdk.internal.a v3_3 = new Class[0];
                android.os.Handler v2_0 = new Object[0];
                v1_0.getClass().getMethod("pauseRecording", v3_3).invoke(this.segmentRecorder, v2_0);
                Exception v1_1 = this.callback;
            } catch (Exception v1_2) {
                com.yunke.recording.sdk.internal.RecordingFileLogger.error("pauseRecording", "本地暂停失败", v1_2.getMessage(), v1_2);
            }
            if (v1_1 != null) {
                this.mainHandler.post(new com.yunke.recording.sdk.internal.a(v1_1, 1));
            }
        }
        return;
    }

    public void release()
    {
        String v0_0 = this.stopTimeRunnable;
        if (v0_0 != null) {
            this.mainHandler.removeCallbacks(v0_0);
            this.stopTimeRunnable = 0;
        }
        this.stopRecording();
        this.segmentRecorder = 0;
        this.callback = 0;
        this.audioListener = 0;
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("release", "本地模式释放", "done");
        return;
    }

    public void resumeRecording()
    {
        Exception v1_0 = this.segmentRecorder;
        if (v1_0 != null) {
            try {
                android.os.Handler v3_2 = new Class[0];
                com.yunke.recording.sdk.internal.a v4_0 = new Object[0];
                v1_0.getClass().getMethod("resumeRecording", v3_2).invoke(this.segmentRecorder, v4_0);
                Exception v1_1 = this.callback;
            } catch (Exception v1_2) {
                com.yunke.recording.sdk.internal.RecordingFileLogger.error("resumeRecording", "本地恢复失败", v1_2.getMessage(), v1_2);
            }
            if (v1_1 != null) {
                this.mainHandler.post(new com.yunke.recording.sdk.internal.a(v1_1, 0));
            }
        }
        return;
    }

    public void setAudioStreamListener(com.yunke.recording.sdk.OnAudioDataListener p1)
    {
        this.audioListener = p1;
        return;
    }

    public void startRecording(com.yunke.recording.sdk.RecordConfig p17, com.yunke.recording.sdk.RecordingCallback p18)
    {
        this.callback = p18;
        android.os.Handler v0_0 = new StringBuilder("segmentDuration=");
        v0_0.append(p17.getSegmentDuration());
        v0_0.append(", savePath=");
        v0_0.append(p17.getSavePath());
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("startRecording", "本地模式开始", v0_0.toString());
        try {
            String v10_3 = new Class[4];
            String v11_3 = Integer.TYPE;
            v10_3[0] = v11_3;
            v10_3[1] = v11_3;
            v10_3[2] = v11_3;
            v10_3[3] = v11_3;
            String v10_4 = com.yunkelib.third.recorderlib.segment.SegmentRecorder.getConstructor(v10_3);
            android.os.Handler v0_16 = new Object[4];
            v0_16[0] = Integer.valueOf(p17.getSampleRate());
            v0_16[1] = Integer.valueOf(p17.getChannels());
            v0_16[2] = Integer.valueOf(p17.getBitRate());
            v0_16[3] = Integer.valueOf(p17.getAudioSource());
            this.segmentRecorder = v10_4.newInstance(v0_16);
            String v10_5 = new Class[0];
            String v11_12 = new Object[0];
            String v10_7 = com.yunkelib.third.recorderlib.segment.AudioStreamManager.getConstructor(v10_5).newInstance(v11_12);
            com.yunke.recording.sdk.OnAudioDataListener v14_1 = new Class[1];
            v14_1[0] = com.yunkelib.third.recorderlib.segment.AudioStreamManager;
            String v11_14 = com.yunkelib.third.recorderlib.segment.SegmentRecorder.getMethod("setAudioStreamManager", v14_1);
            com.yunke.recording.sdk.OnAudioDataListener v14_2 = this.segmentRecorder;
            Object[] v15_1 = new Object[1];
            v15_1[0] = v10_7;
            v11_14.invoke(v14_2, v15_1);
        } catch (android.os.Handler v0_10) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.error("startRecording", "本地模式启动失败", v0_10.getMessage(), v0_10);
            if (p18 == null) {
                return;
            } else {
                com.yunke.recording.sdk.internal.a v3_8 = new StringBuilder("反射调用失败: ");
                v3_8.append(v0_10.getMessage());
                p18.onError(-2, v3_8.toString());
                return;
            }
        }
        if ((p17.isMessageAudioStreamEnabled()) && (this.audioListener != null)) {
            try {
                String v11_17 = new Class[1];
                v11_17[0] = com.yunke.recording.sdk.OnAudioDataListener;
                android.os.Handler v0_20 = com.yunkelib.third.recorderlib.segment.AudioStreamManager.getMethod("setLocalCallback", v11_17);
                String v11_18 = new Object[1];
                v11_18[0] = this.audioListener;
                v0_20.invoke(v10_7, v11_18);
            } catch (android.os.Handler v0_21) {
                com.yunke.recording.sdk.internal.RecordingFileLogger.error("setLocalCallback", "本地音频流监听失败", v0_21.getMessage(), v0_21);
            }
        }
        android.os.Handler v5_10 = com.yunkelib.third.recorderlib.segment.SegmentRecorder$OnSegmentCompleteListener.getClassLoader();
        String v10_0 = new Class[1];
        v10_0[0] = com.yunkelib.third.recorderlib.segment.SegmentRecorder$OnSegmentCompleteListener;
        android.os.Handler v5_0 = reflect.Proxy.newProxyInstance(v5_10, v10_0, new com.yunke.recording.sdk.internal.b(this, p18));
        String v10_1 = new Class[1];
        v10_1[0] = com.yunkelib.third.recorderlib.segment.SegmentRecorder$OnSegmentCompleteListener;
        android.os.Handler v0_1 = com.yunkelib.third.recorderlib.segment.SegmentRecorder.getMethod("setOnSegmentCompleteListener", v10_1);
        String v10_2 = this.segmentRecorder;
        String v11_2 = new Object[1];
        v11_2[0] = v5_0;
        v0_1.invoke(v10_2, v11_2);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("setOnSegmentCompleteListener", "本地分段监听注册成功", "listener=".concat(v5_0.getClass().getName()));
        android.os.Handler v0_3 = new Class[3];
        v0_3[0] = Long.TYPE;
        v0_3[1] = String;
        v0_3[2] = String;
        android.os.Handler v0_4 = com.yunkelib.third.recorderlib.segment.SegmentRecorder.getMethod("startRecording", v0_3);
        com.yunke.recording.sdk.internal.a v3_0 = p17.getSavePath();
        if ((v3_0 == null) || (v3_0.isEmpty())) {
            com.yunke.recording.sdk.internal.a v3_2 = new StringBuilder();
            v3_2.append(android.os.Environment.getExternalStorageDirectory());
            v3_2.append("/VoiceLiveRecordings/third_party/");
            v3_0 = v3_2.toString();
        }
        int v4_6 = this.segmentRecorder;
        android.os.Handler v5_5 = new Object[3];
        v5_5[0] = Long.valueOf(p17.getSegmentDuration());
        v5_5[1] = v3_0;
        v5_5[2] = v3_0;
        v0_4.invoke(v4_6, v5_5);
        int v4_8 = new StringBuilder("savePath=");
        v4_8.append(v3_0);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("startRecording", "本地底层录音启动成功", v4_8.toString());
        com.yunke.recording.sdk.internal.a v3_4 = p17.getEffectiveStopTime();
        if (v3_4 > 0) {
            com.yunke.recording.sdk.internal.a v3_5 = (v3_4 - System.currentTimeMillis());
            if (v3_5 > 0) {
                android.os.Handler v0_9 = new androidx.activity.a(this, 17);
                this.stopTimeRunnable = v0_9;
                this.mainHandler.postDelayed(v0_9, v3_5);
            }
        }
        if (p18 == null) {
            return;
        } else {
            this.mainHandler.post(new com.yunke.recording.sdk.internal.a(p18, 2));
            return;
        }
    }

    public void stopRecording()
    {
        android.os.Handler v1_0 = this.stopTimeRunnable;
        if (v1_0 != null) {
            this.mainHandler.removeCallbacks(v1_0);
            this.stopTimeRunnable = 0;
        }
        if (this.segmentRecorder != null) {
            try {
                com.yunke.recording.sdk.internal.RecordingFileLogger.info("stopRecording", "本地底层停止调用", "before invoke");
                String v4_0 = new Class[0];
                int v3_2 = new Object[0];
                this.segmentRecorder.getClass().getMethod("stopRecording", v4_0).invoke(this.segmentRecorder, v3_2);
                com.yunke.recording.sdk.internal.RecordingFileLogger.info("stopRecording", "本地底层停止成功", "after invoke");
            } catch (android.os.Handler v1_5) {
                com.yunke.recording.sdk.internal.RecordingFileLogger.error("stopRecording", "本地底层停止失败", v1_5.getMessage(), v1_5);
            }
            this.segmentRecorder = 0;
        }
        com.yunke.recording.sdk.RecordingCallback v0_1 = this.callback;
        if (v0_1 != null) {
            this.mainHandler.post(new com.yunke.recording.sdk.internal.a(v0_1, 3));
        }
        return;
    }
}
