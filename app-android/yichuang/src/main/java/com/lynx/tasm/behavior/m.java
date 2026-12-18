package com.lynx.tasm.behavior;

import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.TemplateAssembler;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.swiper.XSwiperUI;
import com.lynx.tasm.behavior.utils.LynxUIMethodsExecutor;
import com.lynx.tasm.image.LynxFlattenImageUI;
import com.lynx.tasm.image.LynxImageUI;
import com.lynx.tasm.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* compiled from: LynxUIOwner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m {
    private static final Comparator<LynxBaseUI> o = new Comparator<LynxBaseUI>() { // from class: com.lynx.tasm.behavior.m.2
        @Override // java.util.Comparator
        public /* synthetic */ int compare(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2) {
            return a((LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI2, LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public int a(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2) {
            if (lynxBaseUI.getTranslationZ() > lynxBaseUI2.getTranslationZ()) {
                return 1;
            }
            return lynxBaseUI.getTranslationZ() == lynxBaseUI2.getTranslationZ() ? 0 : -1;
        }
    };
    public final s a;
    private int b;
    private UIBody c;
    private j d;
    private final HashSet<String> e;
    private final HashSet<LynxBaseUI> f;
    private final HashMap<Integer, LynxBaseUI> g;
    private final HashMap<Integer, LynxBaseUI> h;
    private final HashMap<Integer, Integer> i;
    private final c j;
    private boolean k;
    private boolean l;
    private TemplateAssembler m;
    private Boolean n;

    private int b(long j) {
        return (int) (j >>> 32);
    }

    static /* synthetic */ LynxBaseUI a(m mVar, int i, String str, Map map, boolean z) {
        return mVar.a(i, str, (Map<String, com.lynx.tasm.b_.a>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
    }

    public m(j jVar, c cVar, UIBody.a aVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.n = null;
        this.d = jVar2;
        this.j = cVar;
        this.e = new HashSet<>();
        this.f = new HashSet<>();
        this.g = new HashMap<>();
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        this.b = -1;
        UIBody uIBody = new UIBody(this.d, aVar);
        this.c = uIBody;
        this.d.a(uIBody);
        this.k = true;
        this.l = true;
        s sVar = new s(jVar2);
        this.a = sVar;
        aVar.setTimingHandler(sVar);
    }

    public void a(TemplateAssembler templateAssembler) {
        this.m = templateAssembler;
    }

    public void a(int i, boolean z, q qVar) {
        com.lynx.tasm.utils.k.b();
        LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(i, lynxBaseUI.getTagName(), qVar);
        String str = "UIOwner.updateProps." + lynxBaseUI.getTagName();
        TraceEvent.a(str);
        if (qVar != null) {
            if (!z && lynxBaseUI.isFlatten()) {
                a(i, z);
                lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (com.lynx.tasm.animation.c_.a.a(qVar)) {
                if (ZeusTransformUtils.instanceOf(lynxBaseUI, UIShadowProxy.class)) {
                    ((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().initTransitionAnimator(qVar.a);
                } else {
                    lynxBaseUI.initTransitionAnimator(qVar.a);
                }
            }
            if (com.lynx.tasm.animation.a_.a.a(qVar)) {
                if (ZeusTransformUtils.instanceOf(lynxBaseUI, UIShadowProxy.class)) {
                    ((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().setAnimation(qVar.d("animation"));
                } else {
                    lynxBaseUI.setAnimation(qVar.d("animation"));
                }
            }
            a(qVar, lynxBaseUI);
            lynxBaseUI.updateProperties(qVar);
        }
        TraceEvent.b(str);
    }

    private void a(LynxBaseUI lynxBaseUI) {
        LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI();
        int index = parentBaseUI.getIndex(lynxBaseUI);
        a(parentBaseUI.getSign(), lynxBaseUI.getSign());
        this.d.c(lynxBaseUI);
        UIShadowProxy uIShadowProxy = new UIShadowProxy(this.d, lynxBaseUI);
        this.g.put(Integer.valueOf(lynxBaseUI.getSign()), uIShadowProxy);
        insert(parentBaseUI.getSign(), uIShadowProxy.getSign(), index);
    }

    private void a(q qVar, LynxBaseUI lynxBaseUI) {
        if (a(qVar)) {
            if ((qVar.d("box-shadow") == null && qVar.a("outline-style", -1) == -1) || ZeusTransformUtils.instanceOf(lynxBaseUI, UIShadowProxy.class) || lynxBaseUI.getParent() == null || ZeusTransformUtils.instanceOf(lynxBaseUI.getParent(), UIShadowProxy.class)) {
                return;
            }
            a(lynxBaseUI);
        }
    }

    public void a(int i, Object obj) {
        com.lynx.tasm.utils.k.b();
        LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxBaseUI != null) {
            String str = "UIOwner.updateViewExtra" + lynxBaseUI.getTagName();
            TraceEvent.a(str);
            lynxBaseUI.updateExtraData(obj);
            TraceEvent.b(str);
        }
    }

    public void a() {
        this.l = false;
    }

    public void b() {
        this.l = true;
    }

    public void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Rect rect, float[] fArr, float f) {
        int i18;
        int i19;
        LynxBaseUI lynxBaseUI;
        int i20;
        LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxBaseUI2 == null) {
            this.d.a(new RuntimeException("can't find ui tag is:" + i));
            return;
        }
        if (ZeusTransformUtils.instanceOf(lynxBaseUI2, UIShadowProxy.class)) {
            lynxBaseUI = ((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxBaseUI2, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            i18 = i4;
            i19 = i5;
        } else {
            i18 = i4;
            i19 = i5;
            lynxBaseUI = lynxBaseUI2;
        }
        lynxBaseUI.updateLayoutSize(i18, i19);
        com.lynx.tasm.animation.c_.a transitionAnimator = lynxBaseUI2.getTransitionAnimator();
        String str = "UIOwner.updateLayout." + lynxBaseUI2.getTagName();
        TraceEvent.a(str);
        if (transitionAnimator != null && transitionAnimator.b() && !this.k && !lynxBaseUI2.isFirstAnimatedReady()) {
            transitionAnimator.a((LynxUI) (ZeusTransformUtils.instanceOf(lynxBaseUI2, UIShadowProxy.class) ? ZeusTransformUtils.preCheckCast((LynxUI) ZeusTransformUtils.preCheckCast(((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxBaseUI2, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast(lynxBaseUI2, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, rect);
            this.c.invalidate();
        } else if (lynxBaseUI2.enableLayoutAnimation() && !this.k && (i != (i20 = this.b) || (i == i20 && this.l))) {
            lynxBaseUI2.getLayoutAnimator().a((LynxUI) (ZeusTransformUtils.instanceOf(lynxBaseUI2, UIShadowProxy.class) ? ZeusTransformUtils.preCheckCast((LynxUI) ZeusTransformUtils.preCheckCast(((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxBaseUI2, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast(lynxBaseUI2, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, rect);
            this.c.invalidate();
        } else {
            lynxBaseUI2.updateLayout(i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, rect);
        }
        (ZeusTransformUtils.instanceOf(lynxBaseUI2, UIShadowProxy.class) ? ((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxBaseUI2, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a() : lynxBaseUI2).onAnimatedNodeReady();
        lynxBaseUI2.updateSticky(fArr);
        lynxBaseUI2.updateMaxHeight(f);
        TraceEvent.b(str);
    }

    public void c() {
        this.k = false;
    }

    public void a(int i) {
        LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxBaseUI != null) {
            if (ZeusTransformUtils.instanceOf(lynxBaseUI, UIShadowProxy.class)) {
                lynxBaseUI = ((UIShadowProxy) ZeusTransformUtils.preCheckCast(lynxBaseUI, UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            lynxBaseUI.onAnimatedNodeReady();
        }
    }

    public synchronized void a(int i, String str, q qVar, Map<String, com.lynx.tasm.b_.a> map, boolean z) {
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str.equals("list") && qVar.a("custom-list-name")) {
            str = qVar.c("custom-list-name");
        }
        String str2 = "UIOwner.createView." + str;
        TraceEvent.a(str2);
        com.lynx.tasm.utils.k.b();
        LynxBaseUI a = a(a(i, str, map2, z), qVar);
        this.e.add(str);
        a(i, str, qVar);
        this.g.put(Integer.valueOf(i), a);
        TraceEvent.b(str2);
    }

    public Future<Runnable> b(int i, String str, q qVar, Map<String, com.lynx.tasm.b_.a> map, boolean z) {
        return com.lynx.tasm.core.a.b().submit(new Callable<Runnable>(this, str, qVar, i, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z) { // from class: com.lynx.tasm.behavior.m.1
            final /* synthetic */ String a;
            final /* synthetic */ q b;
            final /* synthetic */ int c;
            final /* synthetic */ Map d;
            final /* synthetic */ boolean e;
            final /* synthetic */ m f;

            {
                Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(r7, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.f = this;
                this.d = map2;
                this.e = z;
            }

            @Override // java.util.concurrent.Callable
            public Runnable call() {
                final String c = this.a.equals("list") && this.b.a("custom-list-name") ? this.b.c("custom-list-name") : this.a;
                String str2 = "UIOwner.createViewAsync." + c;
                TraceEvent.a(str2);
                final LynxBaseUI[] lynxBaseUIArr = {m.a(this.f, this.c, c, this.d, this.e)};
                final UIShadowProxy b = this.f.b(lynxBaseUIArr[0], this.b);
                TraceEvent.b(str2);
                return new Runnable() { // from class: com.lynx.tasm.behavior.m.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        lynxBaseUIArr[0] = AnonymousClass1.this.f.a(lynxBaseUIArr[0], b, AnonymousClass1.this.b);
                        AnonymousClass1.this.f.a(AnonymousClass1.this.c, c, AnonymousClass1.this.b);
                        AnonymousClass1.this.f.g_.put(Integer.valueOf(AnonymousClass1.this.c), lynxBaseUIArr[0]);
                    }
                };
            }
        });
    }

    private LynxBaseUI a(LynxBaseUI lynxBaseUI, q qVar) {
        return a(lynxBaseUI, b(lynxBaseUI, qVar), qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public UIShadowProxy b(LynxBaseUI lynxBaseUI, q qVar) {
        if (qVar != null) {
            r0 = a(qVar) ? new UIShadowProxy(this.d, lynxBaseUI) : null;
            lynxBaseUI.updatePropertiesInterval(qVar);
        }
        return r0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LynxBaseUI a(LynxBaseUI lynxBaseUI, UIShadowProxy uIShadowProxy, q qVar) {
        if (qVar != null) {
            lynxBaseUI.afterPropsUpdated(qVar);
            if (com.lynx.tasm.animation.c_.a.a(qVar)) {
                lynxBaseUI.initTransitionAnimator(qVar.a);
            }
            if (com.lynx.tasm.animation.a_.a.a(qVar)) {
                lynxBaseUI.setAnimation(qVar.d("animation"));
            }
        }
        return uIShadowProxy != null ? uIShadowProxy : lynxBaseUI;
    }

    private LynxBaseUI a(int i, String str, Map<String, com.lynx.tasm.b_.a> map, boolean z) {
        LynxBaseUI lynxBaseUI;
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b < 0 && str.equals("page")) {
            lynxBaseUI = this.c;
            this.b = i;
        } else {
            LynxBaseUI a = a(str, z);
            a.setEvents(map2);
            lynxBaseUI = a;
        }
        lynxBaseUI.setSign(i, str);
        return lynxBaseUI;
    }

    private boolean a(q qVar) {
        return qVar.a("box-shadow") || qVar.a("outline-color") || qVar.a("outline-style") || qVar.a("outline-width");
    }

    public void a(int i, boolean z) {
        b(i, z);
    }

    private void b(int i, boolean z) {
        int i2;
        LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI();
        q qVar = new q(lynxBaseUI.getProps());
        ArrayList arrayList = new ArrayList(lynxBaseUI.getChildren());
        String str = "UIOwner.updateFlatten." + lynxBaseUI.getTagName();
        TraceEvent.a(str);
        int i3 = 0;
        if (parentBaseUI != null) {
            i2 = parentBaseUI.getIndex(lynxBaseUI);
            d(lynxBaseUI);
            parentBaseUI.removeChild(lynxBaseUI);
        } else {
            i2 = 0;
        }
        if (!lynxBaseUI.isFlatten()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        for (int size = lynxBaseUI.getChildren().size() - 1; size >= 0; size--) {
            lynxBaseUI.removeChild(lynxBaseUI.getChildAt(size));
        }
        LynxBaseUI a = a(lynxBaseUI.getTagName(), z);
        a.setSign(lynxBaseUI.getSign(), lynxBaseUI.getTagName());
        a(a, qVar);
        this.g.put(Integer.valueOf(lynxBaseUI.getSign()), a);
        if (this.f.contains(lynxBaseUI)) {
            this.f.remove(lynxBaseUI);
            this.f.add(a);
        }
        if (parentBaseUI != null) {
            parentBaseUI.insertChild(a, i2);
            a(parentBaseUI, a, i2);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it2.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            b(lynxBaseUI2);
            a.insertChild(lynxBaseUI2, i3);
            i3++;
        }
        c(a);
        a.updateLayoutInfo(lynxBaseUI);
        a.copyPropFromOldUiInUpdateFlatten(lynxBaseUI);
        a.measure();
        ((LynxUI) ZeusTransformUtils.preCheckCast(a, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).handleLayout();
        if (ZeusTransformUtils.instanceOf(a, UIGroup.class)) {
            ((UIGroup) ZeusTransformUtils.preCheckCast(a, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layoutChildren();
        }
        a.invalidate();
        lynxBaseUI.destroy();
        TraceEvent.b(str);
    }

    private void b(LynxBaseUI lynxBaseUI) {
        lynxBaseUI.setBound(null);
        lynxBaseUI.setLeft(lynxBaseUI.getOriginLeft());
        lynxBaseUI.setTop(lynxBaseUI.getOriginTop());
    }

    private void c(LynxBaseUI lynxBaseUI) {
        Iterator<LynxBaseUI> it = lynxBaseUI.getChildren().iterator();
        int i = 0;
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int i2 = i + 1;
            a(lynxBaseUI, lynxBaseUI2, i);
            if (lynxBaseUI2.isFlatten()) {
                c(lynxBaseUI2);
            }
            i = i2;
        }
    }

    public void insert(int i, int i2, int i3) {
        a(i, i2, i3);
    }

    private void a(int i, int i2, int i3) {
        if (this.g.size() > 0) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI == null) {
                throw new RuntimeException("Insertion (new) failed due to unknown parent signature: " + i);
            }
            LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i2)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI2 == null) {
                throw new RuntimeException("Insertion (new) failed due to unknown child signature: " + i2);
            }
            if (!lynxBaseUI.canHaveFlattenChild() && lynxBaseUI2.isFlatten()) {
                b(i2, false);
                lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i2)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (i3 == -1) {
                i3 = lynxBaseUI.getChildren().size();
            }
            lynxBaseUI.insertChild(lynxBaseUI2, i3);
            a(lynxBaseUI, lynxBaseUI2, i3);
            if (lynxBaseUI2.isFlatten()) {
                lynxBaseUI.flattenChildrenCountIncrement();
            }
            if (lynxBaseUI2.isFlatten()) {
                c(lynxBaseUI2);
                lynxBaseUI2.requestLayout();
                lynxBaseUI2.invalidate();
            }
        }
    }

    private void a(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2, int i) {
        LynxBaseUI drawParent = lynxBaseUI.isFlatten() ? lynxBaseUI.getDrawParent() : lynxBaseUI;
        if (drawParent == null) {
            return;
        }
        if (i == 0) {
            LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(drawParent, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!lynxBaseUI.isFlatten()) {
                lynxBaseUI = null;
            }
            lynxUI.insertDrawList(lynxBaseUI, lynxBaseUI2);
        } else {
            LynxBaseUI childAt = lynxBaseUI.getChildAt(i - 1);
            while (childAt.isFlatten() && !childAt.getChildren().isEmpty()) {
                childAt = childAt.getChildAt(childAt.getChildren().size() - 1);
            }
            ((LynxUI) ZeusTransformUtils.preCheckCast(drawParent, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).insertDrawList(childAt, lynxBaseUI2);
        }
        if (lynxBaseUI2.isFlatten() || !((UIGroup) ZeusTransformUtils.preCheckCast(drawParent, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isInsertViewCalled()) {
            return;
        }
        ((UIGroup) ZeusTransformUtils.preCheckCast(drawParent, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).insertView((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI2, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(int i, int i2) {
        c(i, i2);
    }

    private void c(int i, int i2) {
        if (this.g.size() > 0) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i2)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI == null) {
                throw new RuntimeException("Trying to remove unknown ui signature: " + i2);
            }
            LynxBaseUI parentBaseUI = i == -1 ? lynxBaseUI.getParentBaseUI() : (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (parentBaseUI == null) {
                throw new RuntimeException("Trying to remove unknown ui signature: " + i2);
            }
            String str = "UIOwner.remove." + parentBaseUI.getTagName() + "." + lynxBaseUI.getTagName();
            TraceEvent.a(str);
            d(lynxBaseUI);
            parentBaseUI.removeChild(lynxBaseUI);
            b(lynxBaseUI);
            if (lynxBaseUI.isFlatten()) {
                parentBaseUI.flattenChildrenCountDecrement();
            }
            TraceEvent.b(str);
        }
    }

    private void d(LynxBaseUI lynxBaseUI) {
        UIGroup uIGroup = (UIGroup) ZeusTransformUtils.preCheckCast(lynxBaseUI.getDrawParent(), UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI();
        if (uIGroup == null || parentBaseUI == null) {
            return;
        }
        if (!lynxBaseUI.isFlatten()) {
            LynxBaseUI previousDrawUI = lynxBaseUI.getPreviousDrawUI();
            LynxBaseUI nextDrawUI = lynxBaseUI.getNextDrawUI();
            if (previousDrawUI != null) {
                previousDrawUI.setNextDrawUI(nextDrawUI);
                if (nextDrawUI != null) {
                    nextDrawUI.setPreviousDrawUI(previousDrawUI);
                }
            } else {
                uIGroup.setDrawHead(nextDrawUI);
                if (nextDrawUI != null) {
                    nextDrawUI.setPreviousDrawUI(null);
                }
            }
            if (parentBaseUI.isFlatten()) {
                uIGroup.removeView(lynxBaseUI);
            }
            lynxBaseUI.setNextDrawUI(null);
            lynxBaseUI.setPreviousDrawUI(null);
            lynxBaseUI.setDrawParent(null);
            return;
        }
        LynxBaseUI lynxBaseUI2 = lynxBaseUI;
        while (lynxBaseUI2.isFlatten() && !lynxBaseUI2.getChildren().isEmpty()) {
            lynxBaseUI2 = lynxBaseUI2.getChildAt(lynxBaseUI2.getChildren().size() - 1);
        }
        LynxBaseUI previousDrawUI2 = lynxBaseUI.getPreviousDrawUI();
        if (previousDrawUI2 != null) {
            previousDrawUI2.setNextDrawUI(lynxBaseUI2.getNextDrawUI());
            if (lynxBaseUI2.getNextDrawUI() != null) {
                lynxBaseUI2.getNextDrawUI().setPreviousDrawUI(previousDrawUI2);
            }
        } else {
            uIGroup.setDrawHead(lynxBaseUI2.getNextDrawUI());
            if (lynxBaseUI2.getNextDrawUI() != null) {
                lynxBaseUI2.getNextDrawUI().setPreviousDrawUI(null);
            }
        }
        lynxBaseUI.setPreviousDrawUI(null);
        for (LynxBaseUI nextDrawUI2 = lynxBaseUI.getNextDrawUI(); nextDrawUI2 != lynxBaseUI2.getNextDrawUI(); nextDrawUI2 = nextDrawUI2.getNextDrawUI()) {
            nextDrawUI2.getPreviousDrawUI().setNextDrawUI(null);
            nextDrawUI2.setPreviousDrawUI(null);
            uIGroup.removeView(nextDrawUI2);
            nextDrawUI2.setDrawParent(null);
        }
        lynxBaseUI2.setNextDrawUI(null);
        lynxBaseUI.setDrawParent(null);
        parentBaseUI.invalidate();
    }

    public void b(int i, int i2) {
        TraceEvent.a("UIOwner.destroy");
        if (this.g.size() > 0) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i2)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI == null) {
                TraceEvent.b("UIOwner.destroy");
                return;
            }
            LynxBaseUI parentBaseUI = i == -1 ? lynxBaseUI.getParentBaseUI() : (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (parentBaseUI == null) {
                TraceEvent.b("UIOwner.destroy");
                return;
            }
            d(lynxBaseUI);
            parentBaseUI.removeChild(lynxBaseUI);
            this.g.remove(Integer.valueOf(i2));
            this.d.c(lynxBaseUI);
            lynxBaseUI.destroy();
            e(lynxBaseUI);
        }
        TraceEvent.b("UIOwner.destroy");
    }

    public void d() {
        LynxBaseUI lynxBaseUI;
        Iterator<Map.Entry<Integer, LynxBaseUI>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(entry.getValue(), LynxBaseUI.class) && (lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(entry.getValue(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                lynxBaseUI.destroy();
            }
        }
        j jVar = this.d;
        if (jVar != null) {
            jVar.y();
        }
    }

    public void a(long j) {
        List<n> t = this.d.t();
        if (t == null) {
            return;
        }
        Iterator<n> it = t.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
    }

    public void a(long j, boolean z, boolean z2, String str) {
        LynxBaseUI lynxBaseUI;
        s sVar;
        boolean z3 = z || !str.isEmpty();
        if (z || str != null) {
            a(z ? "setup_ui_operation_flush_end" : "update_ui_operation_flush_end", System.currentTimeMillis(), str);
        }
        if (z3 && !z2 && (sVar = this.a) != null) {
            sVar.a(str);
        } else {
            this.c.a().updateDrawEndTimingState(z3, str);
        }
        if (j == 0 || (lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(b(j))), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        String str2 = "UIOwner.layoutFinish." + lynxBaseUI.getTagName();
        TraceEvent.a(str2);
        lynxBaseUI.onLayoutFinish(j);
        TraceEvent.b(str2);
    }

    public void a(String str, long j, String str2) {
        this.a.a(str, j, str2);
    }

    private void e(LynxBaseUI lynxBaseUI) {
        for (int i = 0; i < lynxBaseUI.getChildren().size(); i++) {
            LynxBaseUI childAt = lynxBaseUI.getChildAt(i);
            childAt.destroy();
            this.g.remove(Integer.valueOf(childAt.getSign()));
            this.d.c(childAt);
            e(childAt);
        }
    }

    public void e() {
        this.c.measureChildren();
    }

    public void f() {
        this.c.layoutChildren();
        if (((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j() != null) {
            ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a();
        }
    }

    public int g() {
        return this.c.getWidth();
    }

    public int h() {
        return this.c.getHeight();
    }

    public UIBody i() {
        return this.c;
    }

    public LynxBaseUI b(int i) {
        HashMap<Integer, LynxBaseUI> hashMap = this.g;
        if (hashMap != null) {
            return (LynxBaseUI) ZeusTransformUtils.preCheckCast(hashMap.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public LynxBaseUI c(int i) {
        if (i == -1) {
            return i();
        }
        if (this.i.containsKey(Integer.valueOf(i))) {
            i = ((Integer) ZeusTransformUtils.preCheckCast(this.i.get(Integer.valueOf(i)), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        return b(i);
    }

    public j getContext() {
        return this.d;
    }

    public void j() {
        this.k = true;
        this.b = -1;
        HashMap<Integer, LynxBaseUI> hashMap = this.g;
        if (hashMap != null) {
            Iterator<LynxBaseUI> it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).destroy();
            }
            this.g.clear();
        }
        UIBody uIBody = this.c;
        if (uIBody != null) {
            uIBody.removeAll();
        }
        HashMap<Integer, Integer> hashMap2 = this.i;
        if (hashMap2 != null) {
            hashMap2.clear();
        }
        this.a.a();
    }

    public LynxBaseUI a(String str) {
        Iterator<Integer> it = this.g.keySet().iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI != null && str.equals(lynxBaseUI.getName())) {
                return lynxBaseUI;
            }
        }
        return null;
    }

    public LynxBaseUI b(String str) {
        Iterator<Integer> it = this.g.keySet().iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI != null && str.equals(lynxBaseUI.getIdSelector())) {
                return lynxBaseUI;
            }
        }
        return null;
    }

    public void a(int i, ReadableArray readableArray, String str, ReadableMap readableMap, Callback callback) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxBaseUI c = c(i);
        String str2 = "component not found";
        if (c != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= readableArray2.size()) {
                    break;
                }
                String string = readableArray2.getString(i2);
                boolean z = readableMap2 != null && readableMap2.size() > 0 && readableMap2.hasKey("_isCallByRefId") && readableMap2.getBoolean("_isCallByRefId");
                if (!string.startsWith("#") && !z) {
                    if (callback2 != null) {
                        callback2.invoke(5, string + " not support，only support id selector currently");
                        return;
                    }
                    return;
                }
                String substring = string.substring(1);
                c = z ? c(string, c) : b(substring, c);
                if (c == null) {
                    str2 = "not found " + string;
                    break;
                }
                if (c.getIdSelector() != null) {
                    c.getIdSelector().equals(substring);
                }
                i2++;
            }
        }
        if (c != null) {
            LynxUIMethodsExecutor.a(c, str, readableMap2, callback2);
        } else if (callback2 != null) {
            callback2.invoke(2, str2);
        }
    }

    public void a(int i, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxBaseUI b = b(i);
        if (b != null) {
            LynxUIMethodsExecutor.a(b, str, readableMap2, callback2);
        } else if (callback2 != null) {
            callback2.invoke(6, "node does not have a LynxUI");
        }
    }

    public LynxBaseUI d(int i) {
        return (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public LynxBaseUI a(String str, LynxBaseUI lynxBaseUI) {
        return (lynxBaseUI == null || lynxBaseUI.getIdSelector() == null || !lynxBaseUI.getIdSelector().equals(str)) ? a(str, lynxBaseUI.getParentBaseUI()) : lynxBaseUI;
    }

    public LynxBaseUI b(String str, LynxBaseUI lynxBaseUI) {
        LynxBaseUI b;
        if (lynxBaseUI != null && lynxBaseUI.getIdSelector() != null && lynxBaseUI.getIdSelector().equals(str)) {
            return lynxBaseUI;
        }
        if (lynxBaseUI == null) {
            return null;
        }
        Iterator<LynxBaseUI> it = lynxBaseUI.getChildren().iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI2.getIdSelector() != null && lynxBaseUI2.getIdSelector().equals(str)) {
                return lynxBaseUI2;
            }
            if (!lynxBaseUI2.getTagName().equals("component") && (b = b(str, lynxBaseUI2)) != null) {
                return b;
            }
        }
        return null;
    }

    public void e(int i) {
        LynxBaseUI b = b(i);
        if (b == null) {
            LLog.e("LynxUIOwner", "try to validate a not-existing node");
        } else {
            b.renderIfNeeded();
        }
    }

    public Set<String> k() {
        HashSet hashSet = new HashSet(this.e);
        this.e.clear();
        return hashSet;
    }

    private LynxBaseUI a(String str, boolean z) {
        LynxBaseUI createUI;
        LynxBaseUI b = m() ? b(str, z) : null;
        if (n()) {
            b = d(str, b);
        }
        if (b != null) {
            return b;
        }
        a a = this.j.a(str);
        if (z) {
            createUI = a.createFlattenUI(this.d);
        } else {
            createUI = a.createUI(this.d);
        }
        LynxBaseUI lynxBaseUI = createUI;
        return lynxBaseUI == null ? a.createUI(this.d) : lynxBaseUI;
    }

    private LynxBaseUI b(String str, boolean z) {
        if (!"image".equals(str) && !"filter-image".equals(str)) {
            return null;
        }
        if (z) {
            return new LynxFlattenImageUI(this.d);
        }
        return new LynxImageUI(this.d);
    }

    public LynxBaseUI c(String str, LynxBaseUI lynxBaseUI) {
        LynxBaseUI c;
        if (lynxBaseUI != null && lynxBaseUI.getRefIdSelector() != null && lynxBaseUI.getRefIdSelector().equals(str)) {
            return lynxBaseUI;
        }
        if (lynxBaseUI == null) {
            return null;
        }
        Iterator<LynxBaseUI> it = lynxBaseUI.getChildren().iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxBaseUI2.getRefIdSelector() != null && lynxBaseUI2.getRefIdSelector().equals(str)) {
                return lynxBaseUI2;
            }
            if (!lynxBaseUI2.getTagName().equals("component") && (c = c(str, lynxBaseUI2)) != null) {
                return c;
            }
        }
        return null;
    }

    public boolean l() {
        com.lynx.tasm.p e;
        TemplateAssembler templateAssembler = this.m;
        if (templateAssembler == null || (e = templateAssembler.e()) == null) {
            return false;
        }
        return e.q();
    }

    private boolean m() {
        com.lynx.tasm.p e;
        TemplateAssembler templateAssembler = this.m;
        if (templateAssembler == null || (e = templateAssembler.e()) == null) {
            return false;
        }
        Boolean s = LynxEnv.e().s();
        if (s != null) {
            LLog.b("LynxImage", "use new image? jsbConfig:" + s);
            return s.booleanValue();
        }
        Boolean f = e.f();
        if (f == null) {
            return false;
        }
        LLog.b("LynxImage", "use new image? pageConfig:" + f);
        return glide.booleanValue();
    }

    private boolean n() {
        com.lynx.tasm.p e;
        TemplateAssembler templateAssembler = this.m;
        if (templateAssembler == null || (e = templateAssembler.e()) == null) {
            return false;
        }
        return e.h();
    }

    private LynxBaseUI d(String str, LynxBaseUI lynxBaseUI) {
        return ("swiper".equals(str) || "x-swiper".equals(str)) ? new XSwiperUI(this.d) : lynxBaseUI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, q qVar) {
        if (str.equals("component") && qVar.a("ComponentID")) {
            this.i.put(Integer.valueOf(qVar.a("ComponentID", -1)), Integer.valueOf(i));
        }
    }
}
