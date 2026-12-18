package com.bytedance.sdk.component.a.b.a_.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.sdk.component.a.a.s;
import com.bytedance.sdk.component.a.a.t;
import com.bytedance.sdk.component.a.b.a_.e.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Http2Reader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class h implements Closeable {
    static final Logger a = Logger.getLogger(e.class.getName());
    final d.a b;
    private final com.bytedance.sdk.component.a.a.e c;
    private final a d;
    private final boolean e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a();

        void a(int i, int i2, int i3, boolean z);

        void a(int i, int i2, List<c> list) throws IOException;

        void a(int i, long j);

        void a(int i, com.bytedance.sdk.component.a.b.a_.e.b bVar);

        void a(int i, com.bytedance.sdk.component.a.b.a_.e.b bVar, com.bytedance.sdk.component.a.a.f fVar);

        void a(boolean z, int i, int i2);

        void a(boolean z, int i, int i2, List<c> list);

        void a(boolean z, int i, com.bytedance.sdk.component.a.a.e eVar, int i2) throws IOException;

        void a(boolean z, n nVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(com.bytedance.sdk.component.a.a.e eVar, boolean z) {
        com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = eVar2;
        this.e = z;
        a aVar = new a(eVar2);
        this.d = aVar;
        this.b = new d.a(4096, aVar);
    }

    public void a(b bVar) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.e) {
            if (!a(true, bVar2)) {
                throw e.b("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        com.bytedance.sdk.component.a.a.f c = this.c.c(e.a.g());
        Logger logger = a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(com.bytedance.sdk.component.a.b.a_.c_.a("<< CONNECTION %s", c.e()));
        }
        if (!e.a.equals(c)) {
            throw e.b("Expected a connection header but was %s", c.a());
        }
    }

    public boolean a(boolean z, b bVar) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            this.c.a(9L);
            int a2 = a(this.c);
            if (a2 < 0 || a2 > 16384) {
                throw e.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a2));
            }
            byte g = (byte) (this.c.g() & 255);
            if (z && g != 4) {
                throw e.b("Expected a SETTINGS frame but was %s", Byte.valueOf(g));
            }
            byte g2 = (byte) (this.c.g() & 255);
            int i = this.c.i() & CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            Logger logger = a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.a(true, i, a2, g, g2));
            }
            switch (g) {
                case 0:
                    b(bVar2, a2, g2, i);
                    return true;
                case 1:
                    a(bVar2, a2, g2, i);
                    return true;
                case 2:
                    c(bVar2, a2, g2, i);
                    return true;
                case 3:
                    d(bVar2, a2, g2, i);
                    return true;
                case 4:
                    e(bVar2, a2, g2, i);
                    return true;
                case 5:
                    f(bVar2, a2, g2, i);
                    return true;
                case 6:
                    g(bVar2, a2, g2, i);
                    return true;
                case 7:
                    h(bVar2, a2, g2, i);
                    return true;
                case 8:
                    i(bVar2, a2, g2, i);
                    return true;
                default:
                    this.c.h(a2);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    private void a(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i2 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        short g = (b2 & 8) != 0 ? (short) (this.c.g() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            a(bVar2, i2);
            i -= 5;
        }
        bVar2.a(z, i2, -1, a(a(i, b2, g), g, b2, i2));
    }

    private List<c> a(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.d;
        aVar.d = i;
        aVar.a = i;
        this.d.e = s;
        this.d.b = b2;
        this.d.c = i2;
        this.b.a();
        return this.b.b();
    }

    private void b(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i2 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            throw e.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short g = (b2 & 8) != 0 ? (short) (this.c.g() & 255) : (short) 0;
        bVar2.a(z, i2, this.c, a(i, b2, g));
        this.c.h(g);
    }

    private void c(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i != 5) {
            throw e.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw e.b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        a(bVar2, i2);
    }

    private void a(b bVar, int i) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i2 = this.c.i();
        bVar2.a(i, i2 & CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, (this.c.g() & 255) + 1, (Integer.MIN_VALUE & i2) != 0);
    }

    private void d(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i != 4) {
            throw e.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw e.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int i3 = this.c.i();
        com.bytedance.sdk.component.a.b.a_.e.b a2 = com.bytedance.sdk.component.a.b.a_.e.b.a(i3);
        if (a2 == null) {
            throw e.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
        }
        bVar2.a(i2, a2);
    }

    private void e(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i2 != 0) {
            throw e.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i != 0) {
                throw e.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            bVar2.a();
            return;
        }
        if (i % 6 != 0) {
            throw e.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        n nVar = new n();
        for (int i3 = 0; i3 < i; i3 += 6) {
            short h = this.c.h();
            int i4 = this.c.i();
            if (h != 2) {
                if (h == 3) {
                    h = 4;
                } else if (h == 4) {
                    h = 7;
                    if (i4 < 0) {
                        throw e.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                    }
                } else if (h == 5 && (i4 < 16384 || i4 > 16777215)) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i4));
                }
            } else if (i4 != 0 && i4 != 1) {
                throw e.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
            }
            nVar.a(h, i4);
        }
        bVar2.a(false, nVar);
    }

    private void f(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i2 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short g = (b2 & 8) != 0 ? (short) (this.c.g() & 255) : (short) 0;
        bVar2.a(i2, this.c.i() & CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, a(a(i - 4, b2, g), g, b2, i2));
    }

    private void g(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i != 8) {
            throw e.b("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw e.b("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar2.a((b2 & 1) != 0, this.c.i(), this.c.i());
    }

    private void h(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i < 8) {
            throw e.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw e.b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int i3 = this.c.i();
        int i4 = this.c.i();
        int i5 = i - 8;
        com.bytedance.sdk.component.a.b.a_.e.b a2 = com.bytedance.sdk.component.a.b.a_.e.b.a(i4);
        if (a2 == null) {
            throw e.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i4));
        }
        com.bytedance.sdk.component.a.a.f fVar = com.bytedance.sdk.component.a.a.f.b_;
        if (i5 > 0) {
            fVar = this.c.c(i5);
        }
        bVar2.a(i3, a2, fVar);
    }

    private void i(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i != 4) {
            throw e.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long i3 = this.c.i() & 2147483647L;
        if (i3 == 0) {
            throw e.b("windowSizeIncrement was 0", Long.valueOf(i3));
        }
        bVar2.a(i2, i3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements s {
        int a;
        byte b;
        int c;
        int d;
        short e;
        private final com.bytedance.sdk.component.a.a.e f;

        @Override // com.bytedance.sdk.component.a.a.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        a(com.bytedance.sdk.component.a.a.e eVar) {
            this.f = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.sdk.component.a.a.s
        public long a(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            while (true) {
                int i = this.d;
                if (i == 0) {
                    this.f.h(this.e);
                    this.e = (short) 0;
                    if ((this.b & 4) != 0) {
                        return -1L;
                    }
                    b();
                } else {
                    long a = this.f.a(cVar, Math.min(j, i));
                    if (a == -1) {
                        return -1L;
                    }
                    this.d = (int) (this.d - a);
                    return a;
                }
            }
        }

        @Override // com.bytedance.sdk.component.a.a.s
        public t a() {
            return this.f.a();
        }

        private void b() throws IOException {
            int i = this.c;
            int a = h.a(this.f);
            this.d = a;
            this.a = a;
            byte g = (byte) (this.f.g() & 255);
            this.b = (byte) (this.f.g() & 255);
            if (h.a.isLoggable(Level.FINE)) {
                h.a.fine(e.a(true, this.c, this.a, g, this.b));
            }
            int i2 = this.f.i() & CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            this.c = i2;
            if (g != 9) {
                throw e.b("%s != TYPE_CONTINUATION", Byte.valueOf(g));
            }
            if (i2 != i) {
                throw e.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    static int a(com.bytedance.sdk.component.a.a.e eVar) throws IOException {
        com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (eVar2.g() & 255) | ((eVar2.g() & 255) << 16) | ((eVar2.g() & 255) << 8);
    }

    static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw e.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
