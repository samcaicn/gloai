package com.facebook.fresco.animation.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.fresco.animation.a.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: AnimationBackendDelegate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b<T extends a> implements a {

    @Nullable
    private T a;
    private int b;

    @Nullable
    private ColorFilter c;

    @Nullable
    private Rect d;

    public b(@Nullable T t) {
        T t2 = (T) ZeusTransformUtils.wrapperContextForParams(t, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = -1;
        this.a = t2;
    }

    @Override // com.facebook.fresco.animation.a.d
    public int e() {
        T t = this.a;
        if (t == null) {
            return 0;
        }
        return t.e();
    }

    @Override // com.facebook.fresco.animation.a.d
    public int c(int i) {
        T t = this.a;
        if (t == null) {
            return 0;
        }
        return t.c(i);
    }

    @Override // com.facebook.fresco.animation.a.d
    public int a() {
        T t = this.a;
        if (t == null) {
            return 0;
        }
        return t.a();
    }

    @Override // com.facebook.fresco.animation.a.a
    public boolean a(Drawable drawable, Canvas canvas, int i) {
        T t = this.a;
        return t != null && t.a(drawable, canvas, i);
    }

    @Override // com.facebook.fresco.animation.a.a
    public void a(int i) {
        T t = this.a;
        if (t != null) {
            t.a(i);
        }
        this.b = i;
    }

    @Override // com.facebook.fresco.animation.a.a
    public void a(ColorFilter colorFilter) {
        T t = this.a;
        if (t != null) {
            t.a(colorFilter);
        }
        this.c = colorFilter;
    }

    @Override // com.facebook.fresco.animation.a.a
    public void a(@Nullable Rect rect) {
        T t = this.a;
        if (t != null) {
            t.a(rect);
        }
        this.d = rect;
    }

    @Override // com.facebook.fresco.animation.a.a
    public void d() {
        T t = this.a;
        if (t != null) {
            t.d();
        }
    }

    @Override // com.facebook.fresco.animation.a.a
    public int b() {
        T t = this.a;
        if (t == null) {
            return -1;
        }
        return t.b();
    }

    @Override // com.facebook.fresco.animation.a.a
    public int c() {
        T t = this.a;
        if (t == null) {
            return -1;
        }
        return t.c();
    }

    @Nullable
    public T f() {
        return this.a;
    }

    @Override // com.facebook.fresco.animation.a.a
    public boolean b(int i) {
        T t = this.a;
        if (t != null) {
            return t.b(i);
        }
        return false;
    }
}
