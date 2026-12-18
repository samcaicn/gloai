package com.lynx.tasm.behavior.ui;

import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: UIExposure.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private Rect e;
    private final int[] f;
    private ViewTreeObserver.OnGlobalLayoutListener g;
    private ViewTreeObserver.OnScrollChangedListener h;
    private ViewTreeObserver.OnDrawListener i;
    private final String j = "Lynx.UIExposure";
    private final HashMap<String, WeakReference<LynxBaseUI>> a = new HashMap<>();
    private HashSet<a> d = new HashSet<>();
    private HashSet<a> c = new HashSet<>();
    private WeakReference<UIBody> b = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UIExposure.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private final String a;
        private final String b;
        private final int c;
        private final ReadableMap d;

        a(LynxBaseUI lynxBaseUI) {
            this.a = lynxBaseUI.getExposureID();
            if (lynxBaseUI.getExposureScene() == null) {
                this.b = "";
            } else {
                this.b = lynxBaseUI.getExposureScene();
            }
            this.c = lynxBaseUI.getSign();
            this.d = lynxBaseUI.getDataset();
        }

        public int a() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this.c == aVar.c && this.b.equals(aVar.b) && this.a.equals(aVar.a);
        }

        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        public HashMap<String, Object> b() {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("exposure-id", this.a);
            hashMap.put("exposure-scene", this.b);
            hashMap.put("dataset", this.d);
            return hashMap;
        }
    }

    public f() {
        this.e = null;
        this.e = new Rect();
        DisplayMetrics a2 = DisplayMetricsHolder.a();
        if (a2 != null) {
            this.e = new Rect(0, 0, a2.widthPixels, a2.heightPixels);
        } else {
            LLog.e("Lynx.UIExposure", "Init mWindowRect failed since DisplayMetrics is null");
        }
        this.f = new int[2];
    }

    private void a(View view, Rect rect) {
        view.getLocationOnScreen(this.f);
        int[] iArr = this.f;
        rect.offset(iArr[0], iArr[1]);
    }

    private Rect c(LynxBaseUI lynxBaseUI) {
        Rect rect = new Rect();
        if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class)) {
            a(((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView(), rect);
            rect.set(rect.left, rect.top, rect.left + lynxBaseUI.getWidth(), rect.top + lynxBaseUI.getHeight());
        } else if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxFlattenUI.class)) {
            LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI();
            while (!ZeusTransformUtils.instanceOf(parentBaseUI, LynxUI.class)) {
                parentBaseUI = parentBaseUI.getParentBaseUI();
            }
            if (parentBaseUI != null) {
                View view = ((LynxUI) ZeusTransformUtils.preCheckCast(parentBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
                a(view, rect);
                rect.offset(-view.getScrollX(), -view.getScrollY());
                rect.offset(lynxBaseUI.getLeft(), lynxBaseUI.getTop());
                rect.set(rect.left, rect.top, rect.left + lynxBaseUI.getWidth(), rect.top + lynxBaseUI.getHeight());
            }
        }
        return rect;
    }

    private static boolean a(View view) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() == 0.0f) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isAttachedToWindow();
        }
        return view.getWindowToken() != null;
    }

    private boolean d(LynxBaseUI lynxBaseUI) {
        ArrayList arrayList = new ArrayList();
        for (LynxBaseUI lynxBaseUI2 = lynxBaseUI; lynxBaseUI2 != null && lynxBaseUI2 != this.b.get(); lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI2.getParent(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            if (ZeusTransformUtils.instanceOf(lynxBaseUI2, LynxUI.class) && !a(((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI2, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView())) {
                return false;
            }
            if (lynxBaseUI2.isScrollContainer()) {
                arrayList.add(lynxBaseUI2);
            }
        }
        Rect c = c(lynxBaseUI);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!c.intersect(c((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
                return false;
            }
        }
        Rect c2 = c((LynxBaseUI) ZeusTransformUtils.preCheckCast(this.b.get(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (this.e == null) {
            DisplayMetrics a2 = DisplayMetricsHolder.a();
            if (a2 != null) {
                this.e = new Rect(0, 0, a2.widthPixels, a2.heightPixels);
            } else {
                LLog.e("Lynx.UIExposure", "inWindow func init mWindowRect failed since DisplayMetrics is null");
            }
        }
        if (this.e != null) {
            return c.intersect(c2) && c.intersect(this.e);
        }
        return c.intersect(c2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        TraceEvent.a("UIExposure.exposureHandler");
        Iterator<String> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(this.a.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI != null && d(lynxBaseUI)) {
                this.c.add(new a(lynxBaseUI));
            }
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.d);
        hashSet.removeAll(this.c);
        HashSet hashSet2 = new HashSet();
        hashSet2.addAll(this.c);
        hashSet2.removeAll(this.d);
        this.d = this.c;
        this.c = new HashSet<>();
        if (!hashSet.isEmpty()) {
            LynxView lynxView = (LynxView) ZeusTransformUtils.preCheckCast(((UIBody) ZeusTransformUtils.preCheckCast(this.b.get(), UIBody.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxView.enableJSRuntime()) {
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    javaOnlyArray.pushMap(a((a) ZeusTransformUtils.preCheckCast(it2.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
                JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                javaOnlyArray2.add(javaOnlyArray);
                lynxView.sendGlobalEvent("disexposure", javaOnlyArray2);
            } else {
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    a aVar = (a) ZeusTransformUtils.preCheckCast(it3.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    LynxBaseUI b = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxView.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o().b(aVar.a());
                    if (b != null && b.getEvents() != null && b.getEvents().containsKey("disexposure")) {
                        ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(new com.lynx.tasm.b_.c(b.getSign(), "disexposure", aVar.b()));
                    }
                }
            }
        }
        if (!hashSet2.isEmpty()) {
            LynxView lynxView2 = (LynxView) ZeusTransformUtils.preCheckCast(((UIBody) ZeusTransformUtils.preCheckCast(this.b.get(), UIBody.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxView2.enableJSRuntime()) {
                JavaOnlyArray javaOnlyArray3 = new JavaOnlyArray();
                Iterator it4 = hashSet2.iterator();
                while (it4.hasNext()) {
                    javaOnlyArray3.add(a((a) ZeusTransformUtils.preCheckCast(it4.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
                JavaOnlyArray javaOnlyArray4 = new JavaOnlyArray();
                javaOnlyArray4.add(javaOnlyArray3);
                lynxView2.sendGlobalEvent("exposure", javaOnlyArray4);
            } else {
                Iterator it5 = hashSet2.iterator();
                while (it5.hasNext()) {
                    a aVar2 = (a) ZeusTransformUtils.preCheckCast(it5.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    LynxBaseUI b2 = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxView2.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o().b(aVar2.a());
                    if (b2 != null && b2.getEvents() != null && b2.getEvents().containsKey("exposure")) {
                        ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b2.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(new com.lynx.tasm.b_.c(b2.getSign(), "exposure", aVar2.b()));
                    }
                }
            }
        }
        TraceEvent.b("UIExposure.exposureHandler");
    }

    private void d() {
        ViewTreeObserver viewTreeObserver = ((UIBody) ZeusTransformUtils.preCheckCast(this.b.get(), UIBody.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().getViewTreeObserver();
        this.g = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.lynx.tasm.behavior.ui.f.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                glide.this.c();
            }
        };
        this.h = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.lynx.tasm.behavior.ui.f.2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                glide.this.c();
            }
        };
        this.i = new ViewTreeObserver.OnDrawListener() { // from class: com.lynx.tasm.behavior.ui.f.3
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public void onDraw() {
                glide.this.c();
            }
        };
        viewTreeObserver.addOnGlobalLayoutListener(this.g);
        viewTreeObserver.addOnScrollChangedListener(this.h);
        viewTreeObserver.addOnDrawListener(this.i);
    }

    public boolean a(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI.getExposureID() == null) {
            return false;
        }
        this.a.put(lynxBaseUI.getExposureScene() + "_" + lynxBaseUI.getExposureID(), new WeakReference<>(lynxBaseUI));
        if (this.a.size() == 1) {
            d();
        }
        return true;
    }

    public void b(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI.getExposureID() != null) {
            String str = lynxBaseUI.getExposureScene() + "_" + lynxBaseUI.getExposureID();
            if (this.a.get(str) == null) {
                return;
            }
            if (((LynxBaseUI) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(this.a.get(str), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                this.a.remove(str);
            }
            if (this.a.isEmpty()) {
                b();
            }
        }
    }

    public void a(UIBody uIBody) {
        if (this.b == null) {
            this.b = new WeakReference<>(uIBody);
        }
    }

    private JavaOnlyMap a(a aVar) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("exposure-id", aVar.a);
        javaOnlyMap.put("exposureID", aVar.a);
        javaOnlyMap.put("exposure-scene", aVar.b);
        javaOnlyMap.put("exposureScene", aVar.b);
        javaOnlyMap.put("sign", String.valueOf(aVar.c));
        javaOnlyMap.put("dataSet", aVar.d);
        javaOnlyMap.put("dataset", aVar.d);
        return javaOnlyMap;
    }

    public void a() {
        this.a.clear();
        b();
    }

    public void b() {
        ViewTreeObserver viewTreeObserver = ((UIBody) ZeusTransformUtils.preCheckCast(this.b.get(), UIBody.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().getViewTreeObserver();
        viewTreeObserver.removeOnGlobalLayoutListener(this.g);
        viewTreeObserver.removeOnScrollChangedListener(this.h);
        viewTreeObserver.removeOnDrawListener(this.i);
    }
}
