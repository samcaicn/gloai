package com.ss.bytertc.engine.e_;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import com.ss.ttm.player.MediaFormat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RTCPhoneStateListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g extends PhoneStateListener {
    private Context a;
    private c b;
    private boolean c;

    /* renamed from: d, reason: collision with root package name */
    private Boolean f976d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f977e;

    /* renamed from: f, reason: collision with root package name */
    private volatile com.ss.bytertc.engine.c_.f f978f;

    /* renamed from: g, reason: collision with root package name */
    private volatile com.ss.bytertc.engine.c_.f f979g;
    private AtomicInteger h;

    public g(Context context, c cVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.c = false;
        this.h = new AtomicInteger(0);
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.b = cVar;
    }

    @Override // android.telephony.PhoneStateListener
    public void onServiceStateChanged(ServiceState serviceState) {
        super.onServiceStateChanged(serviceState);
        com.ss.bytertc.engine.utils.c.a("RtcPhoneStateListener", "CustomPhoneStateListener onServiceStateChanged: " + serviceState);
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i, String str) {
        com.ss.bytertc.engine.utils.c.d("RtcPhoneStateListener", "CustomPhoneStateListener state: " + i + " incomingNumber: " + str);
        if (i == 0) {
            c();
        } else if (i == 1) {
            b();
        } else {
            if (i != 2) {
                return;
            }
            a();
        }
    }

    private void a() {
        if (this.h.getAndIncrement() != 0 || this.b == null) {
            return;
        }
        com.ss.bytertc.engine.utils.c.a("RtcPhoneStateListener", "CustomPhoneStateListener onCallStateChanged StartCall");
        g();
        f();
    }

    private void b() {
        com.ss.bytertc.engine.utils.c.a("RtcPhoneStateListener", "CustomPhoneStateListener onCallStateChanged RING");
        if (this.b == null || !this.h.compareAndSet(0, 0) || d()) {
            return;
        }
        this.c = this.b.i();
    }

    private void c() {
        final boolean z;
        if (this.h.compareAndSet(0, 0) || this.h.decrementAndGet() != 0 || this.b == null) {
            return;
        }
        com.ss.bytertc.engine.utils.c.a("RtcPhoneStateListener", "CustomPhoneStateListener onCallStateChanged END");
        h();
        if (d()) {
            return;
        }
        Boolean bool = this.f977e;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            Boolean bool2 = this.f976d;
            if (bool2 != null) {
                z = bool2.booleanValue();
            } else {
                z = this.c;
            }
        }
        a(new Runnable() { // from class: com.ss.bytertc.engine.e_.-$$Lambda$g$DK-jki0o4ck4zZJq1KQM-svaRD4
            @Override // java.lang.Runnable
            public final void run() {
                g.this.a(z);
            }
        }, 1500);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z) {
        this.b.a(z ? com.ss.bytertc.engine.c_.c.AUDIO_PLAYBACK_DEVICE_SPEAKERPHONE : com.ss.bytertc.engine.c_.c.AUDIO_PLAYBACK_DEVICE_EARPIECE);
    }

    private boolean d() {
        AudioManager e2 = e();
        if (e2 == null) {
            return false;
        }
        return e2.isBluetoothScoOn() || e2.isWiredHeadsetOn();
    }

    private AudioManager e() {
        return (AudioManager) ZeusTransformUtils.preCheckCast(this.a.getSystemService(MediaFormat.KEY_AUDIO), AudioManager.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RTCPhoneStateListener.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a extends Handler {
        private a(Looper looper) {
            super(looper);
        }
    }

    private static void a(Runnable runnable, int i) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        Looper myLooper = Looper.myLooper() != null ? Looper.myLooper() : null;
        if (Looper.getMainLooper() != null) {
            myLooper = Looper.getMainLooper();
        }
        if (myLooper == null) {
            return;
        }
        new a(myLooper).postDelayed(runnable2, i);
    }

    private void f() {
        this.b.a(com.ss.bytertc.engine.c_.f.MUTE_STATE_ON);
        this.b.b(com.ss.bytertc.engine.c_.f.MUTE_STATE_ON);
    }

    private void g() {
        this.f978f = this.b.l();
        this.f979g = this.b.m();
        com.ss.bytertc.engine.utils.c.b("RtcPhoneStateListener", "saveAudioState mMuteLocalAudio:" + this.f978f + ", mMuteAllRemoteAudio:" + this.f979g);
    }

    private void h() {
        this.b.a(this.f978f);
        this.b.b(this.f979g);
        com.ss.bytertc.engine.utils.c.b("RtcPhoneStateListener", "restoreAudioState mMuteLocalAudio:" + this.f978f + ", mMuteAllRemoteAudio:" + this.f979g);
    }
}
