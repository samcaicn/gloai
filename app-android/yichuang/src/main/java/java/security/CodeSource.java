package java.security;

import java.io.Serializable;
import java.net.URL;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class CodeSource implements Serializable {
    private final URL location;

    public CodeSource(URL url, java.security.cert.Certificate[] certs) {
        this.location = url;
    }

    public CodeSource(URL url, CodeSigner[] signers) {
        this.location = url;
    }

    public final URL getLocation() {
        return this.location;
    }

    public final java.security.cert.Certificate[] getCertificates() {
        return null;
    }

    public final CodeSigner[] getCodeSigners() {
        return null;
    }

    public boolean implies(CodeSource codesource) {
        return true;
    }
}
