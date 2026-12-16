package org.chromium.media;

import WV.AbstractC0721ah;
import WV.AbstractC2158x4;
import WV.AbstractC2286z4;
import WV.C2222y4;
import WV.E4;
import android.content.ContentResolver;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.Settings;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Optional;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AudioManagerAndroid {
    public static Optional k;
    public final AudioManager a;
    public final long b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ContentResolver g;
    public E4 h;
    public HandlerThread i;
    public final AbstractC2286z4 j;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public final class AudioDeviceName {
        public final int a;
        public final String b;

        public AudioDeviceName(int i, String str) {
            this.a = i;
            this.b = str;
        }

        public final String id() {
            return String.valueOf(this.a);
        }

        public final String name() {
            return this.b;
        }
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [WV.z4, WV.D4] */
    public AudioManagerAndroid(long j) {
        this.b = j;
        AudioManager audioManager = (AudioManager) AbstractC0721ah.a.getSystemService("audio");
        this.a = audioManager;
        this.g = AbstractC0721ah.a.getContentResolver();
        if (Build.VERSION.SDK_INT < 31) {
            ?? abstractC2286z4 = new AbstractC2286z4(audioManager);
            abstractC2286z4.d = -1;
            abstractC2286z4.f = new boolean[5];
            this.j = abstractC2286z4;
            return;
        }
        this.j = new AbstractC2286z4(audioManager);
    }

    public static boolean acousticEchoCancelerIsAvailable() {
        return AcousticEchoCanceler.isAvailable();
    }

    public static AudioManagerAndroid createAudioManagerAndroid(long j) {
        return new AudioManagerAndroid(j);
    }

    public static int getAudioEncodingFormatsSupported() {
        boolean z = true;
        int i = 0;
        for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) AbstractC0721ah.a.getSystemService("audio")).getDevices(2)) {
            int[] encodings = audioDeviceInfo.getEncodings();
            if (audioDeviceInfo.isSink() && audioDeviceInfo.getType() == 9) {
                int i2 = 0;
                for (int i3 : encodings) {
                    if (i3 != 2) {
                        if (i3 != 13) {
                            if (i3 != 5) {
                                if (i3 != 6) {
                                    if (i3 != 7) {
                                        if (i3 == 8) {
                                            i2 |= 32;
                                        }
                                    } else {
                                        i2 |= 16;
                                    }
                                } else {
                                    i2 |= 8;
                                }
                            } else {
                                i2 |= 4;
                            }
                        } else {
                            i2 |= 128;
                        }
                    } else {
                        i2 |= 1;
                    }
                }
                if (z) {
                    z = false;
                    i = i2;
                } else {
                    i &= i2;
                }
            }
        }
        return i;
    }

    public static int getMinInputFrameSize(int i, int i2) {
        int i3;
        if (i2 == 1) {
            i3 = 16;
        } else if (i2 == 2) {
            i3 = 12;
        } else {
            return -1;
        }
        return (AudioRecord.getMinBufferSize(i, i3, 2) / 2) / i2;
    }

    public static int getMinOutputFrameSize(int i, int i2) {
        int i3;
        if (i2 == 1) {
            i3 = 4;
        } else if (i2 == 2) {
            i3 = 12;
        } else {
            return -1;
        }
        return (AudioTrack.getMinBufferSize(i, i3, 2) / 2) / i2;
    }

    public static boolean isAudioSinkConnected() {
        for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) AbstractC0721ah.a.getSystemService("audio")).getDevices(2)) {
            if (audioDeviceInfo.isSink()) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        if (this.i == null) {
            return;
        }
        this.g.unregisterContentObserver(this.h);
        this.h = null;
        this.i.quit();
        try {
            this.i.join();
        } catch (InterruptedException e) {
            Log.e("cr_media", "Thread.join() exception: ", e);
        }
        this.i = null;
    }

    public final void close() {
        if (!this.d) {
            return;
        }
        a();
        this.j.a();
        this.d = false;
    }

    public final AudioDeviceName[] getAudioInputDeviceNames() {
        boolean z;
        boolean[] b;
        if (!this.d) {
            return null;
        }
        if (AbstractC0721ah.a.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.c && z) {
            C2222y4 c2222y4 = this.j.a;
            synchronized (c2222y4.a) {
                b = c2222y4.c.b();
            }
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (boolean z2 : b) {
                if (z2) {
                    i++;
                }
            }
            AudioDeviceName[] audioDeviceNameArr = new AudioDeviceName[i];
            int i2 = 0;
            for (int i3 = 0; i3 < b.length; i3++) {
                if (b[i3]) {
                    String[] strArr = AbstractC2158x4.a;
                    audioDeviceNameArr[i2] = new AudioDeviceName(i3, strArr[i3]);
                    arrayList.add(strArr[i3]);
                    i2++;
                }
            }
            return audioDeviceNameArr;
        }
        Log.w("cr_media", "Requires MODIFY_AUDIO_SETTINGS and RECORD_AUDIO. No audio device will be available for recording");
        return null;
    }

    public final int getAudioLowLatencyOutputFrameSize() {
        String property = this.a.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (property == null) {
            return 256;
        }
        return Integer.parseInt(property);
    }

    public final int getNativeOutputSampleRate() {
        String property = this.a.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (property == null) {
            return 44100;
        }
        return Integer.parseInt(property);
    }

    public final int getOutputLatency() {
        Method method;
        if (k == null) {
            try {
                method = AudioManager.class.getMethod("getOutputLatency", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                method = null;
            }
            k = Optional.ofNullable(method);
        }
        if (k.isPresent()) {
            try {
                return ((Integer) ((Method) k.get()).invoke(this.a, 3)).intValue();
            } catch (Exception unused2) {
            }
        }
        return 0;
    }

    public final void init() {
        boolean z;
        if (this.d) {
            return;
        }
        if (AbstractC0721ah.a.checkSelfPermission("android.permission.MODIFY_AUDIO_SETTINGS") == 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.j.c();
        this.d = true;
    }

    public final boolean isAudioLowLatencySupported() {
        return AbstractC0721ah.a.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }

    public final boolean isBluetoothMicrophoneOn() {
        return this.j.d();
    }

    public final void setCommunicationAudioModeOn(boolean z) {
        if (!this.d) {
            return;
        }
        if (!this.c) {
            Log.w("cr_media", "MODIFY_AUDIO_SETTINGS is missing => client will run with reduced functionality");
            return;
        }
        AbstractC2286z4 abstractC2286z4 = this.j;
        AudioManager audioManager = this.a;
        if (z) {
            this.e = abstractC2286z4.e();
            this.f = audioManager.isMicrophoneMute();
            abstractC2286z4.h(true);
            if (this.i == null) {
                HandlerThread handlerThread = new HandlerThread("SettingsObserver");
                this.i = handlerThread;
                handlerThread.start();
                E4 e4 = new E4(this, new Handler(this.i.getLooper()));
                this.h = e4;
                this.g.registerContentObserver(Settings.System.CONTENT_URI, true, e4);
            }
        } else {
            a();
            abstractC2286z4.h(false);
            boolean z2 = this.f;
            if (audioManager.isMicrophoneMute() != z2) {
                audioManager.setMicrophoneMute(z2);
            }
            abstractC2286z4.j(this.e);
        }
        if (z) {
            audioManager.setMode(3);
        } else {
            audioManager.setMode(0);
        }
    }

    public final boolean setDevice(String str) {
        boolean z;
        int parseInt;
        if (this.d) {
            if (AbstractC0721ah.a.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.c && z) {
                AbstractC2286z4 abstractC2286z4 = this.j;
                abstractC2286z4.getClass();
                if (str.isEmpty()) {
                    parseInt = -2;
                } else {
                    parseInt = Integer.parseInt(str);
                }
                C2222y4 c2222y4 = abstractC2286z4.a;
                c2222y4.getClass();
                int i = 4;
                if (parseInt != -2 && (parseInt < 0 || parseInt > 4)) {
                    i = -1;
                } else {
                    synchronized (c2222y4.a) {
                        try {
                            c2222y4.b = parseInt;
                            boolean[] b = c2222y4.c.b();
                            if (parseInt == -2) {
                                if (b[1]) {
                                    i = 1;
                                } else if (!b[4]) {
                                    i = 3;
                                    if (!b[3]) {
                                        i = 0;
                                    }
                                }
                            } else if (b[parseInt]) {
                                i = c2222y4.b;
                            } else {
                                i = -1;
                            }
                        } finally {
                        }
                    }
                }
                if (i != -1) {
                    abstractC2286z4.g(i);
                    return true;
                }
            } else {
                Log.w("cr_media", "Requires MODIFY_AUDIO_SETTINGS and RECORD_AUDIO. Selected device will not be available for recording");
                return false;
            }
        }
        return false;
    }
}
