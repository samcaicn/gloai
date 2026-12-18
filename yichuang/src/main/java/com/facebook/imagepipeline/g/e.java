package com.facebook.imagepipeline.g;

import android.graphics.ColorSpace;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.f.j_;
import com.facebook.common.internal.k;
import com.facebook.imageutils.HeifExifUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* compiled from: EncodedImage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements Closeable {

    @Nullable
    private final com.facebook.common.g.a<com.facebook.common.f.h> a;

    @Nullable
    private final k<FileInputStream> b;
    private com.facebook.d.c c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    @Nullable
    private com.facebook.imagepipeline.common.a j;

    @Nullable
    private ColorSpace k;
    private boolean l;
    private boolean m;
    private boolean n;

    public e(com.facebook.common.g.a<com.facebook.common.f.h> aVar) {
        this.c = com.facebook.d.c.a;
        this.d = -1;
        this.e = 0;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.i = -1;
        this.l = false;
        this.m = false;
        this.n = false;
        com.facebook.common.internal.h.a(com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar));
        com.facebook.common.f.h hVar = (com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(hVar, a.class)) {
            this.a = aVar.clone();
            if (((a) ZeusTransformUtils.preCheckCast(hVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b) {
                j();
                ((a) ZeusTransformUtils.preCheckCast(hVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(false);
            }
        } else {
            this.a = com.facebook.common.g.a.a(new a(aVar.clone()));
        }
        this.b = null;
    }

    public e(k<FileInputStream> kVar) {
        k<FileInputStream> kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = com.facebook.d.c.a;
        this.d = -1;
        this.e = 0;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.i = -1;
        this.l = false;
        this.m = false;
        this.n = false;
        com.facebook.common.internal.h.a(kVar2);
        this.a = null;
        this.b = kVar2;
    }

    public e(k<FileInputStream> kVar, int i) {
        this((k<FileInputStream>) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.i = i;
    }

    public static e a(e eVar) {
        if (eVar != null) {
            return eVar.a();
        }
        return null;
    }

    public e a() {
        e eVar;
        k<FileInputStream> kVar = this.b;
        if (kVar != null) {
            eVar = new e(kVar, this.i);
        } else {
            com.facebook.common.g.a b = com.facebook.common.g.a.b(this.a);
            if (b == null) {
                eVar = null;
            } else {
                try {
                    eVar = new e((com.facebook.common.g.a<com.facebook.common.f.h>) b);
                } finally {
                    com.facebook.common.g.a.c(b);
                }
            }
        }
        if (eVar != null) {
            eVar.b(this);
        }
        return eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.facebook.common.g.a.c(this.a);
    }

    public synchronized boolean b() {
        boolean z;
        if (!com.facebook.common.g.a.a((com.facebook.common.g.a<?>) this.a)) {
            z = this.b != null;
        }
        return z;
    }

    public com.facebook.common.g.a<com.facebook.common.f.h> c() {
        return com.facebook.common.g.a.b(this.a);
    }

    public InputStream d() {
        k<FileInputStream> kVar = this.b;
        if (kVar != null) {
            return (InputStream) ZeusTransformUtils.preCheckCast(kVar.get(), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        com.facebook.common.g.a b = com.facebook.common.g.a.b(this.a);
        if (b == null) {
            return null;
        }
        try {
            return new j((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(b.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } finally {
            com.facebook.common.g.a.c(b);
        }
    }

    public boolean e() {
        return this.l;
    }

    public void f() {
        this.n = false;
        this.m = false;
        this.l = true;
    }

    public boolean g() {
        return this.m;
    }

    public void h() {
        this.n = false;
        this.m = true;
        this.l = false;
    }

    public boolean i() {
        return this.n;
    }

    public void j() {
        this.n = true;
        this.m = false;
        this.l = false;
    }

    public void a(com.facebook.d.c cVar) {
        this.c = cVar;
    }

    public void a(int i) {
        this.g = i;
    }

    public void b(int i) {
        this.f = i;
    }

    public void c(int i) {
        this.d = i;
    }

    public void d(int i) {
        this.e = i;
    }

    public void e(int i) {
        this.h = i;
    }

    public void a(@Nullable com.facebook.imagepipeline.common.a aVar) {
        this.j = aVar;
    }

    public com.facebook.d.c k() {
        u();
        return this.c;
    }

    public int l() {
        u();
        return this.d;
    }

    public int m() {
        u();
        return this.e;
    }

    public int n() {
        u();
        return this.f;
    }

    public int o() {
        u();
        return this.g;
    }

    @Nullable
    public ColorSpace p() {
        u();
        return this.k;
    }

    public int q() {
        return this.h;
    }

    @Nullable
    public com.facebook.imagepipeline.common.a r() {
        return this.j;
    }

    public boolean f(int i) {
        if (this.c != com.facebook.d.b.a || this.b != null) {
            return true;
        }
        com.facebook.common.internal.h.a(this.a);
        com.facebook.common.f.h hVar = (com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(this.a.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return hVar.a(i + (-2)) == -1 && hVar.a(i - 1) == -39;
    }

    public int s() {
        com.facebook.common.g.a<com.facebook.common.f.h> aVar = this.a;
        if (aVar != null && aVar.a() != null) {
            return ((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(this.a.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
        return this.i;
    }

    public String g(int i) {
        com.facebook.common.g.a<com.facebook.common.f.h> c = c();
        if (c == null) {
            return "";
        }
        int min = Math.min(s(), i);
        byte[] bArr = new byte[min];
        try {
            com.facebook.common.f.h hVar = (com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(c.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (hVar == null) {
                return "";
            }
            hVar.a(0, bArr, 0, min);
            c.close();
            StringBuilder sb = new StringBuilder(min * 2);
            for (int i2 = 0; i2 < min; i2++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i2])));
            }
            return sb.toString();
        } finally {
            c.close();
        }
    }

    private void u() {
        if (this.f < 0 || this.g < 0) {
            t();
        }
    }

    public void t() {
        Pair<Integer, Integer> a2;
        com.facebook.d.c c = com.facebook.d.d.c(d());
        this.c = c;
        if (com.facebook.d.b.a(c)) {
            a2 = v();
        } else if (com.facebook.d.b.c(c)) {
            a2 = w();
        } else {
            a2 = x().a();
        }
        if (c == com.facebook.d.b.a && this.d == -1) {
            if (a2 != null) {
                int a3 = com.facebook.imageutils.e.a(d());
                this.e = a3;
                this.d = com.facebook.imageutils.e.a(a3);
                return;
            }
            return;
        }
        if (c == com.facebook.d.b.k && this.d == -1) {
            int a4 = HeifExifUtil.a(d());
            this.e = a4;
            this.d = com.facebook.imageutils.e.a(a4);
        } else if (this.d == -1) {
            this.d = 0;
        }
    }

    private Pair<Integer, Integer> v() {
        Pair<Integer, Integer> a2 = com.facebook.imageutils.h.a(d());
        if (a2 != null) {
            this.f = ((Integer) ZeusTransformUtils.preCheckCast(a2.first, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            this.g = ((Integer) ZeusTransformUtils.preCheckCast(a2.second, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        return a2;
    }

    private Pair<Integer, Integer> w() {
        InputStream d = d();
        try {
            try {
                int[] a2 = com.facebook.imageutils.c.a(d);
                if (a2 != null) {
                    this.f = a2[0];
                    this.g = a2[1];
                    int c = com.facebook.imageutils.e.c(a2[2]);
                    this.d = c;
                    this.e = com.facebook.imageutils.e.b(c);
                    if (a2[3] == 0) {
                        this.c = com.facebook.imageutils.c.b();
                    }
                }
                if (d == null) {
                    return null;
                }
            } catch (Throwable th) {
                if (d != null) {
                    try {
                        d.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (d == null) {
                return null;
            }
        }
        try {
            d.close();
        } catch (IOException unused2) {
            return null;
        }
    }

    private com.facebook.imageutils.d x() {
        InputStream inputStream;
        try {
            inputStream = d();
            try {
                com.facebook.imageutils.d b = com.facebook.imageutils.a.b(inputStream);
                this.k = b.b();
                Pair<Integer, Integer> a2 = b.a();
                if (a2 != null) {
                    this.f = ((Integer) ZeusTransformUtils.preCheckCast(a2.first, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                    this.g = ((Integer) ZeusTransformUtils.preCheckCast(a2.second, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return b;
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    public void b(e eVar) {
        this.c = eVar.k();
        this.f = eVar.n();
        this.g = eVar.o();
        this.d = eVar.l();
        this.e = eVar.m();
        this.h = eVar.q();
        this.i = eVar.s();
        this.j = eVar.r();
        this.k = eVar.p();
        this.l = eVar.l;
        this.m = eVar.m;
        this.n = eVar.n;
    }

    public static boolean c(e eVar) {
        return eVar.d >= 0 && eVar.f >= 0 && eVar.g >= 0;
    }

    public static void d(@Nullable e eVar) {
        if (eVar != null) {
            eVar.close();
        }
    }

    public static boolean e(@Nullable e eVar) {
        return eVar != null && eVar.b();
    }

    /* compiled from: EncodedImage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements com.facebook.common.f.h, com.facebook.common.g.c<a>, h {
        public final com.facebook.common.g.a<com.facebook.common.f.h> a;
        private boolean b;

        @Override // com.facebook.common.g.c
        public /* synthetic */ void a(a aVar) {
            a2((a) ZeusTransformUtils.preCheckCast(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public a(com.facebook.common.g.a<com.facebook.common.f.h> aVar) {
            this.a = aVar;
        }

        @Override // com.facebook.imagepipeline.g.h
        public void i() {
            a(true);
        }

        public void a(boolean z) {
            this.b = z;
        }

        @Override // com.facebook.common.f.h
        public int a() {
            return ((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(this.a.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }

        @Override // com.facebook.common.f.h
        public byte a(int i) {
            return ((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(this.a.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i);
        }

        @Override // com.facebook.common.f.h
        public int a(int i, byte[] bArr, int i2, int i3) {
            return ((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(this.a.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, bArr, i2, i3);
        }

        @Override // com.facebook.common.f.h
        public long b() {
            return ((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(this.a.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }

        @Override // com.facebook.common.f.h
        @Nullable
        public ByteBuffer c() {
            return ((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(this.a.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        }

        @Override // com.facebook.common.f.h, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(this.a.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).close();
        }

        @Override // com.facebook.common.f.h
        public boolean d() {
            return ((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(this.a.a(), com.facebook.common.f.h_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(a aVar) {
            aVar.a.close();
        }
    }
}
