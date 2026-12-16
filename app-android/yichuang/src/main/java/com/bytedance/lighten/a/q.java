package com.bytedance.lighten.a;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.lighten.a.a.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.List;

/* compiled from: LightenConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q {
    private Context a;
    private Bitmap.Config b;
    private int c;
    private l d;
    private File e;
    private long f;
    private long g;
    private long h;
    private long i;
    private int j;
    private boolean k;
    private c.a l;
    private boolean m;
    private boolean n;
    private com.bytedance.lighten.a.c.m o;
    private List<com.bytedance.lighten.a.a> p;
    private boolean q;

    public Context getContext() {
        return this.a;
    }

    public l a() {
        return this.d;
    }

    public File b() {
        return this.e;
    }

    public long c() {
        return this.h;
    }

    public int d() {
        return this.j;
    }

    public c.a e() {
        return this.l;
    }

    public Bitmap.Config f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }

    public long h() {
        return this.f;
    }

    public long i() {
        return this.g;
    }

    public long j() {
        return this.i;
    }

    public boolean k() {
        return this.m;
    }

    public boolean l() {
        return this.n;
    }

    public com.bytedance.lighten.a.c.m m() {
        return this.o;
    }

    public boolean n() {
        return this.k;
    }

    public List<com.bytedance.lighten.a.a> o() {
        return this.p;
    }

    public boolean p() {
        return this.q;
    }

    private q(a aVar) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = aVar.b;
        this.e = aVar.c;
        this.h = aVar.d;
        this.f = aVar.e;
        this.g = aVar.f;
        this.i = aVar.g;
        this.j = aVar.h;
        this.l = aVar.i;
        this.b = aVar.j;
        this.c = aVar.k;
        this.m = aVar.l;
        this.o = aVar.n;
        this.k = aVar.o;
        this.n = aVar.m;
        this.p = aVar.p;
        this.q = aVar.q;
    }

    public static a a(Context context) {
        return new a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LightenConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private Context a;
        private l b;
        private File c;
        private long d;
        private long e;
        private long f;
        private long g;
        private int h;
        private c.a i;
        private Bitmap.Config j;
        private int k;
        private boolean l;
        private boolean m;
        private com.bytedance.lighten.a.c.m n;
        private boolean o;
        private List<com.bytedance.lighten.a.a> p;
        private boolean q;

        a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.h = 5;
            this.k = -1;
            this.q = true;
            this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public q a() {
            return new q(this);
        }
    }
}
