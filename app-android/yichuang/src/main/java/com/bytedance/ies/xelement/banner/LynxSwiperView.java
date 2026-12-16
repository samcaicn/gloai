package com.bytedance.ies.xelement.banner;

import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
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
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.c;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.lynx.tasm.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LynxSwiperView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001LB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0014J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\tH\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\tH\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\tH\u0007J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\tH\u0007J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0007H\u0007J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0007H\u0007J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0010H\u0007J\u001e\u0010'\u001a\u00020\u00132\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020*\u0018\u00010)H\u0016J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\tH\u0007J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\tH\u0007J\u0010\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\"H\u0007J\u0010\u00101\u001a\u00020\u00132\u0006\u00100\u001a\u00020\"H\u0007J\u0010\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0007H\u0007J\u0010\u00104\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u00020\"H\u0007J\u0010\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u0010H\u0007J\u0010\u00109\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u0007H\u0016J\u0010\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u0007H\u0014J\u0010\u0010<\u001a\u00020\u00132\u0006\u0010=\u001a\u00020\u0010H\u0007J\u0010\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0010H\u0007J\u0010\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\tH\u0007J\u0010\u0010B\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\"H\u0007J\u0010\u0010D\u001a\u00020\u00132\u0006\u0010E\u001a\u00020\tH\u0007J\u0010\u0010F\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0010H\u0007J\u0010\u0010G\u001a\u00020\u00132\u0006\u0010H\u001a\u00020\tH\u0007J\u0010\u0010I\u001a\u00020\u00132\u0006\u0010J\u001a\u00020KH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/bytedance/ies/xelement/banner/LynxSwiperView;", "Lcom/lynx/tasm/behavior/ui/view/UISimpleView;", "Lcom/bytedance/ies/xelement/banner/Banner;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mCurrentPosition", "", "mEnableChangeEvent", "", "mEnableScrollEnd", "mEnableScrollStart", "mEnableTransitionEvent", "createView", "dynamicToPxValue", "itemWidth", "Lcom/lynx/react/bridge/Dynamic;", "enableBannerCircularFix", "insertChild", "", "child", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "index", "isScrollable", "needCustomLayout", "onLayoutUpdated", "removeChild", "setAutoPlay", "autoplay", "setCircular", "circular", "setCurrentIndex", "setCurrentItemId", "id", "", "setDuration", Api.KEY_DURATION, "setEndMargin", "margin", "setEvents", EventForwardLoader.KEY_EVENT_FORWARD_EVENTS, "", "Lcom/lynx/tasm/event/EventsListener;", "setHideShadow", "hideShadow", "setIndicator", "enable", "setIndicatorActiveColor", "color", "setIndicatorColor", "setInterval", EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL, "setItemWidth", "setMode", "mode", "setNextMargin", "nextMarginValue", "setOverflow", "overflow", "setOverflowFiber", "setPageMargin", "pageMargin", "setPreviousMargin", "previousMarginValue", "setRenderHardwareTexture", "useHardware", "setShadowColor", "shadowColor", "setSmoothScroll", "smoothScroll", "setStartMargin", "setTouchable", "touchable", "updateAttributes", "attrs", "Lcom/lynx/tasm/behavior/StylesDiffMap;", "Companion", "x-element-swiper_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxSwiperView extends UISimpleView<com.bytedance.ies.xelement.banner.a> {
    public static final a a = new a(null);
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private int f;

    public boolean a() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollable() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean needCustomLayout() {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxSwiperView(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.banner.LynxSwiperView.<init>(android.content.Context):void");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LynxSwiperView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/ies/xelement/banner/LynxSwiperView$Companion;", "", "()V", "BIND_CHANGE", "", "BIND_SCROLL_END", "BIND_SCROLL_START", "BIND_TRANSITION", "x-element-swiper_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public com.bytedance.ies.xelement.banner.a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        Log.d("Django", "createView");
        com.bytedance.ies.xelement.banner.a aVar = new com.bytedance.ies.xelement.banner.a(context2);
        aVar.setTwoItemCircularSwipe(a());
        aVar.setOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(new b(), ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return aVar;
    }

    /* compiled from: LynxSwiperView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f¸\u0006\u0000"}, d2 = {"com/bytedance/ies/xelement/banner/LynxSwiperView$createView$1$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "x-element-swiper_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements ViewPager.OnPageChangeListener {
        b() {
        }

        public void onPageScrollStateChanged(int state) {
            if (state != 0) {
                LynxSwiperView.this.recognizeGesturere();
            }
            if (LynxSwiperView.this.d && state == 1) {
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxSwiperView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxSwiperView.this.getSign(), "scrollstart");
                cVar.a("current", Integer.valueOf(LynxSwiperView.this.f));
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (LynxSwiperView.this.e && state == 0) {
                j jVar2 = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxSwiperView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar2, "lynxContext");
                c j2 = jVar2.j();
                com.lynx.tasm.b.c cVar2 = new com.lynx.tasm.b.c(LynxSwiperView.this.getSign(), "scrollend");
                cVar2.a("current", Integer.valueOf(LynxSwiperView.this.f));
                j2.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar2, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }

        public void onPageScrolled(int i, float f, int i2) {
            if (LynxSwiperView.this.c) {
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxSwiperView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxSwiperView.this.getSign(), "transition");
                cVar.a("current", Integer.valueOf(i));
                cVar.a("positionOffset", Float.valueOf(f));
                cVar.a("dx", Float.valueOf(h.c(i2)));
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }

        public void onPageSelected(int position) {
            LynxSwiperView.this.f = position;
            if (LynxSwiperView.this.b) {
                j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxSwiperView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(jVar, "lynxContext");
                c j = jVar.j();
                com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxSwiperView.this.getSign(), "change");
                cVar.a("current", Integer.valueOf(position));
                j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int index) {
        l.d(child, "child");
        Log.d("Django", "child: " + child + " index: " + index);
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            this.mChildren.add(index, child);
            ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            child.setParent((com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.preCheckCast(this, com.lynx.tasm.behavior.ui.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        l.d(child, "child");
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            this.mChildren.remove(child);
            ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setPadding(i, this.mPaddingTop + this.mBorderTopWidth, i2, this.mPaddingBottom + this.mBorderBottomWidth);
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).m(getWidth());
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b.a> events) {
        Map<String, com.lynx.tasm.b.a> map = (Map) ZeusTransformUtils.wrapperContextForParams(events, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.setEvents(map);
        Log.d("Django", "events: " + map);
        if (map != null) {
            this.b = map.containsKey("change");
            this.c = map.containsKey("transition");
            this.d = map.containsKey("scrollstart");
            this.e = map.containsKey("scrollend");
        }
    }

    public final int a(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "itemWidth");
        if (aVar2.getType() == ReadableType.String) {
            String f = aVar2.f();
            l.b(f, "itemWidthStrValue");
            if (n.c(f, "px", false, 2, (Object) null) || n.c(f, "rpx", false, 2, (Object) null)) {
                Integer valueOf = Integer.valueOf((int) com.lynx.tasm.utils.l.a(f, 10.0f));
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                Integer num = intValue >= 0 && intValue <= DisplayMetricsHolder.b().widthPixels ? valueOf : null;
                if (num != null) {
                    return ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                }
            }
        }
        return 0;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateAttributes(q qVar) {
        l.d(qVar, "attrs");
        ReadableMap readableMap = qVar.a;
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            if (nextKey != null) {
                try {
                    switch (nextKey.hashCode()) {
                        case -1992012396:
                            if (!nextKey.equals(Api.KEY_DURATION)) {
                                break;
                            } else {
                                setDuration(readableMap.getInt(nextKey, 500));
                                break;
                            }
                        case -1597449863:
                            if (!nextKey.equals("start-margin")) {
                                break;
                            } else {
                                com.lynx.react.bridge.a dynamic = readableMap.getDynamic(nextKey);
                                l.b(dynamic, "props.getDynamic(name)");
                                setStartMargin(dynamic);
                                break;
                            }
                        case -1596393144:
                            if (!nextKey.equals("indicator-dots")) {
                                break;
                            } else {
                                setIndicator(readableMap.getBoolean(nextKey, false));
                                break;
                            }
                        case -1498085729:
                            if (!nextKey.equals("circular")) {
                                break;
                            } else {
                                setCircular(readableMap.getBoolean(nextKey, false));
                                break;
                            }
                        case -1235498272:
                            if (!nextKey.equals("end-margin")) {
                                break;
                            } else {
                                com.lynx.react.bridge.a dynamic2 = readableMap.getDynamic(nextKey);
                                l.b(dynamic2, "props.getDynamic(name)");
                                setEndMargin(dynamic2);
                                break;
                            }
                        case -1029251878:
                            if (!nextKey.equals("indicator-active-color")) {
                                break;
                            } else {
                                String string = readableMap.getString(nextKey);
                                l.b(string, "props.getString(name)");
                                setIndicatorActiveColor(string);
                                break;
                            }
                        case -111166008:
                            if (!nextKey.equals("next-margin")) {
                                break;
                            } else {
                                com.lynx.react.bridge.a dynamic3 = readableMap.getDynamic(nextKey);
                                l.b(dynamic3, "props.getDynamic(name)");
                                setNextMargin(dynamic3);
                                break;
                            }
                        case 3357091:
                            if (!nextKey.equals("mode")) {
                                break;
                            } else {
                                String string2 = readableMap.getString(nextKey);
                                l.b(string2, "props.getString(name)");
                                setMode(string2);
                                break;
                            }
                        case 24002884:
                            if (!nextKey.equals("previous-margin")) {
                                break;
                            } else {
                                com.lynx.react.bridge.a dynamic4 = readableMap.getDynamic(nextKey);
                                l.b(dynamic4, "props.getDynamic(name)");
                                setPreviousMargin(dynamic4);
                                break;
                            }
                        case 364166425:
                            if (!nextKey.equals("touchable")) {
                                break;
                            } else {
                                setTouchable(readableMap.getBoolean(nextKey, false));
                                break;
                            }
                        case 570418373:
                            if (!nextKey.equals(EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)) {
                                break;
                            } else {
                                setInterval(readableMap.getInt(nextKey, 5000));
                                break;
                            }
                        case 914875020:
                            if (!nextKey.equals("item-width")) {
                                break;
                            } else {
                                com.lynx.react.bridge.a dynamic5 = readableMap.getDynamic(nextKey);
                                l.b(dynamic5, "props.getDynamic(name)");
                                setItemWidth(dynamic5);
                                break;
                            }
                        case 1126940025:
                            if (!nextKey.equals("current")) {
                                break;
                            } else {
                                setCurrentIndex(readableMap.getInt(nextKey, 0));
                                break;
                            }
                        case 1127093697:
                            if (!nextKey.equals("current-item-id")) {
                                break;
                            } else {
                                String string3 = readableMap.getString(nextKey);
                                l.b(string3, "props.getString(name)");
                                setCurrentItemId(string3);
                                break;
                            }
                        case 1255595234:
                            if (!nextKey.equals("hideshadow")) {
                                break;
                            } else {
                                setHideShadow(readableMap.getBoolean(nextKey, true));
                                break;
                            }
                        case 1439562083:
                            if (!nextKey.equals("autoplay")) {
                                break;
                            } else {
                                setAutoPlay(readableMap.getBoolean(nextKey, false));
                                break;
                            }
                        case 1599847372:
                            if (!nextKey.equals("smooth-scroll")) {
                                break;
                            } else {
                                setSmoothScroll(readableMap.getBoolean(nextKey, true));
                                break;
                            }
                        case 1616798838:
                            if (!nextKey.equals("shadow-color")) {
                                break;
                            } else {
                                String string4 = readableMap.getString(nextKey);
                                l.b(string4, "props.getString(name)");
                                setShadowColor(string4);
                                break;
                            }
                        case 1665556140:
                            if (!nextKey.equals("page-margin")) {
                                break;
                            } else {
                                com.lynx.react.bridge.a dynamic6 = readableMap.getDynamic(nextKey);
                                l.b(dynamic6, "props.getDynamic(name)");
                                setPageMargin(dynamic6);
                                break;
                            }
                        case 2050488869:
                            if (!nextKey.equals("indicator-color")) {
                                break;
                            } else {
                                String string5 = readableMap.getString(nextKey);
                                l.b(string5, "props.getString(name)");
                                setIndicatorColor(string5);
                                break;
                            }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("setProperty error: " + nextKey + '\n' + e), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
        super.updateAttributes(qVar);
    }

    @LynxProp(defaultBoolean = false, name = "indicator-dots")
    public final void setIndicator(boolean enable) {
        Log.d("Django", "indicator-dots:" + enable);
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(enable);
    }

    @LynxProp(name = "indicator-color")
    public final void setIndicatorColor(String color) {
        l.d(color, "color");
        try {
            ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(ColorUtils.a(color));
        } catch (Exception unused) {
        }
    }

    @LynxProp(name = "indicator-active-color")
    public final void setIndicatorActiveColor(String color) {
        l.d(color, "color");
        try {
            ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(ColorUtils.a(color));
        } catch (Exception unused) {
        }
    }

    @LynxProp(name = "mode")
    public final void setMode(String mode) {
        l.d(mode, "mode");
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(mode);
    }

    @LynxProp(defaultBoolean = false, name = "autoplay")
    public final void setAutoPlay(boolean autoplay) {
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(autoplay);
    }

    @LynxProp(defaultInt = 0, name = "current")
    public final void setCurrentIndex(int index) {
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(index);
    }

    @LynxProp(name = "previous-margin")
    public final void setPreviousMargin(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "previousMarginValue");
        if (aVar2.getType() == ReadableType.String) {
            String f = aVar2.f();
            l.b(f, "previousMarginStrValue");
            boolean z = false;
            if (n.c(f, "px", false, 2, (Object) null) || n.c(f, "rpx", false, 2, (Object) null)) {
                Integer valueOf = Integer.valueOf((int) com.lynx.tasm.utils.l.a(f, -1.0f));
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                if (intValue >= 0 && intValue <= DisplayMetricsHolder.b().widthPixels) {
                    z = true;
                }
                Integer num = z ? valueOf : null;
                if (num != null) {
                    ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                }
            }
        }
    }

    @LynxProp(name = "next-margin")
    public final void setNextMargin(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "nextMarginValue");
        if (aVar2.getType() == ReadableType.String) {
            String f = aVar2.f();
            l.b(f, "nextMarginStrValue");
            boolean z = false;
            if (n.c(f, "px", false, 2, (Object) null) || n.c(f, "rpx", false, 2, (Object) null)) {
                Integer valueOf = Integer.valueOf((int) com.lynx.tasm.utils.l.a(f, -1.0f));
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                if (intValue >= 0 && intValue <= DisplayMetricsHolder.b().widthPixels) {
                    z = true;
                }
                Integer num = z ? valueOf : null;
                if (num != null) {
                    ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).i(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                }
            }
        }
    }

    @LynxProp(name = "page-margin")
    public final void setPageMargin(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "pageMargin");
        if (aVar2.getType() == ReadableType.String) {
            String f = aVar2.f();
            l.b(f, "pageMarginStrValue");
            boolean z = false;
            if (n.c(f, "px", false, 2, (Object) null) || n.c(f, "rpx", false, 2, (Object) null)) {
                Integer valueOf = Integer.valueOf((int) com.lynx.tasm.utils.l.a(f, 10.0f));
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                if (intValue >= 0 && intValue <= DisplayMetricsHolder.b().widthPixels) {
                    z = true;
                }
                Integer num = z ? valueOf : null;
                if (num != null) {
                    ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                }
            }
        }
    }

    @LynxProp(name = "current-item-id")
    public final void setCurrentItemId(String id) {
        Object obj;
        l.d(id, "id");
        List<LynxBaseUI> list = this.mChildren;
        l.b(list, "mChildren");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(obj, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(lynxBaseUI, "it");
            if (l.a(lynxBaseUI.getName(), id)) {
                break;
            }
        }
        LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(obj, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxBaseUI2 != null) {
            ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(this.mChildren.indexOf(lynxBaseUI2));
        }
    }

    @LynxProp(defaultInt = 5000, name = EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)
    public final void setInterval(int interval) {
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f(interval);
    }

    @LynxProp(defaultInt = 500, name = Api.KEY_DURATION)
    public final void setDuration(int duration) {
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e(duration);
    }

    @LynxProp(defaultBoolean = false, name = "circular")
    public final void setCircular(boolean circular) {
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(circular);
    }

    @LynxProp(defaultBoolean = true, name = "hideshadow")
    public final void setHideShadow(boolean hideShadow) {
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(hideShadow);
    }

    @LynxProp(name = "shadow-color")
    public final void setShadowColor(String shadowColor) {
        l.d(shadowColor, "shadowColor");
        try {
            ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(ColorUtils.a(shadowColor));
        } catch (Exception unused) {
        }
    }

    @LynxProp(defaultBoolean = false, name = "touchable")
    public final void setTouchable(boolean touchable) {
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e(touchable);
    }

    @LynxProp(defaultBoolean = true, name = "smooth-scroll")
    public final void setSmoothScroll(boolean smoothScroll) {
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f(smoothScroll);
    }

    @LynxProp(name = "item-width")
    public final void setItemWidth(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "itemWidth");
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j(a(aVar2));
    }

    @LynxProp(name = "start-margin")
    public final void setStartMargin(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "margin");
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).k(a(aVar2));
    }

    @LynxProp(name = "end-margin")
    public final void setEndMargin(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "margin");
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).l(a(aVar2));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOverflow(int overflow) {
        super.setOverflow(overflow);
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOverflow(overflow);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOverflowFiber(int overflow) {
        super.setOverflowFiber(overflow);
        ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOverflow(overflow == 3 ? 0 : 1);
    }

    @LynxProp(name = "hardware_texture")
    public final void setRenderHardwareTexture(boolean useHardware) {
        if (useHardware) {
            ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayerTextureType(2);
        } else {
            ((com.bytedance.ies.xelement.banner.a) ZeusTransformUtils.preCheckCast(this.mView, com.bytedance.ies.xelement.banner.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayerTextureType(0);
        }
    }
}
