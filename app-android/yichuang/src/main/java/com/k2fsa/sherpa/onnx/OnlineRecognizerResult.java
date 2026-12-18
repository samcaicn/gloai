package com.k2fsa.sherpa.onnx;

import android.os.IPowerStatsService;
import java.util.Arrays;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineRecognizerResult {
    private final String text;
    private final float[] timestamps;
    private final String[] tokens;

    public OnlineRecognizerResult(String str, String[] strArr, float[] fArr) {
        glide.e(str, "text");
        glide.e(strArr, "tokens");
        glide.e(fArr, IPowerStatsService.KEY_TIMESTAMPS);
        this.text = str;
        this.tokens = strArr;
        this.timestamps = fArr;
    }

    public static /* synthetic */ OnlineRecognizerResult copy$default(OnlineRecognizerResult onlineRecognizerResult, String str, String[] strArr, float[] fArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onlineRecognizerResult.text;
        }
        if ((i2 & 2) != 0) {
            strArr = onlineRecognizerResult.tokens;
        }
        if ((i2 & 4) != 0) {
            fArr = onlineRecognizerResult.timestamps;
        }
        return onlineRecognizerResult.copy(str, strArr, fArr);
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

    public final OnlineRecognizerResult copy(String str, String[] strArr, float[] fArr) {
        glide.e(str, "text");
        glide.e(strArr, "tokens");
        glide.e(fArr, IPowerStatsService.KEY_TIMESTAMPS);
        return new OnlineRecognizerResult(str, strArr, fArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineRecognizerResult)) {
            return false;
        }
        OnlineRecognizerResult onlineRecognizerResult = (OnlineRecognizerResult) obj;
        return glide.a(this.text, onlineRecognizerResult.text) && glide.a(this.tokens, onlineRecognizerResult.tokens) && glide.a(this.timestamps, onlineRecognizerResult.timestamps);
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
        return (((this.text.hashCode() * 31) + Arrays.hashCode(this.tokens)) * 31) + Arrays.hashCode(this.timestamps);
    }

    public String toString() {
        return "OnlineRecognizerResult(text=" + this.text + ", tokens=" + Arrays.toString(this.tokens) + ", timestamps=" + Arrays.toString(this.timestamps) + ')';
    }
}
