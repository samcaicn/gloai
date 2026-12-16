package android.net.sip;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class SipException extends Exception {
    public SipException() {
    }

    public SipException(String message) {
        super(message);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SipException(java.lang.String r2, java.lang.Throwable r3) {
        /*
            r1 = this;
            boolean r0 = r3 instanceof javax.sip.SipException
            if (r0 == 0) goto Lf
            java.lang.Throwable r0 = r3.getCause()
            if (r0 == 0) goto Lf
            java.lang.Throwable r0 = r3.getCause()
            goto L10
        Lf:
            r0 = r3
        L10:
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.sip.SipException.<init>(java.lang.String, java.lang.Throwable):void");
    }
}
