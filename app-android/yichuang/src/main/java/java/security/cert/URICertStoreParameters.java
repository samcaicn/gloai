package java.security.cert;

import java.net.URI;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class URICertStoreParameters implements CertStoreParameters {
    private int myhash = -1;
    private final URI uri;

    public URICertStoreParameters(URI uri) {
        if (uri == null) {
            throw new NullPointerException();
        }
        this.uri = uri;
    }

    public URI getURI() {
        return this.uri;
    }

    @Override // java.security.cert.CertStoreParameters
    public URICertStoreParameters clone() {
        try {
            return new URICertStoreParameters(this.uri);
        } catch (NullPointerException e) {
            throw new InternalError(e.toString(), e);
        }
    }

    public int hashCode() {
        if (this.myhash == -1) {
            this.myhash = this.uri.hashCode() * 7;
        }
        return this.myhash;
    }

    public boolean equals(Object p) {
        if (p == null || !(p instanceof URICertStoreParameters)) {
            return false;
        }
        if (p == this) {
            return true;
        }
        URICertStoreParameters other = (URICertStoreParameters) p;
        return this.uri.equals(other.getURI());
    }

    public String toString() {
        return "URICertStoreParameters: " + this.uri.toString();
    }
}
