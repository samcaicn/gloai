package com.lynx.tasm.animation.b_;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LayoutAnimationManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private WeakReference<LynxUI> a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private Rect r;
    private com.lynx.tasm.animation.b_.a s;
    private com.lynx.tasm.animation.b_.a t;
    private com.lynx.tasm.animation.b_.a u;
    private final SparseArray<f> v = new SparseArray<>(0);
    private float w = -1.0f;
    private boolean x = false;

    public void a(float f) {
        this.w = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LynxUI f() {
        WeakReference<LynxUI> weakReference = this.a;
        if (weakReference != null) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(weakReference.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SparseArray<f> g() {
        return this.v;
    }

    public void a(LynxUI lynxUI, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        String str;
        View view = lynxUI.getView();
        if (this.w == -1.0f) {
            this.w = view.getAlpha();
        }
        int sign = lynxUI.getSign();
        f fVar = (f) ZeusTransformUtils.preCheckCast(this.v.get(sign), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (fVar != null) {
            if (view.getAnimation() != null) {
                fVar.a(i, i2, i3, i4);
                return;
            }
            this.v.remove(sign);
        }
        com.lynx.tasm.animation.b_.a aVar = (lynxUI.getWidth() == 0 && lynxUI.getHeight() == 0) ? this.s : this.t;
        Animation animation = null;
        com.lynx.tasm.animation.b_.a aVar2 = this.u;
        if (aVar2 != null && aVar2.a() && i3 == 0 && i4 == 0) {
            a(lynxUI);
            return;
        }
        com.lynx.tasm.animation.b_.a aVar3 = this.u;
        if ((aVar3 == null || !aVar3.a()) && i3 == 0 && i4 == 0) {
            lynxUI.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
            return;
        }
        if (aVar != null) {
            float f = this.w;
            str = BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME;
            animation = aVar.b(lynxUI, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect, f);
        } else {
            str = BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME;
        }
        if (ZeusTransformUtils.instanceOf(animation, TranslateAnimation.class) && ZeusTransformUtils.instanceOf(lynxUI.getParent(), UIShadowProxy.class)) {
            view = ((LynxUI) ZeusTransformUtils.preCheckCast(lynxUI.getParent(), LynxUI.class, str)).getView();
        }
        View view2 = view;
        if (animation == null) {
            float f2 = this.w;
            if (f2 != -1.0f) {
                view2.setAlpha(f2);
            }
            WeakReference<LynxUI> weakReference = this.a;
            if (weakReference != null) {
                weakReference.clear();
            }
            lynxUI.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
            return;
        }
        this.a = new WeakReference<>(lynxUI);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.n = i9;
        this.o = i10;
        this.p = i11;
        this.q = i12;
        this.j = i13;
        this.k = i14;
        this.l = i15;
        this.m = i16;
        this.r = rect;
        if (lynxUI.getWidth() == 0 && lynxUI.getHeight() == 0) {
            animation.setAnimationListener(new a(this, "layout-animation-create"));
        } else {
            animation.setAnimationListener(new a(this, "layout-animation-update"));
        }
        if (ZeusTransformUtils.instanceOf(animation, glide.class)) {
            lynxUI.requestLayout();
        } else {
            lynxUI.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        }
        lynxUI.onBeforeAnimation(i, i2, i3, i4, i5, i6, i7, i8);
        view2.startAnimation(animation);
    }

    public void a() {
        WeakReference<LynxUI> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((LynxUI) ZeusTransformUtils.preCheckCast(this.a.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).updateLayout(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.n, this.o, this.p, this.q, this.j, this.k, this.l, this.m, this.r);
    }

    public void a(LynxUI lynxUI) {
        View view = lynxUI.getView();
        this.a = new WeakReference<>(lynxUI);
        Animation b2 = this.u.b(lynxUI, view.getLeft(), view.getTop(), view.getWidth(), view.getHeight(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Rect(), this.w);
        if (b2 == null) {
            lynxUI.updateLayout(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Rect());
        } else {
            b2.setAnimationListener(new a(this, "layout-animation-delete"));
            view.startAnimation(b2);
        }
    }

    /* compiled from: LayoutAnimationManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class b {
        private static Map<String, Object> a;

        static {
            HashMap hashMap = new HashMap();
            a = hashMap;
            hashMap.put("animation_type", "");
        }

        public static void a(LynxUI lynxUI, String str, String str2) {
            if (lynxUI == null || lynxUI.getEvents() == null || !lynxUI.getEvents().containsKey(str)) {
                return;
            }
            a.put("animation_type", str2);
            ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(new com.lynx.tasm.b_.b(lynxUI.getSign(), str, a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LayoutAnimationManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements Animation.AnimationListener {
        private WeakReference<c> a;
        private String b;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        public a(c cVar, String str) {
            this.a = new WeakReference<>(cVar);
            this.b = str;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            LynxUI f;
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.a.get(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar == null || (f = cVar.f()) == null) {
                return;
            }
            View view = glide.getView();
            b.a(f, "animationstart", this.b);
            String str = this.b;
            if (str == "layout-animation-create" || str == "layout-animation-update") {
                if (ZeusTransformUtils.instanceOf(animation, glide.class)) {
                    cVar.g().put(glide.getSign(), (f) ZeusTransformUtils.preCheckCast(animation, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return;
                } else {
                    if (ZeusTransformUtils.instanceOf(animation, h.class) && view.getLayerType() == 0) {
                        cVar.x = true;
                        view.setLayerType(2, null);
                        return;
                    }
                    return;
                }
            }
            if (str == "layout-animation-delete" && ZeusTransformUtils.instanceOf(animation, h.class) && view.getLayerType() == 0) {
                cVar.x = true;
                view.setLayerType(2, null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            LynxUI f;
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.a.get(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar == null || (f = cVar.f()) == null) {
                return;
            }
            View view = glide.getView();
            b.a(f, "animationend", this.b);
            String str = this.b;
            if (str != "layout-animation-create" && str != "layout-animation-update") {
                if (str == "layout-animation-delete") {
                    if (ZeusTransformUtils.instanceOf(animation, h.class) && cVar.x) {
                        view.setLayerType(0, null);
                        cVar.x = false;
                    }
                    glide.updateLayout(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Rect());
                    return;
                }
                return;
            }
            if (ZeusTransformUtils.instanceOf(animation, glide.class)) {
                cVar.g().remove(glide.getSign());
            } else if (ZeusTransformUtils.instanceOf(animation, h.class) && cVar.x) {
                view.setLayerType(0, null);
                cVar.x = false;
            }
        }
    }

    public com.lynx.tasm.animation.b_.a b() {
        if (this.s == null) {
            this.s = new d();
        }
        return this.s;
    }

    public com.lynx.tasm.animation.b_.a c() {
        if (this.t == null) {
            this.t = new g();
        }
        return this.t;
    }

    public com.lynx.tasm.animation.b_.a d() {
        if (this.u == null) {
            this.u = new e();
        }
        return this.u;
    }

    public boolean e() {
        com.lynx.tasm.animation.b_.a aVar;
        com.lynx.tasm.animation.b_.a aVar2;
        com.lynx.tasm.animation.b_.a aVar3 = this.s;
        return (aVar3 != null && aVar3.a()) || ((aVar = this.u) != null && aVar.a()) || ((aVar2 = this.t) != null && aVar2.a());
    }
}
