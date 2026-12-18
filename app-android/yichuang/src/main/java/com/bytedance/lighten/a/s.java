package com.bytedance.lighten.a;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.concurrent.Executor;

/* compiled from: LightenImageRequestBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class s {
    public static final s a = new s(new com.bytedance.lighten.a.a_.a(Collections.emptyList())).a(Uri.parse(""));
    private u A;
    private String C;
    private Executor D;
    private k F;
    private ImageView G;
    private com.bytedance.lighten.a.c_.i H;
    private com.bytedance.lighten.a.c_.j I;
    private com.bytedance.lighten.a.c_.l J;
    private boolean K;
    private boolean L;
    private com.bytedance.lighten.a.a_.a M;
    private com.bytedance.lighten.a.c_.d O;
    private Uri b;
    private Context c;
    private Drawable o;
    private t p;
    private t r;
    private Drawable s;
    private int t;
    private t u;
    private Bitmap.Config v;
    private t w;
    private b y;
    private f z;
    private boolean d = false;
    private boolean e = true;
    private boolean f = false;
    private int g = -1;
    private boolean h = false;
    private int i = -1;
    private int j = -1;
    private int k = -1;
    private int l = -1;
    private int m = -1;
    private int n = -1;
    private int q = -1;
    private e x = null;
    private o B = o.MEDIUM;
    private d E = d.DEFAULT;
    private int N = a.a.a();

    public s(Uri uri) {
        this.b = uri;
    }

    public s(String str) {
        this.b = com.bytedance.lighten.a.d.c.a(str);
    }

    public s(com.bytedance.lighten.a.a_.a aVar) {
        this.M = aVar;
    }

    public s a(Context context) {
        this.c = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public s a(Uri uri) {
        this.b = uri;
        return this;
    }

    public s a(boolean z) {
        this.d = z;
        return this;
    }

    public s a(int i, int i2) {
        this.i = i;
        this.j = i2;
        return this;
    }

    public s a(int i) {
        this.m = i;
        return this;
    }

    public s a(Drawable drawable) {
        this.o = drawable;
        return this;
    }

    public s a(Bitmap.Config config) {
        this.v = config;
        return this;
    }

    public s a(t tVar) {
        this.w = tVar;
        return this;
    }

    public s a(e eVar) {
        this.x = eVar;
        return this;
    }

    public s a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.C = str;
        }
        return this;
    }

    public r a() {
        P();
        Q();
        R();
        Log.d("Lighten:", "callerId: " + this.C);
        return new r(this);
    }

    private void P() {
        if (this.v == null) {
            this.v = p.a().f();
        }
        if (this.g == -1) {
            this.g = p.a().g();
        }
    }

    private void Q() {
        if (this.c != null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(this.F, View.class)) {
            Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((View) ZeusTransformUtils.preCheckCast(this.F, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.c = wrapperContext;
            if (ZeusTransformUtils.instanceOf(wrapperContext, Activity.class)) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(this.c, ContextWrapper.class)) {
                this.c = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(this.c, ContextWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        } else {
            ImageView imageView = this.G;
            if (imageView != null) {
                Context wrapperContext2 = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c = wrapperContext2;
                if (ZeusTransformUtils.instanceOf(wrapperContext2, Activity.class)) {
                    return;
                }
                if (ZeusTransformUtils.instanceOf(this.c, ContextWrapper.class)) {
                    this.c = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(this.c, ContextWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
            }
        }
        if (this.c == null) {
            Log.e("Lighten:", "inferContext: needs context for loading image, use with(context)");
            this.c = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(p.a().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    private void R() {
        Context context = this.c;
        String simpleName = (context == null || !ZeusTransformUtils.instanceOf(context, Activity.class)) ? "" : ((Activity) ZeusTransformUtils.preCheckCast(this.c, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getClass().getSimpleName();
        if (!TextUtils.isEmpty(simpleName)) {
            if (!TextUtils.isEmpty(this.C)) {
                this.C = simpleName + Constants.KEY_SEPARATOR + this.C;
            } else {
                this.C = simpleName;
            }
        }
        if (TextUtils.isEmpty(this.C)) {
            Log.e("Lighten:", "can't infer callerId load context, please set it by callerId()");
        }
    }

    public s a(k kVar) {
        this.F = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public s a(ImageView imageView) {
        this.G = imageView;
        return this;
    }

    public void b() {
        if (this.F == null && this.G == null) {
            throw new IllegalArgumentException("Lighten:needs SmartImageView to display, use with(view)");
        }
        if (S()) {
            return;
        }
        p.a(a());
    }

    public void a(com.bytedance.lighten.a.c_.i iVar) {
        com.bytedance.lighten.a.c_.i iVar2 = (com.bytedance.lighten.a.c_.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.bytedance.lighten.a.c_.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.F == null && this.G == null) {
            throw new IllegalArgumentException("Lighten:needs SmartImageView to display, use with(view)");
        }
        if (S()) {
            return;
        }
        this.H = iVar2;
        p.a(a());
    }

    private boolean S() {
        if (this.b != null) {
            return false;
        }
        com.bytedance.lighten.a.a_.a aVar = this.M;
        if (aVar != null && !aVar.b()) {
            return false;
        }
        Log.e("Lighten:", "uri & urlModel are empty");
        return true;
    }

    public Uri c() {
        return this.b;
    }

    public Context getContext() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public int e() {
        return this.N;
    }

    public com.bytedance.lighten.a.c_.d f() {
        return this.O;
    }

    public boolean g() {
        return this.e;
    }

    public boolean h() {
        return this.f;
    }

    public int i() {
        return this.g;
    }

    public boolean j() {
        return this.h;
    }

    public int k() {
        return this.i;
    }

    public int l() {
        return this.j;
    }

    public int m() {
        return this.k;
    }

    public int n() {
        return this.l;
    }

    public int o() {
        return this.n;
    }

    public int p() {
        return this.m;
    }

    public Drawable q() {
        return this.o;
    }

    public int r() {
        return this.q;
    }

    public Drawable s() {
        return this.s;
    }

    public Bitmap.Config t() {
        return this.v;
    }

    public t u() {
        return this.w;
    }

    public e v() {
        return this.x;
    }

    public b w() {
        return this.y;
    }

    public f x() {
        return this.z;
    }

    public o y() {
        return this.B;
    }

    public u z() {
        return this.A;
    }

    public String A() {
        return this.C;
    }

    public Executor B() {
        return this.D;
    }

    public d C() {
        return this.E;
    }

    public com.bytedance.lighten.a.c_.i D() {
        return this.H;
    }

    public com.bytedance.lighten.a.c_.j E() {
        return this.I;
    }

    public com.bytedance.lighten.a.c_.l F() {
        return this.J;
    }

    public k G() {
        return this.F;
    }

    public ImageView H() {
        return this.G;
    }

    public boolean I() {
        return this.K;
    }

    public boolean J() {
        return this.L;
    }

    public t K() {
        return this.p;
    }

    public t L() {
        return this.r;
    }

    public int M() {
        return this.t;
    }

    public t N() {
        return this.u;
    }

    public com.bytedance.lighten.a.a_.a O() {
        return this.M;
    }
}
