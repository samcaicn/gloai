package com.ss.avframework.engine;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import com.ss.ttm.player.MediaFormat;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import org.chromium.wschannel.WsClientConstants;
import org.json.JSONException;
import org.json.JSONObject;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AudioDeviceModule extends NativeObject {
    private static String a = "";

    /* renamed from: e, reason: collision with root package name */
    private static AudioManager f508e;
    private final TEBundle b;
    private boolean c;

    /* renamed from: d, reason: collision with root package name */
    private c f509d;

    /* renamed from: f, reason: collision with root package name */
    private Context f510f;

    /* renamed from: g, reason: collision with root package name */
    private Handler f511g;
    private AudioMixer i;
    private WeakReference<AudioCapturer> j;
    private WeakReference<AudioCapturer.a> k;
    private boolean l;
    private a m;
    private boolean n;
    private boolean o;
    private float p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private com.ss.avframework.capture.audio.c w;
    private List<Object> x;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface Observer {
        void a(int i, int i2, long j);
    }

    private native void nativeAddAudioSink(int i, AudioSink audioSink);

    private native void nativeClearLogState();

    private native long nativeCreate(AudioPlayer audioPlayer, AudioCapturer audioCapturer, Context context, IntBuffer intBuffer, int i);

    private native long nativeCreateRenderSink(int i);

    private native void nativeDisableLocalAudioStream(boolean z);

    private native void nativeEnableBuiltInAEC(boolean z);

    private native void nativeEnableBuiltInAGC(boolean z);

    private native void nativeEnableBuiltInNS(boolean z);

    private native void nativeEnableEchoMode(boolean z);

    private native void nativeEnableOuterFarend(boolean z);

    @Deprecated
    private native float nativeGetMicVolumedB();

    private native double nativeGetOption(int i);

    private native TEBundle nativeGetParameter();

    private native long nativeGetRenderMixer();

    private native String nativeGetReportStats();

    private native boolean nativeIsDisableLocalAudioStream();

    private native boolean nativeIsEchoMode();

    private native boolean nativeIsEnableBuiltInAEC();

    private native boolean nativeIsEnableBuiltInAGC();

    private native boolean nativeIsEnableBuiltInNS();

    private native boolean nativeIsExternalRecording();

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeIsMicMute();

    private native boolean nativeIsPlayer();

    private native boolean nativeIsRecoding();

    private native boolean nativeIsResumeStatus();

    private native boolean nativeIsSeperateRecordingCallback();

    private native boolean nativeIsVoIPMode();

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeMicVolume(float f2, boolean z);

    private native void nativePushOuterAudioFarend(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

    private native void nativeRegisterObserver(Observer observer);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeRelease();

    private native void nativeRemoveAudioSink(int i, AudioSink audioSink);

    private static native long nativeRenderDelayMs(long j);

    private static native void nativeRenderSinkData(long j, Buffer buffer, int i, int i2, int i3, long j2);

    private static native void nativeRenderSinkEnableAgc(long j, boolean z, boolean z2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native double nativeRenderSinkGetOption(long j, int i);

    private static native long nativeRenderSinkGetQuirks(long j);

    private static native boolean nativeRenderSinkIsMute(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeRenderSinkOpenForceMediaMode(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeRenderSinkRelease(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeRenderSinkSetMute(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeRenderSinkSetQuirks(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeRenderSinkSetVolume(long j, float f2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeRenderSinkTrackId(long j);

    private static native boolean nativeRenderSinkisEnableAgc(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeResetRecordingPlayer(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeResumeStatus(boolean z);

    private static native void nativeSetAudioLoudNormParam(long j, float f2);

    private native void nativeSetAudioProcessor(AudioProcessor audioProcessor);

    private native void nativeSetAudioQuantizeGapPeriod(long j);

    private native void nativeSetAudioScenario(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeSetAudioTrack(long j, AudioTrack audioTrack);

    private native void nativeSetExternalRecording(boolean z);

    private native void nativeSetParameter(TEBundle tEBundle);

    private native void nativeSetRecordingCallback(AudioSink audioSink);

    private native void nativeSetTuningName(Object obj);

    private native void nativeSetTuningType(int i, Object obj);

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeStartPlayer();

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeStartRecording();

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeStopPlayer();

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeStopRecording();

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSwitchToVoIP(boolean z);

    private native void nativeUpdateOriginTrackIndex(int i);

    private native void nativesetHeadSetStat(boolean z);

    public native void nativeInitEarMonitor();

    public native boolean nativeIsSupportHardwareEarMonitor();

    public void a(boolean z) {
        this.c = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        Handler handler = this.f511g;
        if (handler != null ? handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.1
            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.A();
            }
        }) : false) {
            return;
        }
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        AudioManager audioManager = f508e;
        if (audioManager == null) {
            return;
        }
        boolean z = this.u;
        boolean z2 = this.s;
        boolean z3 = this.t;
        AVLog.f("AudioDeviceModule", "onAudioRouteChanged voip " + z + " bluetooth " + z2 + " headset " + z3);
        if (!z) {
            c(audioManager);
            return;
        }
        if (z3) {
            a(audioManager);
        } else if (z2) {
            b(audioManager);
        } else {
            c(audioManager);
        }
    }

    private void a(AudioManager audioManager) {
        try {
            audioManager.stopBluetoothSco();
        } catch (Throwable unused) {
        }
        try {
            audioManager.setBluetoothScoOn(false);
        } catch (Throwable unused2) {
        }
        d(false);
    }

    private void b(AudioManager audioManager) {
        try {
            audioManager.startBluetoothSco();
        } catch (Throwable unused) {
        }
        try {
            audioManager.setBluetoothScoOn(true);
        } catch (Throwable unused2) {
        }
        d(false);
    }

    private void c(AudioManager audioManager) {
        try {
            audioManager.stopBluetoothSco();
        } catch (Throwable unused) {
        }
        try {
            audioManager.setBluetoothScoOn(false);
        } catch (Throwable unused2) {
        }
        d(true);
    }

    public void b(boolean z) {
        this.v = z;
        if (z) {
            n(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class a extends PluginBroadcastReceiver {
        private a() {
        }

        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            AVLog.f("AudioDeviceModule", "action:" + action);
            if (action.equals("android.intent.action.HEADSET_PLUG")) {
                int intExtra = intent.getIntExtra(WsClientConstants.KEY_CONNECTION_STATE, 0);
                if (intExtra == 0) {
                    AudioDeviceModule.this.t = false;
                    AudioDeviceModule.this.k(false);
                } else if (intExtra == 1) {
                    AudioDeviceModule.this.t = true;
                    AudioDeviceModule.this.k(true);
                }
            } else if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                AudioDeviceModule.this.b(intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0));
                AudioDeviceModule audioDeviceModule = AudioDeviceModule.this;
                audioDeviceModule.l(audioDeviceModule.s);
            } else {
                "android.media.AUDIO_BECOMING_NOISY".equals(action);
            }
            AudioDeviceModule.this.z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        AVLog.f("AudioDeviceModule", "updateBluetoothIndication:" + i);
        if (i == 2) {
            this.s = true;
        } else {
            this.s = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class c extends NativeObject implements Observer {
        final /* synthetic */ AudioDeviceModule a;
        private Observer b;

        public c(AudioDeviceModule audioDeviceModule, Observer observer) {
            Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
            this.a = audioDeviceModule;
            this.b = observer2;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.Observer
        public void a(int i, final int i2, long j) {
            AVLog.b("AudioDeviceModule", "AudioDeviceModule.java onADMInfo " + i + " " + i2 + " " + j);
            Observer observer = this.b;
            if (observer != null) {
                observer.a(i, i2, j);
            }
            if (i != 8) {
                if (i != 9 || this.a.f511g == null) {
                    return;
                }
                this.a.f511g.postDelayed(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.c.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.a.nativeResetRecordingPlayer(i2);
                    }
                }, 200L);
                return;
            }
            int g2 = AudioDeviceModule.g();
            if (g2 == 3 || g2 == 2) {
                this.a.u = true;
            } else {
                this.a.u = false;
            }
            this.a.z();
        }

        @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
        public synchronized void a() {
            this.b = null;
            super.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(final boolean z) {
        this.n = z;
        if (!this.c) {
            n(!z);
        }
        AVLog.f("AudioDeviceModule", "Heat set status " + this.n + " enable aec on headset mode " + this.c);
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.7
            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.m(z);
                if (z) {
                    if (AudioDeviceModule.this.o) {
                        AudioDeviceModule.this.nativeSwitchToVoIP(false);
                    }
                } else {
                    if (!AudioDeviceModule.this.o || AudioDeviceModule.this.c()) {
                        return;
                    }
                    AudioDeviceModule.this.nativeSwitchToVoIP(true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final boolean z) {
        if (!this.c) {
            n(!z);
        }
        AVLog.f("AudioDeviceModule", "Bluetooth status " + z + " enable aec on bluetooth mode " + this.c);
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.8
            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.m(z);
                if (z) {
                    if (AudioDeviceModule.this.o) {
                        AudioDeviceModule.this.nativeSwitchToVoIP(false);
                    }
                } else {
                    if (!AudioDeviceModule.this.o || AudioDeviceModule.this.b()) {
                        return;
                    }
                    AudioDeviceModule.this.nativeSwitchToVoIP(true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(boolean z) {
        k();
        if (this.v && z) {
            n(false);
        }
        nativesetHeadSetStat(z);
    }

    public boolean b() {
        return this.n;
    }

    public boolean c() {
        return this.s;
    }

    public void a(final float f2) {
        AudioCapturer audioCapturer = (AudioCapturer) ZeusTransformUtils.preCheckCast(this.j.get(), AudioCapturer.class, "com.byted.broadcast.lite");
        if (audioCapturer != null && !audioCapturer.g()) {
            audioCapturer.a(f2);
            return;
        }
        this.p = f2;
        Handler handler = this.f511g;
        if (handler != null && handler.getLooper().getThread() != Thread.currentThread()) {
            this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.9
                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule audioDeviceModule = AudioDeviceModule.this;
                    audioDeviceModule.nativeMicVolume(f2, audioDeviceModule.nativeIsMicMute());
                }
            });
        } else {
            nativeMicVolume(f2, nativeIsMicMute());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class AudioRenderSink extends AudioSink {
        private final Handler a;
        private volatile boolean b = false;

        public AudioRenderSink(long j, Handler handler) {
            a_(j);
            this.a = handler;
        }

        public void a(final float f2) {
            Handler handler = this.a;
            if (handler == null) {
                AudioDeviceModule.nativeRenderSinkSetVolume(this.h, f2);
            } else {
                handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AudioDeviceModule.nativeRenderSinkSetVolume(AudioRenderSink.this.h, f2);
                    }
                });
            }
        }

        public void a(boolean z) {
            AudioDeviceModule.nativeRenderSinkSetMute(this.h, z);
        }

        public double a(int i) {
            return AudioDeviceModule.nativeRenderSinkGetOption(this.h, i);
        }

        public int b() {
            return AudioDeviceModule.nativeRenderSinkTrackId(this.h);
        }

        public void b(long j) {
            AudioDeviceModule.nativeRenderSinkSetQuirks(this.h, j);
        }

        public void a(AudioTrack audioTrack) {
            AudioDeviceModule.nativeSetAudioTrack(this.h, audioTrack);
        }

        public void a(Boolean bool) {
            AudioDeviceModule.nativeRenderSinkOpenForceMediaMode(this.h, bool.booleanValue());
        }

        @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
        public synchronized void a() {
            if (this.b) {
                return;
            }
            this.b = true;
            Handler handler = this.a;
            if (handler == null) {
                AudioDeviceModule.nativeRenderSinkRelease(this.h);
                a_(0L);
            } else {
                handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AudioDeviceModule.nativeRenderSinkRelease(AudioRenderSink.this.h);
                        AudioRenderSink.this.a_(0L);
                    }
                });
            }
        }

        @Override // com.ss.avframework.engine.NativeObject
        public void finalize() throws Throwable {
            a();
        }
    }

    public AudioDeviceModule(Observer observer, Context context, Handler handler, int i, int i2) {
        this(null, null, (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite"), (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), handler, i, i2);
    }

    public AudioDeviceModule(AudioPlayer audioPlayer, AudioCapturer audioCapturer, Observer observer, Context context, Handler handler, int i, int i2) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = new TEBundle();
        this.c = false;
        AudioManager audioManager = null;
        this.k = new WeakReference<>(null);
        this.p = 1.0f;
        this.q = -2;
        this.r = 0;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = null;
        this.x = new ArrayList();
        IntBuffer asIntBuffer = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder()).asIntBuffer();
        asIntBuffer.put(i);
        asIntBuffer.position(0);
        a_(nativeCreate(audioPlayer, audioCapturer, context2, asIntBuffer, i2));
        this.w = new com.ss.avframework.capture.audio.c();
        this.f511g = handler;
        this.f510f = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.r = asIntBuffer.get();
        AVLog.c("AudioDeviceModule", "AdmType: " + this.r);
        AVLog.g("AudioDeviceModule", "AdmType: " + this.r);
        if (this.f511g == null) {
            this.f511g = new Handler(Looper.getMainLooper());
        }
        this.j = new WeakReference<>(null);
        if (audioPlayer != null) {
            throw new AndroidRuntimeException("to support at later version");
        }
        if (this.r != 1 && context2 != null) {
            audioManager = (AudioManager) ZeusTransformUtils.preCheckCast(context2.getSystemService(MediaFormat.KEY_AUDIO), AudioManager.class, "com.byted.broadcast.lite");
        }
        f508e = audioManager;
        if (audioManager != null) {
            d(audioManager);
        }
        c cVar = new c(this, observer2);
        this.f509d = cVar;
        nativeRegisterObserver(cVar);
        c(-10);
    }

    public int d() {
        return this.r;
    }

    public void b(long j) {
        nativeSetAudioQuantizeGapPeriod(j);
    }

    public static boolean a(String str) {
        return str == null || str.equalsIgnoreCase("opensles") || str.equalsIgnoreCase("aaudio") || str.equalsIgnoreCase("audiorecord");
    }

    private void d(AudioManager audioManager) {
        this.s = audioManager.isBluetoothScoOn() || audioManager.isBluetoothA2dpOn();
        this.u = audioManager.getMode() == 2 || audioManager.getMode() == 3;
        try {
            this.t = audioManager.isWiredHeadsetOn();
        } catch (Throwable unused) {
        }
    }

    public void e() {
        if (this.f510f != null && this.m == null) {
            this.m = new a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
            ZeusTransformUtils.registerReceiver(this.f510f, this.m, intentFilter, "com.byted.broadcast.lite");
            return;
        }
        AVLog.e("AudioDeviceModule", "setupHeadsetListener skiped  mAdmType " + this.r + " " + this);
    }

    public void c(final boolean z) {
        AVLog.f("AudioDeviceModule", "setMicMute(" + z + ")");
        Handler handler = this.f511g;
        if (handler != null && handler.getLooper().getThread() != Thread.currentThread()) {
            this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.10
                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule audioDeviceModule = AudioDeviceModule.this;
                    audioDeviceModule.nativeMicVolume(audioDeviceModule.p, z);
                }
            });
        } else {
            nativeMicVolume(this.p, z);
        }
    }

    public boolean f() {
        return nativeIsMicMute();
    }

    public static void d(boolean z) {
        AudioManager audioManager = f508e;
        if (audioManager != null) {
            try {
                audioManager.setSpeakerphoneOn(z);
            } catch (Throwable unused) {
            }
        }
    }

    public static int g() {
        AudioManager audioManager = f508e;
        if (audioManager != null) {
            return audioManager.getMode();
        }
        return 0;
    }

    public AudioRenderSink h() {
        return new AudioRenderSink(nativeCreateRenderSink(0), this.f511g);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class b extends AudioMixer {
        public b(long j) {
            super(j);
        }

        @Override // com.ss.avframework.mixer.Mixer
        public void a(boolean z) {
            super.a(z);
            AudioDeviceModule.this.f509d.a(4, b() ? 1 : 0, 0L);
        }

        @Override // com.ss.avframework.mixer.Mixer
        public boolean b() {
            return super.b();
        }
    }

    public synchronized AudioMixer i() {
        if (this.i == null) {
            this.i = new b(nativeGetRenderMixer());
        }
        return this.i;
    }

    public void e(final boolean z) {
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.11
            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.o = z;
                if ((!AudioDeviceModule.this.b() && !AudioDeviceModule.this.c()) || !z) {
                    AudioDeviceModule.this.nativeSwitchToVoIP(z);
                    return;
                }
                AVLog.f("AudioDeviceModule", "Head set stat " + AudioDeviceModule.this.b() + " bluetooth " + AudioDeviceModule.this.c() + " and ignore switch to voip mode.");
            }
        });
    }

    public boolean j() {
        return nativeIsVoIPMode();
    }

    private void c(int i) {
        nativeUpdateOriginTrackIndex(i);
    }

    public void f(boolean z) {
        if (this.v) {
            return;
        }
        n(z);
    }

    private void n(boolean z) {
        nativeEnableBuiltInAEC(z);
        c cVar = this.f509d;
        if (cVar != null) {
            cVar.a(2, k() ? 1 : 0, 0L);
        }
    }

    public boolean k() {
        return nativeIsEnableBuiltInAEC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(boolean z) {
        if (this.v && z && k()) {
            n(false);
        }
        nativeEnableEchoMode(z);
        this.f509d.a(3, l() ? 1 : 0, 0L);
    }

    public void g(final boolean z) {
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.12
            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.o(z);
            }
        });
    }

    public void a(AudioCapturer.a aVar) {
        this.k = new WeakReference<>((AudioCapturer.a) ZeusTransformUtils.wrapperContextForParams(aVar, AudioCapturer.a.class, "com.byted.broadcast.lite"));
    }

    public boolean l() {
        return nativeIsEchoMode();
    }

    public void a(TEBundle tEBundle) {
        if (tEBundle == null) {
            return;
        }
        nativeSetParameter(tEBundle);
        synchronized (this.b) {
            this.b.a(tEBundle);
        }
    }

    public TEBundle m() {
        TEBundle nativeGetParameter = nativeGetParameter();
        synchronized (this.b) {
            this.b.a(nativeGetParameter);
        }
        return nativeGetParameter;
    }

    public int n() {
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.13
            @Override // java.lang.Runnable
            public void run() {
                AudioCapturer.a aVar;
                int nativeStartRecording = AudioDeviceModule.this.nativeStartRecording();
                if (nativeStartRecording == 0 || (aVar = (AudioCapturer.a) ZeusTransformUtils.preCheckCast(AudioDeviceModule.this.k.get(), AudioCapturer.a.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                aVar.a(nativeStartRecording, new Exception("ADM start recording failed: " + nativeStartRecording));
            }
        });
        return 0;
    }

    public int o() {
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.14
            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.nativeStartPlayer();
            }
        });
        return 0;
    }

    public void h(boolean z) {
        nativeDisableLocalAudioStream(z);
    }

    public int p() {
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.2
            @Override // java.lang.Runnable
            public void run() {
                if (AudioDeviceModule.this.l) {
                    return;
                }
                AudioDeviceModule.this.nativeStopRecording();
            }
        });
        return 0;
    }

    public int q() {
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.3
            @Override // java.lang.Runnable
            public void run() {
                if (AudioDeviceModule.this.l) {
                    return;
                }
                AudioDeviceModule.this.nativeStopPlayer();
            }
        });
        return 0;
    }

    public boolean r() {
        return nativeIsPlayer();
    }

    public JSONObject s() {
        String nativeGetReportStats = nativeGetReportStats();
        int d2 = d();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(nativeGetReportStats)) {
                try {
                    jSONObject = new JSONObject(nativeGetReportStats);
                } catch (JSONException unused) {
                    jSONObject.put("adm_native_exp_error", nativeGetReportStats);
                }
            }
            jSONObject.put("adm_type", d2);
            jSONObject.put("bluetooth", this.s);
            jSONObject.put("headset", this.t);
            jSONObject.put("is_mute", nativeIsMicMute());
            jSONObject.put("aec_enable", k());
            jSONObject.put("is_paused", !nativeIsResumeStatus());
            jSONObject.put("mic_volume", this.p);
            if (d2 == 0) {
                jSONObject.put("voip", this.u);
                synchronized (this.b) {
                    String e2 = this.b.d("adm_recording_type") ? this.b.e("adm_recording_type") : "opensles";
                    String e3 = this.b.d("adm_player_type") ? this.b.e("adm_player_type") : "opensles";
                    jSONObject.put("adm_recording_type", e2);
                    jSONObject.put("adm_player_type", e3);
                }
            }
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        a aVar;
        Handler handler = this.f511g;
        if (handler != null && handler.getLooper().getThread() != Thread.currentThread()) {
            String name = this.f511g.getLooper().getThread().getName();
            AVLog.c(4, "AudioDeviceModule", "release ADM " + this + " on thread \"" + Thread.currentThread().getName() + "\", handler's thread is \"" + name + "\", stack: ", new Throwable());
        } else {
            AVLog.e("AudioDeviceModule", "release ADM " + this);
        }
        AudioMixer audioMixer = this.i;
        if (audioMixer != null) {
            audioMixer.a();
            this.i = null;
        }
        nativeRegisterObserver(null);
        boolean post = this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.4
            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.nativeRelease();
                AudioDeviceModule.this.a_(0L);
            }
        });
        Context context = this.f510f;
        if (context != null && (aVar = this.m) != null) {
            ZeusTransformUtils.unregisterReceiver(context, aVar, "com.byted.broadcast.lite");
            this.f510f = ZeusTransformUtils.wrapperContext(null, "com.byted.broadcast.lite");
            this.m = null;
        }
        c cVar = this.f509d;
        if (cVar != null) {
            cVar.a();
            this.f509d = null;
        }
        if (!post) {
            nativeRelease();
            a_(0L);
        }
        this.b.a();
        this.l = true;
    }

    public void i(boolean z) {
        nativeSetExternalRecording(z);
    }

    public void a(boolean z, AudioCapturer audioCapturer) {
        i(z);
        if (audioCapturer != null) {
            this.j = new WeakReference<>(audioCapturer);
        }
    }

    public boolean t() {
        return nativeIsExternalRecording();
    }

    public void u() {
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.5
            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.nativeResumeStatus(false);
            }
        });
    }

    public void v() {
        this.f511g.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.6
            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.nativeResumeStatus(true);
            }
        });
    }

    public float w() {
        return (float) a(3);
    }

    public double a(int i) {
        return nativeGetOption(i);
    }

    public void a(AudioProcessor audioProcessor) {
        nativeSetAudioProcessor(audioProcessor);
    }

    public boolean x() {
        return nativeIsSeperateRecordingCallback();
    }

    public void a(int i, AudioSink audioSink) {
        nativeAddAudioSink(i, audioSink);
    }

    public void b(int i, AudioSink audioSink) {
        nativeRemoveAudioSink(i, audioSink);
    }

    public void a(AudioManager.AudioRecordingCallback audioRecordingCallback, Handler handler) {
        if (Build.VERSION.SDK_INT >= 24) {
            AudioManager audioManager = f508e;
            if (audioManager == null) {
                Context context = this.f510f;
                if (context == null) {
                    return;
                } else {
                    audioManager = (AudioManager) ZeusTransformUtils.preCheckCast(context.getSystemService(MediaFormat.KEY_AUDIO), AudioManager.class, "com.byted.broadcast.lite");
                }
            }
            if (audioRecordingCallback == null || handler == null) {
                return;
            }
            audioManager.registerAudioRecordingCallback(audioRecordingCallback, handler);
        }
    }

    public void a(AudioManager.AudioRecordingCallback audioRecordingCallback) {
        Context context;
        AudioManager audioManager;
        if (Build.VERSION.SDK_INT < 24 || (context = this.f510f) == null || (audioManager = (AudioManager) ZeusTransformUtils.preCheckCast(context.getSystemService(MediaFormat.KEY_AUDIO), AudioManager.class, "com.byted.broadcast.lite")) == null || audioRecordingCallback == null) {
            return;
        }
        audioManager.unregisterAudioRecordingCallback(audioRecordingCallback);
    }

    public void a(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        nativePushOuterAudioFarend(byteBuffer, i, i2, i3, j);
    }

    public void j(boolean z) {
        nativeEnableOuterFarend(z);
    }

    public void y() {
        nativeClearLogState();
    }
}
