package o.l0.h;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import o.p;

/* compiled from: ConnectionSpecSelector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c {
    public final List<p> a;
    public int b = 0;
    public boolean c;
    public boolean d;

    public c(List<p> list) {
        this.a = list;
    }

    public p a(SSLSocket sSLSocket) {
        p pVar;
        int i2 = this.b;
        int size = this.a.size();
        while (true) {
            if (i2 >= size) {
                pVar = null;
                break;
            }
            pVar = this.a.get(i2);
            if (pVar.c(sSLSocket)) {
                this.b = i2 + 1;
                break;
            }
            i2++;
        }
        if (pVar != null) {
            this.c = c(sSLSocket);
            o.l0.c.a.c(pVar, sSLSocket, this.d);
            return pVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.d + ", modes=" + this.a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean b(IOException iOException) {
        this.d = true;
        if (!this.c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return iOException instanceof SSLException;
    }

    public final boolean c(SSLSocket sSLSocket) {
        for (int i2 = this.b; i2 < this.a.size(); i2++) {
            if (this.a.get(i2).c(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
