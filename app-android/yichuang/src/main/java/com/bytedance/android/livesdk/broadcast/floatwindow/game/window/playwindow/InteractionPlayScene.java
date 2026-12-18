package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.ViewPagerTabBindUtil;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayOpenResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayTabData;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.PlayInfoAnchorData;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.LiveOuterTabLayout;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.u;

/* compiled from: InteractionPlayScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002./B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010 \u001a\u00020\u0015H\u0002J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\"\u0010'\u001a\u00020\u00152\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020)H\u0002J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\"H\u0016R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001d\u0010\u001e¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayScene;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/Scene;", "context", "Landroid/content/Context;", "tabDataList", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/InteractionPlayTabData;", "(Landroid/content/Context;Ljava/util/List;)V", "bottomBtn", "Landroid/widget/TextView;", "getBottomBtn", "()Landroid/widget/TextView;", "bottomBtn$delegate", "Lkotlin/Lazy;", "isRequesting", "", "openedPlayInfoIndex", "Lkotlin/Pair;", "", "pendingCheckedListener", "Lkotlin/Function1;", "", "tabLayout", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout;", "getTabLayout", "()Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout;", "tabLayout$delegate", "viewPager", "Lcom/bytedance/android/livesdk/widget/viewpager2/widget/LiveOuterViewPager2;", "getViewPager", "()Lcom/bytedance/android/livesdk/widget/viewpager2/widget/LiveOuterViewPager2;", "viewPager$delegate", "onConfirm", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onRequestFailed", "errMsg", "", "currentItem", "playInfoId", "onViewCreated", "view", "Companion", "InteractionPlayPagerAdapter", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractionPlayScene extends Scene {
    public static final a a = new a(null);
    private final kotlin.g b;
    private final kotlin.g c;
    private final kotlin.g d;
    private final Function1<Boolean, ab> e;
    private n<Integer, Integer> f;
    private boolean g;
    private final List<InteractionPlayTabData> h;

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView b() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.b.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final LiveOuterTabLayout e() {
        return (LiveOuterTabLayout) ZeusTransformUtils.preCheckCast(this.c.a(), LiveOuterTabLayout.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveOuterViewPager2 j() {
        return (LiveOuterViewPager2) ZeusTransformUtils.preCheckCast(this.d.a(), LiveOuterViewPager2.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/InteractionPlayOpenResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function1<InteractionPlayOpenResp, ab> {
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ PlayInfoAnchorData d;
        final /* synthetic */ InteractionPlayTabData e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, String str, PlayInfoAnchorData playInfoAnchorData, InteractionPlayTabData interactionPlayTabData) {
            super(1);
            this.b = i;
            this.c = str;
            this.d = playInfoAnchorData;
            this.e = interactionPlayTabData;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((InteractionPlayOpenResp) ZeusTransformUtils.preCheckCast(obj, InteractionPlayOpenResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(InteractionPlayOpenResp interactionPlayOpenResp) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(interactionPlayOpenResp != null ? interactionPlayOpenResp.getPlayId() : null, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("openInteractionPlay failed resp is null message:");
                sb.append(interactionPlayOpenResp != null ? interactionPlayOpenResp.getA() : null);
                sb.append(", prompts:");
                sb.append(interactionPlayOpenResp != null ? interactionPlayOpenResp.getB() : null);
                com.bytedance.android.live.core.b_.a.e("InteractionPlayScene", sb.toString());
                InteractionPlayScene.this.a(interactionPlayOpenResp != null ? interactionPlayOpenResp.getB() : null, this.b, this.c);
                return;
            }
            FloatWindowEvents.a.a(this.b, this.c, true);
            if (((Number) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.f.a(), Number.class, "com.byted.broadcast.lite")).intValue() >= 0) {
                ((PlayInfoAnchorData) ZeusTransformUtils.preCheckCast(((InteractionPlayTabData) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.h.get(((Number) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.f.a(), Number.class, "com.byted.broadcast.lite")).intValue()), InteractionPlayTabData.class, "com.byted.broadcast.lite")).d().get(((Number) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.f.b(), Number.class, "com.byted.broadcast.lite")).intValue()), PlayInfoAnchorData.class, "com.byted.broadcast.lite")).a(false);
                au.b("玩法已切换");
                LiveOuterRecyclerView.a adapter = InteractionPlayScene.this.j().getAdapter();
                if (adapter != null) {
                    adapter.c(((Number) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.f.a(), Number.class, "com.byted.broadcast.lite")).intValue());
                }
            } else {
                au.b("已进入玩法");
            }
            this.d.a(true);
            InteractionPlayScene.this.f = new n(Integer.valueOf(this.b), Integer.valueOf(this.e.getA()));
            this.e.a(-1);
            LiveOuterRecyclerView.a adapter2 = InteractionPlayScene.this.j().getAdapter();
            if (adapter2 != null) {
                adapter2.c(this.b);
            }
            InteractionPlayScene.this.e.invoke(false);
            InteractionPlayScene.this.g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends m implements Function2<Integer, String, ab> {
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, String str) {
            super(2);
            this.b = i;
            this.c = str;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            InteractionPlayScene.this.a(str, this.b, this.c);
            com.bytedance.android.live.core.b_.a.e("InteractionPlayScene", "openInteractionPlay error errorCode: " + i + ", errMsg: " + str);
            InteractionPlayScene.this.g = false;
        }
    }

    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function1<Integer, ab> {
        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public final void a(int i) {
            FloatWindowEvents.a.c(i);
            InteractionPlayScene.this.e.invoke(Boolean.valueOf(((InteractionPlayTabData) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.h.get(i), InteractionPlayTabData.class, "com.byted.broadcast.lite")).getA() >= 0));
        }
    }

    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "checked", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends m implements Function1<Boolean, ab> {
        final /* synthetic */ InteractionPlayScene a;
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(InteractionPlayScene interactionPlayScene, Context context) {
            super(1);
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = interactionPlayScene;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return ab.a;
        }

        public final void a(boolean z) {
            if (z) {
                this.a.b().setTextColor(ContextCompat.getColor(this.b, ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
            } else {
                this.a.b().setTextColor(ContextCompat.getColor(this.b, ZeusTransformUtils.mapRes(R.color.ttlive_std_text_white_5, "color", "ttlive_std_text_white_5")));
            }
        }
    }

    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayScene$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InteractionPlayScene(android.content.Context r3, java.util.List<com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayTabData> r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            java.util.List r4 = (java.util.List) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "tabDataList"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.h = r4
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$c r4 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$c
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.b = r4
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$i r4 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$i
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.c = r4
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$j r4 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$j
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.d = r4
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$h r4 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$h
            r4.<init>(r2, r3)
            java.lang.Class<kotlin.jvm.functions.Function1> r3 = kotlin.jvm.functions.Function1.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.e = r3
            kotlin.n r3 = new kotlin.n
            r4 = -1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.<init>(r4, r4)
            r2.f = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.InteractionPlayScene.<init>(android.content.Context, java.util.List):void");
    }

    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<TextView> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.a(ZeusTransformUtils.mapRes(R.id.bottom_btn, "id", "bottom_btn")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends m implements Function0<LiveOuterTabLayout> {
        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveOuterTabLayout invoke() {
            return (LiveOuterTabLayout) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.a(ZeusTransformUtils.mapRes(R.id.tab_layout, "id", "tab_layout")), LiveOuterTabLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/widget/viewpager2/widget/LiveOuterViewPager2;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j extends m implements Function0<LiveOuterViewPager2> {
        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveOuterViewPager2 invoke() {
            return (LiveOuterViewPager2) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.a(ZeusTransformUtils.mapRes(R.id.view_pager, "id", "view_pager")), LiveOuterViewPager2.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "container");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_layout_interaction_play_scene, "layout", "ttlive_layout_interaction_play_scene"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…_scene, container, false)");
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void a(View view) {
        l.d(view, "view");
        int i2 = 0;
        for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite")) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                s.b();
            }
            InteractionPlayTabData interactionPlayTabData = (InteractionPlayTabData) ZeusTransformUtils.preCheckCast(obj, InteractionPlayTabData.class, "com.byted.broadcast.lite");
            LiveOuterTabLayout.f a2 = e().a();
            l.b(a2, "it");
            a2.a((CharSequence) ZeusTransformUtils.preCheckCast(interactionPlayTabData.getTabName(), CharSequence.class, "com.byted.broadcast.lite"));
            LiveOuterTabLayout.h hVar = a2.b;
            l.b(hVar, "it.view");
            hVar.setGravity(48);
            if (i2 == 0) {
                e().a(a2, true);
            } else {
                e().a(a2);
                LiveOuterTabLayout.h hVar2 = a2.b;
                l.b(hVar2, "it.view");
                ViewGroup.LayoutParams layoutParams = hVar2.getLayoutParams();
                if (layoutParams == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).leftMargin = ay.b(36);
            }
            int i4 = 0;
            for (Object obj2 : (Iterable) ZeusTransformUtils.preCheckCast(interactionPlayTabData.d(), Iterable.class, "com.byted.broadcast.lite")) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    s.b();
                }
                PlayInfoAnchorData playInfoAnchorData = (PlayInfoAnchorData) ZeusTransformUtils.preCheckCast(obj2, PlayInfoAnchorData.class, "com.byted.broadcast.lite");
                if (playInfoAnchorData.getIsOpen()) {
                    if (((Number) ZeusTransformUtils.preCheckCast(this.f.a(), Number.class, "com.byted.broadcast.lite")).intValue() < 0) {
                        this.f = new n<>(Integer.valueOf(i2), Integer.valueOf(i4));
                    } else {
                        playInfoAnchorData.a(false);
                    }
                }
                i4 = i5;
            }
            i2 = i3;
        }
        j().setAdapter((LiveOuterRecyclerView.a) ZeusTransformUtils.preCheckCast(new b(), LiveOuterRecyclerView.a.class, "com.byted.broadcast.lite"));
        j().setOffscreenPageLimit(1);
        new ViewPagerTabBindUtil(j(), e(), (Function1) ZeusTransformUtils.preCheckCast(new f(), Function1.class, "com.byted.broadcast.lite")).a();
        b().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InteractionPlayScene.this.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        if (this.g) {
            return;
        }
        int currentItem = j().getCurrentItem();
        InteractionPlayTabData interactionPlayTabData = (InteractionPlayTabData) ZeusTransformUtils.preCheckCast(this.h.get(currentItem), InteractionPlayTabData.class, "com.byted.broadcast.lite");
        PlayInfoAnchorData b2 = interactionPlayTabData.b();
        String playInfoId = b2 != null ? b2.getPlayInfoId() : null;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(playInfoId, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        this.g = true;
        GamePlayDataSource.a.d(playInfoId, (Function1) ZeusTransformUtils.preCheckCast(new d(currentItem, playInfoId, b2, interactionPlayTabData), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new e(currentItem, playInfoId), Function2.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i2, String str2) {
        FloatWindowEvents.a.a(i2, str2, false);
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            str = "玩法开启失败";
        }
        au.b(str);
    }

    /* compiled from: InteractionPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u001e\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayScene$InteractionPlayPagerAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/SimpleViewHolder;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView;", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayScene;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private final class b extends LiveOuterRecyclerView.a<com.bytedance.android.livesdk.widget.recyclerview.s<InteractionPlayListView>> {
        public b() {
        }

        public /* synthetic */ void a(LiveOuterRecyclerView.v vVar, int i) {
            a((com.bytedance.android.livesdk.widget.recyclerview.s<InteractionPlayListView>) ZeusTransformUtils.preCheckCast(vVar, com.bytedance.android.livesdk.widget.recyclerview.s.class, "com.byted.broadcast.lite"), i);
        }

        public /* synthetic */ LiveOuterRecyclerView.v b(ViewGroup viewGroup, int i) {
            return (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(a(viewGroup, i), LiveOuterRecyclerView.v.class, "com.byted.broadcast.lite");
        }

        public com.bytedance.android.livesdk.widget.recyclerview.s<InteractionPlayListView> a(ViewGroup viewGroup, int i) {
            l.d(viewGroup, "parent");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "parent.context");
            InteractionPlayListView interactionPlayListView = new InteractionPlayListView(context, InteractionPlayScene.this.e);
            interactionPlayListView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LiveOuterRecyclerView.h(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            return new com.bytedance.android.livesdk.widget.recyclerview.s<>((View) ZeusTransformUtils.preCheckCast(interactionPlayListView, View.class, "com.byted.broadcast.lite"));
        }

        public int b() {
            return InteractionPlayScene.this.h.size();
        }

        public void a(com.bytedance.android.livesdk.widget.recyclerview.s<InteractionPlayListView> sVar, int i) {
            l.d(sVar, "holder");
            InteractionPlayTabData interactionPlayTabData = (InteractionPlayTabData) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.h.get(i), InteractionPlayTabData.class, "com.byted.broadcast.lite");
            ((InteractionPlayListView) ZeusTransformUtils.preCheckCast(sVar.A(), InteractionPlayListView.class, "com.byted.broadcast.lite")).a(i, ((Number) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.f.a(), Number.class, "com.byted.broadcast.lite")).intValue() == i ? (PlayInfoAnchorData) ZeusTransformUtils.preCheckCast(interactionPlayTabData.d().get(((Number) ZeusTransformUtils.preCheckCast(InteractionPlayScene.this.f.b(), Number.class, "com.byted.broadcast.lite")).intValue()), PlayInfoAnchorData.class, "com.byted.broadcast.lite") : null, interactionPlayTabData);
        }
    }
}
