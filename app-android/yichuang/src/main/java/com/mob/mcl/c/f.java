package com.mob.mcl.c;

import java.net.Socket;
import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    public a a;
    public final d b;
    public final AtomicLong c = new AtomicLong();

    public f(d dVar) {
        this.b = dVar;
    }

    public void a() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(false);
        }
    }

    public boolean b() {
        a aVar = this.a;
        return aVar != null && aVar.d.get();
    }

    public void a(SocketAddress socketAddress, boolean z, boolean z2, int i) {
        a aVar = this.a;
        if (aVar != null) {
            if (!socketAddress.equals(aVar.c)) {
                this.a.a(false);
            } else if (b()) {
                return;
            }
        }
        Socket socket = new Socket();
        socket.setKeepAlive(z);
        socket.setTcpNoDelay(z2);
        socket.connect(socketAddress, i);
        a aVar2 = new a(socket, this.b);
        this.a = aVar2;
        aVar2.c = socketAddress;
    }

    public c a(e eVar) {
        if (eVar.c == 0) {
            eVar.c = this.c.incrementAndGet();
        }
        return this.a.a(eVar);
    }
}
