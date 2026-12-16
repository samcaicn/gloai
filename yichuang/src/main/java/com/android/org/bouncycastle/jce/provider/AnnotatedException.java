package com.android.org.bouncycastle.jce.provider;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class AnnotatedException extends Exception {
    private Throwable _underlyingException;

    public AnnotatedException(String str, Throwable th) {
        super(str);
        this._underlyingException = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this._underlyingException;
    }

    public final Throwable getUnderlyingException() {
        return this._underlyingException;
    }

    public AnnotatedException(String str) {
        this(str, null);
    }
}
