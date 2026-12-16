package com.facebook.cache.disk;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.k;
import com.facebook.common.internal.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import javax.annotation.Nullable;

/* compiled from: DiskCacheConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private final int a;
    private final String b;
    private final k<File> c;
    private final long d;
    private final long e;
    private final long f;
    private final g g;
    private final com.facebook.cache.a.a h;
    private final com.facebook.cache.a.c i;
    private final com.facebook.common.a.b j;
    private final Context k;
    private final boolean l;

    private b(a aVar) {
        com.facebook.cache.a.a aVar2;
        com.facebook.cache.a.c cVar;
        com.facebook.common.a.b bVar;
        this.a = aVar.a;
        this.b = (String) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(aVar.b), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (k) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(aVar.c), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = (g) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(aVar.g), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar.h == null) {
            aVar2 = com.facebook.cache.a.g.a();
        } else {
            aVar2 = aVar.h;
        }
        this.h = aVar2;
        if (aVar.i == null) {
            cVar = com.facebook.cache.a.h.b();
        } else {
            cVar = aVar.i;
        }
        this.i = cVar;
        if (aVar.j == null) {
            bVar = com.facebook.common.a.c.a();
        } else {
            bVar = aVar.j;
        }
        this.j = bVar;
        this.k = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.l, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.l = aVar.k;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public k<File> c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    public long e() {
        return this.e;
    }

    public long f() {
        return this.f;
    }

    public g g() {
        return this.g;
    }

    public com.facebook.cache.a.a h() {
        return this.h;
    }

    public com.facebook.cache.a.c i() {
        return this.i;
    }

    public com.facebook.common.a.b j() {
        return this.j;
    }

    public Context getContext() {
        return this.k;
    }

    public boolean k() {
        return this.l;
    }

    public static a a(@Nullable Context context) {
        return new a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: DiskCacheConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private int a;
        private String b;
        private k<File> c;
        private long d;
        private long e;
        private long f;
        private g g;
        private com.facebook.cache.a.a h;
        private com.facebook.cache.a.c i;
        private com.facebook.common.a.b j;
        private boolean k;

        @Nullable
        private final Context l;

        private a(@Nullable Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = 1;
            this.b = "image_cache";
            this.d = 41943040L;
            this.e = 10485760L;
            this.f = 2097152L;
            this.g = new com.facebook.cache.disk.a();
            this.l = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a a(File file) {
            this.c = l.a(file);
            return this;
        }

        public a a(long j) {
            this.d = j;
            return this;
        }

        public a a(com.facebook.common.a.b bVar) {
            this.j = (com.facebook.common.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.common.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public b a() {
            com.facebook.common.internal.h.b((this.c == null && this.l == null) ? false : true, "Either a non-null context or a base directory path or supplier must be provided.");
            if (this.c == null && this.l != null) {
                this.c = new k<File>() { // from class: com.facebook.cache.disk.b.a.1
                    @Override // com.facebook.common.internal.k
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public File get() {
                        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.l, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCacheDir();
                    }
                };
            }
            return new b(this);
        }
    }
}
