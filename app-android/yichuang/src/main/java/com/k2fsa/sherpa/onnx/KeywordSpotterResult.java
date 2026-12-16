package com.k2fsa.sherpa.onnx;

import java.util.Arrays;
import l.m.b.f;

/* compiled from: KeywordSpotter.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class KeywordSpotterResult {
    private final String keyword;
    private final float[] timestamps;
    private final String[] tokens;

    public KeywordSpotterResult(String str, String[] strArr, float[] fArr) {
        f.e(str, "keyword");
        f.e(strArr, "tokens");
        f.e(fArr, "timestamps");
        this.keyword = str;
        this.tokens = strArr;
        this.timestamps = fArr;
    }

    public static /* synthetic */ KeywordSpotterResult copy$default(KeywordSpotterResult keywordSpotterResult, String str, String[] strArr, float[] fArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = keywordSpotterResult.keyword;
        }
        if ((i & 2) != 0) {
            strArr = keywordSpotterResult.tokens;
        }
        if ((i & 4) != 0) {
            fArr = keywordSpotterResult.timestamps;
        }
        return keywordSpotterResult.copy(str, strArr, fArr);
    }

    public final String component1() {
        return this.keyword;
    }

    public final String[] component2() {
        return this.tokens;
    }

    public final float[] component3() {
        return this.timestamps;
    }

    public final KeywordSpotterResult copy(String str, String[] strArr, float[] fArr) {
        f.e(str, "keyword");
        f.e(strArr, "tokens");
        f.e(fArr, "timestamps");
        return new KeywordSpotterResult(str, strArr, fArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeywordSpotterResult)) {
            return false;
        }
        KeywordSpotterResult keywordSpotterResult = (KeywordSpotterResult) obj;
        return f.a(this.keyword, keywordSpotterResult.keyword) && f.a(this.tokens, keywordSpotterResult.tokens) && f.a(this.timestamps, keywordSpotterResult.timestamps);
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final float[] getTimestamps() {
        return this.timestamps;
    }

    public final String[] getTokens() {
        return this.tokens;
    }

    public int hashCode() {
        return (((this.keyword.hashCode() * 31) + Arrays.hashCode(this.tokens)) * 31) + Arrays.hashCode(this.timestamps);
    }

    public String toString() {
        return "KeywordSpotterResult(keyword=" + this.keyword + ", tokens=" + Arrays.toString(this.tokens) + ", timestamps=" + Arrays.toString(this.timestamps) + ')';
    }
}
