package com.bytedance.sdk.component.a.b.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* compiled from: ConnectionSpecSelector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b {
    private final List<k> a;
    private int b;
    private boolean c;
    private boolean d;

    public b(List<k> list) {
        List<k> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = 0;
        this.a = list2;
    }

    public k a(SSLSocket sSLSocket) throws IOException {
        k kVar;
        int i = this.b;
        int size = this.a.size();
        while (true) {
            if (i >= size) {
                kVar = null;
                break;
            }
            kVar = (k) ZeusTransformUtils.preCheckCast(this.a.get(i), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kVar.a(sSLSocket)) {
                this.b = i + 1;
                break;
            }
            i++;
        }
        if (kVar == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.d + ", modes=" + this.a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        this.c = b(sSLSocket);
        com.bytedance.sdk.component.a.b.a.a.a.a(kVar, sSLSocket, this.d);
        return kVar;
    }

    public boolean a(IOException iOException) {
        this.d = true;
        if (!this.c || ZeusTransformUtils.instanceOf(iOException, ProtocolException.class) || ZeusTransformUtils.instanceOf(iOException, InterruptedIOException.class)) {
            return false;
        }
        if ((ZeusTransformUtils.instanceOf(iOException, SSLHandshakeException.class) && ZeusTransformUtils.instanceOf(iOException.getCause(), CertificateException.class)) || ZeusTransformUtils.instanceOf(iOException, SSLPeerUnverifiedException.class)) {
            return false;
        }
        return ZeusTransformUtils.instanceOf(iOException, SSLHandshakeException.class) || ZeusTransformUtils.instanceOf(iOException, SSLProtocolException.class);
    }

    private boolean b(SSLSocket sSLSocket) {
        for (int i = this.b; i < this.a.size(); i++) {
            if (((k) ZeusTransformUtils.preCheckCast(this.a.get(i), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
