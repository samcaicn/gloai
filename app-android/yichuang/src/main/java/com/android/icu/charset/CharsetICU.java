package com.android.icu.charset;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class CharsetICU extends Charset {
    private final String icuCanonicalName;

    protected CharsetICU(String canonicalName, String icuCanonName, String[] aliases) {
        super(canonicalName, aliases);
        this.icuCanonicalName = icuCanonName;
    }

    @Override // java.nio.charset.Charset
    public CharsetDecoder newDecoder() {
        return CharsetDecoderICU.newInstance(this, this.icuCanonicalName);
    }

    @Override // java.nio.charset.Charset
    public CharsetEncoder newEncoder() {
        return CharsetEncoderICU.newInstance(this, this.icuCanonicalName);
    }

    @Override // java.nio.charset.Charset
    public boolean contains(Charset cs) {
        if (cs == null) {
            return false;
        }
        if (equals(cs)) {
            return true;
        }
        return NativeConverter.contains(name(), cs.name());
    }
}
