package com.bytedance.android.live.lynx.ui;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.xelement.LynxBounceView;
import com.bytedance.ies.xelement.LynxImpressionView;
import com.bytedance.ies.xelement.LynxScrollView;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.ies.xelement.input.LynxInputView;
import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy;
import com.bytedance.ies.xelement.picker.LynxPickerView;
import com.bytedance.ies.xelement.text.inlineimage.LynxInlineImageShadowNode;
import com.bytedance.ies.xelement.text.inlinetext.LynxInlineTextShadowNode;
import com.bytedance.ies.xelement.text.inlinetruncation.LynxInlineTruncationShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextUI;
import com.bytedance.ies.xelement.viewpager.LynxFoldView;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.LynxViewPager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldHeader;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldToolbar;
import com.bytedance.ies.xelement.viewpager.childitem.LynxTabbarItem;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.lynx.component.svg.UISvg;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.ui.image.FrescoInlineImageShadowNode;
import com.lynx.tasm.ui.image.UIFilterImage;
import com.lynx.tasm.ui.image.UIImage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;

/* compiled from: LiveLynxBehaviorProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider;", "", "()V", "behaviorList", "", "Lcom/lynx/tasm/behavior/Behavior;", "getBehaviorList", "()Ljava/util/List;", "behaviorList$delegate", "Lkotlin/Lazy;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.ui.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveLynxBehaviorProvider {
    public static final LiveLynxBehaviorProvider a = new LiveLynxBehaviorProvider();
    private static final g b = h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));

    public final List<com.lynx.tasm.behavior.a> a() {
        return (List) ZeusTransformUtils.preCheckCast(b.a(), List.class, "com.byted.broadcast.lite");
    }

    private LiveLynxBehaviorProvider() {
    }

    /* compiled from: LiveLynxBehaviorProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/lynx/tasm/behavior/Behavior;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.ui.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<List<com.lynx.tasm.behavior.a>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$1", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0012a extends com.lynx.tasm.behavior.a {
            C0012a(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new UIFilterImage(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<com.lynx.tasm.behavior.a> invoke() {
            List<com.lynx.tasm.behavior.a> a2;
            List<com.lynx.tasm.behavior.a> c2 = kotlin.collections.s.c(new com.lynx.tasm.behavior.a[]{(com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new C0012a("filter-image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new l("inline-image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new w("a"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ab("swiper"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ac("swiper-item"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ad("lottie"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ae("x-lottie"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new af("lottie-view"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new ag("textarea"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new b("input"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new c("webcast-image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new d("x-text"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new e("image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new f("x-overlay"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new g("x-inline-truncation"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new h("x-inline-text"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new i("x-scroll-view"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new j("x-bounce-view"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new k("x-impression-view"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new m("x-picker"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new n("x-input"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new o("x-inline-image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new p("x-inline-truncation"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new q("x-swiper"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new r("x-foldview-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new s("x-foldview-toolbar-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new t("x-foldview-header-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new u("x-viewpager-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new v("x-viewpager-item-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new x("x-tabbar-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new y("x-tabbar-item-pro"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new z("svg"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new aa("x-video"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite")});
            com.bytedance.android.live.lynx.a aVar = (com.bytedance.android.live.lynx.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.lynx.c.a(com.bytedance.android.live.lynx.a.class), com.bytedance.android.live.lynx.a.class, "com.byted.broadcast.lite");
            if (aVar != null && (a2 = aVar.a()) != null) {
                c2.addAll((Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, "com.byted.broadcast.lite"));
            }
            return c2;
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$2", "Lcom/lynx/tasm/behavior/Behavior;", "createShadowNode", "Lcom/lynx/tasm/behavior/shadow/ShadowNode;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$l */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class l extends com.lynx.tasm.behavior.a {
            l(String str) {
                super(str);
            }

            public ShadowNode createShadowNode() {
                return (ShadowNode) ZeusTransformUtils.preCheckCast(new FrescoInlineImageShadowNode(), ShadowNode.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$3", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$w */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class w extends com.lynx.tasm.behavior.a {
            w(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                final com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new UISimpleView<com.lynx.tasm.behavior.ui.view.a>(jVar2, jVar2) { // from class: com.bytedance.android.live.lynx.ui.LiveLynxBehaviorProvider$behaviorList$2$list$3$createUI$1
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
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.ui.LiveLynxBehaviorProvider$behaviorList$2$list$3$createUI$1.<init>(com.lynx.tasm.behavior.j, com.lynx.tasm.behavior.j):void");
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

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$4", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$ab */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class ab extends com.lynx.tasm.behavior.a {
            ab(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxSwiperView((Context) ZeusTransformUtils.preCheckCast(jVar2, Context.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$5", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$ac */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class ac extends com.lynx.tasm.behavior.a {
            ac(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new UIView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$6", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$ad */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class ad extends com.lynx.tasm.behavior.a {
            ad(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxLottieView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$7", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$ae */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class ae extends com.lynx.tasm.behavior.a {
            ae(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxLottieView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$8", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$af */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class af extends com.lynx.tasm.behavior.a {
            af(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxBytedLottieView(jVar2, (String) null, 2, (kotlin.jvm.internal.g) null), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$9", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$ag */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class ag extends com.lynx.tasm.behavior.a {
            ag(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxTextAreaView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$10", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends com.lynx.tasm.behavior.a {
            b(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxInputView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$11", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends com.lynx.tasm.behavior.a {
            c(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new WebcastImage(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$12", "Lcom/lynx/tasm/behavior/Behavior;", "createShadowNode", "Lcom/lynx/tasm/behavior/shadow/ShadowNode;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d extends com.lynx.tasm.behavior.a {
            d(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxTextUI(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }

            public ShadowNode createShadowNode() {
                return (ShadowNode) ZeusTransformUtils.preCheckCast(new LynxTextShadowNode(), ShadowNode.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$13", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e extends com.lynx.tasm.behavior.a {
            e(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new UIImage(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$14", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$f */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class f extends com.lynx.tasm.behavior.a {
            f(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxOverlayViewProxy(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$15", "Lcom/lynx/tasm/behavior/Behavior;", "createShadowNode", "Lcom/lynx/tasm/behavior/shadow/ShadowNode;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$g */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class g extends com.lynx.tasm.behavior.a {
            g(String str) {
                super(str);
            }

            public ShadowNode createShadowNode() {
                return (ShadowNode) ZeusTransformUtils.preCheckCast(new LynxInlineTruncationShadowNode(), ShadowNode.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$16", "Lcom/lynx/tasm/behavior/Behavior;", "createShadowNode", "Lcom/lynx/tasm/behavior/shadow/ShadowNode;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$h */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class h extends com.lynx.tasm.behavior.a {
            h(String str) {
                super(str);
            }

            public ShadowNode createShadowNode() {
                return (ShadowNode) ZeusTransformUtils.preCheckCast(new LynxInlineTextShadowNode(), ShadowNode.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$17", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$i */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class i extends com.lynx.tasm.behavior.a {
            i(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxScrollView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$18", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$j */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class j extends com.lynx.tasm.behavior.a {
            j(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxBounceView((Context) ZeusTransformUtils.preCheckCast(jVar2, Context.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$19", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$k */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class k extends com.lynx.tasm.behavior.a {
            k(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxImpressionView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$20", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$m */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class m extends com.lynx.tasm.behavior.a {

            /* compiled from: LiveLynxBehaviorProvider.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$20$createUI$1", "Lcom/bytedance/ies/xelement/localize/LocalizeAdapter;", "localize", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.live.lynx.ui.a$a$m$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C0013a implements com.bytedance.ies.xelement.b.a {
                C0013a() {
                }

                public Map<String, String> a() {
                    return ak.a(new kotlin.n[]{kotlin.t.a("confirm", "确认"), kotlin.t.a("cancel", "取消")});
                }
            }

            m(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxPickerView(jVar2, (com.bytedance.ies.xelement.b.a) ZeusTransformUtils.preCheckCast(new C0013a(), com.bytedance.ies.xelement.b.a.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$21", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$n */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class n extends com.lynx.tasm.behavior.a {
            n(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxInputView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$22", "Lcom/lynx/tasm/behavior/Behavior;", "createShadowNode", "Lcom/lynx/tasm/behavior/shadow/ShadowNode;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$o */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class o extends com.lynx.tasm.behavior.a {
            o(String str) {
                super(str);
            }

            public ShadowNode createShadowNode() {
                return (ShadowNode) ZeusTransformUtils.preCheckCast(new LynxInlineImageShadowNode(), ShadowNode.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$23", "Lcom/lynx/tasm/behavior/Behavior;", "createShadowNode", "Lcom/lynx/tasm/behavior/shadow/ShadowNode;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$p */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class p extends com.lynx.tasm.behavior.a {
            p(String str) {
                super(str);
            }

            public ShadowNode createShadowNode() {
                return (ShadowNode) ZeusTransformUtils.preCheckCast(new LynxInlineTruncationShadowNode(), ShadowNode.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$24", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$q */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class q extends com.lynx.tasm.behavior.a {
            q(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxSwiperView((Context) ZeusTransformUtils.preCheckCast(jVar2, Context.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$25", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$r */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class r extends com.lynx.tasm.behavior.a {
            r(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxFoldView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$26", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$s */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class s extends com.lynx.tasm.behavior.a {
            s(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxFoldToolbar(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$27", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$t */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class t extends com.lynx.tasm.behavior.a {
            t(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxFoldHeader(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$28", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$u */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class u extends com.lynx.tasm.behavior.a {
            u(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxViewPager(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$29", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$v */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class v extends com.lynx.tasm.behavior.a {
            v(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxViewpagerItem(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$30", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$x */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class x extends com.lynx.tasm.behavior.a {
            x(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxTabBarView(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$31", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$y */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class y extends com.lynx.tasm.behavior.a {
            y(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxTabbarItem(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$32", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$z */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class z extends com.lynx.tasm.behavior.a {
            z(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new UISvg(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: LiveLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LiveLynxBehaviorProvider$behaviorList$2$list$33", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.ui.a$a$aa */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class aa extends com.lynx.tasm.behavior.a {
            aa(String str) {
                super(str);
            }

            public LynxUI<?> createUI(com.lynx.tasm.behavior.j jVar) {
                return (LynxUI) ZeusTransformUtils.preCheckCast(new LynxVideoManagerLite((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }
        }
    }
}
