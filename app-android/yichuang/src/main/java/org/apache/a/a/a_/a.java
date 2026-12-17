package org.apache.a.a.a_;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;

/* compiled from: NTPUDPClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a extends org.apache.a.a.a {

    /* renamed from: e, reason: collision with root package name */
    private int f1798e = 3;

    public d a(InetAddress inetAddress, int i) throws IOException {
        if (!b()) {
            a();
        }
        b bVar = new b();
        bVar.a(3);
        bVar.b(this.f1798e);
        DatagramPacket n = bVar.n();
        n.setAddress(inetAddress);
        n.setPort(i);
        b bVar2 = new b();
        DatagramPacket n2 = bVar2.n();
        bVar.a(e.d());
        this.b.send(n);
        this.b.receive(n2);
        return new d(bVar2, System.currentTimeMillis(), false);
    }

    public d a(InetAddress inetAddress) throws IOException {
        return a(inetAddress, 123);
    }
}
