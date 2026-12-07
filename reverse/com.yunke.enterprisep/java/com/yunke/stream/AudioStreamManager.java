package com.yunke.stream;
public class AudioStreamManager {
    private static final int BUFFER_CAPACITY = 65536;
    private static final long FLUSH_INTERVAL_MS = 100;
    private static final String TAG = "AudioStreamManager";
    private static final String TOPIC_AUDIO = "phone/voice/stream/%s/audio";
    private static final String TOPIC_CONTROL = "phone/voice/stream/%s/control";
    private final Object bufferLock;
    private volatile int cachedRecvChannels;
    private volatile int cachedRecvSampleRate;
    private volatile int cachedSendChannels;
    private volatile int cachedSendSampleRate;
    private String currentAudioType;
    private String currentCallId;
    private String currentPhoneNumber;
    private final String deviceId;
    private final Runnable flushRunnable;
    private final android.os.HandlerThread handlerThread;
    private volatile boolean isStreaming;
    private final com.yunke.stream.MqttPublishCallback mqttCallback;
    private byte[] recvFlushBuffer;
    private byte[] recvWriteBuffer;
    private int recvWritePosition;
    private volatile String sendBufferDirection;
    private byte[] sendFlushBuffer;
    private byte[] sendWriteBuffer;
    private int sendWritePosition;
    private final android.os.Handler streamHandler;

    public AudioStreamManager(com.yunke.stream.MqttPublishCallback p4, String p5)
    {
        this.bufferLock = new Object();
        this.isStreaming = 0;
        byte[] v2_2 = new byte[65536];
        this.sendWriteBuffer = v2_2;
        byte[] v2_3 = new byte[65536];
        this.sendFlushBuffer = v2_3;
        this.sendWritePosition = 0;
        this.sendBufferDirection = "send";
        byte[] v2_1 = new byte[65536];
        this.recvWriteBuffer = v2_1;
        byte[] v1_0 = new byte[65536];
        this.recvFlushBuffer = v1_0;
        this.recvWritePosition = 0;
        this.flushRunnable = new com.yunke.stream.AudioStreamManager$1(this);
        this.mqttCallback = p4;
        this.deviceId = p5;
        android.os.Looper v4_2 = new android.os.HandlerThread("AudioStreamThread");
        this.handlerThread = v4_2;
        v4_2.start();
        this.streamHandler = new android.os.Handler(v4_2.getLooper());
        return;
    }

    public static synthetic void a(com.yunke.stream.AudioStreamManager p0)
    {
        p0.lambda$release$2();
        return;
    }

    public static synthetic void b(com.yunke.stream.AudioStreamManager p0)
    {
        p0.lambda$sendStartControl$1();
        return;
    }

    public static synthetic void c(com.yunke.stream.AudioStreamManager p0, String p1, String p2)
    {
        p0.lambda$stopStream$0(p1, p2);
        return;
    }

    public static bridge synthetic String d(com.yunke.stream.AudioStreamManager p0)
    {
        return p0.currentPhoneNumber;
    }

    public static bridge synthetic boolean e(com.yunke.stream.AudioStreamManager p0)
    {
        return p0.isStreaming;
    }

    public static bridge synthetic android.os.Handler f(com.yunke.stream.AudioStreamManager p0)
    {
        return p0.streamHandler;
    }

    private void flushBuffer(String p2)
    {
        if (p2 != null) {
            this.flushChannel(1, p2);
            this.flushChannel(0, p2);
            return;
        } else {
            return;
        }
    }

    private void flushChannel(boolean p18, String p19)
    {
        Object[] v4_0;
        String v5_0;
        String v6;
        com.yunke.stream.MqttPublishCallback v3_0;
        if (!p18) {
            v3_0 = this.recvWritePosition;
            if (v3_0 != null) {
                Object[] v4_4 = this.recvFlushBuffer;
                this.recvFlushBuffer = this.recvWriteBuffer;
                this.recvWriteBuffer = v4_4;
                this.recvWritePosition = 0;
                v4_0 = this.cachedRecvSampleRate;
                v5_0 = this.cachedRecvChannels;
                v6 = "recv";
            } else {
                return;
            }
        } else {
            v3_0 = this.sendWritePosition;
            if (v3_0 != null) {
                Object[] v4_1 = this.sendFlushBuffer;
                this.sendFlushBuffer = this.sendWriteBuffer;
                this.sendWriteBuffer = v4_1;
                this.sendWritePosition = 0;
                v4_0 = this.cachedSendSampleRate;
                v5_0 = this.cachedSendChannels;
                v6 = this.sendBufferDirection;
            } else {
                return;
            }
        }
        String v2_0;
        if (!p18) {
            v2_0 = this.recvFlushBuffer;
        } else {
            v2_0 = this.sendFlushBuffer;
        }
        String v2_2 = com.yunke.stream.bean.AudioStreamMessage.create(this.deviceId, p19, v2_0, 0, v3_0, v4_0, v5_0, this.currentAudioType, v6, this.currentCallId);
        Object[] v4_3 = new Object[1];
        v4_3[0] = this.deviceId;
        this.mqttCallback.publish(String.format("phone/voice/stream/%s/audio", v4_3), v2_2.toJson());
        return;
    }

    public static bridge synthetic void g(com.yunke.stream.AudioStreamManager p0, String p1)
    {
        p0.flushBuffer(p1);
        return;
    }

    private synthetic void lambda$release$2()
    {
        this.handlerThread.quit();
        return;
    }

    private synthetic void lambda$sendStartControl$1()
    {
        this.publishControl(com.yunke.stream.bean.AudioControlMessage.createStart(this.deviceId, this.currentPhoneNumber, this.currentCallId));
        return;
    }

    private synthetic void lambda$stopStream$0(String p3, String p4)
    {
        this.flushBuffer(p3);
        if (p3 != 0) {
            this.publishControl(com.yunke.stream.bean.AudioControlMessage.createEnd(this.deviceId, p3, p4, this.currentCallId));
        }
        this.currentPhoneNumber = 0;
        this.currentAudioType = 0;
        this.currentCallId = 0;
        return;
    }

    private void publishControl(com.yunke.stream.bean.AudioControlMessage p4)
    {
        String v0_1 = new Object[1];
        v0_1[0] = this.deviceId;
        this.mqttCallback.publish(String.format("phone/voice/stream/%s/control", v0_1), p4.toJson());
        return;
    }

    private void startFlushTimer()
    {
        this.streamHandler.removeCallbacks(this.flushRunnable);
        this.streamHandler.postDelayed(this.flushRunnable, 100);
        return;
    }

    private void stopFlushTimer()
    {
        this.streamHandler.removeCallbacks(this.flushRunnable);
        return;
    }

    public void onAudioData(byte[] p6, int p7, int p8, int p9, String p10)
    {
        if ((this.isStreaming) && ((p6 != null) && (p7 > null))) {
            try {
                if (!"recv".equals(p10)) {
                    this.cachedSendSampleRate = p8;
                    this.cachedSendChannels = p9;
                    this.sendBufferDirection = p10;
                    byte[] v9_2 = Math.min(p7, (65536 - this.sendWritePosition));
                    if (v9_2 > null) {
                        System.arraycopy(p6, 0, this.sendWriteBuffer, this.sendWritePosition, v9_2);
                        this.sendWritePosition = (this.sendWritePosition + v9_2);
                    }
                    if (v9_2 < p7) {
                        String v6_4 = new StringBuilder("AudioStreamManager send buffer overflow, dropped ");
                        v6_4.append((p7 - v9_2));
                        v6_4.append(" bytes");
                        com.elvishew.xlog.XLog.w(v6_4.toString());
                    }
                } else {
                    this.cachedRecvSampleRate = p8;
                    this.cachedRecvChannels = p9;
                    try {
                        int v8_2 = Math.min(p7, (65536 - this.recvWritePosition));
                    } catch (String v6_11) {
                        throw v6_11;
                    }
                    if (v8_2 > 0) {
                        System.arraycopy(p6, 0, this.recvWriteBuffer, this.recvWritePosition, v8_2);
                        this.recvWritePosition = (this.recvWritePosition + v8_2);
                    }
                    if (v8_2 < p7) {
                        String v6_9 = new StringBuilder("AudioStreamManager recv buffer overflow, dropped ");
                        v6_9.append((p7 - v8_2));
                        v6_9.append(" bytes");
                        com.elvishew.xlog.XLog.w(v6_9.toString());
                    }
                }
            } catch (String v6_12) {
                throw v6_12;
            }
            return;
        } else {
            return;
        }
    }

    public void onMixedAudioData(byte[] p7, int p8, int p9, int p10)
    {
        this.onAudioData(p7, p8, p9, p10, "mixed");
        return;
    }

    public void release()
    {
        com.elvishew.xlog.XLog.d("AudioStreamManager release");
        this.stopFlushTimer();
        this.isStreaming = 0;
        this.currentPhoneNumber = 0;
        this.currentAudioType = 0;
        this.streamHandler.post(new com.yunke.stream.a(this, 0));
        return;
    }

    public void sendStartControl()
    {
        android.os.Handler v0_1 = new StringBuilder("AudioStreamManager sendStartControl phoneNumber=");
        v0_1.append(this.currentPhoneNumber);
        com.elvishew.xlog.XLog.d(v0_1.toString());
        this.streamHandler.post(new com.yunke.stream.a(this, 1));
        return;
    }

    public void startStream(String p2, String p3)
    {
        this.startStream(p2, p3, 0);
        return;
    }

    public void startStream(String p4, String p5, String p6)
    {
        this.currentPhoneNumber = p4;
        this.currentAudioType = p5;
        this.currentCallId = p6;
        this.sendWritePosition = 0;
        this.recvWritePosition = 0;
        this.isStreaming = 1;
        this.startFlushTimer();
        Throwable v4_1 = androidx.constraintlayout.core.motion.utils.a.u("AudioStreamManager startStream phoneNumber=", p4, " audioType=", p5, " callId=");
        v4_1.append(p6);
        com.elvishew.xlog.XLog.d(v4_1.toString());
        return;
    }

    public void stopStream(String p5)
    {
        String v0_3 = g.w("AudioStreamManager stopStream reason=", p5, " phoneNumber=");
        v0_3.append(this.currentPhoneNumber);
        com.elvishew.xlog.XLog.d(v0_3.toString());
        this.stopFlushTimer();
        this.isStreaming = 0;
        this.streamHandler.post(new androidx.camera.core.processing.a(this, 16, this.currentPhoneNumber, p5));
        return;
    }
}
