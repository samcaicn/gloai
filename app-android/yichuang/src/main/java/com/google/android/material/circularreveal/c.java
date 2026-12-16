package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CircularRevealWidget.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface c extends CircularRevealHelper.a {
    void a();

    void b();

    int getCircularRevealScrimColor();

    d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(d dVar);

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class d {
        public float a;
        public float b;
        public float c;

        private d() {
        }

        public d(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }

        public d(d dVar) {
            this(dVar.a, dVar.b, dVar.c);
        }

        public void a(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }

        public void a(d dVar) {
            a(dVar.a, dVar.b, dVar.c);
        }

        public boolean a() {
            return this.c == Float.MAX_VALUE;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends Property<c, d> {
        public static final Property<c, d> a = new b("circularReveal");

        @Override // android.util.Property
        public /* synthetic */ d get(c cVar) {
            return a((c) ZeusTransformUtils.preCheckCast(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.util.Property
        public /* synthetic */ void set(c cVar, d dVar) {
            a((c) ZeusTransformUtils.preCheckCast(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (d) ZeusTransformUtils.preCheckCast(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        private b(String str) {
            super(d.class, str);
        }

        public d a(c cVar) {
            return ((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRevealInfo();
        }

        public void a(c cVar, d dVar) {
            ((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setRevealInfo(dVar);
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements TypeEvaluator<d> {
        public static final TypeEvaluator<d> a = new a();
        private final d b = new d();

        @Override // android.animation.TypeEvaluator
        public /* synthetic */ d evaluate(float f, d dVar, d dVar2) {
            return a(f, (d) ZeusTransformUtils.preCheckCast(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (d) ZeusTransformUtils.preCheckCast(dVar2, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public d a(float f, d dVar, d dVar2) {
            this.b.a(com.google.android.material.c.a.a(dVar.a, dVar2.a, f), com.google.android.material.c.a.a(dVar.b, dVar2.b, f), com.google.android.material.c.a.a(dVar.c, dVar2.c, f));
            return this.b;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0135c extends Property<c, Integer> {
        public static final Property<c, Integer> a = new C0135c("circularRevealScrimColor");

        @Override // android.util.Property
        public /* synthetic */ Integer get(c cVar) {
            return a((c) ZeusTransformUtils.preCheckCast(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.util.Property
        public /* synthetic */ void set(c cVar, Integer num) {
            a((c) ZeusTransformUtils.preCheckCast(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        private C0135c(String str) {
            super(Integer.class, str);
        }

        public Integer a(c cVar) {
            return Integer.valueOf(((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCircularRevealScrimColor());
        }

        public void a(c cVar, Integer num) {
            ((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setCircularRevealScrimColor(num.intValue());
        }
    }
}
