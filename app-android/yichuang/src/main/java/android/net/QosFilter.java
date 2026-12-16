package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.android.net.QosSocketFilter;
import java.net.InetAddress;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class QosFilter {
    public abstract Network getNetwork();

    public abstract boolean matchesLocalAddress(InetAddress inetAddress, int i, int i2);

    public abstract boolean matchesRemoteAddress(InetAddress inetAddress, int i, int i2);

    public abstract int validate();

    /* JADX INFO: Access modifiers changed from: protected */
    public QosFilter() {
        if (!(this instanceof QosSocketFilter)) {
            throw new UnsupportedOperationException("Unsupported QosFilter type: " + getClass().getName());
        }
    }

    public boolean matchesProtocol(int protocol) {
        return false;
    }
}
