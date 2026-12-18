package com.ss.bytertc.engine.c_;

import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AudioSampleRate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum d {
    AUDIO_SAMPLE_RATE_AUTO(-1),
    AUDIO_SAMPLE_RATE_8000(AVMDLDataLoader.KeyIsLiveSetLoaderType),
    AUDIO_SAMPLE_RATE_16000(16000),
    AUDIO_SAMPLE_RATE_32000(32000),
    AUDIO_SAMPLE_RATE_44100(44100),
    AUDIO_SAMPLE_RATE_48000(48000);


    /* renamed from: g, reason: collision with root package name */
    private int f938g;

    public static d valueOf(String str) {
        return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
    }

    d(int i) {
        this.f938g = 0;
        this.f938g = i;
    }

    public int a() {
        return this.f938g;
    }

    /* compiled from: AudioSampleRate.java */
    /* renamed from: com.ss.bytertc.engine.c_.d$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            a = iArr;
            try {
                iArr[d.AUDIO_SAMPLE_RATE_AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.AUDIO_SAMPLE_RATE_8000.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.AUDIO_SAMPLE_RATE_16000.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[d.AUDIO_SAMPLE_RATE_32000.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[d.AUDIO_SAMPLE_RATE_44100.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[d.AUDIO_SAMPLE_RATE_48000.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.a[ordinal()]) {
            case 1:
                return "kAudioSampleRateAuto";
            case 2:
                return "kAudioSampleRate8000";
            case 3:
                return "kAudioSampleRate16000";
            case 4:
                return "kAudioSampleRate32000";
            case 5:
                return "kAudioSampleRate44100";
            case 6:
                return "kAudioSampleRate48000";
            default:
                return "";
        }
    }
}
