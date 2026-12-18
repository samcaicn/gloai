package com.lynx.tasm.animation.a_;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.behavior.ui.utils.h;
import com.lynx.tasm.behavior.ui.utils.i;
import com.lynx.tasm.behavior.ui.utils.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: LynxKeyframeAnimator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static Map<d, Float> a;
    private WeakReference<LynxUI> c;
    private WeakReference<View> d;
    private f b = new f();
    private HashMap<String, Object> e = new HashMap<>();
    private long f = -1;
    private C0150b g = null;
    private ObjectAnimator[] h = null;
    private e i = e.IDLE;
    private com.lynx.tasm.animation.a j = null;

    /* compiled from: LynxKeyframeAnimator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxKeyframeAnimator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum d {
        TRANSLATE_X(0),
        TRANSLATE_Y(1),
        TRANSLATE_Z(2),
        ROTATE_X(3),
        ROTATE_Y(4),
        ROTATE_Z(5),
        SCALE_X(6),
        SCALE_Y(7),
        OPACITY(8),
        BG_COLOR(9);

        private final int k;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        d(int i) {
            this.k = i;
        }

        public int a() {
            return this.k;
        }

        public boolean b() {
            return this.k <= SCALE_Y.a();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        d dVar = d.TRANSLATE_X;
        Float valueOf = Float.valueOf(0.0f);
        hashMap.put(dVar, valueOf);
        a.put(d.TRANSLATE_Y, valueOf);
        a.put(d.TRANSLATE_Z, valueOf);
        a.put(d.ROTATE_X, valueOf);
        a.put(d.ROTATE_Y, valueOf);
        a.put(d.ROTATE_Z, valueOf);
        Map<d, Float> map = a;
        d dVar2 = d.SCALE_X;
        Float valueOf2 = Float.valueOf(1.0f);
        map.put(dVar2, valueOf2);
        a.put(d.SCALE_Y, valueOf2);
        a.put(d.OPACITY, valueOf2);
        a.put(d.BG_COLOR, valueOf);
    }

    /* compiled from: LynxKeyframeAnimator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum e {
        IDLE,
        RUNNING,
        PAUSED,
        CANCELED,
        DESTROYED;

        public static e valueOf(String str) {
            return (e) ZeusTransformUtils.preCheckCast(Enum.valueOf(e.class, str), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxKeyframeAnimator.java */
    /* renamed from: com.lynx.tasm.animation.a_.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class C0150b {
        public ArrayList<Keyframe> a;
        public ArrayList<Keyframe> b;
        public ArrayList<Keyframe> c;
        public ArrayList<Keyframe> d;
        public ArrayList<Keyframe> e;
        public ArrayList<Keyframe> f;
        public ArrayList<Keyframe> g;
        public ArrayList<Keyframe> h;
        public ArrayList<Keyframe> i;
        public ArrayList<Keyframe> j;
        public boolean k;
        public boolean l;
        public Set<d> m;
        public Set<d> n;
        PropertyValuesHolder[] o;
        PropertyValuesHolder[] p;

        private C0150b() {
            this.a = new ArrayList<>();
            this.b = new ArrayList<>();
            this.c = new ArrayList<>();
            this.d = new ArrayList<>();
            this.e = new ArrayList<>();
            this.f = new ArrayList<>();
            this.g = new ArrayList<>();
            this.h = new ArrayList<>();
            this.i = new ArrayList<>();
            this.j = new ArrayList<>();
            this.k = false;
            this.l = false;
            this.m = new HashSet();
            this.n = new HashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxKeyframeAnimator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class f {
        private long a;

        private f() {
            this.a = -1L;
        }

        public void a() {
            if (this.a == -1) {
                this.a = System.currentTimeMillis();
            }
        }

        public long b() {
            if (this.a == -1) {
                return 0L;
            }
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            this.a = -1L;
            return currentTimeMillis;
        }
    }

    public b(View view, LynxUI lynxUI) {
        this.c = new WeakReference<>(lynxUI);
        this.d = new WeakReference<>(view);
    }

    public void a(com.lynx.tasm.animation.a aVar) {
        LLog.a(this.j == null || aVar.a().equals(this.j.a()));
        if (k() == null) {
            return;
        }
        int i = AnonymousClass3.a[this.i.ordinal()];
        if (i == 1 || i == 2) {
            if ((!aVar.a(this.j) || this.i == e.CANCELED) && aVar.k() >= 0 && aVar.b() > 0) {
                e(aVar);
                return;
            }
            return;
        }
        if (i == 3 || i == 4) {
            if (!aVar.a(this.j) || f()) {
                if (aVar.b(this.j)) {
                    if (this.i == e.PAUSED) {
                        d(aVar);
                        return;
                    } else {
                        c(aVar);
                        return;
                    }
                }
                h();
                a(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxKeyframeAnimator.java */
    /* renamed from: com.lynx.tasm.animation.a_.b$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            a = iArr;
            try {
                iArr[e.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e.RUNNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void a() {
        h();
        m();
        this.i = e.DESTROYED;
    }

    private boolean f() {
        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(this.c.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return g() && lynxUI != null && lynxUI.hasSizeChanged();
    }

    public void a(String str, Object obj) {
        if (this.e.containsKey(str)) {
            this.e.put(str, obj);
        }
        if (str.equals("BackgroundColor") && this.e.containsKey("Color")) {
            this.e.put("Color", obj);
        }
    }

    public void b() {
        o();
    }

    public void c() {
        ObjectAnimator[] objectAnimatorArr = this.h;
        if (objectAnimatorArr != null) {
            for (ObjectAnimator objectAnimator : objectAnimatorArr) {
                objectAnimator.removeAllListeners();
            }
        }
    }

    public boolean d() {
        return this.i == e.RUNNING;
    }

    public com.lynx.tasm.animation.a e() {
        return this.j;
    }

    private boolean b(com.lynx.tasm.animation.a aVar) {
        if (this.f == -1) {
            return false;
        }
        return System.currentTimeMillis() - this.f >= ((((double) aVar.k()) > 9.99999999E8d ? 1 : (((double) aVar.k()) == 9.99999999E8d ? 0 : -1)) >= 0 ? Long.MAX_VALUE : (aVar.b() * ((long) (aVar.k() + 1))) + aVar.c());
    }

    private boolean g() {
        C0150b c0150b = this.g;
        if (c0150b != null && c0150b.k) {
            return true;
        }
        h transformOriginStr = k().getTransformOriginStr();
        return transformOriginStr != null && transformOriginStr.f();
    }

    private void c(com.lynx.tasm.animation.a aVar) {
        LLog.a(aVar.n() == 0);
        LLog.a(this.i == e.RUNNING);
        this.i = e.PAUSED;
        if (this.h != null && Build.VERSION.SDK_INT >= 19) {
            for (ObjectAnimator objectAnimator : this.h) {
                objectAnimator.pause();
            }
        }
        if (!b(aVar)) {
            this.b.a();
        }
        this.j = aVar;
    }

    private void d(com.lynx.tasm.animation.a aVar) {
        LLog.a(aVar.n() == 1);
        LLog.a(this.i == e.PAUSED);
        this.i = e.RUNNING;
        if (this.h != null && Build.VERSION.SDK_INT >= 19) {
            for (ObjectAnimator objectAnimator : this.h) {
                objectAnimator.resume();
            }
        }
        this.f += this.b.b();
        this.j = aVar;
    }

    private void h() {
        if (this.i == e.RUNNING || this.i == e.PAUSED) {
            ObjectAnimator[] objectAnimatorArr = this.h;
            if (objectAnimatorArr != null && objectAnimatorArr.length > 0 && Build.VERSION.SDK_INT >= 19) {
                for (ObjectAnimator objectAnimator : this.h) {
                    objectAnimator.cancel();
                }
            }
            this.h = null;
            this.i = e.CANCELED;
        }
    }

    private void i() {
        LLog.a(this.i == e.IDLE || this.i == e.CANCELED);
        this.i = e.RUNNING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        LLog.a(this.i == e.RUNNING);
        this.i = e.IDLE;
    }

    private void e(com.lynx.tasm.animation.a aVar) {
        BackgroundDrawable backgroundDrawable;
        int i = 1;
        LLog.a(this.i == e.IDLE || this.i == e.CANCELED);
        View l = l();
        LynxUI k = k();
        if (l == null || k == null || aVar == null) {
            return;
        }
        if ((this.g == null || f()) && !a(k, aVar)) {
            LLog.e("Lynx", "Keyframes input error.");
            return;
        }
        if (this.f != -1 && aVar.n() == 1) {
            this.f += this.b.b();
        }
        BackgroundDrawable n = n();
        int i2 = 2;
        int i3 = n != null ? 2 : 1;
        ObjectAnimator[] objectAnimatorArr = new ObjectAnimator[i3];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            C0150b c0150b = this.g;
            PropertyValuesHolder[] propertyValuesHolderArr = i4 == i ? c0150b.p : c0150b.o;
            if (propertyValuesHolderArr == null) {
                backgroundDrawable = n;
            } else {
                ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(i4 == i ? n : l, propertyValuesHolderArr);
                ofPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.a_.b.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(b.this.c.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (lynxUI == null || !ZeusTransformUtils.instanceOf(lynxUI.getParent(), UIShadowProxy.class)) {
                            return;
                        }
                        ((UIShadowProxy) ZeusTransformUtils.preCheckCast((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxUI.getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
                    }
                });
                objectAnimatorArr[i4] = ofPropertyValuesHolder;
                ofPropertyValuesHolder.setDuration(aVar.b());
                ofPropertyValuesHolder.setRepeatCount(aVar.k());
                if (com.lynx.tasm.animation.a_.d(aVar)) {
                    ofPropertyValuesHolder.setRepeatMode(i2);
                } else {
                    ofPropertyValuesHolder.setRepeatMode(i);
                }
                ofPropertyValuesHolder.setInterpolator(com.lynx.tasm.animation.b_.a(aVar));
                if (aVar.c() == 0 || !com.lynx.tasm.animation.a_.f(aVar)) {
                    backgroundDrawable = n;
                } else {
                    ObjectAnimator clone = ofPropertyValuesHolder.clone();
                    backgroundDrawable = n;
                    clone.setDuration(10000000L);
                    clone.addListener(new g());
                    clone.start();
                }
                i5++;
                ofPropertyValuesHolder.setStartDelay(aVar.c());
                if (this.f != -1) {
                    long currentTimeMillis = System.currentTimeMillis() - this.f;
                    if (currentTimeMillis < aVar.c()) {
                        ofPropertyValuesHolder.setStartDelay(aVar.c() - currentTimeMillis);
                    } else {
                        ofPropertyValuesHolder.setCurrentPlayTime(currentTimeMillis - aVar.c());
                    }
                }
                ofPropertyValuesHolder.start();
            }
            i4++;
            n = backgroundDrawable;
            i = 1;
            i2 = 2;
        }
        if (i5 == 0) {
            this.h = null;
        } else if (i5 == i3) {
            this.h = objectAnimatorArr;
        } else {
            this.h = new ObjectAnimator[i5];
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                ObjectAnimator objectAnimator = objectAnimatorArr[i7];
                if (objectAnimator != null) {
                    this.h[i6] = objectAnimator;
                    i6++;
                }
            }
        }
        o();
        if (this.f == -1) {
            this.f = System.currentTimeMillis();
        }
        if (!b(aVar)) {
            if (this.i == e.IDLE) {
                a.b(k, "animationstart", aVar.a());
            }
            i();
            if (aVar.n() == 0) {
                c(aVar);
            }
        }
        this.j = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LynxUI k() {
        return (LynxUI) ZeusTransformUtils.preCheckCast(this.c.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private View l() {
        return (View) ZeusTransformUtils.preCheckCast(this.d.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private PropertyValuesHolder a(ArrayList<Keyframe> arrayList, String str) {
        return PropertyValuesHolder.ofKeyframe(str, (Keyframe[]) arrayList.toArray(new Keyframe[arrayList.size()]));
    }

    private void a(float f2, d dVar, C0150b c0150b) {
        if (f2 == 0.0f) {
            c0150b.m.add(dVar);
        }
        if (f2 == 1.0f) {
            c0150b.n.add(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0018 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m() {
        /*
            r8 = this;
            android.view.View r0 = r8.l()
            com.lynx.tasm.behavior.ui.LynxUI r1 = r8.k()
            if (r1 == 0) goto Lca
            if (r0 != 0) goto Le
            goto Lca
        Le:
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r8.e
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L18:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lca
            java.lang.Object r3 = r2.next()
            java.lang.Class<java.util.Map$Entry> r4 = java.util.Map.Entry.class
            java.lang.String r5 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r5)
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r6, r5)
            java.lang.String r4 = (java.lang.String) r4
            r4.hashCode()
            r6 = -1
            int r7 = r4.hashCode()
            switch(r7) {
                case -1238332596: goto L65;
                case 63357246: goto L5a;
                case 65290051: goto L4f;
                case 290107061: goto L44;
                default: goto L43;
            }
        L43:
            goto L6f
        L44:
            java.lang.String r7 = "BackgroundColor"
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L4d
            goto L6f
        L4d:
            r6 = 3
            goto L6f
        L4f:
            java.lang.String r7 = "Color"
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L58
            goto L6f
        L58:
            r6 = 2
            goto L6f
        L5a:
            java.lang.String r7 = "Alpha"
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L63
            goto L6f
        L63:
            r6 = 1
            goto L6f
        L65:
            java.lang.String r7 = "Transform"
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L6e
            goto L6f
        L6e:
            r6 = 0
        L6f:
            switch(r6) {
                case 0: goto Lb5;
                case 1: goto La0;
                case 2: goto L87;
                case 3: goto L73;
                default: goto L72;
            }
        L72:
            goto L18
        L73:
            java.lang.Object r3 = r3.getValue()
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.setBackgroundColor(r3)
            goto L18
        L87:
            com.lynx.tasm.behavior.ui.utils.BackgroundDrawable r4 = r8.n()
            java.lang.Object r3 = r3.getValue()
            java.lang.Class<java.lang.Integer> r6 = java.lang.Integer.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r6, r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r4.setColor(r3)
            goto L18
        La0:
            java.lang.Object r3 = r3.getValue()
            java.lang.Class<java.lang.Float> r4 = java.lang.Float.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r5)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            r0.setAlpha(r3)
            goto L18
        Lb5:
            com.lynx.tasm.behavior.ui.utils.a r4 = r1.getBackgroundManager()
            java.lang.Object r3 = r3.getValue()
            java.lang.Class<java.util.List> r6 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r6, r5)
            java.util.List r3 = (java.util.List) r3
            r4.a(r3)
            goto L18
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.animation.a_.b.m():void");
    }

    private void b(String str, Object obj) {
        if (this.e.containsKey(str)) {
            return;
        }
        this.e.put(str, obj);
    }

    private boolean a(LynxUI lynxUI, com.lynx.tasm.animation.a aVar) {
        AnonymousClass1 anonymousClass1;
        ReadableMap keyframes = lynxUI.getKeyframes(aVar.a());
        if (keyframes == null) {
            return false;
        }
        AnonymousClass1 anonymousClass12 = null;
        C0150b c0150b = new C0150b();
        ReadableMapKeySetIterator keySetIterator = keyframes.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            float parseFloat = Float.parseFloat(nextKey);
            float f2 = 1.0f;
            if (com.lynx.tasm.animation.a_.c(aVar)) {
                parseFloat = 1.0f - parseFloat;
            }
            ReadableMap map = keyframes.getMap(nextKey);
            ReadableMapKeySetIterator keySetIterator2 = map.keySetIterator();
            while (keySetIterator2.hasNextKey()) {
                String nextKey2 = keySetIterator2.nextKey();
                if (nextKey2.equals("opacity")) {
                    b("Alpha", Float.valueOf(l().getAlpha()));
                    a(parseFloat, d.OPACITY, c0150b);
                    float f3 = (float) map.getDouble(nextKey2);
                    if (f3 < 0.0f || f3 > f2) {
                        return false;
                    }
                    c0150b.a.add(Keyframe.ofFloat(parseFloat, f3));
                    anonymousClass1 = anonymousClass12;
                } else if (nextKey2.equals("transform")) {
                    b("Transform", lynxUI.getTransformRaws());
                    List<j> a2 = j.a(map.getArray(nextKey2));
                    float fontSize = ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().getFontSize();
                    float fontSize2 = lynxUI.getFontSize();
                    float latestWidth = ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().getLatestWidth();
                    float latestHeight = ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().getLatestHeight();
                    float latestWidth2 = lynxUI.getLatestWidth();
                    float latestHeight2 = lynxUI.getLatestHeight();
                    String str = BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME;
                    i a3 = i.a(a2, fontSize, fontSize2, latestWidth, latestHeight, latestWidth2, latestHeight2);
                    if (a3 == null) {
                        return false;
                    }
                    c0150b.l = true;
                    if (j.a(a2)) {
                        c0150b.k = true;
                    }
                    Iterator<j> it = a2.iterator();
                    while (it.hasNext()) {
                        String str2 = str;
                        int a4 = ((j) ZeusTransformUtils.preCheckCast(it.next(), j.class, str2)).a();
                        if (a4 != 1) {
                            if (a4 == 2) {
                                a(parseFloat, d.TRANSLATE_X, c0150b);
                                c0150b.b.add(Keyframe.ofFloat(parseFloat, a3.b()));
                            } else if (a4 != 4) {
                                if (a4 != 8) {
                                    if (a4 != 16) {
                                        if (a4 != 32) {
                                            if (a4 == 64) {
                                                a(parseFloat, d.ROTATE_X, c0150b);
                                                c0150b.f.add(Keyframe.ofFloat(parseFloat, a3.f()));
                                            } else if (a4 == 128) {
                                                a(parseFloat, d.ROTATE_Y, c0150b);
                                                c0150b.g.add(Keyframe.ofFloat(parseFloat, a3.g()));
                                            } else if (a4 != 256) {
                                                if (a4 == 512) {
                                                    a(parseFloat, d.SCALE_X, c0150b);
                                                    c0150b.h.add(Keyframe.ofFloat(parseFloat, a3.h()));
                                                    a(parseFloat, d.SCALE_Y, c0150b);
                                                    c0150b.i.add(Keyframe.ofFloat(parseFloat, a3.i()));
                                                } else if (a4 == 1024) {
                                                    a(parseFloat, d.SCALE_X, c0150b);
                                                    c0150b.h.add(Keyframe.ofFloat(parseFloat, a3.h()));
                                                } else if (a4 == 2048) {
                                                    a(parseFloat, d.SCALE_Y, c0150b);
                                                    c0150b.i.add(Keyframe.ofFloat(parseFloat, a3.i()));
                                                }
                                            }
                                        }
                                        a(parseFloat, d.ROTATE_Z, c0150b);
                                        c0150b.e.add(Keyframe.ofFloat(parseFloat, a3.e()));
                                    }
                                } else if (Build.VERSION.SDK_INT >= 21) {
                                    lynxUI.getView().setOutlineProvider(null);
                                    a(parseFloat, d.TRANSLATE_Z, c0150b);
                                    c0150b.d.add(Keyframe.ofFloat(parseFloat, a3.d()));
                                }
                                str = str2;
                            } else {
                                a(parseFloat, d.TRANSLATE_Y, c0150b);
                                c0150b.c.add(Keyframe.ofFloat(parseFloat, a3.c()));
                            }
                            str = str2;
                        }
                        a(parseFloat, d.TRANSLATE_X, c0150b);
                        c0150b.b.add(Keyframe.ofFloat(parseFloat, a3.b()));
                        a(parseFloat, d.TRANSLATE_Y, c0150b);
                        c0150b.c.add(Keyframe.ofFloat(parseFloat, a3.c()));
                        if (Build.VERSION.SDK_INT >= 21) {
                            lynxUI.getView().setOutlineProvider(null);
                            a(parseFloat, d.TRANSLATE_Z, c0150b);
                            c0150b.d.add(Keyframe.ofFloat(parseFloat, a3.d()));
                            str = str2;
                        }
                        a(parseFloat, d.ROTATE_Z, c0150b);
                        c0150b.e.add(Keyframe.ofFloat(parseFloat, a3.e()));
                        str = str2;
                    }
                    anonymousClass1 = null;
                } else {
                    anonymousClass1 = anonymousClass12;
                    if (nextKey2.equals("background-color")) {
                        if (n() == null) {
                            b("BackgroundColor", Integer.valueOf(lynxUI.getBackgroundColor()));
                        } else {
                            b("Color", Integer.valueOf(lynxUI.getBackgroundColor()));
                        }
                        a(parseFloat, d.BG_COLOR, c0150b);
                        c0150b.j.add(Keyframe.ofInt(parseFloat, map.getInt(nextKey2)));
                    }
                    anonymousClass12 = anonymousClass1;
                    f2 = 1.0f;
                }
                anonymousClass12 = anonymousClass1;
                f2 = 1.0f;
            }
        }
        if (c0150b.l) {
            c0150b = a(c0150b);
        }
        int i = n() != null ? 2 : 1;
        for (int i2 = 0; i2 < i; i2++) {
            PropertyValuesHolder[] a5 = a(i2, i, c0150b);
            if (a5 != null) {
                if (i2 == 0) {
                    c0150b.o = a5;
                } else {
                    if (i2 == 1) {
                        c0150b.p = a5;
                    }
                }
            }
        }
        this.g = c0150b;
        return true;
    }

    private C0150b a(C0150b c0150b) {
        List asList = Arrays.asList(c0150b.b, c0150b.c, c0150b.d, c0150b.f, c0150b.g, c0150b.e, c0150b.h, c0150b.i);
        Iterator<Map.Entry<d, Float>> it = a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (((d) ZeusTransformUtils.preCheckCast(entry.getKey(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()) {
                d dVar = (d) ZeusTransformUtils.preCheckCast(entry.getKey(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(entry.getValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
                ArrayList arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(asList.get(dVar.a()), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (arrayList.isEmpty()) {
                    arrayList.add(Keyframe.ofFloat(0.0f, floatValue));
                    arrayList.add(Keyframe.ofFloat(1.0f, floatValue));
                    c0150b.m.add(dVar);
                    c0150b.n.add(dVar);
                }
            }
        }
        return c0150b;
    }

    private PropertyValuesHolder[] a(int i, int i2, C0150b c0150b) {
        PropertyValuesHolder a2;
        View l = l();
        LynxUI k = k();
        if (l != null && k != null) {
            ArrayList arrayList = new ArrayList();
            Comparator<Keyframe> comparator = new Comparator<Keyframe>() { // from class: com.lynx.tasm.animation.a_.b.2
                @Override // java.util.Comparator
                public /* synthetic */ int compare(Keyframe keyframe, Keyframe keyframe2) {
                    return a((Keyframe) ZeusTransformUtils.preCheckCast(keyframe, Keyframe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Keyframe) ZeusTransformUtils.preCheckCast(keyframe2, Keyframe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public int a(Keyframe keyframe, Keyframe keyframe2) {
                    return Float.compare(keyframe.getFraction(), keyframe2.getFraction());
                }
            };
            if (c0150b.a.size() != 0 && i == 0) {
                if (!c0150b.m.contains(d.OPACITY)) {
                    c0150b.a.add(Keyframe.ofFloat(0.0f, l.getAlpha()));
                }
                if (!c0150b.n.contains(d.OPACITY)) {
                    c0150b.a.add(Keyframe.ofFloat(1.0f, l.getAlpha()));
                }
                Collections.sort(c0150b.a, comparator);
                arrayList.add(a(c0150b.a, "Alpha"));
            }
            if (c0150b.b.size() != 0 && i == 0) {
                if (!c0150b.m.contains(d.TRANSLATE_X)) {
                    c0150b.b.add(Keyframe.ofFloat(0.0f, l.getTranslationX()));
                }
                if (!c0150b.n.contains(d.TRANSLATE_X)) {
                    c0150b.b.add(Keyframe.ofFloat(1.0f, l.getTranslationX()));
                }
                Collections.sort(c0150b.b, comparator);
                arrayList.add(a(c0150b.b, "TranslationX"));
            }
            if (c0150b.c.size() != 0 && i == 0) {
                if (!c0150b.m.contains(d.TRANSLATE_Y)) {
                    c0150b.c.add(Keyframe.ofFloat(0.0f, l.getTranslationY()));
                }
                if (!c0150b.n.contains(d.TRANSLATE_Y)) {
                    c0150b.c.add(Keyframe.ofFloat(1.0f, l.getTranslationY()));
                }
                Collections.sort(c0150b.c, comparator);
                arrayList.add(a(c0150b.c, "TranslationY"));
            }
            if (c0150b.d.size() != 0 && i == 0) {
                float translationZ = Build.VERSION.SDK_INT >= 21 ? l.getTranslationZ() : 0.0f;
                if (!c0150b.m.contains(d.TRANSLATE_Z)) {
                    c0150b.d.add(Keyframe.ofFloat(0.0f, translationZ));
                }
                if (!c0150b.n.contains(d.TRANSLATE_Z)) {
                    c0150b.d.add(Keyframe.ofFloat(1.0f, translationZ));
                }
                Collections.sort(c0150b.d, comparator);
                arrayList.add(a(c0150b.d, "TranslationZ"));
            }
            if (c0150b.e.size() != 0 && i == 0) {
                if (!c0150b.m.contains(d.ROTATE_Z)) {
                    c0150b.e.add(Keyframe.ofFloat(0.0f, l.getRotation()));
                }
                if (!c0150b.n.contains(d.ROTATE_Z)) {
                    c0150b.e.add(Keyframe.ofFloat(1.0f, l.getRotation()));
                }
                Collections.sort(c0150b.e, comparator);
                arrayList.add(a(c0150b.e, "Rotation"));
            }
            if (c0150b.f.size() != 0 && i == 0) {
                if (!c0150b.m.contains(d.ROTATE_X)) {
                    c0150b.f.add(Keyframe.ofFloat(0.0f, l.getRotationX()));
                }
                if (!c0150b.n.contains(d.ROTATE_X)) {
                    c0150b.f.add(Keyframe.ofFloat(1.0f, l.getRotationX()));
                }
                Collections.sort(c0150b.f, comparator);
                arrayList.add(a(c0150b.f, "RotationX"));
            }
            if (c0150b.g.size() != 0 && i == 0) {
                if (!c0150b.m.contains(d.ROTATE_Y)) {
                    c0150b.g.add(Keyframe.ofFloat(0.0f, l.getRotationY()));
                }
                if (!c0150b.n.contains(d.ROTATE_Y)) {
                    c0150b.g.add(Keyframe.ofFloat(1.0f, l.getRotationY()));
                }
                Collections.sort(c0150b.g, comparator);
                arrayList.add(a(c0150b.g, "RotationY"));
            }
            if (c0150b.h.size() != 0 && i == 0) {
                if (!c0150b.m.contains(d.SCALE_X)) {
                    c0150b.h.add(Keyframe.ofFloat(0.0f, l.getScaleX()));
                }
                if (!c0150b.n.contains(d.SCALE_X)) {
                    c0150b.h.add(Keyframe.ofFloat(1.0f, l.getScaleX()));
                }
                Collections.sort(c0150b.h, comparator);
                arrayList.add(a(c0150b.h, "ScaleX"));
            }
            if (c0150b.i.size() != 0 && i == 0) {
                if (!c0150b.m.contains(d.SCALE_Y)) {
                    c0150b.i.add(Keyframe.ofFloat(0.0f, l.getScaleY()));
                }
                if (!c0150b.n.contains(d.SCALE_Y)) {
                    c0150b.i.add(Keyframe.ofFloat(1.0f, l.getScaleY()));
                }
                Collections.sort(c0150b.i, comparator);
                arrayList.add(a(c0150b.i, "ScaleY"));
            }
            if (c0150b.j.size() != 0 && i + 1 == i2) {
                if (!c0150b.m.contains(d.BG_COLOR)) {
                    c0150b.j.add(Keyframe.ofInt(0.0f, k.getBackgroundColor()));
                }
                if (!c0150b.n.contains(d.BG_COLOR)) {
                    c0150b.j.add(Keyframe.ofInt(1.0f, k.getBackgroundColor()));
                }
                Collections.sort(c0150b.j, comparator);
                if (i == 0) {
                    a2 = a(c0150b.j, "BackgroundColor");
                } else {
                    a2 = a(c0150b.j, "Color");
                }
                a2.setEvaluator(new ArgbEvaluator());
                arrayList.add(a2);
            }
            if (arrayList.size() != 0) {
                return (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[arrayList.size()]);
            }
        }
        return null;
    }

    private BackgroundDrawable n() {
        com.lynx.tasm.behavior.ui.utils.a backgroundManager;
        LynxUI k = k();
        if (k == null || (backgroundManager = k.getBackgroundManager()) == null) {
            return null;
        }
        return backgroundManager.c();
    }

    private void o() {
        int length;
        ObjectAnimator[] objectAnimatorArr = this.h;
        if (objectAnimatorArr != null && (length = objectAnimatorArr.length) > 0) {
            objectAnimatorArr[length - 1].addListener(new a(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxKeyframeAnimator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class g extends AnimatorListenerAdapter {
        private g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            animator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxKeyframeAnimator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends AnimatorListenerAdapter {
        private static Map<String, Object> b;
        WeakReference<b> a;

        static {
            HashMap hashMap = new HashMap();
            b = hashMap;
            hashMap.put("animation_type", "keyframe-animation");
            b.put("animation_name", "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(LynxUI lynxUI, String str, String str2) {
            if (lynxUI == null || lynxUI.getEvents() == null || !lynxUI.getEvents().containsKey(str)) {
                return;
            }
            b.put("animation_name", str2);
            ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(new com.lynx.tasm.b_.b(lynxUI.getSign(), str, b));
        }

        public a(b bVar) {
            this.a = new WeakReference<>(bVar);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            if (animator != null) {
                animator.removeAllListeners();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.a.get(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar == null) {
                return;
            }
            com.lynx.tasm.animation.a e = bVar.e();
            b(bVar.k(), "animationiteration", e != null ? e.a() : "");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.a.get(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar == null) {
                return;
            }
            com.lynx.tasm.animation.a e = bVar.e();
            String a = e != null ? e.a() : "";
            if (bVar.d()) {
                LynxUI k = bVar.k();
                b(k, "animationend", a);
                if (k != null) {
                    k.onAnimationEnd(a);
                }
                bVar.j();
            }
            if (e != null && !com.lynx.tasm.animation.a_.e(e)) {
                bVar.m();
            }
            bVar.h = null;
        }
    }
}
