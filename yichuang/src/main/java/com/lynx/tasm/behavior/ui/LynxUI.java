package com.lynx.tasm.behavior.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.b_.b;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.text.AndroidText;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class LynxUI<T extends View> extends LynxBaseUI {
    protected static final boolean ENABLE_ZINDEX;
    private static final String TAG = "LynxUI";
    private com.lynx.tasm.behavior.ui.utils.a mBackgroundManager;
    protected LynxBaseUI mDrawHead;
    private com.lynx.tasm.behavior.b_.a mHeroAnimOwner;
    private com.lynx.tasm.animation.a_.a mKeyframeManager;
    private com.lynx.tasm.animation.b_.c mLayoutAnimator;
    private boolean mOverlappingRendering;
    private boolean mSetVisibleByCSS;
    private com.lynx.tasm.animation.c_.a mTransitionAnimator;
    protected T mView;
    private int mZIndex;

    public T createView(Context context) {
        return null;
    }

    public T createView(Context context, Object obj) {
        return null;
    }

    public LynxUI getTransitionUI() {
        return null;
    }

    public void setLayoutAnimationCreateTimingFunc(String str) {
    }

    private boolean shouldDoTransformTransition() {
        com.lynx.tasm.animation.c_.a aVar;
        return !this.mIsFirstAnimatedReady && this.hasTransformChanged && (aVar = this.mTransitionAnimator) != null && aVar.a(4096);
    }

    public void setDrawHead(LynxBaseUI lynxBaseUI) {
        this.mDrawHead = lynxBaseUI;
    }

    public LynxBaseUI getDrawHead() {
        return this.mDrawHead;
    }

    public void insertDrawList(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2) {
        lynxBaseUI2.setDrawParent(this);
        if (lynxBaseUI == null) {
            LynxBaseUI lynxBaseUI3 = this.mDrawHead;
            if (lynxBaseUI3 != null) {
                lynxBaseUI3.mPreviousDrawUI = lynxBaseUI2;
                lynxBaseUI2.mNextDrawUI = this.mDrawHead;
            }
            this.mDrawHead = lynxBaseUI2;
            return;
        }
        LynxBaseUI lynxBaseUI4 = lynxBaseUI.mNextDrawUI;
        if (lynxBaseUI4 != null) {
            lynxBaseUI4.mPreviousDrawUI = lynxBaseUI2;
            lynxBaseUI2.mNextDrawUI = lynxBaseUI4;
        }
        lynxBaseUI2.mPreviousDrawUI = lynxBaseUI;
        lynxBaseUI.mNextDrawUI = lynxBaseUI2;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDrawingPositionChanged() {
        if (this.mView.isLayoutRequested()) {
            return;
        }
        handleLayout();
        invalidate();
    }

    static {
        ENABLE_ZINDEX = Build.VERSION.SDK_INT < 21;
    }

    @Deprecated
    public LynxUI(Context context) {
        this((j) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public LynxUI(j jVar) {
        this((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public LynxUI(j jVar, Object obj) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), obj);
        this.mSetVisibleByCSS = true;
        this.mLayoutAnimator = null;
        this.mZIndex = 0;
        this.mOverlappingRendering = true;
        this.mDrawHead = null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        super.initialize();
        T createView = createView(this.mContext, this.mParam);
        this.mView = createView;
        if (createView == null) {
            this.mView = createView(this.mContext);
        }
        if (this.mView == null) {
            return;
        }
        this.mHeroAnimOwner = new com.lynx.tasm.behavior.b_.a(this);
        com.lynx.tasm.behavior.ui.utils.a aVar = new com.lynx.tasm.behavior.ui.utils.a(this, (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mBackgroundManager = aVar;
        setLynxBackground(aVar);
        this.mBackgroundManager.a(this.mDrawableCallback);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        com.lynx.tasm.animation.a_.a aVar = this.mKeyframeManager;
        if (aVar != null) {
            aVar.g();
        }
        com.lynx.tasm.animation.b_.c cVar = this.mLayoutAnimator;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
        com.lynx.tasm.animation.a_.a aVar = this.mKeyframeManager;
        if (aVar != null) {
            aVar.f();
        }
    }

    public T getView() {
        return this.mView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setSign(int i, String str) {
        super.setSign(i, str);
    }

    @LynxProp(defaultFloat = 1.0f, name = "opacity")
    public void setAlpha(float f) {
        if (getKeyframeManager() != null) {
            getKeyframeManager().a("Alpha", Float.valueOf(f));
        }
        com.lynx.tasm.animation.c_.a aVar = this.mTransitionAnimator;
        if (aVar != null && aVar.a(1)) {
            this.mTransitionAnimator.a(this, 1, Float.valueOf(f));
            return;
        }
        if (f != this.mView.getAlpha()) {
            this.mView.setAlpha(f);
        }
        com.lynx.tasm.animation.b_.c cVar = this.mLayoutAnimator;
        if (cVar != null) {
            cVar.a(f);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationX() {
        return this.mView.getTranslationX();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationY() {
        return this.mView.getTranslationY();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getScaleX() {
        T t = this.mView;
        if (t == null) {
            return 1.0f;
        }
        return t.getScaleX();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getScaleY() {
        T t = this.mView;
        if (t == null) {
            return 1.0f;
        }
        return t.getScaleY();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationZ() {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.mView.getTranslationZ();
        }
        return this.mBackgroundManager.b();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.a_.a
    public void onFocusChanged(boolean z, boolean z2) {
        if (z2) {
            return;
        }
        InputMethodManager w = LynxEnv.e().w();
        if (w == null) {
            LLog.d(TAG, "Failed to get InputMethodManager");
        } else if (z) {
            w.showSoftInput(this.mView, 1);
        } else {
            w.hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r3 == 1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        setTestID(r0.getString(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r3 == 2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        setShareElement(r0.getString(r2));
     */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateAttributes(com.lynx.tasm.behavior.q r9) {
        /*
            r8 = this;
            com.lynx.react.bridge.ReadableMap r0 = r9.a
            com.lynx.react.bridge.ReadableMapKeySetIterator r1 = r0.keySetIterator()
        L6:
            boolean r2 = r1.hasNextKey()
            if (r2 == 0) goto L8a
            java.lang.String r2 = r1.nextKey()
            r3 = -1
            int r4 = r2.hashCode()     // Catch: java.lang.Exception -> L63
            r5 = -1970593579(0xffffffff8a8b20d5, float:-1.3397563E-32)
            r6 = 2
            r7 = 1
            if (r4 == r5) goto L3b
            r5 = -1087342188(0xffffffffbf307994, float:-0.68935513)
            if (r4 == r5) goto L31
            r5 = 315007413(0x12c6a1b5, float:1.2535421E-27)
            if (r4 == r5) goto L27
            goto L44
        L27:
            java.lang.String r4 = "accessibility-label"
            boolean r4 = r2.equals(r4)     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L44
            r3 = 0
            goto L44
        L31:
            java.lang.String r4 = "shared-element"
            boolean r4 = r2.equals(r4)     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L44
            r3 = 2
            goto L44
        L3b:
            java.lang.String r4 = "lynx-test-tag"
            boolean r4 = r2.equals(r4)     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L44
            r3 = 1
        L44:
            if (r3 == 0) goto L5b
            if (r3 == r7) goto L53
            if (r3 == r6) goto L4b
            goto L6
        L4b:
            java.lang.String r3 = r0.getString(r2)     // Catch: java.lang.Exception -> L63
            r8.setShareElement(r3)     // Catch: java.lang.Exception -> L63
            goto L6
        L53:
            java.lang.String r3 = r0.getString(r2)     // Catch: java.lang.Exception -> L63
            r8.setTestID(r3)     // Catch: java.lang.Exception -> L63
            goto L6
        L5b:
            com.lynx.react.bridge.a r3 = r0.getDynamic(r2)     // Catch: java.lang.Exception -> L63
            r8.setAccessibilityLabel(r3)     // Catch: java.lang.Exception -> L63
            goto L6
        L63:
            r9 = move-exception
            r9.printStackTrace()
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "setProperty error: "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = "\n"
            r1.append(r2)
            java.lang.String r9 = r9.toString()
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9)
            throw r0
        L8a:
            super.updateAttributes(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.LynxUI.updateAttributes(com.lynx.tasm.behavior.q):void");
    }

    @LynxProp(defaultInt = 1, name = "visibility")
    public void setVisibility(int i) {
        com.lynx.tasm.animation.c_.a aVar = this.mTransitionAnimator;
        if (aVar != null && aVar.a(RoomErrorKt.ERROR_CODE_TEEN_MODE)) {
            this.mTransitionAnimator.a(this, RoomErrorKt.ERROR_CODE_TEEN_MODE, Integer.valueOf(i));
            return;
        }
        int visibility = this.mView.getVisibility();
        if (i == 1) {
            this.mSetVisibleByCSS = true;
            this.mView.setVisibility(0);
            visibility = 0;
        } else if (i == 0) {
            this.mSetVisibleByCSS = false;
            this.mView.setVisibility(4);
            visibility = 4;
        }
        if (ZeusTransformUtils.instanceOf(getParent(), UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setVisibilityForView(visibility);
        }
    }

    public void setVisibilityForView(int i) {
        if (i == 0) {
            this.mSetVisibleByCSS = true;
            this.mView.setVisibility(0);
        } else if (i == 4) {
            this.mSetVisibleByCSS = false;
            this.mView.setVisibility(4);
        }
    }

    private void prepareKeyframeManager() {
        if (this.mKeyframeManager == null) {
            this.mKeyframeManager = new com.lynx.tasm.animation.a_.a(this);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setTransitionData(float[] fArr) {
        com.lynx.tasm.animation.c_.a aVar = this.mTransitionAnimator;
        if (aVar != null) {
            aVar.a();
        }
        com.lynx.tasm.animation.c_.a aVar2 = new com.lynx.tasm.animation.c_.a(getTransitionUI());
        this.mTransitionAnimator = aVar2;
        if (aVar2.a(fArr)) {
            return;
        }
        this.mTransitionAnimator = null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setAnimationData(String[] strArr, float[] fArr) {
        prepareKeyframeManager();
        if (strArr.length != 0 && fArr.length != 0) {
            if (strArr[0] != null && !com.lynx.tasm.utils.d.a(fArr[0], 0.0f)) {
                com.lynx.tasm.animation.a[] aVarArr = new com.lynx.tasm.animation.a[strArr.length];
                for (int i = 0; i < strArr.length; i++) {
                    com.lynx.tasm.animation.a aVar = new com.lynx.tasm.animation.a();
                    aVar.a(strArr[i]);
                    int i2 = i * 12;
                    aVar.a(fArr[i2]);
                    aVar.b(fArr[i2 + 1]);
                    aVar.a((int) fArr[i2 + 2], fArr[i2 + 3], fArr[i2 + 4], fArr[i2 + 5], fArr[i2 + 6], (int) fArr[i2 + 7]);
                    aVar.d(((int) fArr[i2 + 8]) - 1);
                    aVar.e((int) fArr[i2 + 9]);
                    aVar.f((int) fArr[i2 + 10]);
                    aVar.g((int) fArr[i2 + 11]);
                    aVarArr[i] = aVar;
                }
                this.mKeyframeManager.a(aVarArr);
                return;
            }
        }
        this.mKeyframeManager.d();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setAnimation(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        prepareKeyframeManager();
        if (readableArray2 == null) {
            this.mKeyframeManager.d();
            return;
        }
        int size = readableArray2.size();
        com.lynx.tasm.animation.a[] aVarArr = new com.lynx.tasm.animation.a[size];
        for (int i = 0; i < size; i++) {
            aVarArr[i] = com.lynx.tasm.animation.a_.a(readableArray2.getArray(i));
        }
        this.mKeyframeManager.a(aVarArr);
    }

    public void setAnimation(com.lynx.tasm.animation.a aVar) {
        prepareKeyframeManager();
        this.mKeyframeManager.a(aVar);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "transform")
    public void setTransform(ReadableArray readableArray) {
        super.setTransform((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (getKeyframeManager() != null) {
            getKeyframeManager().a("Transform", this.mTransformRaw);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setTransformData(float f, float f2, int[] iArr, float[] fArr) {
        super.setTransformData(f, f2, iArr, fArr);
        if (getKeyframeManager() != null) {
            getKeyframeManager().a("Transform", this.mTransformRaw);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "lynx-test-tag")
    public void setTestID(String str) {
        this.mView.setTag(str);
    }

    @LynxProp(name = "hardware-layer")
    public void setRenderToHardwareTexture(boolean z) {
        this.mView.setLayerType(z ? 2 : 0, null);
    }

    @LynxProp(name = "shared-element")
    public void setShareElement(String str) {
        this.mHeroAnimOwner.b(str);
    }

    @LynxProp(name = "enter-transition-name")
    public void setEnterTransitionName(ReadableArray readableArray) {
        com.lynx.tasm.animation.a a = com.lynx.tasm.animation.a_.a((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (a != null) {
            com.lynx.tasm.behavior.b_.b.b().a(this, a);
        }
    }

    @LynxProp(name = "exit-transition-name")
    public void setExitTransitionName(ReadableArray readableArray) {
        com.lynx.tasm.animation.a a = com.lynx.tasm.animation.a_.a((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (a != null) {
            com.lynx.tasm.behavior.b_.b.b().b(this, a);
        }
    }

    @LynxProp(name = "pause-transition-name")
    public void setPauseTransitionName(ReadableArray readableArray) {
        com.lynx.tasm.animation.a a = com.lynx.tasm.animation.a_.a((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (a != null) {
            com.lynx.tasm.behavior.b_.b.b().d(this, a);
        }
    }

    @LynxProp(name = "resume-transition-name")
    public void setResumeTransitionName(ReadableArray readableArray) {
        com.lynx.tasm.animation.a a = com.lynx.tasm.animation.a_.a((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (a != null) {
            com.lynx.tasm.behavior.b_.b.b().c(this, a);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getZIndex() {
        return this.mZIndex;
    }

    @LynxProp(name = "overlap")
    public void setOverlap(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            this.mOverlappingRendering = true;
            return;
        }
        ReadableType type = aVar2.getType();
        if (type == ReadableType.Boolean) {
            this.mOverlappingRendering = aVar2.b();
        } else if (type == ReadableType.String) {
            this.mOverlappingRendering = aVar2.f().equalsIgnoreCase("true");
        }
    }

    @LynxProp(name = "transform-order")
    public void setTransformOrder(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            this.mBackgroundManager.a(true);
            return;
        }
        ReadableType type = aVar2.getType();
        if (type == ReadableType.Boolean) {
            this.mBackgroundManager.a(aVar2.b());
        } else if (type == ReadableType.String) {
            this.mBackgroundManager.a(aVar2.f().equalsIgnoreCase("true"));
        }
    }

    public boolean hasOverlappingRenderingEnabled() {
        return this.mOverlappingRendering;
    }

    @LynxUIMethod
    public void takeScreenshot(ReadableMap readableMap, Callback callback) {
        Bitmap.Config config;
        Bitmap.CompressFormat compressFormat;
        String str;
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView == null) {
            callback2.invoke(6, javaOnlyMap);
            return;
        }
        if (readableMap2.getString("format", "jpeg").equals("png")) {
            config = Bitmap.Config.ARGB_8888;
            compressFormat = Bitmap.CompressFormat.PNG;
            str = "data:image/png;base64,";
        } else {
            config = Bitmap.Config.RGB_565;
            compressFormat = Bitmap.CompressFormat.JPEG;
            str = "data:image/jpeg;base64,";
        }
        float f = (float) readableMap2.getDouble("scale", 1.0d);
        try {
            Bitmap createBitmap = Bitmap.createBitmap(this.mView.getWidth(), this.mView.getHeight(), config);
            Canvas canvas = new Canvas(createBitmap);
            boolean isDirty = this.mView.isDirty();
            this.mView.draw(canvas);
            if (isDirty) {
                this.mView.postInvalidate();
            }
            if (f != 1.0f) {
                Matrix matrix = new Matrix();
                matrix.setScale(f, f);
                createBitmap = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, true);
            }
            String a = com.lynx.tasm.utils.a.a(createBitmap, compressFormat, 100, 2);
            javaOnlyMap.putInt("width", createBitmap.getWidth());
            javaOnlyMap.putInt("height", createBitmap.getHeight());
            javaOnlyMap.putString("data", str + a);
            callback2.invoke(0, javaOnlyMap);
        } catch (Throwable unused) {
            callback2.invoke(1, javaOnlyMap);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.g
    public void requestLayout() {
        this.mView.requestLayout();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public com.lynx.tasm.animation.a_.a getKeyframeManager() {
        return this.mKeyframeManager;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.g
    public void invalidate() {
        this.mView.invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        boolean z = getBound() == null || (getBound().width() > 0 && getBound().height() > 0);
        if (z && this.mSetVisibleByCSS) {
            this.mView.setVisibility(0);
        } else {
            if (z) {
                return;
            }
            this.mView.setVisibility(8);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        String str = "LynxUI." + getTagName() + "measure";
        TraceEvent.a(str);
        setLayoutParamsInternal();
        this.mView.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        TraceEvent.b(str);
    }

    public void setLayoutParamsInternal() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams generateLayoutParams;
        if (this.mParent == null || !ZeusTransformUtils.instanceOf(this.mParent, UIGroup.class) || !((UIGroup) ZeusTransformUtils.preCheckCast(this.mParent, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).needCustomLayout() || (generateLayoutParams = ((UIGroup) ZeusTransformUtils.preCheckCast(this.mParent, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).generateLayoutParams((layoutParams = this.mView.getLayoutParams()))) == null || layoutParams == generateLayoutParams) {
            return;
        }
        updateLayoutParams(generateLayoutParams);
    }

    public void updateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            throw new RuntimeException("LayoutPrams should not be null");
        }
        layoutParams.width = getWidth();
        layoutParams.height = getHeight();
        if (layoutParams != this.mView.getLayoutParams()) {
            this.mView.setLayoutParams(layoutParams);
        }
    }

    public void handleLayout() {
        String str = "LynxUI." + getTagName() + ".layout";
        TraceEvent.a(str);
        String str2 = str + ".mView";
        TraceEvent.a(str2);
        this.mView.layout(getLeft(), getTop(), getLeft() + getWidth(), getTop() + getHeight());
        TraceEvent.b(str2);
        if (ZeusTransformUtils.instanceOf(getParent(), UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
        if (ZeusTransformUtils.instanceOf(this.mView.getParent(), ViewGroup.class)) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(this.mView.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (getOverflow() != 0) {
                viewGroup.setClipChildren(false);
            }
            ViewCompat.setClipBounds(this.mView, getBoundRectForOverflow());
            if (Build.VERSION.SDK_INT < 18 && hasAnimationRunning() && ZeusTransformUtils.instanceOf(getParent(), LynxUI.class) && ((LynxUI) ZeusTransformUtils.preCheckCast(getParent(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getOverflow() != 0) {
                viewGroup.setClipChildren(false);
            }
        }
        if (getOverflow() != 0 && ((getWidth() == 0 || getHeight() == 0) && ZeusTransformUtils.instanceOf(this.mView, AndroidText.class))) {
            ((AndroidText) ZeusTransformUtils.preCheckCast(this.mView, AndroidText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOverflow(getOverflow());
        }
        TraceEvent.b(str);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        handleLayout();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onAnimatedNodeReady() {
        com.lynx.tasm.animation.c_.a aVar;
        updatePerspectiveToView();
        if (shouldDoTransform()) {
            this.mBackgroundManager.a(this.mTransformOrigin);
            if (shouldDoTransformTransition()) {
                this.mTransitionAnimator.a(this);
            } else {
                com.lynx.tasm.animation.c_.a aVar2 = this.mTransitionAnimator;
                if (aVar2 != null) {
                    aVar2.a((Integer) 4096);
                }
                this.mBackgroundManager.a(this.mTransformRaw);
            }
        }
        if (!this.mIsFirstAnimatedReady && (aVar = this.mTransitionAnimator) != null) {
            aVar.d();
        }
        com.lynx.tasm.animation.a_.a aVar3 = this.mKeyframeManager;
        if (aVar3 != null) {
            aVar3.c();
        }
        super.onAnimatedNodeReady();
    }

    public int getBackgroundColor() {
        return this.mBackgroundManager.d();
    }

    public com.lynx.tasm.behavior.ui.utils.a getBackgroundManager() {
        return this.mBackgroundManager;
    }

    public ReadableMap getKeyframes(String str) {
        if (this.mContext != null) {
            return this.mContext.b(str);
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initTransitionAnimator(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mTransitionAnimator == null) {
            this.mTransitionAnimator = new com.lynx.tasm.animation.c_.a(getTransitionUI());
        }
        if (this.mTransitionAnimator.a(readableMap2)) {
            return;
        }
        this.mTransitionAnimator = null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public com.lynx.tasm.animation.c_.a getTransitionAnimator() {
        return this.mTransitionAnimator;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean getVisibility() {
        return this.mSetVisibleByCSS;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "accessibility-label")
    public void setAccessibilityLabel(com.lynx.react.bridge.a aVar) {
        super.setAccessibilityLabel((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        T t = this.mView;
        if (t != null) {
            t.setFocusable(true);
            this.mView.setContentDescription(getAccessibilityLabel());
        }
    }

    public com.lynx.tasm.behavior.b_.a getFakeSharedElementManager() {
        return this.mHeroAnimOwner;
    }

    public void execEnterAnim(b.InterfaceC0154b interfaceC0154b) {
        this.mHeroAnimOwner.a((b.InterfaceC0154b) ZeusTransformUtils.wrapperContextForParams(interfaceC0154b, b.InterfaceC0154b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void execExitAnim(b.c cVar) {
        this.mHeroAnimOwner.a((b.c) ZeusTransformUtils.wrapperContextForParams(cVar, b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void execPauseAnim() {
        this.mHeroAnimOwner.a();
    }

    public void execResumeAnim() {
        this.mHeroAnimOwner.b();
    }

    public void setEnterAnim(com.lynx.tasm.animation.a aVar) {
        this.mHeroAnimOwner.a(aVar);
    }

    public void setExitAnim(com.lynx.tasm.animation.a aVar) {
        this.mHeroAnimOwner.b(aVar);
    }

    public void setPauseAnim(com.lynx.tasm.animation.a aVar) {
        this.mHeroAnimOwner.c(aVar);
    }

    public void setResumeAnim(com.lynx.tasm.animation.a aVar) {
        this.mHeroAnimOwner.d(aVar);
    }

    public void onAnimationEnd(String str) {
        this.mHeroAnimOwner.a(str);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean enableLayoutAnimation() {
        com.lynx.tasm.animation.b_.c cVar = this.mLayoutAnimator;
        return cVar != null && cVar.e();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public com.lynx.tasm.animation.b_.c getLayoutAnimator() {
        return this.mLayoutAnimator;
    }

    private void prepareLayoutAnimator() {
        if (this.mLayoutAnimator == null) {
            this.mLayoutAnimator = new com.lynx.tasm.animation.b_.c();
        }
    }

    @LynxProp(name = "layout-animation-create-duration")
    public void setLayoutAnimationCreateDuration(double d) {
        prepareLayoutAnimator();
        this.mLayoutAnimator.b().b((long) d);
    }

    @LynxProp(name = "layout-animation-create-property")
    public void setLayoutAnimationCreateProperty(int i) {
        prepareLayoutAnimator();
        this.mLayoutAnimator.b().a(i);
    }

    @LynxProp(name = "layout-animation-create-timing-function")
    public void setLayoutAnimationCreateTimingFunc(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        prepareLayoutAnimator();
        this.mLayoutAnimator.b().a(readableArray2);
    }

    public void setLayoutAnimationTimingFunc(int i, int i2, float f, float f2, float f3, float f4, int i3) {
        prepareLayoutAnimator();
        if (i == 0) {
            this.mLayoutAnimator.b().a(i2, f, f2, f3, f4, i3);
        } else if (i == 1) {
            this.mLayoutAnimator.c().a(i2, f, f2, f3, f4, i3);
        } else if (i == 2) {
            this.mLayoutAnimator.d().a(i2, f, f2, f3, f4, i3);
        }
    }

    @LynxProp(name = "layout-animation-create-delay")
    public void setLayoutAnimationCreateDelay(double d) {
        prepareLayoutAnimator();
        this.mLayoutAnimator.b().a((long) d);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLayoutAnimationData(int i, long j, long j2, int i2, int i3, float f, float f2, float f3, float f4, int i4) {
        prepareLayoutAnimator();
        if (i == 0) {
            setLayoutAnimationCreateDuration(j);
            setLayoutAnimationCreateDelay(j2);
            setLayoutAnimationCreateProperty(i2);
        } else if (i == 1) {
            setLayoutAnimationUpdateDuration(j);
            setLayoutAnimationUpdateDelay(j2);
            setLayoutAnimationUpdateProperty(i2);
        } else if (i == 2) {
            setLayoutAnimationDeleteDuration(j);
            setLayoutAnimationDeleteDelay(j2);
            setLayoutAnimationDeleteProperty(i2);
        }
        setLayoutAnimationTimingFunc(i, i3, f, f2, f3, f4, i4);
    }

    @LynxProp(name = "layout-animation-update-duration")
    public void setLayoutAnimationUpdateDuration(double d) {
        prepareLayoutAnimator();
        this.mLayoutAnimator.c().b((long) d);
    }

    @LynxProp(name = "layout-animation-update-property")
    public void setLayoutAnimationUpdateProperty(int i) {
        prepareLayoutAnimator();
        this.mLayoutAnimator.c().a(i);
    }

    @LynxProp(name = "layout-animation-update-timing-function")
    public void setLayoutAnimationUpdateTimingFunc(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        prepareLayoutAnimator();
        this.mLayoutAnimator.c().a(readableArray2);
    }

    @LynxProp(name = "layout-animation-update-delay")
    public void setLayoutAnimationUpdateDelay(double d) {
        prepareLayoutAnimator();
        this.mLayoutAnimator.c().a((long) d);
    }

    @LynxProp(name = "layout-animation-delete-duration")
    public void setLayoutAnimationDeleteDuration(double d) {
        prepareLayoutAnimator();
        this.mLayoutAnimator.d().b((long) d);
    }

    @LynxProp(name = "layout-animation-delete-property")
    public void setLayoutAnimationDeleteProperty(int i) {
        prepareLayoutAnimator();
        this.mLayoutAnimator.d().a(i);
    }

    @LynxProp(name = "layout-animation-delete-timing-function")
    public void setLayoutAnimationDeleteTimingFunc(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        prepareLayoutAnimator();
        this.mLayoutAnimator.d().a(readableArray2);
    }

    @LynxProp(name = "layout-animation-delete-delay")
    public void setLayoutAnimationDeleteDelay(double d) {
        prepareLayoutAnimator();
        this.mLayoutAnimator.d().a((long) d);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean checkStickyOnParentScroll(int i, int i2) {
        boolean checkStickyOnParentScroll = super.checkStickyOnParentScroll(i, i2);
        this.mBackgroundManager.a(this.mSticky != null ? new PointF(this.mSticky.a, this.mSticky.b) : null);
        return checkStickyOnParentScroll;
    }

    @LynxProp(name = "filter")
    public void setFilter(float f) {
        if (this.mView == null) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.0f - f);
        Paint paint = new Paint(1);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.mView.setLayerType(2, paint);
    }

    public boolean hasAnimationRunning() {
        com.lynx.tasm.animation.c_.a aVar;
        T t;
        com.lynx.tasm.animation.a_.a aVar2 = this.mKeyframeManager;
        return (aVar2 != null && aVar2.e()) || ((aVar = this.mTransitionAnimator) != null && aVar.c()) || !((t = this.mView) == null || t.getAnimation() == null);
    }

    public boolean isRtl() {
        return this.mLynxDirection == 2;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isUserInteractionEnabled() {
        T t;
        return this.userInteractionEnabled && (t = this.mView) != null && t.getVisibility() == 0;
    }

    public void updatePerspectiveToView() {
        float width;
        float f;
        float f2;
        double d;
        double d2;
        int height;
        float f3 = this.mContext.c().density;
        if (this.mPerspective != null && this.mPerspective.size() > 1 && this.mPerspective.getInt(1) != 3) {
            if (this.mPerspective.getInt(1) == 0) {
                double d3 = f3;
                f2 = (float) (this.mPerspective.getDouble(0) * d3 * d3 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER);
                this.mView.setCameraDistance(f2);
            }
            if (this.mPerspective.getInt(1) == 1) {
                d2 = this.mPerspective.getDouble(0) / 100.0d;
                height = this.mContext.g().getWidth();
            } else if (this.mPerspective.getInt(1) == 2) {
                d2 = this.mPerspective.getDouble(0) / 100.0d;
                height = this.mContext.g().getHeight();
            } else {
                d = this.mPerspective.getDouble(0);
                width = ((float) d) * f3;
                f = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
            }
            d = d2 * height;
            width = ((float) d) * f3;
            f = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
        } else {
            width = (getWidth() > getHeight() ? getWidth() : getHeight()) * f3 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
            f = 100.0f;
        }
        f2 = f * width;
        this.mView.setCameraDistance(f2);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        com.lynx.tasm.animation.c_.a aVar = this.mTransitionAnimator;
        if (aVar != null) {
            aVar.e();
        }
    }
}
