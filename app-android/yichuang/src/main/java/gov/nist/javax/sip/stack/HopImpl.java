package gov.nist.javax.sip.stack;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import java.io.Serializable;
import javax.sip.address.Hop;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public final class HopImpl implements Hop, Serializable {
    protected boolean defaultRoute;
    protected String host;
    protected int port;
    protected String transport;
    protected boolean uriRoute;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HopImpl(String str) throws IllegalArgumentException {
        String substring;
        if (str == null) {
            throw new IllegalArgumentException("Null arg!");
        }
        int indexOf = str.indexOf(93);
        int indexOf2 = str.indexOf(58, indexOf);
        int indexOf3 = str.indexOf(47, indexOf2);
        if (indexOf2 > 0) {
            this.host = str.substring(0, indexOf2);
            if (indexOf3 > 0) {
                substring = str.substring(indexOf2 + 1, indexOf3);
                this.transport = str.substring(indexOf3 + 1);
            } else {
                substring = str.substring(indexOf2 + 1);
                this.transport = "UDP";
            }
            try {
                this.port = Integer.parseInt(substring);
            } catch (NumberFormatException e2) {
                throw new IllegalArgumentException("Bad port spec");
            }
        } else {
            if (indexOf3 > 0) {
                this.host = str.substring(0, indexOf3);
                this.transport = str.substring(indexOf3 + 1);
                this.port = this.transport.equalsIgnoreCase("TLS") ? 5061 : 5060;
            } else {
                this.host = str;
                this.transport = "UDP";
                this.port = 5060;
            }
        }
        if (this.host == null || this.host.length() == 0) {
            throw new IllegalArgumentException("no host!");
        }
        this.host = this.host.trim();
        this.transport = this.transport.trim();
        if (indexOf > 0 && this.host.charAt(0) != '[') {
            throw new IllegalArgumentException("Bad IPv6 reference spec");
        }
        if (this.transport.compareToIgnoreCase("UDP") == 0 || this.transport.compareToIgnoreCase("TLS") == 0 || this.transport.compareToIgnoreCase("TCP") == 0) {
            return;
        }
        System.err.println("Bad transport string " + this.transport);
        throw new IllegalArgumentException(str);
    }

    public HopImpl(String str, int i2, String str2) {
        this.host = str;
        if (this.host.indexOf(":") >= 0 && this.host.indexOf(NavigationBarInflaterView.SIZE_MOD_START) < 0) {
            this.host = NavigationBarInflaterView.SIZE_MOD_START + this.host + NavigationBarInflaterView.SIZE_MOD_END;
        }
        this.port = i2;
        this.transport = str2;
    }

    @Override // javax.sip.address.Hop
    public String getHost() {
        return this.host;
    }

    @Override // javax.sip.address.Hop
    public int getPort() {
        return this.port;
    }

    @Override // javax.sip.address.Hop
    public String getTransport() {
        return this.transport;
    }

    @Override // javax.sip.address.Hop
    public boolean isURIRoute() {
        return this.uriRoute;
    }

    @Override // javax.sip.address.Hop
    public void setURIRouteFlag() {
        this.uriRoute = true;
    }

    @Override // javax.sip.address.Hop
    public String toString() {
        return this.host + ":" + this.port + "/" + this.transport;
    }
}
