package com.tencent.liteav.audio.route;

import android.media.AudioManager;
import android.os.Handler;
import com.tencent.liteav.audio.route.b;
import com.tencent.liteav.base.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class m {

    /* renamed from: com.tencent.liteav.audio.route.m$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.a.a().length];
            b = iArr;
            try {
                iArr[b.a.a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.a.b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.a.d - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[b.a.c - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[b.a.values().length];
            a = iArr2;
            try {
                iArr2[b.a.EARPHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.a.SPEAKERPHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[b.a.WIRED_HEADSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[b.a.BLUETOOTH_HEADSET.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static abstract class a {
        public final AudioManager a;
        public final Handler b;
        public com.tencent.liteav.audio.route.a d;
        public b.a c = b.a.NONE;
        public InterfaceC0014a e = null;
        public int f = 0;
        public boolean g = false;
        public final Runnable h = new Runnable() { // from class: com.tencent.liteav.audio.route.m.a.1
            @Override // java.lang.Runnable
            public final void run() {
                long e = a.this.e();
                a aVar = a.this;
                aVar.f++;
                aVar.b.removeCallbacks(aVar.h);
                a aVar2 = a.this;
                if (!aVar2.g || e < 0) {
                    return;
                }
                aVar2.b.postDelayed(aVar2.h, e);
            }
        };

        /* renamed from: com.tencent.liteav.audio.route.m$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
        public interface InterfaceC0014a {
            void a(b.a aVar);

            void b(b.a aVar);
        }

        public a(AudioManager audioManager, Handler handler, com.tencent.liteav.audio.route.a aVar) {
            this.d = com.tencent.liteav.audio.route.a.STOPPED;
            this.a = audioManager;
            this.b = handler;
            this.d = aVar;
        }

        public final void a(InterfaceC0014a interfaceC0014a) {
            this.e = interfaceC0014a;
        }

        public void a(boolean z) {
        }

        public final void b() {
            c();
            this.b.removeCallbacks(this.h);
            this.g = false;
        }

        public void c() {
        }

        public final int d() {
            AudioManager audioManager = this.a;
            if (audioManager == null) {
                return 0;
            }
            try {
                return audioManager.getMode();
            } catch (Exception e) {
                Log.i("AudioRouteSwitcher", "Exception occurs in getAudioMode " + e.getMessage(), new Object[0]);
                return 0;
            }
        }

        public abstract long e();

        public final void a() {
            this.g = true;
            InterfaceC0014a interfaceC0014a = this.e;
            if (interfaceC0014a != null) {
                interfaceC0014a.a(this.c);
            }
            this.b.post(this.h);
        }

        public void a(com.tencent.liteav.audio.route.a aVar) {
            this.d = aVar;
            this.b.removeCallbacks(this.h);
            this.f = 0;
            this.b.post(this.h);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class c extends a {
        public c(AudioManager audioManager, Handler handler, com.tencent.liteav.audio.route.a aVar) {
            super(audioManager, handler, aVar);
            this.c = b.a.EARPHONE;
        }

        @Override // com.tencent.liteav.audio.route.m.a
        public final long e() {
            long j = this.f < 5 ? 1000L : 4000L;
            if (this.d.a() && this.a.isSpeakerphoneOn()) {
                Log.i("AudioRouteSwitcher", "EarphoneSwitcher switch to earphone", new Object[0]);
                this.a.setSpeakerphoneOn(false);
            } else if (this.f == 0) {
                Log.i("AudioRouteSwitcher", "EarphoneSwitcher do nothing, mCurrentIOScene: " + this.d + ", isSpeakerOn: " + this.a.isSpeakerphoneOn() + ", AudioMode: " + d(), new Object[0]);
            }
            return j;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class d extends a {
        public d(AudioManager audioManager, Handler handler, com.tencent.liteav.audio.route.a aVar) {
            super(audioManager, handler, aVar);
            this.c = b.a.SPEAKERPHONE;
        }

        @Override // com.tencent.liteav.audio.route.m.a
        public final long e() {
            long j = this.f < 5 ? 1000L : 4000L;
            if (this.d.a() && !this.a.isSpeakerphoneOn()) {
                Log.i("AudioRouteSwitcher", "SpeakerSwitcher switch to speakerphone", new Object[0]);
                this.a.setSpeakerphoneOn(true);
            } else if (this.f == 0) {
                Log.i("AudioRouteSwitcher", "SpeakerSwitcher do nothing, mCurrentIOScene: " + this.d + ", isSpeakerOn: " + this.a.isSpeakerphoneOn() + ", AudioMode: " + d(), new Object[0]);
            }
            return j;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class e extends a {
        public e(AudioManager audioManager, Handler handler, com.tencent.liteav.audio.route.a aVar) {
            super(audioManager, handler, aVar);
            this.c = b.a.WIRED_HEADSET;
        }

        @Override // com.tencent.liteav.audio.route.m.a
        public final long e() {
            long j = this.f < 5 ? 1000L : 4000L;
            if (this.d.a() && this.a.isSpeakerphoneOn()) {
                Log.i("AudioRouteSwitcher", "WiredHeadsetSwitcher switch to wired headset", new Object[0]);
                this.a.setWiredHeadsetOn(true);
                this.a.setSpeakerphoneOn(false);
            } else if (this.f == 0) {
                Log.i("AudioRouteSwitcher", "WiredHeadsetSwitcher do nothing, mCurrentIOScene: " + this.d + ", isWiredHeadsetOn: " + this.a.isWiredHeadsetOn() + ", isSpeakerphoneOn: " + this.a.isSpeakerphoneOn() + ", AudioMode: " + d(), new Object[0]);
            }
            return j;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class b extends a {
        private int i;

        /* JADX WARN: $VALUES field not found */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
        public static final class a {
            public static final int a = 1;
            public static final int b = 2;
            public static final int c = 3;
            public static final int d = 4;
            private static final /* synthetic */ int[] e = {1, 2, 3, 4};

            public static int[] a() {
                return (int[]) e.clone();
            }
        }

        public b(AudioManager audioManager, Handler handler, com.tencent.liteav.audio.route.a aVar) {
            super(audioManager, handler, aVar);
            this.i = a.b;
            this.c = b.a.BLUETOOTH_HEADSET;
        }

        private void f() {
            Log.i("AudioRouteSwitcher", "stopBluetoothSco", new Object[0]);
            try {
                this.a.stopBluetoothSco();
                this.a.setBluetoothScoOn(false);
            } catch (Throwable th) {
                Log.w("AudioRouteSwitcher", "stop bluetooth sco exception " + th.getMessage(), new Object[0]);
            }
        }

        @Override // com.tencent.liteav.audio.route.m.a
        public final void a(com.tencent.liteav.audio.route.a aVar) {
            if (this.d.a() != aVar.a()) {
                a(false);
            }
            super.a(aVar);
        }

        @Override // com.tencent.liteav.audio.route.m.a
        public final void c() {
            Log.i("AudioRouteSwitcher", "beforeStop: stop bluetooth SCO", new Object[0]);
            f();
        }

        @Override // com.tencent.liteav.audio.route.m.a
        public final long e() {
            if (!this.d.a()) {
                Log.i("AudioRouteSwitcher", "BluetoothHeadsetSwitcher stop sco, mCurrentIOScene: " + this.d + ", AudioMode: " + d(), new Object[0]);
                f();
                return -1L;
            }
            int i = AnonymousClass1.b[this.i - 1];
            if (i == 1) {
                Log.i("AudioRouteSwitcher", "Bluetooth Headset is connected, isBluetoothScoOn:" + this.a.isBluetoothScoOn(), new Object[0]);
                return -1L;
            }
            if (i != 2 && i != 3) {
                if (i != 4) {
                    return -1L;
                }
                f();
                this.i = a.d;
                return 4000L;
            }
            if (this.f > 5) {
                Log.w("AudioRouteSwitcher", "Bluetooth headset connection failed for 3 times, give it up", new Object[0]);
                this.e.b(this.c);
                return -1L;
            }
            Log.i("AudioRouteSwitcher", "BluetoothHeadsetSwitcher start bluetooth SCO mode", new Object[0]);
            try {
                this.a.setBluetoothScoOn(true);
                this.a.startBluetoothSco();
            } catch (Throwable th) {
                Log.w("AudioRouteSwitcher", "start bluetooth sco exception " + th.getMessage(), new Object[0]);
            }
            this.i = a.c;
            return 4000L;
        }

        @Override // com.tencent.liteav.audio.route.m.a
        public final void a(boolean z) {
            this.i = z ? a.a : a.b;
        }
    }
}
