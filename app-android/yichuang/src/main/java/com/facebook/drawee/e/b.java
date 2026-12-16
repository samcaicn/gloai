package com.facebook.drawee.e;

import android.R;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.facebook.drawee.d.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: GenericDraweeHierarchyBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static final q.b a = q.b.f;
    public static final q.b b = q.b.g;
    private static int d = -1;
    private Resources c;
    private float e;
    private Drawable f;

    @Nullable
    private q.b g;
    private Drawable h;
    private q.b i;
    private Drawable j;
    private q.b k;
    private Drawable l;
    private q.b m;
    private q.b n;
    private Matrix o;
    private PointF p;
    private ColorFilter q;
    private Drawable r;
    private List<Drawable> s;
    private Drawable t;
    private e u;

    public b(Resources resources) {
        this.c = resources;
        s();
    }

    public static b a(Resources resources) {
        return new b(resources);
    }

    private void s() {
        if (d == -1) {
            d = 300;
        }
        this.e = 0.0f;
        this.f = null;
        q.b bVar = a;
        this.g = bVar;
        this.h = null;
        this.i = bVar;
        this.j = null;
        this.k = bVar;
        this.l = null;
        this.m = bVar;
        this.n = b;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
    }

    public Resources getResources() {
        return this.c;
    }

    public b a(int i) {
        d = i;
        return this;
    }

    public int a() {
        return d;
    }

    public b a(float f) {
        this.e = f;
        return this;
    }

    public float b() {
        return this.e;
    }

    public b a(@Nullable Drawable drawable) {
        this.f = drawable;
        return this;
    }

    public b b(int i) {
        this.f = this.c.getDrawable(i);
        return this;
    }

    @Nullable
    public Drawable c() {
        return this.f;
    }

    public b a(@Nullable q.b bVar) {
        this.g = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    @Nullable
    public q.b d() {
        return this.g;
    }

    public b b(@Nullable Drawable drawable) {
        this.h = drawable;
        return this;
    }

    public b c(int i) {
        this.h = this.c.getDrawable(i);
        return this;
    }

    @Nullable
    public Drawable e() {
        return this.h;
    }

    public b b(@Nullable q.b bVar) {
        this.i = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    @Nullable
    public q.b f() {
        return this.i;
    }

    public b c(@Nullable Drawable drawable) {
        this.j = drawable;
        return this;
    }

    public b d(int i) {
        this.j = this.c.getDrawable(i);
        return this;
    }

    @Nullable
    public Drawable g() {
        return this.j;
    }

    public b c(@Nullable q.b bVar) {
        this.k = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    @Nullable
    public q.b h() {
        return this.k;
    }

    public b d(@Nullable Drawable drawable) {
        this.l = drawable;
        return this;
    }

    @Nullable
    public Drawable i() {
        return this.l;
    }

    public b d(@Nullable q.b bVar) {
        this.m = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    @Nullable
    public q.b j() {
        return this.m;
    }

    public b e(@Nullable q.b bVar) {
        this.n = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.o = null;
        return this;
    }

    @Nullable
    public q.b k() {
        return this.n;
    }

    public b a(@Nullable PointF pointF) {
        this.p = pointF;
        return this;
    }

    @Nullable
    public PointF l() {
        return this.p;
    }

    public b a(@Nullable ColorFilter colorFilter) {
        this.q = colorFilter;
        return this;
    }

    @Nullable
    public ColorFilter m() {
        return this.q;
    }

    public b e(@Nullable Drawable drawable) {
        this.r = drawable;
        return this;
    }

    @Nullable
    public Drawable n() {
        return this.r;
    }

    public b a(@Nullable List<Drawable> list) {
        this.s = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public b f(@Nullable Drawable drawable) {
        if (drawable == null) {
            this.s = null;
        } else {
            this.s = Arrays.asList(drawable);
        }
        return this;
    }

    @Nullable
    public List<Drawable> o() {
        return this.s;
    }

    public b g(@Nullable Drawable drawable) {
        if (drawable == null) {
            this.t = null;
        } else {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable);
            this.t = stateListDrawable;
        }
        return this;
    }

    @Nullable
    public Drawable p() {
        return this.t;
    }

    public b a(@Nullable e eVar) {
        this.u = eVar;
        return this;
    }

    @Nullable
    public e q() {
        return this.u;
    }

    private void t() {
        List<Drawable> list = this.s;
        if (list != null) {
            Iterator<Drawable> it = list.iterator();
            while (it.hasNext()) {
                h.a((Drawable) ZeusTransformUtils.preCheckCast(it.next(), Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    public a r() {
        t();
        return new a(this);
    }
}
