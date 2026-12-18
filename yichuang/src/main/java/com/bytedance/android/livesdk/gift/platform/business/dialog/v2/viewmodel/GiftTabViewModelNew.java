package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.StateMachine;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: GiftTabViewModelNew.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftTabViewModelNew;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/AbsGiftViewModelNew;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroid/arch/lifecycle/LifecycleOwner;)V", "tabStateMachine", "Lcom/bytedance/android/livesdk/utils/StateMachine;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "getCurrentTab", "", "getOrderRuleByTab", "pageType", "onAction", "", "event", "postState", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftTabViewModelNew extends AbsGiftViewModelNew {
    public static final a a = new a(null);
    private final bm<GiftStateMachineConfig.h, GiftStateMachineConfig.b, GiftStateMachineConfig.f> b;

    /* compiled from: GiftTabViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.q$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<bm.e<? extends GiftStateMachineConfig.h, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f>, ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.e) ZeusTransformUtils.preCheckCast(obj, bm.e.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.e<? extends GiftStateMachineConfig.h, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f> eVar) {
            l.d(eVar, "it");
            if (!ZeusTransformUtils.instanceOf(eVar, bm.e.b.class)) {
                eVar = null;
            }
            bm.e.b bVar = (bm.e.b) ZeusTransformUtils.preCheckCast(eVar, bm.e.b.class, "com.byted.broadcast.lite");
            if (bVar == null || !l.a((GiftStateMachineConfig.f) ZeusTransformUtils.preCheckCast(bVar.d(), GiftStateMachineConfig.f.class, "com.byted.broadcast.lite"), GiftStateMachineConfig.f.b_.a)) {
                return;
            }
            GiftTabViewModelNew.this.d();
        }
    }

    /* compiled from: GiftTabViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftTabViewModelNew$Companion;", "", "()V", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.q$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftTabViewModelNew(androidx.lifecycle.LifecycleOwner r4) {
        /*
            r3 = this;
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            androidx.lifecycle.LifecycleOwner r4 = (androidx.lifecycle.LifecycleOwner) r4
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o r4 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.a
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.q$b r0 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.q$b
            r0.<init>()
            java.lang.Class<kotlin.jvm.functions.Function1> r2 = kotlin.jvm.functions.Function1.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            com.bytedance.android.livesdk.utils.StateMachine r4 = r4.c(r0)
            r3.b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftTabViewModelNew.<init>(androidx.lifecycle.LifecycleOwner):void");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftViewModelNew
    public void a(GiftStateMachineConfig.b bVar) {
        l.d(bVar, "event");
        this.b.a(bVar);
    }

    public void d() {
        a().setValue(this.b.a());
    }

    public final int e() {
        if (!ZeusTransformUtils.instanceOf(this.b.a(), GiftStateMachineConfig.h.a.class)) {
            return 1;
        }
        Object a2 = this.b.a();
        if (a2 != null) {
            return ((GiftStateMachineConfig.h.a) ZeusTransformUtils.preCheckCast(a2, GiftStateMachineConfig.h.a.class, "com.byted.broadcast.lite")).getA();
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.TabState.Tab");
    }

    public final int a(int i) {
        if (!ZeusTransformUtils.instanceOf(this.b.a(), GiftStateMachineConfig.h.a.class)) {
            return 0;
        }
        Object a2 = this.b.a();
        if (a2 != null) {
            return ((GiftStateMachineConfig.h.a) ZeusTransformUtils.preCheckCast(a2, GiftStateMachineConfig.h.a.class, "com.byted.broadcast.lite")).a(i);
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.TabState.Tab");
    }
}
