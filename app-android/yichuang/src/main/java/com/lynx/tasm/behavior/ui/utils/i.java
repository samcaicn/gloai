package com.lynx.tasm.behavior.ui.utils;

import android.graphics.Matrix;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: TransformProps.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private static ThreadLocal<double[]> f = new ThreadLocal<double[]>() { // from class: com.lynx.tasm.behavior.ui.utils.i.1
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public double[] initialValue() {
            return new double[16];
        }
    };
    private h a;
    private float b;
    private float c;
    private Matrix d = new Matrix();
    private LinkedHashMap<String, Float> e = new LinkedHashMap<>();

    private static double k(float f2) {
        return (f2 * 3.141592653589793d) / 180.0d;
    }

    public i() {
        a();
    }

    public i(g.a aVar) {
        a();
        a(com.lynx.tasm.utils.d.a(aVar.b()));
        b(com.lynx.tasm.utils.d.a(aVar.c()));
        c(com.lynx.tasm.utils.d.a(aVar.d()));
        d(com.lynx.tasm.utils.d.a(aVar.g()));
        e(com.lynx.tasm.utils.d.a(aVar.e()));
        f(com.lynx.tasm.utils.d.a(aVar.f()));
        g(com.lynx.tasm.utils.d.a(aVar.h()));
        h(com.lynx.tasm.utils.d.a(aVar.i()));
    }

    public void a() {
        this.d.reset();
        this.e.clear();
    }

    public float b() {
        Float f2 = (Float) ZeusTransformUtils.preCheckCast(this.e.get("translateX"), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.0f;
    }

    public void a(float f2) {
        this.e.put("translateX", Float.valueOf(f2));
    }

    public float c() {
        Float f2 = (Float) ZeusTransformUtils.preCheckCast(this.e.get("translateY"), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.0f;
    }

    public void b(float f2) {
        this.e.put("translateY", Float.valueOf(f2));
    }

    public void c(float f2) {
        this.e.put("translateZ", Float.valueOf(f2));
    }

    public float d() {
        Float f2 = (Float) ZeusTransformUtils.preCheckCast(this.e.get("translateZ"), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.0f;
    }

    public float e() {
        Float f2 = (Float) ZeusTransformUtils.preCheckCast(this.e.get("rotate"), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.0f;
    }

    public void d(float f2) {
        this.e.put("rotate", Float.valueOf(f2));
    }

    public float f() {
        Float f2 = (Float) ZeusTransformUtils.preCheckCast(this.e.get("rotateX"), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.0f;
    }

    public void e(float f2) {
        this.e.put("rotateX", Float.valueOf(f2));
    }

    public float g() {
        Float f2 = (Float) ZeusTransformUtils.preCheckCast(this.e.get("rotateY"), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.0f;
    }

    public void f(float f2) {
        this.e.put("rotateY", Float.valueOf(f2));
    }

    public float h() {
        Float f2 = (Float) ZeusTransformUtils.preCheckCast(this.e.get("scaleX"), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 1.0f;
    }

    public void g(float f2) {
        this.e.put("scaleX", Float.valueOf(f2));
    }

    public float i() {
        Float f2 = (Float) ZeusTransformUtils.preCheckCast(this.e.get("scaleY"), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 1.0f;
    }

    public void h(float f2) {
        this.e.put("scaleY", Float.valueOf(f2));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x004e. Please report as an issue. */
    public Matrix a(float f2, float f3) {
        if (this.d == null) {
            this.d = new Matrix();
        }
        if (!this.d.isIdentity()) {
            return this.d;
        }
        Iterator<String> it = this.e.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(this.e.get(str), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1721943862:
                    if (str.equals("translateX")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1721943861:
                    if (str.equals("translateY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -925180581:
                    if (str.equals("rotate")) {
                        c = 2;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c = 3;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.d.preTranslate(floatValue, 0.0f);
                    break;
                case 1:
                    this.d.preTranslate(0.0f, floatValue);
                    break;
                case 2:
                    this.d.preRotate(floatValue, f2, f3);
                    break;
                case 3:
                    this.d.preScale(floatValue, 1.0f, f2, f3);
                    break;
                case 4:
                    this.d.preScale(1.0f, floatValue, f2, f3);
                    break;
            }
        }
        return this.d;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0046. Please report as an issue. */
    public void a(double[] dArr) {
        double[] dArr2 = glide.get();
        com.lynx.tasm.utils.g.a(dArr);
        Iterator<String> it = this.e.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.lynx.tasm.utils.g.a(dArr2);
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(this.e.get(str), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1721943862:
                    if (str.equals("translateX")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1721943861:
                    if (str.equals("translateY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1721943860:
                    if (str.equals("translateZ")) {
                        c = 2;
                        break;
                    }
                    break;
                case -925180581:
                    if (str.equals("rotate")) {
                        c = 3;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c = 4;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1384173149:
                    if (str.equals("rotateX")) {
                        c = 6;
                        break;
                    }
                    break;
                case 1384173150:
                    if (str.equals("rotateY")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1384173151:
                    if (str.equals("rotateZ")) {
                        c = '\b';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    com.lynx.tasm.utils.g.a(dArr2, floatValue, 0.0d);
                    break;
                case 1:
                    com.lynx.tasm.utils.g.a(dArr2, 0.0d, floatValue);
                    break;
                case 2:
                    com.lynx.tasm.utils.g.a(dArr2, 0.0d, 0.0d, floatValue);
                    break;
                case 3:
                case '\b':
                    com.lynx.tasm.utils.g.e(dArr2, k(floatValue));
                    break;
                case 4:
                    com.lynx.tasm.utils.g.a(dArr2, floatValue);
                    break;
                case 5:
                    com.lynx.tasm.utils.g.b(dArr2, floatValue);
                    break;
                case 6:
                    com.lynx.tasm.utils.g.c(dArr2, k(floatValue));
                    break;
                case 7:
                    com.lynx.tasm.utils.g.d(dArr2, k(floatValue));
                    break;
            }
            com.lynx.tasm.utils.g.a(dArr, dArr, dArr2);
        }
    }

    public void a(h hVar) {
        this.a = hVar;
    }

    public float j() {
        return this.b;
    }

    public void i(float f2) {
        this.b = f2;
    }

    public float k() {
        return this.c;
    }

    public void j(float f2) {
        this.c = f2;
    }

    public static i a(List<j> list, float f2, float f3, float f4, float f5, float f6, float f7) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i iVar = new i();
        if (list2 != null && !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                j jVar = (j) ZeusTransformUtils.preCheckCast(it.next(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int a = jVar.a();
                if (a != 1) {
                    if (a == 2) {
                        boolean c = jVar.c();
                        float b = jVar.b();
                        if (c) {
                            b *= f6;
                        }
                        iVar.a(b);
                    } else if (a == 4) {
                        boolean c2 = jVar.c();
                        float b2 = jVar.b();
                        if (c2) {
                            b2 *= f7;
                        }
                        iVar.b(b2);
                    } else if (a == 8) {
                        boolean c3 = jVar.c();
                        float b3 = jVar.b();
                        if (c3) {
                            b3 *= f4;
                        }
                        iVar.c(b3);
                    } else if (a != 16) {
                        if (a != 32) {
                            if (a == 64) {
                                iVar.e(jVar.b());
                            } else if (a == 128) {
                                iVar.f(jVar.b());
                            } else if (a != 256) {
                                if (a == 512) {
                                    iVar.g(jVar.b());
                                    iVar.h(jVar.d());
                                } else if (a == 1024) {
                                    iVar.g(jVar.b());
                                } else if (a == 2048) {
                                    iVar.h(jVar.b());
                                } else {
                                    LLog.c();
                                    return null;
                                }
                            }
                        }
                        iVar.d(jVar.b());
                    }
                }
                iVar.a(jVar.c() ? jVar.b() * f6 : jVar.b());
                iVar.b(jVar.e() ? jVar.d() * f7 : jVar.d());
                iVar.c(jVar.f());
            }
        }
        return iVar;
    }

    public static i a(h hVar, float f2, float f3) {
        i iVar = new i();
        iVar.a(hVar);
        iVar.i(f2 * 0.5f);
        iVar.j(0.5f * f3);
        if (hVar != null && hVar != h.a) {
            if (hVar.b()) {
                float g = hVar.g();
                if (hVar.d()) {
                    g *= f2;
                }
                iVar.i(g);
            }
            if (hVar.c()) {
                float h = hVar.h();
                if (hVar.e()) {
                    h *= f3;
                }
                iVar.j(h);
            }
        }
        return iVar;
    }
}
