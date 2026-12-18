package com.lynx.tasm.behavior.ui.swiper;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.swiper.c;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.h;
import com.lynx.tasm.utils.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class XSwiperUI extends UISimpleView<b> {
    static final int a = Color.argb(255, 255, 255, 255);
    static final int b = Color.argb(89, 255, 255, 255);
    private Runnable A;
    private String c;
    private boolean d;
    private boolean e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private final Handler q;
    private final List<View> r;
    private float s;
    private float t;
    private float u;
    private float v;
    private float w;
    private int x;
    private c.InterfaceC0160c y;
    private c.InterfaceC0160c z;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollable() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean needCustomLayout() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public XSwiperUI(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c = "normal";
        this.e = false;
        this.f = 5000;
        this.h = true;
        this.l = -1;
        this.m = -1;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = new Handler(Looper.getMainLooper());
        this.r = new ArrayList();
        this.s = 0.6f;
        this.t = 1.0f;
        this.u = 0.6f;
        this.v = 1.0f;
        this.w = 0.0f;
        this.x = -1;
        this.y = new c.InterfaceC0160c() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.5
            @Override // com.lynx.tasm.behavior.ui.swiper.c.InterfaceC0160c
            public void a(View view, int i) {
                c a2 = ((b) ZeusTransformUtils.preCheckCast(XSwiperUI.this.getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
                int b2 = a2.b();
                float a3 = XSwiperUI.this.a((b2 != 0 ? i / b2 : 0.0f) * 9.0f, -9.0f, 9.0f);
                view.setCameraDistance(1280.0f);
                if (a2.e()) {
                    view.setRotationX(a3);
                } else {
                    view.setRotationY(-a3);
                }
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.c.InterfaceC0160c
            public void a(View view) {
                view.setRotationX(0.0f);
                view.setRotationY(0.0f);
            }
        };
        this.z = new c.InterfaceC0160c() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.6
            @Override // com.lynx.tasm.behavior.ui.swiper.c.InterfaceC0160c
            public void a(View view, int i) {
                float f;
                float f2;
                float f3;
                float f4;
                float f5;
                float f6;
                float abs = Math.abs(i);
                int b2 = ((b) ZeusTransformUtils.preCheckCast(XSwiperUI.this.getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().b();
                if (b2 != 0) {
                    float f7 = b2;
                    f = XSwiperUI.this.t - (((XSwiperUI.this.t - XSwiperUI.this.s) * abs) / f7);
                    f2 = XSwiperUI.this.v - ((abs * (XSwiperUI.this.v - XSwiperUI.this.u)) / f7);
                } else {
                    f = 1.0f;
                    f2 = 1.0f;
                }
                XSwiperUI xSwiperUI = XSwiperUI.this;
                float a2 = xSwiperUI.a(f, xSwiperUI.s, XSwiperUI.this.t);
                XSwiperUI xSwiperUI2 = XSwiperUI.this;
                float a3 = xSwiperUI2.a(f2, xSwiperUI2.u, XSwiperUI.this.v);
                view.setScaleX(a2);
                view.setScaleY(a3);
                if (XSwiperUI.this.w > 0.0f) {
                    if (((b) ZeusTransformUtils.preCheckCast(XSwiperUI.this.mView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().e()) {
                        float f8 = XSwiperUI.this.u + ((XSwiperUI.this.v - XSwiperUI.this.u) / 2.0f);
                        float abs2 = 1.0f - (Math.abs(a3 - f8) / (XSwiperUI.this.v - f8));
                        float f9 = ((XSwiperUI.this.w * b2) * (XSwiperUI.this.v - XSwiperUI.this.u)) / 2.0f;
                        if (i > 0) {
                            if (a3 <= f8) {
                                f5 = (-f9) + (abs2 * 0.5f * f9);
                            } else {
                                f6 = abs2 * (-0.5f);
                                f5 = f6 * f9;
                            }
                        } else if (a3 >= f8) {
                            f6 = abs2 * 0.5f;
                            f5 = f6 * f9;
                        } else {
                            f5 = f9 - ((abs2 * 0.5f) * f9);
                        }
                        view.setTranslationY(f5);
                        return;
                    }
                    float f10 = XSwiperUI.this.s + ((XSwiperUI.this.t - XSwiperUI.this.s) / 2.0f);
                    float abs3 = 1.0f - (Math.abs(a2 - f10) / (XSwiperUI.this.t - f10));
                    float f11 = ((XSwiperUI.this.w * b2) * (XSwiperUI.this.t - XSwiperUI.this.s)) / 2.0f;
                    if (i > 0) {
                        if (a2 <= f10) {
                            f3 = (-f11) + (abs3 * 0.5f * f11);
                        } else {
                            f4 = abs3 * (-0.5f);
                            f3 = f4 * f11;
                        }
                    } else if (a2 >= f10) {
                        f4 = abs3 * 0.5f;
                        f3 = f4 * f11;
                    } else {
                        f3 = f11 - ((abs3 * 0.5f) * f11);
                    }
                    view.setTranslationX(f3);
                }
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.c.InterfaceC0160c
            public void a(View view) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
            }
        };
        this.A = new Runnable() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.7
            @Override // java.lang.Runnable
            public void run() {
                if (XSwiperUI.this.j && XSwiperUI.this.d) {
                    c a2 = ((b) ZeusTransformUtils.preCheckCast(XSwiperUI.this.getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
                    int a3 = a2.a() + 1;
                    if (XSwiperUI.this.e && a3 == XSwiperUI.this.r.size()) {
                        a3 = 0;
                    }
                    a2.a(a3, XSwiperUI.this.h);
                    XSwiperUI.this.q.postDelayed(this, XSwiperUI.this.f);
                }
            }
        };
    }

    public b a(Context context) {
        final b bVar = new b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        bVar.a().a(new c.b() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.1
            @Override // com.lynx.tasm.behavior.ui.swiper.c.b
            public void a(int i, int i2) {
                ((b) ZeusTransformUtils.preCheckCast(XSwiperUI.this.getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(i2);
                if (!XSwiperUI.this.i || bVar.a().f()) {
                    return;
                }
                com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(XSwiperUI.this.getSign(), "change");
                cVar.a("current", Integer.valueOf(i2));
                ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(XSwiperUI.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(cVar);
            }
        });
        bVar.a().a(new c.d() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.2
            boolean b;

            @Override // com.lynx.tasm.behavior.ui.swiper.c.d
            void c(float f, float f2) {
                this.b = true;
                if (!XSwiperUI.this.n || bVar.a().f()) {
                    return;
                }
                com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(XSwiperUI.this.getSign(), "scrollstart");
                cVar.a("current", Integer.valueOf(bVar.a().a()));
                cVar.a("dx", Float.valueOf(h.c(f)));
                cVar.a("dy", Float.valueOf(h.c(f2)));
                ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(XSwiperUI.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(cVar);
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.c.d
            void b() {
                this.b = false;
                if (!XSwiperUI.this.o || bVar.a().f()) {
                    return;
                }
                com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(XSwiperUI.this.getSign(), "scrollend");
                cVar.a("current", Integer.valueOf(bVar.a().a()));
                ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(XSwiperUI.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(cVar);
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.c.d
            void d(float f, float f2) {
                if (this.b) {
                    XSwiperUI.this.recognizeGesturere();
                    if (!XSwiperUI.this.p || bVar.a().f()) {
                        return;
                    }
                    com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(XSwiperUI.this.getSign(), "transition");
                    cVar.a("current", Integer.valueOf(bVar.a().a()));
                    cVar.a("dx", Float.valueOf(h.c(f)));
                    cVar.a("dy", Float.valueOf(h.c(f2)));
                    ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(XSwiperUI.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(cVar);
                }
            }
        });
        bVar.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                XSwiperUI.this.j = true;
                if (XSwiperUI.this.d) {
                    XSwiperUI.this.q.removeCallbacks(XSwiperUI.this.A);
                    XSwiperUI.this.q.postDelayed(XSwiperUI.this.A, XSwiperUI.this.f);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                XSwiperUI.this.j = false;
                XSwiperUI.this.q.removeCallbacks(XSwiperUI.this.A);
            }
        });
        return bVar;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class)) {
            this.mChildren.add(i, lynxBaseUI);
            lynxBaseUI.setParent(this);
            this.r.add(i, ((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView());
            a();
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI lynxBaseUI) {
        if (ZeusTransformUtils.instanceOf(lynxBaseUI, LynxUI.class)) {
            this.mChildren.remove(lynxBaseUI);
            this.r.remove(((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView());
            a();
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b_.a> map) {
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map2);
        if (map2 != null) {
            this.i = map2.containsKey("change");
            this.n = map2.containsKey("scrollstart");
            this.o = map2.containsKey("scrollend");
            this.p = map2.containsKey("transition");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        this.r.clear();
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            this.r.add(((LynxUI) ZeusTransformUtils.preCheckCast((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView());
        }
        a();
        setMode(this.c);
        ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(isRtl());
        int a2 = ((b) ZeusTransformUtils.preCheckCast(this.mView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().a();
        if (a2 != -1) {
            int i = this.x;
            if (i != -1) {
                a2 = i;
            }
            setCurrentIndex(a2);
        }
        if (getOverflow() != 0) {
            ((b) ZeusTransformUtils.preCheckCast(this.mView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setClipChildren(false);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateAttributes(q qVar) {
        super.updateAttributes(qVar);
        ReadableMap readableMap = qVar.a;
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            char c = 65535;
            try {
                switch (nextKey.hashCode()) {
                    case -1992012396:
                        if (nextKey.equals(Api.KEY_DURATION)) {
                            c = '\b';
                            break;
                        }
                        break;
                    case -1811312718:
                        if (nextKey.equals("continuous-switch")) {
                            c = 17;
                            break;
                        }
                        break;
                    case -1596393144:
                        if (nextKey.equals("indicator-dots")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case -1498085729:
                        if (nextKey.equals("circular")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case -1439500848:
                        if (nextKey.equals("orientation")) {
                            c = 18;
                            break;
                        }
                        break;
                    case -1029251878:
                        if (nextKey.equals("indicator-active-color")) {
                            c = 14;
                            break;
                        }
                        break;
                    case -111166008:
                        if (nextKey.equals("next-margin")) {
                            c = 6;
                            break;
                        }
                        break;
                    case 3357091:
                        if (nextKey.equals("mode")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 24002884:
                        if (nextKey.equals("previous-margin")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 364166425:
                        if (nextKey.equals("touchable")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 570418373:
                        if (nextKey.equals(EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)) {
                            c = 7;
                            break;
                        }
                        break;
                    case 1090700700:
                        if (nextKey.equals("norm-translation-factor")) {
                            c = 16;
                            break;
                        }
                        break;
                    case 1126940025:
                        if (nextKey.equals("current")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1127093697:
                        if (nextKey.equals("current-item-id")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1439562083:
                        if (nextKey.equals("autoplay")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1599847372:
                        if (nextKey.equals("smooth-scroll")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 1665556140:
                        if (nextKey.equals("page-margin")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 1696908181:
                        if (nextKey.equals("finish-reset")) {
                            c = 15;
                            break;
                        }
                        break;
                    case 2050488869:
                        if (nextKey.equals("indicator-color")) {
                            c = '\r';
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        setMode(readableMap.getString(nextKey));
                        break;
                    case 1:
                        setAutoPlay(readableMap.getBoolean(nextKey));
                        break;
                    case 2:
                        setCurrentIndex(readableMap.getInt(nextKey));
                        break;
                    case 3:
                        setCurrentItemId(readableMap.getString(nextKey));
                        break;
                    case 4:
                        setPageMargin(readableMap.getDynamic(nextKey));
                        break;
                    case 5:
                        setPreviousMargin(readableMap.getDynamic(nextKey));
                        break;
                    case 6:
                        setNextMargin(readableMap.getDynamic(nextKey));
                        break;
                    case 7:
                        setInterval(readableMap.getInt(nextKey));
                        break;
                    case '\b':
                        setDuration(readableMap.getInt(nextKey));
                        break;
                    case '\t':
                        setCircular(readableMap.getBoolean(nextKey));
                        break;
                    case '\n':
                        setTouchable(readableMap.getBoolean(nextKey));
                        break;
                    case 11:
                        setSmoothScroll(readableMap.getBoolean(nextKey));
                        break;
                    case '\f':
                        setIndicator(readableMap.getBoolean(nextKey));
                        break;
                    case '\r':
                        setIndicatorColor(readableMap.getString(nextKey));
                        break;
                    case 14:
                        setIndicatorActiveColor(readableMap.getString(nextKey));
                        break;
                    case 15:
                        setFinishReset(readableMap.getBoolean(nextKey));
                        break;
                    case 16:
                        setNormalTranslationFactor(readableMap.getDouble(nextKey));
                        break;
                    case 17:
                        setContinuousSwitch(readableMap.getBoolean(nextKey));
                        break;
                    case 18:
                        setOrientation(readableMap.getString(nextKey));
                        break;
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("setProperty error: " + nextKey + "\n" + e.toString());
            }
        }
    }

    private void a() {
        ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().a(new a() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.4
            @Override // com.lynx.tasm.behavior.ui.swiper.a
            public void a(ViewGroup viewGroup, int i, View view) {
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.a
            public int a() {
                return XSwiperUI.this.r.size();
            }

            @Override // com.lynx.tasm.behavior.ui.swiper.a
            public View a(ViewGroup viewGroup, int i) {
                return (View) ZeusTransformUtils.preCheckCast(XSwiperUI.this.r.get(i), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        });
    }

    @LynxProp(name = "mode")
    public void setMode(String str) {
        c a2 = ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        int height = a2.e() ? getHeight() : getWidth();
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1039745817:
                if (str.equals("normal")) {
                    c = 0;
                    break;
                }
                break;
            case 2908512:
                if (str.equals("carousel")) {
                    c = 1;
                    break;
                }
                break;
            case 94431515:
                if (str.equals("carry")) {
                    c = 2;
                    break;
                }
                break;
            case 1720139793:
                if (str.equals("flat-coverflow")) {
                    c = 3;
                    break;
                }
                break;
            case 1980277093:
                if (str.equals("coverflow")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.c = "normal";
                a2.a((c.InterfaceC0160c) null);
                a2.d(0);
                a2.a(1.0f);
                return;
            case 1:
                this.c = "carousel";
                a2.a((c.InterfaceC0160c) null);
                a2.d(0);
                a2.a(0.8f);
                return;
            case 2:
                this.c = "carry";
                a2.a(this.z);
                if (a(a2)) {
                    a2.d(0);
                    a2.a(1.0f);
                    return;
                }
                return;
            case 3:
                this.c = "flat-coverflow";
                a2.a((c.InterfaceC0160c) null);
                if (a(a2)) {
                    int i = (int) ((height * 0.4f) / 2.0f);
                    if (isRtl()) {
                        a2.d(-i);
                    } else {
                        a2.d(i);
                    }
                    a2.a(0.6f);
                    return;
                }
                return;
            case 4:
                this.c = "coverflow";
                a2.a(this.y);
                if (a(a2)) {
                    int i2 = (int) ((height * 0.4f) / 2.0f);
                    if (isRtl()) {
                        a2.d(-i2);
                    } else {
                        a2.d(i2);
                    }
                    a2.a(0.6f);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private boolean a(c cVar) {
        int height = cVar.e() ? getHeight() : getWidth();
        int i = this.l;
        int i2 = this.m;
        int i3 = this.k;
        int i4 = (((height - i) - i2) - i3) - i3;
        if (i < 0 || i2 < 0 || i4 <= 0) {
            return true;
        }
        int i5 = i + i3;
        if (isRtl()) {
            cVar.d(-i5);
        } else {
            cVar.d(i5);
        }
        cVar.c(i4);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float a(float f, float f2, float f3) {
        return Math.min(f3, Math.max(f2, f));
    }

    @LynxProp(defaultBoolean = false, name = "autoplay")
    public void setAutoPlay(boolean z) {
        this.d = z;
        ((b) ZeusTransformUtils.preCheckCast(this.mView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().d(z);
        this.q.removeCallbacks(this.A);
        if (this.d) {
            this.q.postDelayed(this.A, this.f);
        }
    }

    @LynxProp(defaultBoolean = false, name = "finish-reset")
    public void setFinishReset(boolean z) {
        this.e = z;
    }

    @LynxProp(defaultBoolean = false, name = "continuous-switch")
    public void setContinuousSwitch(boolean z) {
        ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().e(z);
    }

    @LynxProp(defaultInt = 0, name = "current")
    public void setCurrentIndex(final int i) {
        c a2 = ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        if (a2.getChildCount() < 1) {
            a2.post(new Runnable() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.8
                @Override // java.lang.Runnable
                public void run() {
                    XSwiperUI xSwiperUI = XSwiperUI.this;
                    xSwiperUI.a(i, xSwiperUI.h);
                }
            });
        } else {
            a(i, this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, boolean z) {
        c a2 = ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        if (i < 0 || i >= a2.d()) {
            return;
        }
        this.x = i;
        a2.a(i, z);
    }

    @LynxProp(name = "current-item-id")
    public void setCurrentItemId(final String str) {
        if (str == null) {
            return;
        }
        final c a2 = ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        if (a2.getChildCount() < 1) {
            a2.post(new Runnable() { // from class: com.lynx.tasm.behavior.ui.swiper.XSwiperUI.9
                @Override // java.lang.Runnable
                public void run() {
                    XSwiperUI.this.a(str, a2);
                }
            });
        } else {
            a(str, a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, c cVar) {
        for (int i = 0; i < this.mChildren.size(); i++) {
            if (str.equals(((LynxBaseUI) ZeusTransformUtils.preCheckCast(this.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName())) {
                a(i, this.h);
                return;
            }
        }
    }

    @LynxProp(defaultFloat = 0.0f, name = "norm-translation-factor")
    public void setNormalTranslationFactor(double d) {
        if (d > 1.0d || d < -1.0d) {
            return;
        }
        this.w = (float) d;
        setMode(this.c);
    }

    @LynxProp(name = "page-margin")
    public void setPageMargin(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2.getType() == ReadableType.String) {
            String f = aVar2.f();
            if (glide.endsWith("px") || glide.endsWith("rpx")) {
                int a2 = (int) l.a(f, 10.0f);
                if (a2 > 0) {
                    this.k = a2;
                } else {
                    this.k = 0;
                }
                ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().b(this.k);
                setMode(this.c);
            }
        }
    }

    @LynxProp(name = "previous-margin")
    public void setPreviousMargin(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2.getType() != ReadableType.String) {
            return;
        }
        String f = aVar2.f();
        if (glide.endsWith("px") || glide.endsWith("rpx")) {
            int a2 = (int) l.a(f, -1.0f);
            if (a2 >= 0) {
                this.l = a2;
            } else {
                this.l = -1;
            }
            setMode(this.c);
        }
    }

    @LynxProp(name = "next-margin")
    public void setNextMargin(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2.getType() != ReadableType.String) {
            return;
        }
        String f = aVar2.f();
        if (glide.endsWith("px") || glide.endsWith("rpx")) {
            int a2 = (int) l.a(f, -1.0f);
            if (a2 >= 0) {
                this.m = a2;
            } else {
                this.m = -1;
            }
            setMode(this.c);
        }
    }

    @LynxProp(defaultInt = 5000, name = EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)
    public void setInterval(int i) {
        this.f = i;
    }

    @LynxProp(defaultInt = 500, name = Api.KEY_DURATION)
    public void setDuration(int i) {
        this.g = i;
        if (this.h) {
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().a(i);
        } else {
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().a(0);
        }
    }

    @LynxProp(defaultBoolean = false, name = "circular")
    public void setCircular(boolean z) {
        ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().b(z);
    }

    @LynxProp(defaultBoolean = false, name = "touchable")
    public void setTouchable(boolean z) {
        ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().a(z);
    }

    @LynxProp(defaultBoolean = true, name = "smooth-scroll")
    public void setSmoothScroll(boolean z) {
        this.h = z;
        if (z) {
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().a(this.g);
        } else {
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().a(0);
        }
    }

    @LynxProp(defaultBoolean = false, name = "indicator-dots")
    public void setIndicator(boolean z) {
        ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(z);
    }

    @LynxProp(name = "indicator-color")
    public void setIndicatorColor(String str) {
        int i;
        try {
            i = ColorUtils.a(str);
        } catch (Exception unused) {
            i = b;
        }
        ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(i);
    }

    @LynxProp(name = "indicator-active-color")
    public void setIndicatorActiveColor(String str) {
        int i;
        try {
            i = ColorUtils.a(str);
        } catch (Exception unused) {
            i = a;
        }
        ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i);
    }

    @LynxProp(name = "orientation")
    public void setOrientation(String str) {
        if ("vertical".equals(str)) {
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(1);
        } else if ("horizontal".equals(str)) {
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(0);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int i) {
        super.setLynxDirection(i);
        if (i == 2 || i == 2) {
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(true);
        } else {
            ((b) ZeusTransformUtils.preCheckCast(getView(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(false);
        }
        setMode(this.c);
    }

    @LynxProp(name = "max-x-scale")
    public void setMaxXScale(double d) {
        this.t = (float) d;
    }

    @LynxProp(name = "min-x-scale")
    public void setMinXScale(double d) {
        this.s = (float) d;
    }

    @LynxProp(name = "max-y-scale")
    public void setMaxYScale(double d) {
        this.v = (float) d;
    }

    @LynxProp(name = "min-y-scale")
    public void setMinYScale(double d) {
        this.u = (float) d;
    }

    @LynxProp(defaultBoolean = false, name = "force-can-scroll")
    public void setForceCanScroll(boolean z) {
        ((b) ZeusTransformUtils.preCheckCast(this.mView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().f(z);
    }
}
