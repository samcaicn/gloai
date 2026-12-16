package com.facebook.cache.disk;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.a.a;
import com.facebook.cache.disk.c;
import com.facebook.common.c.c;
import com.facebook.common.internal.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import javax.annotation.Nullable;

/* compiled from: DynamicDefaultDiskStorage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements c {
    private static final Class<?> b = e.class;
    volatile a a;
    private final int c;
    private final k<File> d;
    private final String e;
    private final com.facebook.cache.a.a f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DynamicDefaultDiskStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {

        @Nullable
        public final c a;

        @Nullable
        public final File b;

        a(@Nullable File file, @Nullable c cVar) {
            this.a = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = file;
        }
    }

    public e(int i, k<File> kVar, String str, com.facebook.cache.a.a aVar) {
        k<File> kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.cache.a.a aVar2 = (com.facebook.cache.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.cache.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = i;
        this.f = aVar2;
        this.d = kVar2;
        this.e = str;
        this.a = new a(null, null);
    }

    @Override // com.facebook.cache.disk.c
    public boolean a() {
        try {
            return d().a();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.facebook.cache.disk.c
    public com.facebook.a.a a(String str, Object obj) throws IOException {
        return d().a(str, obj);
    }

    @Override // com.facebook.cache.disk.c
    public boolean b(String str, Object obj) throws IOException {
        return d().b(str, obj);
    }

    @Override // com.facebook.cache.disk.c
    public void b() {
        try {
            d().b();
        } catch (IOException e) {
            com.facebook.common.d.a.b(b, "purgeUnexpectedResources", (Throwable) e);
        }
    }

    @Override // com.facebook.cache.disk.c
    public c.b insert(String str, Object obj) throws IOException {
        return d().insert(str, obj);
    }

    @Override // com.facebook.cache.disk.c
    public Collection<c.a> e() throws IOException {
        return d().e();
    }

    @Override // com.facebook.cache.disk.c
    public long a(c.a aVar) throws IOException {
        return d().a((c.a) ZeusTransformUtils.wrapperContextForParams(aVar, c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.cache.disk.c
    public long b(String str) throws IOException {
        return d().b(str);
    }

    @Override // com.facebook.cache.disk.c
    public void c() throws IOException {
        d().c();
    }

    synchronized c d() throws IOException {
        if (g()) {
            f();
            h();
        }
        return (c) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(this.a.a), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private boolean g() {
        a aVar = this.a;
        return aVar.a == null || aVar.b == null || !aVar.b.exists();
    }

    void f() {
        if (this.a.a == null || this.a.b == null) {
            return;
        }
        com.facebook.common.c.a.b(this.a.b);
    }

    private void h() throws IOException {
        File file = new File((File) ZeusTransformUtils.preCheckCast(this.d.get(), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.e);
        a(file);
        this.a = new a(file, new DefaultDiskStorage(file, this.c, this.f));
    }

    void a(File file) throws IOException {
        try {
            com.facebook.common.c.c.a(file);
            com.facebook.common.d.a.b(b, "Created cache directory %s", file.getAbsolutePath());
        } catch (c.a e) {
            this.f.a(a.EnumC0114a.WRITE_CREATE_DIR, b, "createRootDirectoryIfNecessary", e);
            throw e;
        }
    }
}
