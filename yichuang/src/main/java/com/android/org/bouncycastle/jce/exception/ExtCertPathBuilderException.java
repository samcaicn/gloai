package com.android.org.bouncycastle.jce.exception;

import com.android.org.bouncycastle.jce.provider.AnnotatedException;
import java.security.cert.CertPathBuilderException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class ExtCertPathBuilderException extends CertPathBuilderException {
    private Throwable cause;

    public ExtCertPathBuilderException(AnnotatedException annotatedException) {
        super("Error finding target certificate.");
        this.cause = annotatedException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.cause;
    }
}
