package com.bytedance.android.live.lynx.open;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.lynx.element.pullrefresh.LynxPullRefreshView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.ies.xelement.input.LynxInputView;
import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.ui.image.FrescoInlineImageShadowNode;
import com.lynx.tasm.ui.image.UIFilterImage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: OpenLynxBehaviorProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider;", "", "()V", "behaviorList", "", "Lcom/lynx/tasm/behavior/Behavior;", "getBehaviorList", "()Ljava/util/List;", "behaviorList$delegate", "Lkotlin/Lazy;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.open.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenLynxBehaviorProvider {
    public static final OpenLynxBehaviorProvider a = new OpenLynxBehaviorProvider();
    private static final g b = h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));

    public final List<com.lynx.tasm.behavior.a> a() {
        return (List) ZeusTransformUtils.preCheckCast(b.a(), List.class, "com.byted.broadcast.lite");
    }

    private OpenLynxBehaviorProvider() {
    }

    /* compiled from: OpenLynxBehaviorProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/lynx/tasm/behavior/Behavior;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.open.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<List<com.lynx.tasm.behavior.a>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* compiled from: OpenLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider$behaviorList$2$list$1", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/ui/image/UIFilterImage;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0011a extends com.lynx.tasm.behavior.a {
            C0011a(String str) {
                super(str);
            }

            public /* synthetic */ LynxUI createUI(j jVar) {
                return (LynxUI) ZeusTransformUtils.preCheckCast(a((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }

            public UIFilterImage a(j jVar) {
                j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
                l.d(jVar2, "context");
                return new UIFilterImage(jVar2);
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<com.lynx.tasm.behavior.a> invoke() {
            return s.c(new com.lynx.tasm.behavior.a[]{(com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new C0011a("filter-image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new b("inline-image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new c("a"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new d("swiper"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new e("swiper-item"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new f("textarea"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new g("input"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new h("image"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite"), (com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(new i("live-open-refresh-view"), com.lynx.tasm.behavior.a.class, "com.byted.broadcast.lite")});
        }

        /* compiled from: OpenLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider$behaviorList$2$list$2", "Lcom/lynx/tasm/behavior/Behavior;", "createShadowNode", "Lcom/lynx/tasm/ui/image/FrescoInlineImageShadowNode;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.a$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends com.lynx.tasm.behavior.a {
            b(String str) {
                super(str);
            }

            public /* synthetic */ ShadowNode createShadowNode() {
                return (ShadowNode) ZeusTransformUtils.preCheckCast(a(), ShadowNode.class, "com.byted.broadcast.lite");
            }

            public FrescoInlineImageShadowNode a() {
                return new FrescoInlineImageShadowNode();
            }
        }

        /* compiled from: OpenLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider$behaviorList$2$list$3", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.a$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends com.lynx.tasm.behavior.a {
            c(String str) {
                super(str);
            }

            public LynxUI<?> createUI(j jVar) {
                final j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
                l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new UISimpleView<com.lynx.tasm.behavior.ui.view.a>(jVar2, jVar2) { // from class: com.bytedance.android.live.lynx.open.OpenLynxBehaviorProvider$behaviorList$2$list$3$createUI$1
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
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.open.OpenLynxBehaviorProvider$behaviorList$2$list$3$createUI$1.<init>(com.lynx.tasm.behavior.j, com.lynx.tasm.behavior.j):void");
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

        /* compiled from: OpenLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider$behaviorList$2$list$4", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/bytedance/ies/xelement/banner/LynxSwiperView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.a$a$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d extends com.lynx.tasm.behavior.a {
            d(String str) {
                super(str);
            }

            public /* synthetic */ LynxUI createUI(j jVar) {
                return (LynxUI) ZeusTransformUtils.preCheckCast(a((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }

            public LynxSwiperView a(j jVar) {
                j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
                l.d(jVar2, "context");
                return new LynxSwiperView((Context) ZeusTransformUtils.preCheckCast(jVar2, Context.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: OpenLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider$behaviorList$2$list$5", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/view/UIView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.a$a$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e extends com.lynx.tasm.behavior.a {
            e(String str) {
                super(str);
            }

            public /* synthetic */ LynxUI createUI(j jVar) {
                return (LynxUI) ZeusTransformUtils.preCheckCast(a((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }

            public UIView a(j jVar) {
                j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
                l.d(jVar2, "context");
                return new UIView(jVar2);
            }
        }

        /* compiled from: OpenLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider$behaviorList$2$list$6", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/bytedance/ies/xelement/input/LynxTextAreaView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.a$a$f */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class f extends com.lynx.tasm.behavior.a {
            f(String str) {
                super(str);
            }

            public /* synthetic */ LynxUI createUI(j jVar) {
                return (LynxUI) ZeusTransformUtils.preCheckCast(a((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }

            public LynxTextAreaView a(j jVar) {
                j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
                l.d(jVar2, "context");
                return new LynxTextAreaView(jVar2);
            }
        }

        /* compiled from: OpenLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider$behaviorList$2$list$7", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/bytedance/ies/xelement/input/LynxInputView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.a$a$g */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class g extends com.lynx.tasm.behavior.a {
            g(String str) {
                super(str);
            }

            public /* synthetic */ LynxUI createUI(j jVar) {
                return (LynxUI) ZeusTransformUtils.preCheckCast(a((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }

            public LynxInputView a(j jVar) {
                j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
                l.d(jVar2, "context");
                return new LynxInputView(jVar2);
            }
        }

        /* compiled from: OpenLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider$behaviorList$2$list$8", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.a$a$h */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class h extends com.lynx.tasm.behavior.a {
            h(String str) {
                super(str);
            }

            public LynxUI<?> createUI(j jVar) {
                j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
                l.d(jVar2, "context");
                return (LynxUI) ZeusTransformUtils.preCheckCast(new OpenImage(jVar2), LynxUI.class, "com.byted.broadcast.lite");
            }
        }

        /* compiled from: OpenLynxBehaviorProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxBehaviorProvider$behaviorList$2$list$9", "Lcom/lynx/tasm/behavior/Behavior;", "createUI", "Lcom/bytedance/android/live/lynx/element/pullrefresh/LynxPullRefreshView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.a$a$i */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class i extends com.lynx.tasm.behavior.a {
            i(String str) {
                super(str);
            }

            public /* synthetic */ LynxUI createUI(j jVar) {
                return (LynxUI) ZeusTransformUtils.preCheckCast(a((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite")), LynxUI.class, "com.byted.broadcast.lite");
            }

            public LynxPullRefreshView a(j jVar) {
                j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
                l.d(jVar2, "context");
                return new LynxPullRefreshView(jVar2);
            }
        }
    }
}
