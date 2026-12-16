package com.k2fsa.sherpa.onnx;

import java.util.Arrays;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineRecognizerResult {
    private final float[] durations;
    private final String emotion;
    private final String event;
    private final String lang;
    private final String text;
    private final float[] timestamps;
    private final String[] tokens;

    public OfflineRecognizerResult(String str, String[] strArr, float[] fArr, String str2, String str3, String str4, float[] fArr2) {
        f.e(str, "text");
        f.e(strArr, "tokens");
        f.e(fArr, "timestamps");
        f.e(str2, "lang");
        f.e(str3, "emotion");
        f.e(str4, "event");
        f.e(fArr2, "durations");
        this.text = str;
        this.tokens = strArr;
        this.timestamps = fArr;
        this.lang = str2;
        this.emotion = str3;
        this.event = str4;
        this.durations = fArr2;
    }

    public static /* synthetic */ OfflineRecognizerResult copy$default(OfflineRecognizerResult offlineRecognizerResult, String str, String[] strArr, float[] fArr, String str2, String str3, String str4, float[] fArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineRecognizerResult.text;
        }
        if ((i & 2) != 0) {
            strArr = offlineRecognizerResult.tokens;
        }
        String[] strArr2 = strArr;
        if ((i & 4) != 0) {
            fArr = offlineRecognizerResult.timestamps;
        }
        float[] fArr3 = fArr;
        if ((i & 8) != 0) {
            str2 = offlineRecognizerResult.lang;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            str3 = offlineRecognizerResult.emotion;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            str4 = offlineRecognizerResult.event;
        }
        String str7 = str4;
        if ((i & 64) != 0) {
            fArr2 = offlineRecognizerResult.durations;
        }
        return offlineRecognizerResult.copy(str, strArr2, fArr3, str5, str6, str7, fArr2);
    }

    public final String component1() {
        return this.text;
    }

    public final String[] component2() {
        return this.tokens;
    }

    public final float[] component3() {
        return this.timestamps;
    }

    public final String component4() {
        return this.lang;
    }

    public final String component5() {
        return this.emotion;
    }

    public final String component6() {
        return this.event;
    }

    public final float[] component7() {
        return this.durations;
    }

    public final OfflineRecognizerResult copy(String str, String[] strArr, float[] fArr, String str2, String str3, String str4, float[] fArr2) {
        f.e(str, "text");
        f.e(strArr, "tokens");
        f.e(fArr, "timestamps");
        f.e(str2, "lang");
        f.e(str3, "emotion");
        f.e(str4, "event");
        f.e(fArr2, "durations");
        return new OfflineRecognizerResult(str, strArr, fArr, str2, str3, str4, fArr2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineRecognizerResult)) {
            return false;
        }
        OfflineRecognizerResult offlineRecognizerResult = (OfflineRecognizerResult) obj;
        return f.a(this.text, offlineRecognizerResult.text) && f.a(this.tokens, offlineRecognizerResult.tokens) && f.a(this.timestamps, offlineRecognizerResult.timestamps) && f.a(this.lang, offlineRecognizerResult.lang) && f.a(this.emotion, offlineRecognizerResult.emotion) && f.a(this.event, offlineRecognizerResult.event) && f.a(this.durations, offlineRecognizerResult.durations);
    }

    public final float[] getDurations() {
        return this.durations;
    }

    public final String getEmotion() {
        return this.emotion;
    }

    public final String getEvent() {
        return this.event;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getText() {
        return this.text;
    }

    public final float[] getTimestamps() {
        return this.timestamps;
    }

    public final String[] getTokens() {
        return this.tokens;
    }

    public int hashCode() {
        return (((((((((((this.text.hashCode() * 31) + Arrays.hashCode(this.tokens)) * 31) + Arrays.hashCode(this.timestamps)) * 31) + this.lang.hashCode()) * 31) + this.emotion.hashCode()) * 31) + this.event.hashCode()) * 31) + Arrays.hashCode(this.durations);
    }

    public String toString() {
        return "OfflineRecognizerResult(text=" + this.text + ", tokens=" + Arrays.toString(this.tokens) + ", timestamps=" + Arrays.toString(this.timestamps) + ", lang=" + this.lang + ", emotion=" + this.emotion + ", event=" + this.event + ", durations=" + Arrays.toString(this.durations) + ')';
    }
}
