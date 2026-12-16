package com.bytedance.android.live.lynx;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.lynx.c;
import com.bytedance.android.live.lynx.ui.LynxLottieView;
import com.bytedance.android.live.lynx.ui.WebcastImage;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.xelement.LynxPullRefreshView;
import com.bytedance.ies.xelement.LynxRefreshFooter;
import com.bytedance.ies.xelement.LynxRefreshHeader;
import com.bytedance.ies.xelement.audiott.LynxAudioTTView;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.ies.xelement.input.LynxInputView;
import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.bytedance.ies.xelement.live.LynxLiveView;
import com.bytedance.ies.xelement.viewpager.LynxFoldView;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.LynxViewPager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldHeader;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldToolbar;
import com.bytedance.ies.xelement.viewpager.childitem.LynxTabbarItem;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.canvas.LynxHeliumCanvas;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.ui.image.FrescoInlineImageShadowNode;
import com.lynx.tasm.ui.image.UIFilterImage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LynxCompatImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002JA\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/lynx/LynxCompatImpl;", "Lcom/bytedance/android/live/lynx/ILynxCompat;", "()V", "createLynxGroup", "Lcom/lynx/tasm/LynxGroup;", "kotlin.jvm.PlatformType", "name", "", "preloadJSPaths", "", "useProviderJsEnv", "", "enableCanvas", "(Ljava/lang/String;[Ljava/lang/String;ZZ)Lcom/lynx/tasm/LynxGroup;", "getLynxBehaviorsList", "", "Lcom/lynx/tasm/behavior/Behavior;", "isEnableDebug", "markReadonly", "", "templateData", "Lcom/lynx/tasm/TemplateData;", "setEnableDebug", "enableDebug", "Provider", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxCompatImpl implements com.bytedance.android.live.lynx.a {
    @Override // com.bytedance.android.live.lynx.a
    public void a(TemplateData templateData) {
    }

    @Override // com.bytedance.android.live.lynx.a
    public com.lynx.tasm.l a(String str, String[] strArr, boolean z2, boolean z3) {
        return com.lynx.tasm.l.a(str, strArr, z2, z3);
    }

    @Override // com.bytedance.android.live.lynx.a
    public boolean b() {
        LynxEnv e2 = LynxEnv.e();
        kotlin.jvm.internal.l.b(e2, "LynxEnv.inst()");
        if (e2.m()) {
            LynxEnv e3 = LynxEnv.e();
            kotlin.jvm.internal.l.b(e3, "LynxEnv.inst()");
            if (e3.l()) {
                return true;
            }
        }
        return false;
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$1", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.lynx.tasm.behavior.a {
        b(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).initLynxHelium();
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxHeliumCanvas((Context) ZeusTransformUtils.preCheckCast(jVar2, Context.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.live.lynx.a
    public List<com.lynx.tasm.behavior.a> a() {
        return kotlin.collections.s.c(new com.lynx.tasm.behavior.a[]{(com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new b("canvas"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new m("filter-image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new x("inline-image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new af("a"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ag("swiper"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ah("swiper-item"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ai("lottie"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new aj("x-lottie"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ak("textarea"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new c("input"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new d("webcast-image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new e("lottie-view"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new f("x-viewpager-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new g("x-viewpager-item-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new h("x-refresh-view"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new i("x-refresh-footer"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new j("x-refresh-header"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new k("x-tabbar-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new l("x-tabbar-item-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new n("x-foldview-toolbar-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new o("x-foldview-header-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new p("x-foldview-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new q("x-live"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new r("lottie-view"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new s("x-viewpager-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new t("x-viewpager-item-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new u("x-refresh-view"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new v("x-refresh-footer"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new w("x-refresh-header"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new y("x-tabbar-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new z("x-tabbar-item-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new aa("x-foldview-toolbar-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ab("x-foldview-header-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ac("x-foldview-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ad("x-live"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ae("x-audio-tt"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite")});
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$2", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m extends com.lynx.tasm.behavior.a {
        m(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new UIFilterImage(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$3", "Lcom/lynx/tasm/behavior/Behavior;", "createShadowNode", "Lcom/lynx/tasm/behavior/shadow/ShadowNode;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class x extends com.lynx.tasm.behavior.a {
        x(String str) {
            super(str);
        }

        public ShadowNode createShadowNode() {
            return (ShadowNode) ZeusTransformUtils.preCheckCast(new FrescoInlineImageShadowNode(), ShadowNode.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$4", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$af */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class af extends com.lynx.tasm.behavior.a {
        af(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            final com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new UISimpleView<com.lynx.tasm.behavior.ui.view.a>(jVar2, jVar2) { // from class: com.bytedance.android.live.lynx.LynxCompatImpl$getLynxBehaviorsList$4$createUI$1
                final /* synthetic */ j a;

                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    /*
                        r2 = this;
                        java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                        com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
                        java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                        com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4
                        r2.a = r3
                        r2.<init>(r4)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.LynxCompatImpl$getLynxBehaviorsList$4$createUI$1.<init>(com.lynx.tasm.behavior.j, com.lynx.tasm.behavior.j):void");
                }

                public /* synthetic */ View createView(Context context) {
                    return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), View.class, "com.byted.broadcast.lite");
                }

                public com.lynx.tasm.behavior.ui.view.a a(Context context) {
                    return new com.lynx.tasm.behavior.ui.view.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
                }
            }, LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$5", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$ag */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ag extends com.lynx.tasm.behavior.a {
        ag(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxSwiperView((Context) ZeusTransformUtils.preCheckCast(jVar2, Context.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$6", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$ah */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ah extends com.lynx.tasm.behavior.a {
        ah(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new UIView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$7", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$ai */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ai extends com.lynx.tasm.behavior.a {
        ai(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxLottieView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$8", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$aj */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class aj extends com.lynx.tasm.behavior.a {
        aj(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxLottieView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$9", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$ak */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ak extends com.lynx.tasm.behavior.a {
        ak(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxTextAreaView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$10", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.lynx.tasm.behavior.a {
        c(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxInputView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$11", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends com.lynx.tasm.behavior.a {
        d(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new WebcastImage(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$12", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends com.lynx.tasm.behavior.a {
        e(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxBytedLottieView(jVar2, (String) null, 2, (kotlin.jvm.internal.g) null), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$13", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends com.lynx.tasm.behavior.a {
        f(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxViewPager((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$14", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends com.lynx.tasm.behavior.a {
        g(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxViewpagerItem(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$15", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends com.lynx.tasm.behavior.a {
        h(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxPullRefreshView((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$16", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends com.lynx.tasm.behavior.a {
        i(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxRefreshFooter(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$17", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends com.lynx.tasm.behavior.a {
        j(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxRefreshHeader(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$18", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k extends com.lynx.tasm.behavior.a {
        k(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxTabBarView((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$19", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l extends com.lynx.tasm.behavior.a {
        l(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxTabbarItem((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$20", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n extends com.lynx.tasm.behavior.a {
        n(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxFoldToolbar(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$21", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o extends com.lynx.tasm.behavior.a {
        o(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxFoldHeader(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$22", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p extends com.lynx.tasm.behavior.a {
        p(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxFoldView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$23", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q extends com.lynx.tasm.behavior.a {
        q(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxLiveView((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$24", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class r extends com.lynx.tasm.behavior.a {
        r(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxBytedLottieView(jVar2, (String) null, 2, (kotlin.jvm.internal.g) null), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$25", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class s extends com.lynx.tasm.behavior.a {
        s(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxViewPager((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$26", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class t extends com.lynx.tasm.behavior.a {
        t(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxViewpagerItem(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$27", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class u extends com.lynx.tasm.behavior.a {
        u(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxPullRefreshView((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$28", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class v extends com.lynx.tasm.behavior.a {
        v(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxRefreshFooter(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$29", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class w extends com.lynx.tasm.behavior.a {
        w(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxRefreshHeader(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$30", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class y extends com.lynx.tasm.behavior.a {
        y(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxTabBarView((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$31", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class z extends com.lynx.tasm.behavior.a {
        z(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxTabbarItem((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$32", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class aa extends com.lynx.tasm.behavior.a {
        aa(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxFoldToolbar(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$33", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ab extends com.lynx.tasm.behavior.a {
        ab(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxFoldHeader(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$34", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ac extends com.lynx.tasm.behavior.a {
        ac(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxFoldView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$35", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$ad */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ad extends com.lynx.tasm.behavior.a {
        ad(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxLiveView((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/LynxCompatImpl$getLynxBehaviorsList$36", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$ae */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ae extends com.lynx.tasm.behavior.a {
        ae(String str) {
            super(str);
        }

        public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(jVar2, "context");
            return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxAudioTTView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.live.lynx.a
    public void a(boolean z2) {
        LynxEnv.e().b(z2);
        LynxEnv.e().a(z2);
    }

    /* compiled from: LynxCompatImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/lynx/LynxCompatImpl$Provider;", "Lcom/bytedance/android/live/lynx/LynxFlavorServiceManager$Provider;", "Lcom/bytedance/android/live/lynx/ILynxCompat;", "()V", "provide", "SingletonHolder", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements c.a<com.bytedance.android.live.lynx.a> {

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: LynxCompatImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/lynx/LynxCompatImpl$Provider$SingletonHolder;", "", "()V", "INSTANCE", "Lcom/bytedance/android/live/lynx/LynxCompatImpl;", "getINSTANCE", "()Lcom/bytedance/android/live/lynx/LynxCompatImpl;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.b$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0010a {
            public static final C0010a a = new C0010a();
            private static final LynxCompatImpl b = new LynxCompatImpl();

            private C0010a() {
            }

            public final LynxCompatImpl a() {
                return b;
            }
        }

        @Override // com.bytedance.android.live.lynx.c.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.bytedance.android.live.lynx.a b() {
            return (com.bytedance.android.live.lynx.a) ZeusTransformUtils.preCheckCast(C0010a.a.a(), com.bytedance.android.live.lynx.a.class, "com.byted.broadcast.lite");
        }
    }
}
