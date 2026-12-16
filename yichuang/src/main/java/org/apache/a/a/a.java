package org.apache.a.a;

import java.net.DatagramSocket;
import java.net.SocketException;
import java.nio.charset.Charset;

/* compiled from: DatagramSocketClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class a {

    /* renamed from: e, reason: collision with root package name */
    private static final b f1795e = new c();

    /* renamed from: f, reason: collision with root package name */
    private Charset f1797f = Charset.defaultCharset();
    protected DatagramSocket b = null;
    protected int a = 0;
    protected boolean c = false;

    /* renamed from: d, reason: collision with root package name */
    protected b f1796d = f1795e;

    public void a() throws SocketException {
        DatagramSocket a = this.f1796d.a();
        this.b = a;
        a.setSoTimeout(this.a);
        this.c = true;
    }

    public boolean b() {
        return this.c;
    }

    public void a(int i) {
        this.a = i;
    }
}
