package com.lynx.tasm.behavior.ui.scroll;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.b_.c;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.scroll.a;
import com.lynx.tasm.n;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.lynx.tasm.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UIScrollView extends AbsLynxUIScroll<a> implements b {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private int m;
    private UIBounceView n;
    private boolean o;

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(int i) {
        return (i & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(int i) {
        return (i & 2) != 0;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBoundRectForOverflow() {
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getOverflow() {
        return 0;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public UIScrollView(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.i = false;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 1;
        this.o = true;
    }

    public a a(Context context) {
        final a aVar = new a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this);
        aVar.setOnScrollListener(new a.InterfaceC0159a() { // from class: com.lynx.tasm.behavior.ui.scroll.UIScrollView.1
            @Override // com.lynx.tasm.behavior.ui.scroll.a.InterfaceC0159a
            public void b(int i) {
                View view = UIScrollView.this.mView;
                if (view != null && UIScrollView.this.isEnableScrollMonitor()) {
                    ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIScrollView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f().c(new n.b(view, UIScrollView.this.getTagName(), UIScrollView.this.getScrollMonitorTag()));
                }
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.a.InterfaceC0159a
            public void b() {
                if (UIScrollView.this.i) {
                    UIScrollView.this.b();
                }
                if (UIScrollView.this.e) {
                    UIScrollView uIScrollView = UIScrollView.this;
                    uIScrollView.a(uIScrollView.getScrollX(), UIScrollView.this.getScrollY(), UIScrollView.this.getScrollX(), UIScrollView.this.getScrollY(), "scrollstart");
                }
                if (UIScrollView.this.isEnableScrollMonitor()) {
                    ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIScrollView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f().a(new n.b(aVar, UIScrollView.this.getTagName(), UIScrollView.this.getScrollMonitorTag()));
                }
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.a.InterfaceC0159a
            public void a() {
                if (UIScrollView.this.f) {
                    UIScrollView uIScrollView = UIScrollView.this;
                    uIScrollView.a(uIScrollView.getScrollX(), UIScrollView.this.getScrollY(), UIScrollView.this.getScrollX(), UIScrollView.this.getScrollY(), "scrollend");
                }
                if (UIScrollView.this.isEnableScrollMonitor()) {
                    ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIScrollView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f().b(new n.b(aVar, UIScrollView.this.getTagName(), UIScrollView.this.getScrollMonitorTag()));
                }
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.a.InterfaceC0159a
            public void a(int i, int i2, int i3, int i4) {
                if (UIScrollView.this.i) {
                    UIScrollView.this.b();
                }
                if (UIScrollView.this.d) {
                    UIScrollView.this.a(i, i2, i3, i4, "scroll");
                }
                if (UIScrollView.this.c || UIScrollView.this.b) {
                    int a = UIScrollView.this.a(i, i2);
                    if (!UIScrollView.this.c || !UIScrollView.d(a) || UIScrollView.d(UIScrollView.this.m)) {
                        if (UIScrollView.this.b && UIScrollView.c(a) && !UIScrollView.c(UIScrollView.this.m)) {
                            UIScrollView uIScrollView = UIScrollView.this;
                            uIScrollView.a(uIScrollView.getScrollX(), UIScrollView.this.getScrollY(), UIScrollView.this.getScrollX(), UIScrollView.this.getScrollY(), "scrolltoupper");
                        }
                    } else {
                        UIScrollView uIScrollView2 = UIScrollView.this;
                        uIScrollView2.a(uIScrollView2.getScrollX(), UIScrollView.this.getScrollY(), UIScrollView.this.getScrollX(), UIScrollView.this.getScrollY(), "scrolltolower");
                    }
                    UIScrollView.this.m = a;
                }
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.a.InterfaceC0159a
            public void a(int i) {
                if (UIScrollView.this.g) {
                    if (i == 1) {
                        UIScrollView.this.recognizeGesturere();
                    }
                } else if (i != 0) {
                    UIScrollView.this.recognizeGesturere();
                }
            }
        });
        return aVar;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public View getRealParentView() {
        a aVar = (a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            return null;
        }
        return aVar.getLinearLayout();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setPadding(i, this.mPaddingTop + this.mBorderTopWidth, i2, this.mPaddingBottom + this.mBorderBottomWidth);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        super.insertChild(lynxBaseUI, i);
        if (ZeusTransformUtils.instanceOf(lynxBaseUI, UIBounceView.class)) {
            this.n = (UIBounceView) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIBounceView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        for (int i = 0; i < this.mChildren.size(); i++) {
            ((LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).checkStickyOnParentScroll(scrollX, scrollY);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int i) {
        this.mLynxDirection = i;
        if (i == 2) {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayoutDirection(1);
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHScrollView().setLayoutDirection(1);
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLinearLayout().setLayoutDirection(1);
        } else {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayoutDirection(0);
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHScrollView().setLayoutDirection(0);
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLinearLayout().setLayoutDirection(0);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        boolean z = ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getOrientation() == 0;
        int width = getWidth();
        int height = getHeight();
        for (int i = 0; i < getChildCount(); i++) {
            LynxBaseUI childAt = getChildAt(i);
            if (z) {
                width = Math.max(width, childAt.getWidth() + childAt.getLeft() + childAt.getMarginRight() + this.mPaddingRight);
            } else {
                height = Math.max(height, childAt.getHeight() + childAt.getTop() + childAt.getMarginBottom());
            }
        }
        if (((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentWidth() != width || ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentHeight() != height) {
            a(width, height);
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(width, height);
        }
        super.measure();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        int i = this.j;
        if (i > 0) {
            if (this.a && i + getHeight() <= ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentHeight()) {
                ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRealScrollX(), this.j, false);
                this.j = 0;
            } else {
                if (this.a || this.j + getWidth() > ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentWidth()) {
                    return;
                }
                ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.j, ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRealScrollY(), false);
                this.j = 0;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.g
    public void invalidate() {
        ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLinearLayout().invalidate();
        ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void b(boolean z) {
        this.a = z;
        c();
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void a(boolean z) {
        this.a = !z;
        c();
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollBarEnable(boolean z) {
        try {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setScrollBarEnable(Boolean.valueOf(z).booleanValue());
        } catch (Exception e) {
            LLog.e("UIScrollView", e.getMessage());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.b
    public void a() {
        this.i = true;
        b();
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setUpperThreshole(int i) {
        this.l = i;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setLowerThreshole(int i) {
        this.k = i;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTop(int i) {
        int realScrollX = ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRealScrollX();
        int a = (int) h.a(i);
        if (getHeight() + a <= ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentHeight()) {
            ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(realScrollX, a, false);
            this.j = 0;
        } else {
            this.j = a;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollLeft(int i) {
        int realScrollY = ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRealScrollY();
        int a = (int) h.a(i);
        if (getWidth() + a <= ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentWidth()) {
            ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(a, realScrollY, false);
            this.j = 0;
        } else {
            this.j = a;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollToIndex(int i) {
        if (i < 0 || i >= this.mChildren.size()) {
            return;
        }
        if (this.a) {
            ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRealScrollX(), ((LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTop(), false);
        } else {
            int realScrollY = ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRealScrollY();
            ((a) ZeusTransformUtils.preCheckCast(getView(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(((LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft(), realScrollY, false);
        }
    }

    @LynxProp(defaultBoolean = false, name = "enable-nested-scroll")
    public void setEnableNestedScroll(boolean z) {
        if (this.mView != 0) {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setNestedScrollingEnabled(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTap(boolean z) {
        this.g = z;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setEnableScroll(boolean z) {
        if (this.mView != 0) {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setEnableScroll(z);
        }
        this.o = z;
    }

    @LynxUIMethod
    public void autoScroll(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.o) {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(readableMap2);
        }
    }

    public void a(int i, int i2, int i3, int i4, String str) {
        com.lynx.tasm.b_.h a = com.lynx.tasm.b_.h.a(getSign(), str);
        a.a(i, i2, ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentHeight(), ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentWidth(), i - i3, i2 - i4);
        if (((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(a);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void a(LynxBaseUI lynxBaseUI, boolean z, String str, String str2) {
        a(lynxBaseUI, z, str, str2, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa  */
    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.lynx.tasm.behavior.ui.LynxBaseUI r7, boolean r8, java.lang.String r9, java.lang.String r10, int r11) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.scroll.UIScrollView.a(com.lynx.tasm.behavior.ui.LynxBaseUI, boolean, java.lang.String, java.lang.String, int):void");
    }

    private void c() {
        if (this.a) {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOrientation(1);
        } else {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOrientation(0);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b_.a> map) {
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map2);
        if (map2 == null) {
            return;
        }
        this.b = false;
        this.c = false;
        this.d = false;
        this.f = false;
        if (map2.containsKey("scrolltolower")) {
            this.c = true;
        }
        if (map2.containsKey("scrolltoupper")) {
            this.b = true;
        }
        if (map2.containsKey("scroll")) {
            this.d = true;
        }
        if (map2.containsKey("scrollstart")) {
            this.e = true;
        }
        if (map2.containsKey("scrollend")) {
            this.f = true;
        }
        if (map2.containsKey("contentsizechanged")) {
            this.h = true;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void drawChild(LynxFlattenUI lynxFlattenUI, Canvas canvas) {
        super.drawChild(lynxFlattenUI, canvas);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollX() {
        return ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHScrollView().getScrollX();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollY() {
        return ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getScrollY();
    }

    private void a(float f, float f2) {
        if (!this.h || DisplayMetricsHolder.b() == null) {
            return;
        }
        c cVar = new c(getSign(), "contentsizechanged");
        cVar.a("scrollWidth", Float.valueOf(f / DisplayMetricsHolder.b().density));
        cVar.a("scrollHeight", Float.valueOf(f2 / DisplayMetricsHolder.b().density));
        if (((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(cVar);
        }
    }

    @LynxUIMethod
    public void scrollTo(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.o) {
            double d = readableMap2.getDouble("offset", 0.0d);
            int i = readableMap2.getInt("index", -1);
            double d2 = d * DisplayMetricsHolder.b().density;
            boolean z = readableMap2.getBoolean("smooth", false);
            if (this.a) {
                if (i >= 0 && i < this.mChildren.size()) {
                    d2 += ((LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTop();
                }
                ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(0, (int) d2, z);
                return;
            }
            if (i >= 0 && i < this.mChildren.size()) {
                d2 += ((LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft();
            }
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((int) d2, 0, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(boolean z) {
        UIBounceView uIBounceView = this.n;
        if (uIBounceView != null) {
            int i = -1;
            if (this.a) {
                int i2 = uIBounceView.a;
                UIBounceView uIBounceView2 = this.n;
                if (i2 == 3 && uIBounceView2.getTop() < getScrollY() + getHeight()) {
                    i = this.n.getTop() - getHeight();
                } else {
                    int i3 = this.n.a;
                    UIBounceView uIBounceView3 = this.n;
                    if (i3 == 2 && uIBounceView3.getHeight() > getScrollY()) {
                        i = this.n.getHeight();
                    }
                }
                if (i > 0) {
                    b(0.0d);
                    ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(0, i, z);
                    return;
                }
                return;
            }
            int i4 = uIBounceView.a;
            UIBounceView uIBounceView4 = this.n;
            if (i4 == 0 && uIBounceView4.getLeft() < getScrollX() + getWidth()) {
                i = this.n.getLeft() - getWidth();
            } else {
                int i5 = this.n.a;
                UIBounceView uIBounceView5 = this.n;
                if (i5 == 1 && uIBounceView5.getWidth() > getScrollX()) {
                    i = this.n.getWidth();
                }
            }
            if (i > 0) {
                a(0.0d);
                ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, 0, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(int i, int i2) {
        if (this.a) {
            return a(i2, this.l, this.k, 1, 2);
        }
        if (this.mLynxDirection == 2) {
            return a(i, this.k, this.l, 2, 1);
        }
        return a(i, this.l, this.k, 1, 2);
    }

    private int a(int i, int i2, int i3, int i4, int i5) {
        int measuredWidth;
        int measuredWidth2;
        if (i <= i2) {
            return 0 | i4;
        }
        if (((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHScrollView() == null) {
            return 0;
        }
        View childAt = ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHScrollView().getChildAt(0);
        if (this.a) {
            measuredWidth = childAt.getMeasuredHeight();
            measuredWidth2 = ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMeasuredHeight();
        } else {
            measuredWidth = childAt.getMeasuredWidth();
            measuredWidth2 = ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMeasuredWidth();
        }
        int i6 = (measuredWidth - measuredWidth2) - i3;
        if (childAt == null || i < i6) {
            return 0;
        }
        return 0 | i5;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void a(double d) {
        if (this.mView == 0) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHScrollView().fling((int) d);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void b(double d) {
        if (this.mView == 0) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fling((int) d);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setForbidFlingFocusChange(boolean z) {
        if (this.mView != 0) {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
    }
}
