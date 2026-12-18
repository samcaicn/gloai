package glide.r_.a.k;

import android.media.MediaFormat;
import java.util.Objects;

/* compiled from: AudioEncodeConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f80300a;

    /* renamed from: b, reason: collision with root package name */
    public final String f80301b;

    /* renamed from: c, reason: collision with root package name */
    public final int f80302c;

    /* renamed from: d, reason: collision with root package name */
    public final int f80303d;

    /* renamed from: e, reason: collision with root package name */
    public final int f80304e;

    /* renamed from: f, reason: collision with root package name */
    public final int f80305f;

    public d(String str, String str2, int i2, int i3, int i4, int i5) {
        this.f80300a = str;
        Objects.requireNonNull(str2);
        this.f80301b = str2;
        this.f80302c = i2;
        this.f80303d = i3;
        this.f80304e = i4;
        this.f80305f = i5;
    }

    public MediaFormat a() {
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat(this.f80301b, this.f80303d, this.f80304e);
        createAudioFormat.setInteger(MediaFormat.KEY_AAC_PROFILE, this.f80305f);
        createAudioFormat.setInteger("bitrate", this.f80302c);
        return createAudioFormat;
    }

    public String toString() {
        return "AudioEncodeConfig{codecName='" + this.f80300a + "', mimeType='" + this.f80301b + "', bitRate=" + this.f80302c + ", sampleRate=" + this.f80303d + ", channelCount=" + this.f80304e + ", profile=" + this.f80305f + '}';
    }
}
