package com.bytedance.android.livesdk.gift.platform.business.tray;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.StateMachine;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: GiftTrayIdleStateMachine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\u0015\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0011R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine;", "", "widget", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget;", "(Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget;)V", "stateMachine", "Lcom/bytedance/android/livesdk/utils/StateMachine;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "getWidget", "()Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget;", "letGiftTrayBusy", "", "letGiftTrayIdle", "transition", "event", "transition$livegift_impl_release", "Config", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftTrayIdleStateMachine {
    public static final a a = new a(null);
    private final bm<a.c, a.AbstractC0137a, a.b> b;
    private final GiftTrayWidget c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftTrayIdleStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends m implements Function1<bm.c<a.c, a.AbstractC0137a, a.b>, ab> {
        b() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftTrayIdleStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State$IDLE;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$b$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<bm.c<a.c, a.AbstractC0137a, a.b>.a<a.c.b>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftTrayIdleStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State$IDLE;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event$OnBusy;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$b$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01421 extends m implements Function2<a.c.b, a.AbstractC0137a.C0138a, bm.b.a.a<? extends a.c, ? extends a.b>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01421(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.c.b) ZeusTransformUtils.preCheckCast(obj, a.c.b.class, "com.byted.broadcast.lite"), (a.AbstractC0137a.C0138a) ZeusTransformUtils.preCheckCast(obj2, a.AbstractC0137a.C0138a.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a.c, a.b> a(a.c.b bVar, a.AbstractC0137a.C0138a c0138a) {
                    l.d(bVar, "$receiver");
                    l.d(c0138a, "it");
                    return this.a.a(bVar, a.c.C0141a.a, a.b.C0139a.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<a.c, a.AbstractC0137a, a.b>.a<a.c.b> aVar) {
                l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(a.AbstractC0137a.C0138a.class), (Function2) ZeusTransformUtils.preCheckCast(new C01421(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftTrayIdleStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State$BUSY;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$b$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass2 extends m implements Function1<bm.c<a.c, a.AbstractC0137a, a.b>.a<a.c.C0141a>, ab> {
            public static final AnonymousClass2 a = new AnonymousClass2();

            AnonymousClass2() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftTrayIdleStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State$BUSY;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event$OnIdle;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$b$2$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<a.c.C0141a, a.AbstractC0137a.b, bm.b.a.a<? extends a.c, ? extends a.b>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.c.C0141a) ZeusTransformUtils.preCheckCast(obj, a.c.C0141a.class, "com.byted.broadcast.lite"), (a.AbstractC0137a.b) ZeusTransformUtils.preCheckCast(obj2, a.AbstractC0137a.b.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a.c, a.b> a(a.c.C0141a c0141a, a.AbstractC0137a.b bVar) {
                    l.d(c0141a, "$receiver");
                    l.d(bVar, "it");
                    return this.a.a(c0141a, a.c.b.a, a.b.C0140b.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<a.c, a.AbstractC0137a, a.b>.a<a.c.C0141a> aVar) {
                l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(a.AbstractC0137a.b.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftTrayIdleStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$b$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass3 extends m implements Function1<bm.e<? extends a.c, ? extends a.AbstractC0137a, ? extends a.b>, ab> {
            AnonymousClass3() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.e) ZeusTransformUtils.preCheckCast(obj, bm.e.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.e<? extends a.c, ? extends a.AbstractC0137a, ? extends a.b> eVar) {
                l.d(eVar, "it");
                if (!ZeusTransformUtils.instanceOf(eVar, bm.e.b.class)) {
                    eVar = null;
                }
                bm.e.b bVar = (bm.e.b) ZeusTransformUtils.preCheckCast(eVar, bm.e.b.class, "com.byted.broadcast.lite");
                if (bVar != null) {
                    a.b bVar2 = (a.b) ZeusTransformUtils.preCheckCast(bVar.d(), a.b.class, "com.byted.broadcast.lite");
                    if (l.a(bVar2, a.b.C0139a.a)) {
                        GiftTrayIdleStateMachine.this.b();
                    } else if (l.a(bVar2, a.b.C0140b.a)) {
                        GiftTrayIdleStateMachine.this.a();
                    }
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.c) ZeusTransformUtils.preCheckCast(obj, bm.c.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.c<a.c, a.AbstractC0137a, a.b> cVar) {
            l.d(cVar, "$receiver");
            cVar.a(a.c.b.a);
            cVar.a(bm.d.a_.a(a.c.b.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a_.a(a.c.C0141a.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass2.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass3(), Function1.class, "com.byted.broadcast.lite"));
        }
    }

    public GiftTrayIdleStateMachine(GiftTrayWidget giftTrayWidget) {
        l.d(giftTrayWidget, "widget");
        this.c = giftTrayWidget;
        this.b = bm.a.a((Function1) ZeusTransformUtils.preCheckCast(new b(), Function1.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        this.c.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.c.c();
    }

    public final void a(a.AbstractC0137a abstractC0137a) {
        l.d(abstractC0137a, "event");
        this.b.a(abstractC0137a);
    }

    /* compiled from: GiftTrayIdleStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config;", "", "()V", "Event", "SideEffect", "State", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        /* compiled from: GiftTrayIdleStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "", "()V", "BUSY", "IDLE", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State$IDLE;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State$BUSY;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static abstract class c {

            /* compiled from: GiftTrayIdleStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State$IDLE;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a$c$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class b extends c {
                public static final b a = new b();

                private b() {
                    super(null);
                }
            }

            private c() {
            }

            public /* synthetic */ c(g gVar) {
                this();
            }

            /* compiled from: GiftTrayIdleStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State$BUSY;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$State;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a$c$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C0141a extends c {
                public static final C0141a a = new C0141a();

                private C0141a() {
                    super(null);
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* compiled from: GiftTrayIdleStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event;", "", "()V", "OnBusy", "OnIdle", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event$OnIdle;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event$OnBusy;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static abstract class AbstractC0137a {

            /* compiled from: GiftTrayIdleStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event$OnIdle;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a$a$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class b extends AbstractC0137a {
                public static final b a = new b();

                private b() {
                    super(null);
                }
            }

            private AbstractC0137a() {
            }

            public /* synthetic */ AbstractC0137a(g gVar) {
                this();
            }

            /* compiled from: GiftTrayIdleStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event$OnBusy;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$Event;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C0138a extends AbstractC0137a {
                public static final C0138a a = new C0138a();

                private C0138a() {
                    super(null);
                }
            }
        }

        /* compiled from: GiftTrayIdleStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "", "()V", "ToBusyState", "ToIdleState", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect$ToIdleState;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect$ToBusyState;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static abstract class b {

            /* compiled from: GiftTrayIdleStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect$ToIdleState;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a$b$b, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C0140b extends b {
                public static final C0140b a = new C0140b();

                private C0140b() {
                    super(null);
                }
            }

            private b() {
            }

            public /* synthetic */ b(g gVar) {
                this();
            }

            /* compiled from: GiftTrayIdleStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect$ToBusyState;", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine$Config$SideEffect;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.c$a$b$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C0139a extends b {
                public static final C0139a a = new C0139a();

                private C0139a() {
                    super(null);
                }
            }
        }
    }
}
