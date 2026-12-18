package com.lynx.tasm.animation.c_;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.exception.BytePatchException;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.animation.AnimationConstant;
import com.lynx.tasm.animation.b_;
import com.lynx.tasm.animation.c_;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.utils.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: TransitionAnimationManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private Rect q;
    private boolean r;
    private boolean s;
    private final LynxBaseUI t;
    private int a = 0;
    private int b = 0;
    private int c = 0;
    private int d = 0;
    private int e = 0;
    private int f = 0;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    private int n = 0;
    private int o = 0;
    private int p = 0;
    private final SparseArray<com.lynx.tasm.animation.a> w = new SparseArray<>();
    private final HashMap<Integer, Animator> u = new HashMap<>();
    private final HashMap<Integer, Animator> v = new HashMap<>();

    public a(LynxBaseUI lynxBaseUI) {
        this.t = lynxBaseUI;
    }

    public static boolean a(q qVar) {
        return qVar.a("transition");
    }

    public boolean a(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap2 == null) {
            return false;
        }
        ReadableArray array = readableMap2.getArray("transition");
        if (array == null) {
            a();
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= array.size()) {
                break;
            }
            ReadableArray array2 = array.getArray(i);
            int i2 = array2.getInt(0);
            com.lynx.tasm.animation.a aVar = new com.lynx.tasm.animation.a();
            aVar.a(i2);
            aVar.a((long) array2.getDouble(1));
            aVar.b((long) array2.getDouble(aVar.a(array2, 2)));
            if (aVar.d() == 8177) {
                this.w.clear();
                for (int i3 : AnimationConstant.a) {
                    com.lynx.tasm.animation.a aVar2 = new com.lynx.tasm.animation.a(aVar);
                    aVar2.a(i3);
                    this.w.put(aVar2.d(), aVar2);
                }
            } else {
                this.w.put(aVar.d(), aVar);
                i++;
            }
        }
        return this.w.size() != 0;
    }

    public boolean a(float[] fArr) {
        if (fArr == null || fArr.length == 0) {
            a();
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= fArr.length / 9) {
                break;
            }
            com.lynx.tasm.animation.a aVar = new com.lynx.tasm.animation.a();
            int i2 = i * 9;
            aVar.a(fArr[i2]);
            aVar.b(fArr[i2 + 1]);
            aVar.a((int) fArr[i2 + 2]);
            aVar.a((int) fArr[i2 + 3], fArr[i2 + 4], fArr[i2 + 5], fArr[i2 + 6], fArr[i2 + 7], (int) fArr[i2 + 8]);
            if (aVar.d() == 8177) {
                this.w.clear();
                for (int i3 : AnimationConstant.a) {
                    com.lynx.tasm.animation.a aVar2 = new com.lynx.tasm.animation.a(aVar);
                    aVar2.a(i3);
                    this.w.put(aVar2.d(), aVar2);
                }
            } else {
                this.w.put(aVar.d(), aVar);
                i++;
            }
        }
        return this.w.size() != 0;
    }

    public void a() {
        Iterator it = ((HashMap) ZeusTransformUtils.preCheckCast(this.u.clone(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).values().iterator();
        while (it.hasNext()) {
            ((Animator) ZeusTransformUtils.preCheckCast(it.next(), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).cancel();
        }
        this.u.clear();
        this.v.clear();
    }

    public void a(Integer num) {
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(this.u.get(num), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (animator != null) {
            animator.cancel();
            this.u.remove(num);
        }
    }

    public boolean a(int i) {
        return (this.w.size() == 0 || this.w.get(i) == null) ? false : true;
    }

    public boolean b() {
        return this.w.size() != 0 && (b(256) || b(BytePatchException.ErrorCode.modifySameFile) || b(Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O) || b(Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O) || b(16) || b(32));
    }

    public boolean c() {
        return !this.u.isEmpty();
    }

    public boolean a(LynxBaseUI lynxBaseUI, int i, Object obj) {
        if (this.w.size() == 0 || this.w.get(i) == null) {
            return false;
        }
        LynxBaseUI lynxBaseUI2 = this.t;
        final LynxBaseUI lynxBaseUI3 = lynxBaseUI2 != null ? lynxBaseUI2 : lynxBaseUI;
        com.lynx.tasm.animation.a aVar = (com.lynx.tasm.animation.a) ZeusTransformUtils.preCheckCast(this.w.get(i), com.lynx.tasm.animation.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        float f = 1.0f;
        if (i == 1) {
            if (this.r) {
                return false;
            }
            final float min = Math.min(((Float) ZeusTransformUtils.preCheckCast(obj, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue(), 1.0f);
            final LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI3, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ValueAnimator ofObject = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(lynxUI.getView().getAlpha()), Float.valueOf(min));
            this.v.put(1, ofObject);
            ofObject.setDuration(aVar.b());
            ofObject.setInterpolator(b.a(aVar));
            ofObject.setStartDelay(aVar.c());
            ofObject.addListener(new C0151a(lynxUI, i) { // from class: com.lynx.tasm.animation.c_.a.9
                @Override // com.lynx.tasm.animation.c_.a.C0151a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    lynxUI.getView().setAlpha(min);
                    if (ZeusTransformUtils.instanceOf(lynxUI.getParent(), UIShadowProxy.class)) {
                        ((UIShadowProxy) ZeusTransformUtils.preCheckCast((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxUI.getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
                    }
                    a.this.u.remove(1);
                }
            });
            ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.c_.a.10
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    if (animatedValue != null) {
                        lynxUI.getView().setAlpha(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
                        if (ZeusTransformUtils.instanceOf(lynxUI.getParent(), UIShadowProxy.class)) {
                            ((UIShadowProxy) ZeusTransformUtils.preCheckCast((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxUI.getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
                        }
                    }
                }
            });
            this.s = true;
            return false;
        }
        if (i == 64) {
            final int intValue = ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            ValueAnimator ofObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(lynxBaseUI3.getLynxBackground().d()), Integer.valueOf(intValue));
            this.v.put(64, ofObject2);
            ofObject2.setDuration(Math.round((float) aVar.b()));
            ofObject2.setInterpolator(b.a(aVar));
            ofObject2.setStartDelay(aVar.c());
            final LynxBaseUI lynxBaseUI4 = lynxBaseUI3;
            ofObject2.addListener(new C0151a(lynxBaseUI3, i) { // from class: com.lynx.tasm.animation.c_.a.1
                @Override // com.lynx.tasm.animation.c_.a.C0151a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    lynxBaseUI4.getLynxBackground().a(intValue);
                    lynxBaseUI4.invalidate();
                    a.this.u.remove(64);
                }
            });
            ofObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.c_.a.6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    if (animatedValue != null) {
                        lynxBaseUI3.getLynxBackground().a(((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                        lynxBaseUI3.invalidate();
                    }
                }
            });
            return false;
        }
        if (i != 128) {
            if (i != 4096 || !ZeusTransformUtils.instanceOf(lynxBaseUI3, LynxUI.class)) {
                return false;
            }
            final LynxUI lynxUI2 = (LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI3, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            final i a = i.a((List) ZeusTransformUtils.preCheckCast(obj, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI2.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().getFontSize(), lynxUI2.getFontSize(), ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI2.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().getLatestWidth(), ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI2.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().getLatestHeight(), lynxUI2.getLatestWidth(), lynxUI2.getLatestHeight());
            if (a == null) {
                return false;
            }
            final float translationX = lynxUI2.getTranslationX();
            final float translationY = lynxUI2.getTranslationY();
            final float translationZ = lynxUI2.getTranslationZ();
            final float rotation = lynxUI2.getView().getRotation();
            final float rotationX = lynxUI2.getView().getRotationX();
            final float rotationY = lynxUI2.getView().getRotationY();
            final float scaleX = lynxUI2.getView().getScaleX();
            final float scaleY = lynxUI2.getView().getScaleY();
            ValueAnimator ofInt = ValueAnimator.ofInt(0);
            this.v.put(4096, ofInt);
            ofInt.setDuration(aVar.b());
            ofInt.setInterpolator(b.a(aVar));
            ofInt.setStartDelay(aVar.c());
            ofInt.addListener(new C0151a(lynxUI2, i) { // from class: com.lynx.tasm.animation.c_.a.7
                @Override // com.lynx.tasm.animation.c_.a.C0151a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    lynxUI2.getView().setTranslationX(a.b());
                    lynxUI2.getView().setTranslationY(a.c());
                    if (Build.VERSION.SDK_INT >= 21) {
                        lynxUI2.getView().setTranslationZ(a.d());
                    }
                    if (ZeusTransformUtils.instanceOf(lynxUI2.getParent(), UIShadowProxy.class)) {
                        ((UIShadowProxy) ZeusTransformUtils.preCheckCast((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxUI2.getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
                    }
                    lynxUI2.getView().setRotation(a.e());
                    lynxUI2.getView().setRotationX(a.f());
                    lynxUI2.getView().setRotationY(a.g());
                    lynxUI2.getView().setScaleX(a.h());
                    lynxUI2.getView().setScaleY(a.i());
                    a.this.u.remove(4096);
                }
            });
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.c_.a.8
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    float b = a.b();
                    float f2 = translationX;
                    if (b != f2) {
                        lynxUI2.getView().setTranslationX(f2 + ((a.b() - translationX) * animatedFraction));
                    }
                    float c = a.c();
                    float f3 = translationY;
                    if (c != f3) {
                        lynxUI2.getView().setTranslationY(f3 + ((a.c() - translationY) * animatedFraction));
                    }
                    float d = a.d();
                    float f4 = translationZ;
                    if (d != f4) {
                        float d2 = f4 + ((a.d() - translationZ) * animatedFraction);
                        if (Build.VERSION.SDK_INT >= 21) {
                            lynxUI2.getView().setTranslationZ(d2);
                        }
                    }
                    float e = a.e();
                    float f5 = rotation;
                    if (e != f5) {
                        lynxUI2.getView().setRotation(f5 + ((a.e() - rotation) * animatedFraction));
                    }
                    float f6 = a.f();
                    float f7 = rotationX;
                    if (f6 != f7) {
                        lynxUI2.getView().setRotationX(f7 + ((a.f() - rotationX) * animatedFraction));
                    }
                    float g = a.g();
                    float f8 = rotationY;
                    if (g != f8) {
                        lynxUI2.getView().setRotationY(f8 + ((a.g() - rotationY) * animatedFraction));
                    }
                    float h = a.h();
                    float f9 = scaleX;
                    if (h != f9) {
                        lynxUI2.getView().setScaleX(f9 + ((a.h() - scaleX) * animatedFraction));
                    }
                    float i2 = a.i();
                    float f10 = scaleY;
                    if (i2 != f10) {
                        lynxUI2.getView().setScaleY(f10 + (animatedFraction * (a.i() - scaleY)));
                    }
                    if (ZeusTransformUtils.instanceOf(lynxUI2.getParent(), UIShadowProxy.class)) {
                        ((UIShadowProxy) ZeusTransformUtils.preCheckCast((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxUI2.getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
                    }
                }
            });
            return false;
        }
        if (this.s) {
            return false;
        }
        final LynxUI lynxUI3 = (LynxUI) (ZeusTransformUtils.instanceOf(lynxBaseUI3.getParent(), UIShadowProxy.class) ? ZeusTransformUtils.preCheckCast((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI3.getParent(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast(lynxBaseUI3, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        int visibility = lynxUI3.getView().getVisibility();
        int i2 = intValue2 == 1 ? 0 : 4;
        if (visibility == i2) {
            return false;
        }
        this.r = true;
        final float alpha = lynxUI3.getView().getAlpha();
        float f2 = 0.0f;
        if (visibility == 0) {
            f2 = alpha;
            f = 0.0f;
        } else if ((visibility == 4 || visibility == 8) && i2 == 0) {
            lynxUI3.getView().setAlpha(0.0f);
        } else {
            f2 = alpha;
        }
        ValueAnimator ofObject3 = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(f2), Float.valueOf(f));
        ofObject3.setDuration(aVar.b());
        ofObject3.setInterpolator(b.a(aVar));
        ofObject3.setStartDelay(aVar.c());
        ofObject3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.c_.a.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    lynxUI3.getView().setAlpha(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
                }
            }
        });
        final int i3 = i2;
        ofObject3.addListener(new C0151a(lynxBaseUI3, i) { // from class: com.lynx.tasm.animation.c_.a.12
            @Override // com.lynx.tasm.animation.c_.a.C0151a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                lynxUI3.setVisibilityForView(i3);
                lynxUI3.getView().setAlpha(alpha);
                a.this.u.remove(Integer.valueOf(RoomErrorKt.ERROR_CODE_TEEN_MODE));
            }

            @Override // com.lynx.tasm.animation.c_.a.C0151a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                lynxUI3.getView().setVisibility(0);
                a.this.r = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                a.this.r = false;
            }
        });
        this.v.put(Integer.valueOf(RoomErrorKt.ERROR_CODE_TEEN_MODE), ofObject3);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r3 != 2048) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.animation.ValueAnimator a(int r3, final com.lynx.tasm.behavior.ui.LynxBaseUI r4, int r5, int r6, com.lynx.tasm.animation.a r7, boolean r8) {
        /*
            r2 = this;
            r0 = 2
            int[] r0 = new int[r0]
            r1 = 0
            r0[r1] = r5
            r5 = 1
            r0[r5] = r6
            android.animation.ValueAnimator r5 = android.animation.ValueAnimator.ofInt(r0)
            long r0 = r7.b()
            r5.setDuration(r0)
            android.view.animation.Interpolator r6 = com.lynx.tasm.animation.b_.a(r7)
            r5.setInterpolator(r6)
            long r0 = r7.c()
            r5.setStartDelay(r0)
            if (r8 == 0) goto L30
            com.lynx.tasm.animation.c_.a$a r6 = new com.lynx.tasm.animation.c_.a$a
            int r7 = r7.d()
            r6.<init>(r4, r7)
            r5.addListener(r6)
        L30:
            r6 = 16
            if (r3 == r6) goto L64
            r6 = 32
            if (r3 == r6) goto L5b
            r6 = 256(0x100, float:3.59E-43)
            if (r3 == r6) goto L52
            r6 = 512(0x200, float:7.175E-43)
            if (r3 == r6) goto L49
            r6 = 1024(0x400, float:1.435E-42)
            if (r3 == r6) goto L52
            r6 = 2048(0x800, float:2.87E-42)
            if (r3 == r6) goto L49
            goto L6c
        L49:
            com.lynx.tasm.animation.c_.a$2 r3 = new com.lynx.tasm.animation.c_.a$2
            r3.<init>()
            r5.addUpdateListener(r3)
            goto L6c
        L52:
            com.lynx.tasm.animation.c_.a$13 r3 = new com.lynx.tasm.animation.c_.a$13
            r3.<init>()
            r5.addUpdateListener(r3)
            goto L6c
        L5b:
            com.lynx.tasm.animation.c_.a$4 r3 = new com.lynx.tasm.animation.c_.a$4
            r3.<init>()
            r5.addUpdateListener(r3)
            goto L6c
        L64:
            com.lynx.tasm.animation.c_.a$3 r3 = new com.lynx.tasm.animation.c_.a$3
            r3.<init>()
            r5.addUpdateListener(r3)
        L6c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.animation.c_.a.a(int, com.lynx.tasm.behavior.ui.LynxBaseUI, int, int, com.lynx.tasm.animation.a, boolean):android.animation.ValueAnimator");
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x017e, code lost:
    
        if (r11 != 2048) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.lynx.tasm.behavior.ui.LynxBaseUI r34, int r35, int r36, int r37, int r38, int r39, int r40, int r41, int r42, int r43, int r44, int r45, int r46, int r47, int r48, int r49, int r50, android.graphics.Rect r51) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.animation.c_.a.a(com.lynx.tasm.behavior.ui.LynxBaseUI, int, int, int, int, int, int, int, int, int, int, int, int, int, int, int, int, android.graphics.Rect):void");
    }

    public void a(LynxBaseUI lynxBaseUI) {
        LynxBaseUI lynxBaseUI2 = this.t;
        if (lynxBaseUI2 != null) {
            lynxBaseUI = lynxBaseUI2;
        }
        a(lynxBaseUI, 4096, lynxBaseUI.getTransformRaws());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d() {
        if (this.v.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<Integer, Animator>> it = this.v.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Animator animator = (Animator) ZeusTransformUtils.preCheckCast(this.u.get(entry.getKey()), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (animator != null) {
                animator.cancel();
            }
            ((Animator) ZeusTransformUtils.preCheckCast(entry.getValue(), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).start();
            this.u.put(entry.getKey(), entry.getValue());
        }
        this.v.clear();
    }

    private boolean b(int i) {
        return this.w.indexOfKey(i) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransitionAnimationManager.java */
    /* renamed from: com.lynx.tasm.animation.c_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0151a extends AnimatorListenerAdapter {
        private static final Map<String, Object> a;
        WeakReference<LynxBaseUI> e;
        int f;

        static {
            HashMap hashMap = new HashMap();
            a = hashMap;
            hashMap.put("animation_type", "transition");
        }

        public C0151a(LynxBaseUI lynxBaseUI, int i) {
            this.e = new WeakReference<>(lynxBaseUI);
            this.f = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            a("transitionstart");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            a("transitionend");
        }

        private void a(String str) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.e.get(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI == null) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(lynxBaseUI, UIShadowProxy.class)) {
                lynxBaseUI = ((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            if (lynxBaseUI.getEvents() == null || !lynxBaseUI.getEvents().containsKey(str)) {
                return;
            }
            Map<String, Object> map = a;
            map.put("animation_type", "transition-" + c.a(this.f));
            ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxBaseUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(new com.lynx.tasm.b_.b(lynxBaseUI.getSign(), str, map));
        }
    }

    public void e() {
        a();
    }
}
