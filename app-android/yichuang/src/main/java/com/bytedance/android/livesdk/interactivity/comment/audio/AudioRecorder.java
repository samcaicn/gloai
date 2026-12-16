package com.bytedance.android.livesdk.interactivity.comment.audio;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: AudioRecorder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0006\u0010\u001a\u001a\u00020\u0019J\u0010\u0010\u001b\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u001c\u001a\u00020\u0019J\u0006\u0010\u001d\u001a\u00020\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioRecorder;", "", "()V", "TAG", "", "audioData", "", "audioFormat", "", "audioRecord", "Landroid/media/AudioRecord;", "audioSource", "bufferSizeInByte", "channel", "readRunnable", "Ljava/lang/Runnable;", "recordHandler", "Landroid/os/Handler;", "recordState", "recordThread", "Landroid/os/HandlerThread;", "recorderListener", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioRecorder$RecorderListener;", "sampleRate", "createAudio", "", "release", "setAudioRecorderListener", "startRecord", "stopRecord", "Companion", "RecorderListener", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudioRecorder {
    public static final a a = new a(null);
    private int g;
    private byte[] h;
    private AudioRecord i;
    private b j;
    private HandlerThread k;
    private Handler l;
    private volatile int m;
    private final String b = "AudioRecorder";
    private final int c = 1;
    private int d = 16000;
    private int e = 16;
    private final int f = 2;
    private final Runnable n = (Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, "com.byted.broadcast.lite");

    /* compiled from: AudioRecorder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioRecorder$RecorderListener;", "", "onPCMDataReceived", "", "pcmData", "", "readSize", "", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a(byte[] bArr, int i);
    }

    public AudioRecorder() {
        d();
        HandlerThread handlerThread = new HandlerThread("Audio_Recorder");
        handlerThread.start();
        this.l = new Handler(handlerThread.getLooper());
        this.k = handlerThread;
    }

    /* compiled from: AudioRecorder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioRecorder$Companion;", "", "()V", "AUDIO_STATE_INIT", "", "AUDIO_STATE_RECORDING", "AUDIO_STATE_UNAVAILABLE", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* compiled from: AudioRecorder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar;
            byte[] bArr = AudioRecorder.this.h;
            if (bArr != null) {
                while (AudioRecorder.this.m == 2) {
                    AudioRecord audioRecord = AudioRecorder.this.i;
                    int read = audioRecord != null ? audioRecord.read(bArr, 0, AudioRecorder.this.g) : -10086;
                    if (read == bArr.length && (bVar = AudioRecorder.this.j) != null) {
                        bVar.a(bArr, read);
                    }
                }
            }
        }
    }

    private final void d() {
        int minBufferSize = AudioRecord.getMinBufferSize(this.d, this.e, this.f);
        this.g = minBufferSize;
        if (minBufferSize > 0) {
            this.h = new byte[minBufferSize];
            this.i = new AudioRecord(this.c, this.d, this.e, this.f, this.g);
            this.m = 1;
            return;
        }
        this.m = 0;
    }

    public final void a(b bVar) {
        this.j = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public final void a() {
        try {
            AudioRecord audioRecord = this.i;
            if (audioRecord != null) {
                audioRecord.startRecording();
            }
            this.m = 2;
            Handler handler = this.l;
            if (handler != null) {
                handler.post(this.n);
            }
        } catch (IllegalStateException e) {
            LiveAudioLogger.a("a100.a100.a313", "Start Record Exception: " + e.getMessage());
        }
    }

    public final void b() {
        try {
            AudioRecord audioRecord = this.i;
            if (audioRecord != null) {
                audioRecord.stop();
            }
            this.m = 1;
        } catch (IllegalStateException e) {
            LiveAudioLogger.a("a100.a100.a313", "Stop Record Exception: " + e.getMessage());
        }
    }

    public final void c() {
        try {
            AudioRecord audioRecord = this.i;
            if (audioRecord != null) {
                audioRecord.release();
            }
        } catch (IllegalStateException e) {
            LiveAudioLogger.a("a100.a100.a313", "Release Record Exception: " + e.getMessage());
        }
    }
}
