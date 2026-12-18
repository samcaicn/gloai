package com.lynx.tasm.behavior.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxPropGroup;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.k;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.shadow.m;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll;
import com.lynx.tasm.behavior.ui.utils.b;
import com.lynx.tasm.behavior.utils.PropsUpdater;
import com.lynx.tasm.utils.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class LynxBaseUI implements com.lynx.tasm.behavior.a_.a, g {
    protected static final int DEFAULT_PERSPECTIVE_FACTOR = 100;
    public static final short OVERFLOW_HIDDEN = 0;
    public static final short OVERFLOW_X = 1;
    public static final short OVERFLOW_XY = 3;
    public static final short OVERFLOW_Y = 2;
    private static final String TAG = "LynxBaseUI";
    protected boolean hasTransformChanged;
    protected int mAccessibilityElementStatus;
    private String mAccessibilityLabel;
    protected int mBackgroundColor;
    protected Bitmap.Config mBitmapConfig;
    private boolean mBlockNativeEvent;
    protected int mBorderBottomWidth;
    protected int mBorderLeftWidth;
    protected int mBorderRightWidth;
    protected int mBorderTopWidth;
    private Rect mBound;
    protected int mCSSPosition;
    protected final List<LynxBaseUI> mChildren;
    private boolean mClipToRadius;
    protected j mContext;
    private ReadableMap mDataset;
    protected g mDrawParent;
    protected a mDrawableCallback;
    private boolean mEnableScrollMonitor;
    protected Map<String, com.lynx.tasm.b_.a> mEvents;
    private String mExposureID;
    private String mExposureScene;
    private float mExtraOffsetX;
    private float mExtraOffsetY;
    protected int mFlattenChildrenCount;
    protected boolean mFocusable;
    protected float mFontSize;
    private boolean mHasRadius;
    private int mHeight;
    private String mIdSelector;
    protected boolean mIgnoreFocus;
    protected boolean mIsFirstAnimatedReady;
    protected boolean mIsTransformNode;
    private final Point mLastSize;
    private float mLastTranslateZ;
    private final Point mLatestSize;
    private int mLeft;
    protected com.lynx.tasm.behavior.ui.utils.f mLynxBackground;
    protected int mLynxDirection;
    protected int mMarginBottom;
    protected int mMarginLeft;
    protected int mMarginRight;
    protected int mMarginTop;
    protected float mMaxHeight;
    private String mName;
    private boolean mNeedSortChildren;
    protected LynxBaseUI mNextDrawUI;
    private WeakReference<int[]> mOffsetDescendantRectToLynxView;
    private boolean mOnResponceChain;
    private int mOriginLeft;
    private int mOriginTop;
    protected int mOverflow;
    protected int mPaddingBottom;
    protected int mPaddingLeft;
    protected int mPaddingRight;
    protected int mPaddingTop;
    protected Object mParam;
    protected g mParent;
    protected ReadableArray mPerspective;
    protected LynxBaseUI mPreviousDrawUI;
    private final JavaOnlyMap mProps;
    private String mRefId;
    private String mScrollMonitorTag;
    private volatile d mScrollStateChangeListener;
    private boolean mShouldAttachChildrenView;
    private int mSign;
    private volatile Set<d> mStateChangeListeners;
    protected b mSticky;
    private String mTagName;
    private String mTestTagName;
    private int mTop;
    private float mTouchSlop;
    protected com.lynx.tasm.behavior.ui.utils.h mTransformOrigin;
    protected List<com.lynx.tasm.behavior.ui.utils.j> mTransformRaw;
    private int mWidth;
    protected boolean userInteractionEnabled;
    public static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5};
    protected static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);

    public boolean canHaveFlattenChild() {
        return true;
    }

    public void dispatchProperties(q qVar) {
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public boolean dispatchTouch(String str, MotionEvent motionEvent) {
        return false;
    }

    public boolean enableLayoutAnimation() {
        return false;
    }

    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return null;
    }

    public int getInitialOverflowType() {
        return 1;
    }

    public com.lynx.tasm.animation.a_.a getKeyframeManager() {
        return null;
    }

    public com.lynx.tasm.animation.b_.c getLayoutAnimator() {
        return null;
    }

    public float getScaleX() {
        return 1.0f;
    }

    public float getScaleY() {
        return 1.0f;
    }

    public int getScrollX() {
        return 0;
    }

    public int getScrollY() {
        return 0;
    }

    public com.lynx.tasm.animation.c_.a getTransitionAnimator() {
        return null;
    }

    public float getTranslationX() {
        return CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
    }

    public float getTranslationY() {
        return CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
    }

    public float getTranslationZ() {
        return CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
    }

    public boolean getVisibility() {
        return true;
    }

    public int getZIndex() {
        return 0;
    }

    public void initTransitionAnimator(ReadableMap readableMap) {
    }

    public void initialize() {
    }

    @Override // com.lynx.tasm.behavior.ui.g
    public void invalidate() {
    }

    public boolean isFlatten() {
        return false;
    }

    public boolean isScrollContainer() {
        return false;
    }

    public boolean isScrollable() {
        return false;
    }

    public boolean needCustomLayout() {
        return false;
    }

    @Deprecated
    public void onAnimationUpdated() {
    }

    public void onBeforeAnimation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
    }

    public void onBorderRadiusUpdated(int i) {
    }

    public void onDrawingPositionChanged() {
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public void onFocusChanged(boolean z, boolean z2) {
    }

    public void onLayoutFinish(long j) {
    }

    public void renderIfNeeded() {
    }

    public void requestLayout() {
    }

    public float[] scrollBy(float f, float f2) {
        return new float[]{CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER, CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER, f, f2};
    }

    public void setAnimation(ReadableArray readableArray) {
    }

    public void setAnimationData(String[] strArr, float[] fArr) {
    }

    @LynxProp(name = "caret-color")
    public void setCaretColor(String str) {
    }

    public void setLayoutAnimationData(int i, long j, long j2, int i2, int i3, float f, float f2, float f3, float f4, int i4) {
    }

    public void setTransitionData(float[] fArr) {
    }

    public void updateExtraData(Object obj) {
    }

    public LynxBaseUI getPreviousDrawUI() {
        return this.mPreviousDrawUI;
    }

    public void setPreviousDrawUI(LynxBaseUI lynxBaseUI) {
        this.mPreviousDrawUI = lynxBaseUI;
    }

    public LynxBaseUI getNextDrawUI() {
        return this.mNextDrawUI;
    }

    public void setNextDrawUI(LynxBaseUI lynxBaseUI) {
        this.mNextDrawUI = lynxBaseUI;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b extends RectF {
        float a;
        float b;

        public b() {
        }
    }

    public j getLynxContext() {
        return this.mContext;
    }

    public void recognizeGesturere() {
        j jVar = this.mContext;
        if (jVar != null) {
            jVar.a(this);
        }
    }

    @Deprecated
    public LynxBaseUI(Context context) {
        this((j) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public LynxBaseUI(j jVar) {
        this((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public LynxBaseUI(j jVar, Object obj) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mPreviousDrawUI = null;
        this.mNextDrawUI = null;
        this.mIsTransformNode = false;
        this.mChildren = new ArrayList();
        this.mProps = new JavaOnlyMap();
        this.mDataset = new JavaOnlyMap();
        this.mHasRadius = false;
        this.mOverflow = 0;
        this.mClipToRadius = false;
        this.mFocusable = false;
        this.mIgnoreFocus = false;
        this.mPerspective = null;
        this.hasTransformChanged = false;
        this.userInteractionEnabled = true;
        this.mSticky = null;
        this.mMaxHeight = -1.0f;
        this.mBackgroundColor = 0;
        this.mShouldAttachChildrenView = false;
        this.mExtraOffsetX = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
        this.mExtraOffsetY = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
        this.mAccessibilityLabel = "";
        this.mAccessibilityElementStatus = -1;
        this.mDrawableCallback = new a();
        this.mBitmapConfig = null;
        this.mCSSPosition = 1;
        this.mTouchSlop = 8.0f;
        this.mOnResponceChain = false;
        this.mBlockNativeEvent = false;
        this.mFlattenChildrenCount = 0;
        this.mNeedSortChildren = false;
        this.mLastTranslateZ = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
        this.mOffsetDescendantRectToLynxView = new WeakReference<>(null);
        this.mIsFirstAnimatedReady = true;
        this.mLynxDirection = 3;
        this.mContext = jVar2;
        this.mParam = obj;
        com.lynx.tasm.behavior.ui.utils.f fVar = new com.lynx.tasm.behavior.ui.utils.f(jVar2);
        this.mLynxBackground = fVar;
        fVar.a(this.mDrawableCallback);
        float a2 = com.lynx.tasm.utils.h.a(14.0f);
        this.mFontSize = a2;
        this.mLynxBackground.a(a2);
        this.mLatestSize = new Point();
        this.mLastSize = new Point();
        initialize();
    }

    public void destroy() {
        this.mContext.l().a(this);
    }

    public void setLynxBackground(com.lynx.tasm.behavior.ui.utils.f fVar) {
        this.mLynxBackground = fVar;
    }

    public com.lynx.tasm.behavior.ui.utils.f getLynxBackground() {
        return this.mLynxBackground;
    }

    public void setSign(int i, String str) {
        this.mSign = i;
        this.mTagName = str;
    }

    public String getTagName() {
        return this.mTagName;
    }

    public void setEvents(Map<String, com.lynx.tasm.b_.a> map) {
        this.mEvents = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setParent(g gVar) {
        d[] dVarArr;
        d[] dVarArr2;
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mStateChangeListeners == null) {
            this.mParent = gVar2;
            return;
        }
        int i = 0;
        if (ZeusTransformUtils.instanceOf(gVar2, LynxBaseUI.class)) {
            synchronized (this) {
                dVarArr2 = (d[]) this.mStateChangeListeners.toArray(new d[this.mStateChangeListeners.size()]);
            }
            int length = dVarArr2.length;
            while (i < length) {
                ((LynxBaseUI) ZeusTransformUtils.preCheckCast(gVar2, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).registerScrollStateListener(dVarArr2[i]);
                i++;
            }
        } else if (ZeusTransformUtils.instanceOf(this.mParent, LynxBaseUI.class)) {
            synchronized (this) {
                dVarArr = (d[]) this.mStateChangeListeners.toArray(new d[this.mStateChangeListeners.size()]);
            }
            int length2 = dVarArr.length;
            while (i < length2) {
                ((LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mParent, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).unRegisterScrollStateListener(dVarArr[i]);
                i++;
            }
        }
        this.mParent = gVar2;
    }

    public void setDrawParent(g gVar) {
        this.mDrawParent = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public LynxBaseUI getDrawParent() {
        return (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mDrawParent, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public g getParent() {
        return this.mParent;
    }

    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        this.mChildren.add(i, lynxBaseUI);
        lynxBaseUI.setParent(this);
    }

    public void flattenChildrenCountIncrement() {
        this.mFlattenChildrenCount++;
    }

    public void removeChild(LynxBaseUI lynxBaseUI) {
        this.mChildren.remove(lynxBaseUI);
        lynxBaseUI.setParent(null);
    }

    public void flattenChildrenCountDecrement() {
        this.mFlattenChildrenCount--;
    }

    public int flattenChildrenCount() {
        return this.mFlattenChildrenCount;
    }

    public int getIndex(LynxBaseUI lynxBaseUI) {
        return this.mChildren.indexOf(lynxBaseUI);
    }

    public List<LynxBaseUI> getChildren() {
        return this.mChildren;
    }

    public LynxBaseUI getChildAt(int i) {
        return (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public JavaOnlyMap getProps() {
        return this.mProps;
    }

    public boolean getClipToRadius() {
        return this.mClipToRadius;
    }

    public final void updateProperties(q qVar) {
        updatePropertiesInterval(qVar);
        afterPropsUpdated(qVar);
    }

    public void updatePropertiesInterval(q qVar) {
        this.mProps.merge(qVar.a);
        PropsUpdater.a(this, qVar);
    }

    public void afterPropsUpdated(q qVar) {
        onPropsUpdated();
        onAnimationUpdated();
    }

    public void updateAttributes(q qVar) {
        updateProperties(qVar);
    }

    @LynxUIMethod
    public void boundingClientRect(ReadableMap readableMap, Callback callback) {
        ((Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invoke(0, getPositionInfo());
    }

    @LynxUIMethod
    public void requestUIInfo(ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList();
        if (readableMap2 != null) {
            ReadableMapKeySetIterator keySetIterator = readableMap2.keySetIterator();
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                if (readableMap2.getBoolean(nextKey, false)) {
                    arrayList.add(nextKey);
                }
            }
        }
        JavaOnlyMap positionInfo = getPositionInfo();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (arrayList.contains("id")) {
            javaOnlyMap.put("id", getIdSelector());
        }
        if (arrayList.contains("dataset")) {
            javaOnlyMap.put("dataset", getDataset());
        }
        if (arrayList.contains("rect")) {
            javaOnlyMap.put("left", positionInfo.get("left"));
            javaOnlyMap.put("top", positionInfo.get("top"));
            javaOnlyMap.put("right", positionInfo.get("right"));
            javaOnlyMap.put("bottom", positionInfo.get("bottom"));
        }
        if (arrayList.contains("size")) {
            javaOnlyMap.put("width", positionInfo.get("width"));
            javaOnlyMap.put("height", positionInfo.get("height"));
        }
        if (arrayList.contains("scrollOffset")) {
            float f = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c().density;
            javaOnlyMap.put("scrollLeft", Float.valueOf(getScrollX() / f));
            javaOnlyMap.put("scrollTop", Float.valueOf(getScrollY() / f));
        }
        if (arrayList.contains("node")) {
            javaOnlyMap.put("node", new JavaOnlyMap());
        }
        callback2.invoke(0, javaOnlyMap);
    }

    private JavaOnlyMap getPositionInfo() {
        Rect boundingClientRect = getBoundingClientRect();
        float f = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c().density;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("id", getIdSelector());
        javaOnlyMap.putMap("dataset", new JavaOnlyMap());
        javaOnlyMap.putDouble("left", boundingClientRect.left / f);
        javaOnlyMap.putDouble("top", boundingClientRect.top / f);
        javaOnlyMap.putDouble("right", boundingClientRect.right / f);
        javaOnlyMap.putDouble("bottom", boundingClientRect.bottom / f);
        javaOnlyMap.putDouble("width", boundingClientRect.width() / f);
        javaOnlyMap.putDouble("height", boundingClientRect.height() / f);
        return javaOnlyMap;
    }

    @LynxUIMethod
    public void scrollIntoView(ReadableMap readableMap) {
        HashMap hashMap;
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap2 == null || (hashMap = (HashMap) ZeusTransformUtils.preCheckCast(readableMap2.toHashMap().get("scrollIntoViewOptions"), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        String str = hashMap.containsKey("behavior") ? (String) ZeusTransformUtils.preCheckCast(hashMap.get("behavior"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "auto";
        String str2 = hashMap.containsKey("block") ? (String) ZeusTransformUtils.preCheckCast(hashMap.get("block"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "start";
        String str3 = hashMap.containsKey("inline") ? (String) ZeusTransformUtils.preCheckCast(hashMap.get("inline"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "nearest";
        for (LynxBaseUI lynxBaseUI = this; lynxBaseUI.getParent() != null && ZeusTransformUtils.instanceOf(lynxBaseUI.getParent(), LynxBaseUI.class); lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI.getParent(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            if (ZeusTransformUtils.instanceOf(lynxBaseUI, AbsLynxUIScroll.class)) {
                ((AbsLynxUIScroll) ZeusTransformUtils.preCheckCast(lynxBaseUI, AbsLynxUIScroll.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this, str.equals("smooth"), str2, str3);
                return;
            }
        }
    }

    @LynxProp(name = "focusable")
    public void setFocusable(Boolean bool) {
        this.mFocusable = bool != null ? bool.booleanValue() : false;
    }

    @LynxProp(name = "ignore-focus")
    public void setIgnoreFocus(Boolean bool) {
        this.mIgnoreFocus = bool != null ? bool.booleanValue() : false;
    }

    @LynxProp(name = "lynx-test-tag")
    public void setTestID(String str) {
        this.mTestTagName = str;
    }

    public String getTestID() {
        String str = this.mTestTagName;
        return str == null ? "" : str;
    }

    public Rect getBoundingClientRect() {
        int i;
        ViewGroup a2 = this.mContext.p().a();
        int i2 = 0;
        if (a2 == null) {
            return new Rect(0, 0, getWidth() + 0, getHeight() + 0);
        }
        if (ZeusTransformUtils.instanceOf(this, LynxUI.class)) {
            View view = ((LynxUI) ZeusTransformUtils.preCheckCast(this, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mView;
            if (ZeusTransformUtils.instanceOf(view, UIShadowProxy.d.class) && ((UIShadowProxy.d) ZeusTransformUtils.preCheckCast(view, UIShadowProxy.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildCount() > 0) {
                view = ((UIShadowProxy.d) ZeusTransformUtils.preCheckCast(view, UIShadowProxy.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildAt(0);
            }
            Rect rect = new Rect();
            View rootView = view.getRootView();
            if (a2.getRootView() != rootView && ZeusTransformUtils.instanceOf(rootView, ViewGroup.class)) {
                a2 = (ViewGroup) ZeusTransformUtils.preCheckCast(rootView, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            try {
                a2.offsetDescendantRectToMyCoords(view, rect);
                rect.offset(view.getScrollX(), view.getScrollY());
            } catch (IllegalArgumentException unused) {
            }
            int[] k = getK();
            if (k[0] != Integer.MIN_VALUE) {
                rect.offset(k[0], k[1]);
            }
            int i3 = rect.top;
            i2 = rect.left;
            i = i3;
        } else if (ZeusTransformUtils.instanceOf(this, LynxFlattenUI.class)) {
            g gVar = this.mParent;
            if (gVar != null && gVar != this.mContext.p()) {
                i = 0;
                LynxBaseUI lynxBaseUI = this;
                while (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxFlattenUI.class) && lynxBaseUI != this.mContext.p()) {
                    i2 += lynxBaseUI.getOriginLeft();
                    i += lynxBaseUI.getOriginTop();
                    lynxBaseUI = lynxBaseUI.getParentBaseUI();
                }
                if (lynxBaseUI != null) {
                    Rect boundingClientRect = lynxBaseUI.getBoundingClientRect();
                    i2 += boundingClientRect.left - lynxBaseUI.getScrollX();
                    i += boundingClientRect.top - lynxBaseUI.getScrollY();
                }
            } else {
                i2 = this.mLeft;
                i = this.mTop;
            }
        } else {
            i = 0;
        }
        return new Rect(i2, i, getWidth() + i2, getHeight() + i);
    }

    public Rect getRectToWindow() {
        UIBody.a a2 = this.mContext.p().a();
        if (a2 == null) {
            return new Rect();
        }
        int[] iArr = new int[2];
        a2.getLocationInWindow(iArr);
        Rect boundingClientRect = getBoundingClientRect();
        boundingClientRect.offset(iArr[0], iArr[1]);
        return boundingClientRect;
    }

    @LynxProp(name = "name")
    public void setName(String str) {
        this.mName = str;
    }

    @LynxProp(name = "idSelector")
    public void setIdSelector(String str) {
        this.mIdSelector = str;
    }

    @LynxProp(name = "react-ref")
    public void setRefIdSelector(String str) {
        this.mRefId = str;
    }

    @LynxProp(name = "dataset")
    public void setDataset(ReadableMap readableMap) {
        this.mDataset = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @LynxProp(defaultInt = 0, name = "background-color")
    public void setBackgroundColor(int i) {
        this.mBackgroundColor = i;
        if (getKeyframeManager() != null) {
            getKeyframeManager().a("BackgroundColor", Integer.valueOf(i));
        }
        if (getTransitionAnimator() != null && getTransitionAnimator().a(64)) {
            getTransitionAnimator().a(this, 64, Integer.valueOf(i));
        } else {
            this.mLynxBackground.a(i);
            invalidate();
        }
    }

    private boolean isImageConfigBadCase() {
        return Build.VERSION.SDK_INT == 25 && isMeizu15();
    }

    private static boolean isMeizu() {
        String str = Build.BRAND;
        return str != null && str.toLowerCase(Locale.ENGLISH).indexOf("meizu") > -1;
    }

    private static boolean isMeizu15() {
        if (!isMeizu() || TextUtils.isEmpty(Build.DEVICE)) {
            return false;
        }
        return Build.DEVICE.contains("15");
    }

    @LynxProp(name = "image-config")
    public void setImageConfig(String str) {
        if (str == null || str.equalsIgnoreCase("")) {
            this.mBitmapConfig = null;
            return;
        }
        if (str.equalsIgnoreCase("ALPHA_8")) {
            this.mBitmapConfig = Bitmap.Config.ALPHA_8;
        } else if (str.equalsIgnoreCase("RGB_565")) {
            if (!isImageConfigBadCase()) {
                this.mBitmapConfig = Bitmap.Config.RGB_565;
            } else {
                LLog.d("LynxBaseUI setImageConfig warn: ", "RGB_565 can't be set on Meizu15");
                this.mBitmapConfig = null;
            }
        } else if (str.equalsIgnoreCase("ARGB_8888")) {
            this.mBitmapConfig = Bitmap.Config.ARGB_8888;
        } else if (str.equalsIgnoreCase("RGBA_F16")) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.mBitmapConfig = Bitmap.Config.RGBA_F16;
            } else {
                LLog.d("LynxBaseUI setImageConfig warn: ", "RGBA_F16 requires build version >= VERSION_CODES.O");
                this.mBitmapConfig = null;
            }
        } else if (str.equalsIgnoreCase("HARDWARE")) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.mBitmapConfig = Bitmap.Config.HARDWARE;
            } else {
                this.mBitmapConfig = null;
                LLog.d("LynxBaseUI setImageConfig warn: ", "HARDWARE requires build version >= VERSION_CODES.O");
            }
        } else {
            this.mBitmapConfig = null;
        }
        com.lynx.tasm.behavior.ui.utils.f fVar = this.mLynxBackground;
        if (fVar != null) {
            fVar.a(this.mBitmapConfig);
        }
    }

    @LynxProp(name = "bitmap-gradient")
    public void setEnableBitmapGradient(boolean z) {
        this.mLynxBackground.b(z);
        invalidate();
    }

    @LynxProp(name = "background-image")
    public void setBackgroundImage(ReadableArray readableArray) {
        this.mLynxBackground.a((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidate();
    }

    @LynxProp(name = "background-origin")
    public void setBackgroundOrigin(ReadableArray readableArray) {
        this.mLynxBackground.d((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidate();
    }

    @LynxProp(name = "background-position")
    public void setBackgroundPosition(ReadableArray readableArray) {
        this.mLynxBackground.b((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidate();
    }

    @LynxProp(name = "background-repeat")
    public void setBackgroundRepeat(ReadableArray readableArray) {
        this.mLynxBackground.e((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidate();
    }

    @LynxProp(name = "background-size")
    public void setBackgroundSize(ReadableArray readableArray) {
        this.mLynxBackground.c((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidate();
    }

    @LynxProp(name = "box-shadow")
    public void setBoxShadow(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(this.mParent, UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.mParent, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setBoxShadow(readableArray2);
        }
    }

    @LynxProp(name = "exposure-id")
    public void setExposureID(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mContext.c(this);
        String a2 = com.lynx.tasm.behavior.ui.list.e.a(aVar2, "");
        if (a2.isEmpty()) {
            this.mExposureID = null;
            LLog.e(TAG, "setExposureID(Dynamic exposureID) failed, since it is not number/string, or it is empty string");
            LLog.a(new RuntimeException("setExposureID(Dynamic exposureID) failed, since it is not number/string, or it is empty string"));
            return;
        }
        this.mExposureID = a2;
    }

    public String getExposureID() {
        return this.mExposureID;
    }

    @LynxProp(name = "exposure-scene")
    public void setExposureScene(String str) {
        this.mContext.c(this);
        this.mExposureScene = str;
    }

    public String getExposureScene() {
        return this.mExposureScene;
    }

    @Deprecated
    public void setBorderRadius(int i, String str) {
        LLog.a(new RuntimeException("setBorderWidth(int, String) is deprecated.This has no effect."));
    }

    @Deprecated
    public void setBorderWidth(int i, String str) {
        LLog.a(new RuntimeException("setBorderWidth(int, String) is deprecated.This has no effect."));
    }

    @Deprecated
    public void setBorderColor(String str) {
        LLog.a(new RuntimeException("setBorderColor(String) is deprecated.This has no effect."));
    }

    @LynxPropGroup(names = {"border-radius", "border-top-left-radius", "border-top-right-radius", "border-bottom-right-radius", "border-bottom-left-radius"})
    public void setBorderRadius(int i, ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i2 = 0;
        this.mHasRadius = false;
        if (readableArray2 == null || readableArray2.size() <= 0) {
            if (i == 0) {
                while (i2 < 4) {
                    i2++;
                    this.mLynxBackground.a(i2, new b.a());
                }
            } else {
                this.mLynxBackground.a(i, new b.a());
            }
            onBorderRadiusUpdated(i);
            return;
        }
        this.mHasRadius = true;
        if (i == 0) {
            LLog.a(readableArray2.size() == 16);
            while (i2 < 4) {
                int i3 = i2 + 1;
                this.mLynxBackground.a(i3, b.a.a(readableArray2, i2 * 4));
                i2 = i3;
            }
        } else {
            LLog.a(readableArray2.size() == 4);
            this.mLynxBackground.a(i, b.a.a(readableArray2, 0));
        }
        onBorderRadiusUpdated(i);
    }

    public void setBorderRadius(int i, float f) {
        if (!m.a(f) && f < CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER) {
            f = 1.0E21f;
        }
        b.a aVar = new b.a();
        aVar.a = f;
        aVar.b = f;
        aVar.c = b.c.NUMBER;
        aVar.d = b.c.NUMBER;
        if (i == 0) {
            for (int i2 = 1; i2 < 5; i2++) {
                this.mLynxBackground.a(i2, aVar);
            }
        } else {
            this.mLynxBackground.a(i, aVar);
        }
        onBorderRadiusUpdated(i);
    }

    public void setBorderRadius(int i, float f, float f2) {
        if (!m.a(f) && f < CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER) {
            f = 1.0E21f;
        }
        if (!m.a(f2) && f2 < CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER) {
            f2 = 1.0E21f;
        }
        b.a aVar = new b.a();
        aVar.a = f;
        aVar.b = f2;
        aVar.c = b.c.NUMBER;
        aVar.d = b.c.NUMBER;
        if (i == 0) {
            for (int i2 = 1; i2 < 5; i2++) {
                this.mLynxBackground.a(i2, aVar);
            }
        } else {
            this.mLynxBackground.a(i, aVar);
        }
        onBorderRadiusUpdated(i);
    }

    @LynxProp(name = "overflow")
    public void setOverflow(Integer num) {
        int intValue;
        if (num == null) {
            intValue = getInitialOverflowType();
        } else {
            intValue = num.intValue();
        }
        setOverflow(intValue);
    }

    public void setOverflow(int i) {
        setOverflowWithMask((short) 3, i);
    }

    @LynxProp(name = "overflow-x")
    public void setOverflowX(Integer num) {
        int intValue;
        if (num == null) {
            intValue = getInitialOverflowType();
        } else {
            intValue = num.intValue();
        }
        setOverflowWithMask((short) 1, intValue);
    }

    @LynxProp(name = "overflow-y")
    public void setOverflowY(Integer num) {
        int intValue;
        if (num == null) {
            intValue = getInitialOverflowType();
        } else {
            intValue = num.intValue();
        }
        setOverflowWithMask((short) 2, intValue);
    }

    public void setOverflowFiber(int i) {
        this.mOverflow = i;
        if (ZeusTransformUtils.instanceOf(this.mParent, UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.mParent, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOverflowFiber(i);
        }
    }

    @LynxProp(defaultBoolean = true, name = "user-interaction-enabled")
    public void setUserInteractionEnabled(boolean z) {
        this.userInteractionEnabled = z;
    }

    @LynxProp(defaultBoolean = false, name = "block-native-event")
    public void setBlockNativeEvent(boolean z) {
        this.mBlockNativeEvent = z;
    }

    public void setOverflowWithMask(short s, int i) {
        int i2 = this.mOverflow;
        this.mOverflow = i == 0 ? i2 | s : i2 & (~s);
        if (ZeusTransformUtils.instanceOf(this.mParent, UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.mParent, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOverflowWithMask(s, i);
        }
        requestLayout();
    }

    public int getOverflow() {
        return this.mOverflow;
    }

    public Rect getBoundRectForOverflow() {
        if (getOverflow() == 3) {
            return null;
        }
        return getClipBounds();
    }

    public Rect getClipBounds() {
        int i;
        int width = getWidth();
        int height = getHeight();
        DisplayMetrics c = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        int i2 = 0;
        if ((getOverflow() & 1) != 0) {
            i = 0 - c.widthPixels;
            width += c.widthPixels * 2;
        } else {
            i = 0;
        }
        if ((getOverflow() & 2) != 0) {
            i2 = 0 - c.heightPixels;
            height += c.heightPixels * 2;
        }
        return new Rect(i, i2, width + i, height + i2);
    }

    @LynxPropGroup(defaultInt = -1, names = {"border-style", "border-left-style", "border-right-style", "border-top-style", "border-bottom-style"})
    public void setBorderStyle(int i, int i2) {
        this.mLynxBackground.a(SPACING_TYPES[i], i2);
    }

    private float toPix(String str) {
        return l.a(str, this.mContext.p().getFontSize(), getFontSize(), r0.getWidth(), r0.getHeight(), 1.0E21f, this.mContext.c());
    }

    @LynxPropGroup(names = {"border-width", "border-left-width", "border-right-width", "border-top-width", "border-bottom-width"})
    public void setBorderWidth(int i, int i2) {
        this.mLynxBackground.a(SPACING_TYPES[i], i2);
    }

    private void setBorderColorForSpacingIndex(int i, Integer num) {
        this.mLynxBackground.a(i, num == null ? 1.0E21f : num.intValue() & 16777215, num != null ? num.intValue() >>> 24 : 1.0E21f);
    }

    @LynxPropGroup(customType = "Color", names = {"border-left-color", "border-right-color", "border-top-color", "border-bottom-color"})
    public void setBorderColor(int i, Integer num) {
        setBorderColorForSpacingIndex(SPACING_TYPES[i + 1], num);
    }

    @LynxProp(defaultInt = -16777216, name = "outline-color")
    public void setOutlineColor(int i) {
        if (ZeusTransformUtils.instanceOf(this.mParent, UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.mParent, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOutlineColor(i);
        }
    }

    @LynxProp(defaultInt = 0, name = "outline-width")
    public void setOutlineWidth(float f) {
        if (ZeusTransformUtils.instanceOf(this.mParent, UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.mParent, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOutlineWidth(f);
        }
    }

    @LynxProp(defaultInt = -1, name = "outline-style")
    public void setOutlineStyle(int i) {
        if (ZeusTransformUtils.instanceOf(this.mParent, UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.mParent, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(com.lynx.tasm.behavior.ui.utils.c.a(i));
        }
    }

    @LynxProp(defaultFloat = 1.0E21f, name = "font-size")
    public void setFontSize(float f) {
        if (f != 1.0E21f) {
            this.mFontSize = f;
            this.mLynxBackground.a(f);
        }
    }

    @LynxProp(name = "background-clip")
    public void setBackgroundClip(ReadableArray readableArray) {
        this.mLynxBackground.f((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @LynxProp(name = "clip-radius")
    public void setClipToRadius(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return;
        }
        ReadableType type = aVar2.getType();
        if (type == ReadableType.Boolean) {
            this.mClipToRadius = aVar2.b();
        } else if (type == ReadableType.String) {
            String f = aVar2.f();
            this.mClipToRadius = glide.equalsIgnoreCase("true") || glide.equalsIgnoreCase("yes");
        }
    }

    @Deprecated
    public void setBorderColor(Integer num) {
        setBorderColorForAllSpacingIndex(num);
    }

    @Deprecated
    private void setBorderColorForAllSpacingIndex(Integer num) {
        float intValue = num == null ? 1.0E21f : num.intValue() & 16777215;
        float intValue2 = num != null ? num.intValue() >>> 24 : 1.0E21f;
        for (int i = 1; i <= 4; i++) {
            this.mLynxBackground.a(SPACING_TYPES[i], intValue, intValue2);
        }
    }

    @LynxProp(name = "accessibility-label")
    public void setAccessibilityLabel(com.lynx.react.bridge.a aVar) {
        String str;
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 != null) {
            ReadableType type = aVar2.getType();
            if (type == ReadableType.String) {
                str = aVar2.f();
            } else if (type == ReadableType.Int || type == ReadableType.Number || type == ReadableType.Long) {
                str = String.valueOf(aVar2.d());
            } else if (type == ReadableType.Boolean) {
                str = String.valueOf(aVar2.b());
            }
            this.mAccessibilityLabel = str;
        }
        str = "";
        this.mAccessibilityLabel = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @LynxProp(name = "accessibility-element")
    public void setAccessibilityElement(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        var r0 = 1;
        r0 = 1;
        r0 = 1;
        if (aVar2 != null) {
            ReadableType type = aVar2.getType();
            if (type == ReadableType.String) {
                r0 = Boolean.parseBoolean(aVar2.f());
            } else if (type == ReadableType.Int || type == ReadableType.Number || type == ReadableType.Long) {
                if (aVar2.d() == 0) {
                    r0 = 0;
                }
            } else if (type == ReadableType.Boolean) {
                r0 = aVar2.b();
            }
        }
        this.mAccessibilityElementStatus = r0;
    }

    @LynxProp(defaultFloat = 1.0f, name = "position")
    public final void setCSSPosition(int i) {
        this.mCSSPosition = i;
    }

    @LynxProp(name = "enable-scroll-monitor")
    public void setEnableScrollMonitor(boolean z) {
        this.mEnableScrollMonitor = z;
    }

    @LynxProp(name = "scroll-monitor-tag")
    public void setScrollMonitorTag(String str) {
        this.mScrollMonitorTag = str;
    }

    @LynxProp(defaultInt = 3, name = "direction")
    public void setLynxDirection(int i) {
        this.mLynxDirection = i;
    }

    @LynxProp(name = "intersection-observers")
    public void setIntersectionObservers(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mContext.l().a(this);
        if (readableArray2 == null || !this.mEvents.containsKey("intersection")) {
            return;
        }
        for (int i = 0; i < readableArray2.size(); i++) {
            ReadableMap map = readableArray2.getMap(i);
            if (map != null) {
                this.mContext.l().a(new k(this.mContext.l(), map, this));
            }
        }
    }

    public JSONObject getPlatformCustomInfo() {
        return new JSONObject();
    }

    public int getCSSPositionType() {
        return this.mCSSPosition;
    }

    public CharSequence getAccessibilityLabel() {
        return this.mAccessibilityLabel;
    }

    public int getAccessibilityElementStatus() {
        return this.mAccessibilityElementStatus;
    }

    public String getName() {
        return this.mName;
    }

    public String getIdSelector() {
        return this.mIdSelector;
    }

    public String getRefIdSelector() {
        return this.mRefId;
    }

    public ReadableMap getDataset() {
        return this.mDataset;
    }

    public Rect getBound() {
        return this.mBound;
    }

    public void setBound(Rect rect) {
        this.mBound = rect;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getTop() {
        return this.mTop;
    }

    public int getLeft() {
        return this.mLeft;
    }

    public int getPaddingLeft() {
        return this.mPaddingLeft;
    }

    public int getPaddingTop() {
        return this.mPaddingTop;
    }

    public int getPaddingRight() {
        return this.mPaddingRight;
    }

    public int getPaddingBottom() {
        return this.mPaddingBottom;
    }

    public int getBorderLeftWidth() {
        return this.mBorderLeftWidth;
    }

    public int getBorderTopWidth() {
        return this.mBorderTopWidth;
    }

    public int getBorderBottomWidth() {
        return this.mBorderBottomWidth;
    }

    public int getBorderRightWidth() {
        return this.mBorderRightWidth;
    }

    public int getMarginLeft() {
        return this.mMarginLeft;
    }

    public int getMarginTop() {
        return this.mMarginTop;
    }

    public int getMarginRight() {
        return this.mMarginRight;
    }

    public int getMarginBottom() {
        return this.mMarginBottom;
    }

    public float getFontSize() {
        return this.mFontSize;
    }

    public boolean getHasRadius() {
        return this.mHasRadius;
    }

    public List<com.lynx.tasm.behavior.ui.utils.j> getTransformRaws() {
        return this.mTransformRaw;
    }

    public boolean isEnableScrollMonitor() {
        return this.mEnableScrollMonitor;
    }

    public String getScrollMonitorTag() {
        return this.mScrollMonitorTag;
    }

    public void setTransform(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.hasTransformChanged = true;
        this.mTransformRaw = com.lynx.tasm.behavior.ui.utils.j.a(readableArray2);
        if (ZeusTransformUtils.instanceOf(getParent(), UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    }

    public com.lynx.tasm.behavior.ui.utils.h getTransformOriginStr() {
        return this.mTransformOrigin;
    }

    @LynxProp(name = "transform-origin")
    public void setTransformOrigin(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.hasTransformChanged = true;
        this.mTransformOrigin = com.lynx.tasm.behavior.ui.utils.h.a;
        if (readableArray2 == null) {
            return;
        }
        com.lynx.tasm.behavior.ui.utils.h a2 = com.lynx.tasm.behavior.ui.utils.h.a(readableArray2);
        this.mTransformOrigin = a2;
        if (a2 == null) {
            LLog.e(TAG, "transform params error.");
            this.mTransformOrigin = com.lynx.tasm.behavior.ui.utils.h.a;
        }
    }

    @LynxProp(name = "perspective")
    public void setPerspective(ReadableArray readableArray) {
        this.mPerspective = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final boolean shouldDoTransform() {
        return this.hasTransformChanged || ((com.lynx.tasm.behavior.ui.utils.j.a(this.mTransformRaw) || com.lynx.tasm.behavior.ui.utils.h.a(this.mTransformOrigin)) && hasSizeChanged());
    }

    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        onLayoutUpdated();
        sendLayoutChangeEvent();
    }

    public final void updateLayoutSize(int i, int i2) {
        this.mLatestSize.x = i;
        this.mLatestSize.y = i2;
    }

    public final int getLatestWidth() {
        return this.mLatestSize.x;
    }

    public final int getLatestHeight() {
        return this.mLatestSize.y;
    }

    public final boolean hasSizeChanged() {
        return !this.mLastSize.equals(this.mLatestSize);
    }

    public void measure() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).measure();
        }
    }

    public void layout() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layout();
        }
    }

    private void sendLayoutChangeEvent() {
        Map<String, com.lynx.tasm.b_.a> map = this.mEvents;
        if (map == null || !map.containsKey("layoutchange")) {
            return;
        }
        ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(new com.lynx.tasm.b_.b(getSign(), "layoutchange", getPositionInfo()));
    }

    @Deprecated
    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, Rect rect) {
        updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, 0, 0, 0, 0, i9, i10, i11, i12, rect);
        onLayoutUpdated();
    }

    public int getOriginTop() {
        return this.mOriginTop;
    }

    public int getOriginLeft() {
        return this.mOriginLeft;
    }

    public void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        this.mLeft = i;
        this.mTop = i2;
        this.mWidth = i3;
        this.mHeight = i4;
        this.mOriginTop = i2;
        this.mOriginLeft = i;
        this.mPaddingLeft = i5;
        this.mPaddingRight = i7;
        this.mPaddingBottom = i8;
        this.mPaddingTop = i6;
        this.mMarginLeft = i9;
        this.mMarginTop = i10;
        this.mMarginRight = i11;
        this.mMarginBottom = i12;
        this.mBorderTopWidth = i14;
        this.mBorderBottomWidth = i16;
        this.mBorderLeftWidth = i13;
        this.mBorderRightWidth = i15;
        this.mBound = rect;
    }

    public void updateLayoutInfo(LynxBaseUI lynxBaseUI) {
        updateLayoutInfo(lynxBaseUI.getLeft(), lynxBaseUI.getTop(), lynxBaseUI.getWidth(), lynxBaseUI.getHeight(), lynxBaseUI.getPaddingLeft(), lynxBaseUI.getPaddingTop(), lynxBaseUI.getPaddingRight(), lynxBaseUI.getPaddingBottom(), lynxBaseUI.getMarginLeft(), lynxBaseUI.getMarginTop(), lynxBaseUI.getMarginRight(), lynxBaseUI.getMarginBottom(), lynxBaseUI.getBorderLeftWidth(), lynxBaseUI.getBorderTopWidth(), lynxBaseUI.getBorderRightWidth(), lynxBaseUI.getBorderBottomWidth(), lynxBaseUI.getBound());
        this.mOriginLeft = lynxBaseUI.getOriginLeft();
        this.mOriginTop = lynxBaseUI.getOriginTop();
    }

    public void updateDrawingLayoutInfo(int i, int i2, Rect rect) {
        boolean z;
        boolean z2 = true;
        if (this.mLeft != i) {
            this.mLeft = i;
            z = true;
        } else {
            z = false;
        }
        if (this.mTop != i2) {
            this.mTop = i2;
        } else {
            z2 = z;
        }
        this.mBound = rect;
        if (z2) {
            onDrawingPositionChanged();
        }
    }

    public void setLeft(int i) {
        this.mLeft = i;
        this.mOriginLeft = i;
        onLayoutUpdated();
    }

    public void setTop(int i) {
        this.mTop = i;
        this.mOriginTop = i;
        onLayoutUpdated();
    }

    public void setWidth(int i) {
        this.mWidth = i;
        onLayoutUpdated();
    }

    public void setHeight(int i) {
        this.mHeight = i;
        onLayoutUpdated();
    }

    public void onLayoutUpdated() {
        this.mLynxBackground.a(this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, this.mPaddingLeft);
        invalidate();
        requestLayout();
    }

    public void onPropsUpdated() {
        j jVar = this.mContext;
        if (jVar != null) {
            jVar.b(this);
        }
        invalidate();
    }

    public void onAnimatedNodeReady() {
        if (this.mIsFirstAnimatedReady) {
            this.mIsFirstAnimatedReady = false;
        }
        this.mLastSize.x = this.mLatestSize.x;
        this.mLastSize.y = this.mLatestSize.y;
        this.hasTransformChanged = false;
    }

    public boolean isFirstAnimatedReady() {
        return this.mIsFirstAnimatedReady;
    }

    public void onAttach() {
        this.mLynxBackground.f();
    }

    public void onDetach() {
        this.mLynxBackground.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements Drawable.Callback {
        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        }

        private a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            LynxBaseUI.this.invalidate();
        }
    }

    public Rect getRect() {
        float width = getWidth() * getScaleX();
        float height = getHeight() * getScaleY();
        float originLeft = ((getOriginLeft() + (getWidth() / 2.0f)) - (width / 2.0f)) + getTranslationX();
        float originTop = ((getOriginTop() + (getHeight() / 2.0f)) - (height / 2.0f)) + getTranslationY();
        return new Rect((int) originLeft, (int) originTop, (int) (originLeft + width), (int) (originTop + height));
    }

    public LynxBaseUI getParentBaseUI() {
        return ZeusTransformUtils.instanceOf(this.mParent, UIShadowProxy.class) ? (LynxBaseUI) ZeusTransformUtils.preCheckCast(((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.mParent, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getParent(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mParent, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void updateSticky(float[] fArr) {
        if (fArr == null || fArr.length < 4) {
            this.mSticky = null;
            return;
        }
        b bVar = new b();
        this.mSticky = bVar;
        bVar.left = fArr[0];
        this.mSticky.top = fArr[1];
        this.mSticky.right = fArr[2];
        this.mSticky.bottom = fArr[3];
        b bVar2 = this.mSticky;
        bVar2.b = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
        bVar2.a = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
        LynxBaseUI parentBaseUI = getParentBaseUI();
        if (ZeusTransformUtils.instanceOf(parentBaseUI, com.lynx.tasm.behavior.ui.scroll.b.class)) {
            ((com.lynx.tasm.behavior.ui.scroll.b) ZeusTransformUtils.preCheckCast(parentBaseUI, com.lynx.tasm.behavior.ui.scroll.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
    }

    public void updateMaxHeight(float f) {
        this.mMaxHeight = f;
    }

    public boolean checkStickyOnParentScroll(int i, int i2) {
        if (this.mSticky == null) {
            return false;
        }
        float left = getLeft() - i;
        float top = getTop() - i2;
        if (left < this.mSticky.left) {
            b bVar = this.mSticky;
            bVar.a = bVar.left - left;
        } else {
            float width = getWidth() + left;
            float width2 = getParentBaseUI().getWidth();
            if (this.mSticky.right + width > width2) {
                b bVar2 = this.mSticky;
                bVar2.a = Math.max((width2 - width) - bVar2.right, this.mSticky.left - left);
            } else {
                this.mSticky.a = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
            }
        }
        if (top < this.mSticky.top) {
            b bVar3 = this.mSticky;
            bVar3.b = bVar3.top - top;
            return true;
        }
        float height = getHeight() + top;
        float height2 = getParentBaseUI().getHeight();
        if (this.mSticky.bottom + height > height2) {
            b bVar4 = this.mSticky;
            bVar4.b = Math.max((height2 - height) - bVar4.bottom, this.mSticky.top - top);
            return true;
        }
        this.mSticky.b = CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
        return true;
    }

    public void setBackgroundData(int i, ReadableArray readableArray, float[] fArr, float[] fArr2, int[] iArr, int[] iArr2, int[] iArr3) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        setBackgroundColor(i);
        this.mLynxBackground.a(readableArray2, fArr, fArr2, iArr, iArr2, iArr3);
        invalidate();
    }

    public void setOutlineData(float f, int i, int i2) {
        setOutlineWidth(f);
        setOutlineStyle(i);
        setOutlineColor(i2);
        invalidate();
    }

    public void setShadowData(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, int[] iArr, int[] iArr2) {
        int length = fArr.length;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < length; i++) {
            e eVar = new e();
            eVar.b = fArr[i];
            eVar.c = fArr2[i];
            eVar.d = fArr3[i];
            eVar.f = eVar.d * 1.25f;
            eVar.e = fArr4[i];
            eVar.g = iArr2[i];
            eVar.a = iArr[i];
            arrayList.add(eVar);
        }
        if (ZeusTransformUtils.instanceOf(this, UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(this, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(arrayList);
        } else if (ZeusTransformUtils.instanceOf(this.mParent, UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.mParent, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(arrayList);
        }
    }

    public void setBorderData(float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, int i5, int i6, int i7, int i8) {
        int i9 = (int) f4;
        this.mBorderLeftWidth = i9;
        int i10 = (int) f2;
        this.mBorderRightWidth = i10;
        int i11 = (int) f;
        this.mBorderTopWidth = i11;
        int i12 = (int) f3;
        this.mBorderBottomWidth = i12;
        setBorderWidth(1, i9);
        setBorderWidth(2, i10);
        setBorderWidth(3, i11);
        setBorderWidth(4, i12);
        setBorderStyle(1, i4);
        setBorderStyle(2, i2);
        setBorderStyle(3, i);
        setBorderStyle(4, i3);
        setBorderRadius(1, f5, f6);
        setBorderRadius(2, f7, f8);
        setBorderRadius(3, f9, f10);
        setBorderRadius(4, f11, f12);
        setBorderColor(0, Integer.valueOf(i8));
        setBorderColor(1, Integer.valueOf(i6));
        setBorderColor(2, Integer.valueOf(i5));
        setBorderColor(3, Integer.valueOf(i7));
    }

    public void setTransformData(float f, float f2, int[] iArr, float[] fArr) {
        this.hasTransformChanged = true;
        this.mTransformRaw = com.lynx.tasm.behavior.ui.utils.j.a(iArr, fArr);
        this.mTransformOrigin = com.lynx.tasm.behavior.ui.utils.h.a(f, f2);
        if (ZeusTransformUtils.instanceOf(getParent(), UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    }

    public void setAttributes(q qVar) {
        updateAttributes(qVar);
        onPropsUpdated();
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public int getSign() {
        return this.mSign;
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public com.lynx.tasm.behavior.a_.a parent() {
        if (ZeusTransformUtils.instanceOf(this.mParent, com.lynx.tasm.behavior.a_.a.class)) {
            return (com.lynx.tasm.behavior.a_.a) ZeusTransformUtils.preCheckCast(this.mParent, com.lynx.tasm.behavior.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public com.lynx.tasm.behavior.a_.a hitTest(float f, float f2) {
        int size = this.mChildren.size() - 1;
        LynxBaseUI lynxBaseUI = null;
        while (true) {
            if (size < 0) {
                break;
            }
            LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(size), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(lynxBaseUI2, UIShadowProxy.class)) {
                lynxBaseUI2 = ((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxBaseUI2, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            if (lynxBaseUI2.isUserInteractionEnabled() && lynxBaseUI2.getVisibility() && lynxBaseUI2.containsPoint(f, f2)) {
                if (lynxBaseUI2.isOnResponseChain()) {
                    lynxBaseUI = lynxBaseUI2;
                    break;
                }
                if (lynxBaseUI == null || lynxBaseUI.getZIndex() < lynxBaseUI2.getZIndex() || (lynxBaseUI.getZIndex() == lynxBaseUI2.getZIndex() && lynxBaseUI.getTranslationZ() < lynxBaseUI2.getTranslationZ())) {
                    lynxBaseUI = lynxBaseUI2;
                }
            }
            size--;
        }
        if (lynxBaseUI == null) {
            return this;
        }
        if (lynxBaseUI.needCustomLayout() && ZeusTransformUtils.instanceOf(lynxBaseUI, UIGroup.class)) {
            return ((UIGroup) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).findUIWithCustomLayout(f - lynxBaseUI.getOriginLeft(), f2 - lynxBaseUI.getOriginTop(), (UIGroup) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return lynxBaseUI.hitTest(((f + lynxBaseUI.getScrollX()) - lynxBaseUI.getOriginLeft()) - lynxBaseUI.getTranslationX(), ((f2 + lynxBaseUI.getScrollY()) - lynxBaseUI.getOriginTop()) - lynxBaseUI.getTranslationY());
    }

    public boolean containsPoint(float f, float f2) {
        float touchSlop = getTouchSlop();
        Rect rect = getRect();
        boolean z = ((float) rect.left) - touchSlop < f && ((float) rect.right) + touchSlop > f && ((float) rect.top) - touchSlop < f2 && ((float) rect.bottom) + touchSlop > f2;
        if (z || getOverflow() == 0) {
            return z;
        }
        if (getOverflow() == 1) {
            if (rect.top - touchSlop >= f2 || rect.bottom + touchSlop <= f2) {
                return z;
            }
        } else if (getOverflow() == 2 && (rect.left - touchSlop >= f || rect.right + touchSlop <= f)) {
            return z;
        }
        return childrenContainPoint(f, f2);
    }

    public boolean childrenContainPoint(float f, float f2) {
        float scrollX = ((f + getScrollX()) - getOriginLeft()) - getTranslationX();
        float scrollY = ((f2 + getScrollY()) - getOriginTop()) - getTranslationY();
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI.isUserInteractionEnabled() && lynxBaseUI.containsPoint(scrollX, scrollY)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public Map<String, com.lynx.tasm.b_.a> getEvents() {
        return this.mEvents;
    }

    public boolean isUserInteractionEnabled() {
        return this.userInteractionEnabled;
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public boolean ignoreFocus() {
        return this.mIgnoreFocus;
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public boolean isFocusable() {
        return this.mFocusable;
    }

    public boolean isClickable() {
        Map<String, com.lynx.tasm.b_.a> map = this.mEvents;
        return map != null && map.containsKey("tap");
    }

    public boolean isLongClickable() {
        Map<String, com.lynx.tasm.b_.a> map = this.mEvents;
        return map != null && map.containsKey("longpress");
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public void onResponseChain() {
        this.mOnResponceChain = true;
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public void offResponseChain() {
        this.mOnResponceChain = false;
    }

    public boolean isOnResponseChain() {
        return this.mOnResponceChain;
    }

    @Override // com.lynx.tasm.behavior.a_.a
    public boolean blockNativeEvent() {
        return this.mBlockNativeEvent;
    }

    private float getTouchSlop() {
        return this.mOnResponceChain ? this.mTouchSlop * ZeusTransformUtils.getResources(this.mContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density : CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER;
    }

    public void registerScrollStateListener(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar2 == null) {
            return;
        }
        synchronized (this) {
            if (this.mStateChangeListeners == null) {
                this.mStateChangeListeners = new HashSet();
            }
            this.mStateChangeListeners.add(dVar2);
            if (this.mStateChangeListeners.size() != 1) {
                return;
            }
            initScrollStateChangeListener();
            g parent = getParent();
            if (ZeusTransformUtils.instanceOf(parent, LynxBaseUI.class)) {
                ((LynxBaseUI) ZeusTransformUtils.preCheckCast(parent, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).registerScrollStateListener(this.mScrollStateChangeListener);
            }
        }
    }

    private synchronized void initScrollStateChangeListener() {
        if (this.mScrollStateChangeListener != null) {
            return;
        }
        this.mScrollStateChangeListener = new d() { // from class: com.lynx.tasm.behavior.ui.LynxBaseUI.1
            @Override // com.lynx.tasm.behavior.ui.d
            public void a(int i) {
                d[] dVarArr;
                synchronized (LynxBaseUI.this) {
                    dVarArr = (d[]) LynxBaseUI.this.mStateChangeListeners.toArray(new d[LynxBaseUI.this.mStateChangeListeners.size()]);
                }
                for (d dVar : dVarArr) {
                    dVar.a(i);
                }
            }
        };
    }

    public void unRegisterScrollStateListener(d dVar) {
        boolean isEmpty;
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar2 == null || this.mStateChangeListeners == null) {
            return;
        }
        synchronized (this) {
            this.mStateChangeListeners.remove(dVar2);
            isEmpty = this.mStateChangeListeners.isEmpty();
        }
        if (isEmpty) {
            g parent = getParent();
            if (ZeusTransformUtils.instanceOf(parent, LynxBaseUI.class)) {
                ((LynxBaseUI) ZeusTransformUtils.preCheckCast(parent, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).unRegisterScrollStateListener(this.mScrollStateChangeListener);
            }
        }
    }

    public void notifyScrollStateChanged(int i) {
        d[] dVarArr;
        if (this.mStateChangeListeners == null) {
            return;
        }
        synchronized (this) {
            dVarArr = (d[]) this.mStateChangeListeners.toArray(new d[this.mStateChangeListeners.size()]);
        }
        for (d dVar : dVarArr) {
            dVar.a(i);
        }
    }

    public Point getLastSize() {
        return this.mLastSize;
    }

    public Point getLatestSize() {
        return this.mLatestSize;
    }

    public void copyPropFromOldUiInUpdateFlatten(LynxBaseUI lynxBaseUI) {
        this.mIsFirstAnimatedReady = lynxBaseUI.mIsFirstAnimatedReady;
        this.mLastSize.set(lynxBaseUI.getLastSize().x, lynxBaseUI.getLastSize().y);
        this.mLatestSize.set(lynxBaseUI.getLatestSize().x, lynxBaseUI.getLatestSize().y);
        this.mFlattenChildrenCount = lynxBaseUI.mFlattenChildrenCount;
        setEvents(lynxBaseUI.getEvents());
    }

    public boolean getNeedSortChildren() {
        return this.mNeedSortChildren;
    }

    public void setNeedSortChildren(boolean z) {
        this.mNeedSortChildren = z;
    }

    public float getLastTranslateZ() {
        return this.mLastTranslateZ;
    }

    public void setLastTranslateZ(float f) {
        this.mLastTranslateZ = f;
    }

    public void setOffsetDescendantRectToLynxView(int[] iArr) {
        this.mOffsetDescendantRectToLynxView = new WeakReference<>(iArr);
    }

    /* renamed from: getOffsetDescendantRectToLynxView */
    public int[] getK() {
        return this.mOffsetDescendantRectToLynxView.get() != null ? this.mOffsetDescendantRectToLynxView.get() : new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
    }
}
