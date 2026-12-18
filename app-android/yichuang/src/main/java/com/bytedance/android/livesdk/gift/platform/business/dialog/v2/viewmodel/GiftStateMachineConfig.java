package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.StateMachine;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.aa;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: GiftStateMachineConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\b\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001dB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b2$\u0010\f\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0004\u0012\u00020\u000f0\rJ>\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b2$\u0010\f\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0004\u0012\u00020\u000f0\rJ>\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b2$\u0010\f\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0004\u0012\u00020\u000f0\rJ>\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b2$\u0010\f\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0004\u0012\u00020\u000f0\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig;", "", "()V", "ASCENDING_ORDER", "", "DEFAULT_ORDER", "DESCENDING_ORDER", "createDialogStateMachine", "Lcom/bytedance/android/livesdk/utils/StateMachine;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "listener", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "", "createGiftExtraMachine", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "createListStateMachine", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "createTabStateMachine", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState;", "DialogState", "Event", "GiftExtraState", "GiftListData", "ListState", "SideEffect", "State", "TabState", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftStateMachineConfig {
    public static final GiftStateMachineConfig a = new GiftStateMachineConfig();

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface g {
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends m implements Function1<bm.c<a, b, f>, ab> {
        final /* synthetic */ Function1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Function1 function1) {
            super(1);
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$Dismiss;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<bm.c<a, b, f>.a<a.c>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$Dismiss;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$OpenDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01201 extends m implements Function2<a.c, b.h, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01201(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.c) ZeusTransformUtils.preCheckCast(obj, a.c.class, "com.byted.broadcast.lite"), (b.h) ZeusTransformUtils.preCheckCast(obj2, b.h.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.c cVar, b.h hVar) {
                    kotlin.jvm.internal.l.d(cVar, "$receiver");
                    kotlin.jvm.internal.l.d(hVar, "it");
                    return this.a.a(cVar, new a.g(), glide.b_.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<a, b, f>.a<a.c> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.h.class), (Function2) ZeusTransformUtils.preCheckCast(new C01201(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$IdleOpen;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass2 extends m implements Function1<bm.c<a, b, f>.a<a.g>, ab> {
            public static final AnonymousClass2 a = new AnonymousClass2();

            AnonymousClass2() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$IdleOpen;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$HideDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$2$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<a.g, b.d, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.g) ZeusTransformUtils.preCheckCast(obj, a.g.class, "com.byted.broadcast.lite"), (b.d) ZeusTransformUtils.preCheckCast(obj2, b.d.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.g gVar, b.d dVar) {
                    kotlin.jvm.internal.l.d(gVar, "$receiver");
                    kotlin.jvm.internal.l.d(dVar, "it");
                    return this.a.a(gVar, new a.c(), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$IdleOpen;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SelectGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$2$2, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01212 extends m implements Function2<a.g, b.l, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01212(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.g) ZeusTransformUtils.preCheckCast(obj, a.g.class, "com.byted.broadcast.lite"), (b.l) ZeusTransformUtils.preCheckCast(obj2, b.l.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.g gVar, b.l lVar) {
                    kotlin.jvm.internal.l.d(gVar, "$receiver");
                    kotlin.jvm.internal.l.d(lVar, "it");
                    lVar.a().a(lVar.getB());
                    return this.a.a(gVar, new a.d(lVar.a(), lVar.getC()), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$IdleOpen;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$TriggerGroup;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$2$3, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass3 extends m implements Function2<a.g, b.u, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.g) ZeusTransformUtils.preCheckCast(obj, a.g.class, "com.byted.broadcast.lite"), (b.u) ZeusTransformUtils.preCheckCast(obj2, b.u.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.g gVar, b.u uVar) {
                    kotlin.jvm.internal.l.d(gVar, "$receiver");
                    kotlin.jvm.internal.l.d(uVar, "it");
                    uVar.a().a(b.a.NORMAL_SELECTED);
                    return this.a.a(gVar, new a.f(uVar.a()), glide.b_.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<a, b, f>.a<a.g> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.d.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.l.class), (Function2) ZeusTransformUtils.preCheckCast(new C01212(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.u.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass3(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GiftSelected;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass3 extends m implements Function1<bm.c<a, b, f>.a<a.d>, ab> {
            public static final AnonymousClass3 a = new AnonymousClass3();

            AnonymousClass3() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GiftSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$HideDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$3$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<a.d, b.d, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.d) ZeusTransformUtils.preCheckCast(obj, a.d.class, "com.byted.broadcast.lite"), (b.d) ZeusTransformUtils.preCheckCast(obj2, b.d.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.d dVar, b.d dVar2) {
                    kotlin.jvm.internal.l.d(dVar, "$receiver");
                    kotlin.jvm.internal.l.d(dVar2, "it");
                    return this.a.a(dVar, new a.c(), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GiftSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ResetDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$3$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function2<a.d, b.k, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.d) ZeusTransformUtils.preCheckCast(obj, a.d.class, "com.byted.broadcast.lite"), (b.k) ZeusTransformUtils.preCheckCast(obj2, b.k.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.d dVar, b.k kVar) {
                    kotlin.jvm.internal.l.d(dVar, "$receiver");
                    kotlin.jvm.internal.l.d(kVar, "it");
                    return this.a.a(dVar, new a.g(), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GiftSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SelectGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$3$3, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01223 extends m implements Function2<a.d, b.l, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01223(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.d) ZeusTransformUtils.preCheckCast(obj, a.d.class, "com.byted.broadcast.lite"), (b.l) ZeusTransformUtils.preCheckCast(obj2, b.l.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.d dVar, b.l lVar) {
                    kotlin.jvm.internal.l.d(dVar, "$receiver");
                    kotlin.jvm.internal.l.d(lVar, "it");
                    kotlin.jvm.internal.g gVar = null;
                    if (lVar.a().s() == dVar.e().s()) {
                        return bm.c.a.a(this.a, dVar, (Object) null, 1, (Object) null);
                    }
                    lVar.a().a(lVar.getB());
                    return this.a.a(dVar, new a.d(lVar.a(), false, 2, gVar), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GiftSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$TriggerGroup;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$3$4, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass4 extends m implements Function2<a.d, b.u, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.d) ZeusTransformUtils.preCheckCast(obj, a.d.class, "com.byted.broadcast.lite"), (b.u) ZeusTransformUtils.preCheckCast(obj2, b.u.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.d dVar, b.u uVar) {
                    kotlin.jvm.internal.l.d(dVar, "$receiver");
                    kotlin.jvm.internal.l.d(uVar, "it");
                    uVar.a().a(b.a.NORMAL_SELECTED);
                    return this.a.a(dVar, new a.f(uVar.a()), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GiftSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$3$5, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass5 extends m implements Function2<a.d, b.m, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.d) ZeusTransformUtils.preCheckCast(obj, a.d.class, "com.byted.broadcast.lite"), (b.m) ZeusTransformUtils.preCheckCast(obj2, b.m.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.d dVar, b.m mVar) {
                    kotlin.jvm.internal.l.d(dVar, "$receiver");
                    kotlin.jvm.internal.l.d(mVar, "it");
                    return this.a.a(dVar, new a.b(mVar.a(), mVar.getB(), 0, null, 8, null), glide.b_.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<a, b, f>.a<a.d> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.d.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.k.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.l.class), (Function2) ZeusTransformUtils.preCheckCast(new C01223(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.u.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass4(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.m.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass5(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupSelected;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$4, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass4 extends m implements Function1<bm.c<a, b, f>.a<a.f>, ab> {
            public static final AnonymousClass4 a = new AnonymousClass4();

            AnonymousClass4() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$HideDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$4$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<a.f, b.d, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.f) ZeusTransformUtils.preCheckCast(obj, a.f.class, "com.byted.broadcast.lite"), (b.d) ZeusTransformUtils.preCheckCast(obj2, b.d.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.f fVar, b.d dVar) {
                    kotlin.jvm.internal.l.d(fVar, "$receiver");
                    kotlin.jvm.internal.l.d(dVar, "it");
                    return this.a.a(fVar, new a.c(), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ResetDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$4$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function2<a.f, b.k, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.f) ZeusTransformUtils.preCheckCast(obj, a.f.class, "com.byted.broadcast.lite"), (b.k) ZeusTransformUtils.preCheckCast(obj2, b.k.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.f fVar, b.k kVar) {
                    kotlin.jvm.internal.l.d(fVar, "$receiver");
                    kotlin.jvm.internal.l.d(kVar, "it");
                    return this.a.a(fVar, new a.g(), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$TriggerGroup;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$4$3, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass3 extends m implements Function2<a.f, b.u, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.f) ZeusTransformUtils.preCheckCast(obj, a.f.class, "com.byted.broadcast.lite"), (b.u) ZeusTransformUtils.preCheckCast(obj2, b.u.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.f fVar, b.u uVar) {
                    kotlin.jvm.internal.l.d(fVar, "$receiver");
                    kotlin.jvm.internal.l.d(uVar, "it");
                    uVar.a().a(b.a.NORMAL_SELECTED);
                    return this.a.a(fVar, new a.f(uVar.a()), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$4$4, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01234 extends m implements Function2<a.f, b.m, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01234(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.f) ZeusTransformUtils.preCheckCast(obj, a.f.class, "com.byted.broadcast.lite"), (b.m) ZeusTransformUtils.preCheckCast(obj2, b.m.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.f fVar, b.m mVar) {
                    kotlin.jvm.internal.l.d(fVar, "$receiver");
                    kotlin.jvm.internal.l.d(mVar, "it");
                    return this.a.a(fVar, new a.b(mVar.a(), mVar.getB(), 0, null, 8, null), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupSelected;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGroupGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$4$5, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass5 extends m implements Function2<a.f, b.n, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.f) ZeusTransformUtils.preCheckCast(obj, a.f.class, "com.byted.broadcast.lite"), (b.n) ZeusTransformUtils.preCheckCast(obj2, b.n.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.f fVar, b.n nVar) {
                    kotlin.jvm.internal.l.d(fVar, "$receiver");
                    kotlin.jvm.internal.l.d(nVar, "it");
                    return this.a.a(fVar, new a.e(nVar.a(), nVar.getB(), 1, 0, null, 16, null), glide.b_.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<a, b, f>.a<a.f> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.d.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.k.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.u.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass3(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.m.class), (Function2) ZeusTransformUtils.preCheckCast(new C01234(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.n.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass5(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$DialogGiftCombo;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$5, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass5 extends m implements Function1<bm.c<a, b, f>.a<a.b>, ab> {
            public static final AnonymousClass5 a = new AnonymousClass5();

            AnonymousClass5() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$DialogGiftCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$HideDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$5$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<a.b, b.d, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.b) ZeusTransformUtils.preCheckCast(obj, a.b.class, "com.byted.broadcast.lite"), (b.d) ZeusTransformUtils.preCheckCast(obj2, b.d.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.b bVar, b.d dVar) {
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(dVar, "it");
                    return this.a.a(bVar, new a.c(), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$DialogGiftCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ResetDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$5$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function2<a.b, b.k, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.b) ZeusTransformUtils.preCheckCast(obj, a.b.class, "com.byted.broadcast.lite"), (b.k) ZeusTransformUtils.preCheckCast(obj2, b.k.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.b bVar, b.k kVar) {
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(kVar, "it");
                    return this.a.a(bVar, new a.g(), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$DialogGiftCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$5$3, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass3 extends m implements Function2<a.b, b.m, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.b) ZeusTransformUtils.preCheckCast(obj, a.b.class, "com.byted.broadcast.lite"), (b.m) ZeusTransformUtils.preCheckCast(obj2, b.m.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.b bVar, b.m mVar) {
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(mVar, "it");
                    return this.a.a(bVar, new a.b(mVar.a(), bVar.getB() + mVar.getB(), bVar.getC(), null, 8, null), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$DialogGiftCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ComboFinish;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$5$4, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass4 extends m implements Function2<a.b, b.c, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.b) ZeusTransformUtils.preCheckCast(obj, a.b.class, "com.byted.broadcast.lite"), (b.c) ZeusTransformUtils.preCheckCast(obj2, b.c.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.b bVar, b.c cVar) {
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(cVar, "it");
                    return this.a.a(bVar, new a.d(bVar.e(), false, 2, null), new glide.a(bVar.e(), bVar.getB() - bVar.getC()));
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$DialogGiftCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SelectGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$5$5, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01245 extends m implements Function2<a.b, b.l, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01245(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.b) ZeusTransformUtils.preCheckCast(obj, a.b.class, "com.byted.broadcast.lite"), (b.l) ZeusTransformUtils.preCheckCast(obj2, b.l.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.b bVar, b.l lVar) {
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(lVar, "it");
                    lVar.a().a(lVar.getB());
                    return this.a.a(bVar, new a.d(lVar.a(), false, 2, null), new glide.a(bVar.e(), bVar.getB() - bVar.getC()));
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$DialogGiftCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$RefreshHonor;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$5$6, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass6 extends m implements Function2<a.b, b.j, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass6(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.b) ZeusTransformUtils.preCheckCast(obj, a.b.class, "com.byted.broadcast.lite"), (b.j) ZeusTransformUtils.preCheckCast(obj2, b.j.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.b bVar, b.j jVar) {
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(jVar, "it");
                    return this.a.a(bVar, new a.b(bVar.e(), bVar.getB(), bVar.getC(), bVar.getD()), glide.b_.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<a, b, f>.a<a.b> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.d.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.k.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.m.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass3(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.c.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass4(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.l.class), (Function2) ZeusTransformUtils.preCheckCast(new C01245(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.j.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass6(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupCombo;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$6, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass6 extends m implements Function1<bm.c<a, b, f>.a<a.e>, ab> {
            public static final AnonymousClass6 a = new AnonymousClass6();

            AnonymousClass6() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$HideDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$6$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<a.e, b.d, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.e) ZeusTransformUtils.preCheckCast(obj, a.e.class, "com.byted.broadcast.lite"), (b.d) ZeusTransformUtils.preCheckCast(obj2, b.d.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.e eVar, b.d dVar) {
                    kotlin.jvm.internal.l.d(eVar, "$receiver");
                    kotlin.jvm.internal.l.d(dVar, "it");
                    return this.a.a(eVar, new a.c(), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ResetDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$6$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function2<a.e, b.k, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.e) ZeusTransformUtils.preCheckCast(obj, a.e.class, "com.byted.broadcast.lite"), (b.k) ZeusTransformUtils.preCheckCast(obj2, b.k.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.e eVar, b.k kVar) {
                    kotlin.jvm.internal.l.d(eVar, "$receiver");
                    kotlin.jvm.internal.l.d(kVar, "it");
                    return this.a.a(eVar, new a.g(), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ComboFinish;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$6$3, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass3 extends m implements Function2<a.e, b.c, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.e) ZeusTransformUtils.preCheckCast(obj, a.e.class, "com.byted.broadcast.lite"), (b.c) ZeusTransformUtils.preCheckCast(obj2, b.c.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.e eVar, b.c cVar) {
                    kotlin.jvm.internal.l.d(eVar, "$receiver");
                    kotlin.jvm.internal.l.d(cVar, "it");
                    return this.a.a(eVar, new a.f(eVar.e()), new glide.a(eVar.e(), eVar.getC() - eVar.getD()));
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGroupGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$6$4, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass4 extends m implements Function2<a.e, b.n, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.e) ZeusTransformUtils.preCheckCast(obj, a.e.class, "com.byted.broadcast.lite"), (b.n) ZeusTransformUtils.preCheckCast(obj2, b.n.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.e eVar, b.n nVar) {
                    kotlin.jvm.internal.l.d(eVar, "$receiver");
                    kotlin.jvm.internal.l.d(nVar, "it");
                    return this.a.a(eVar, new a.e(nVar.a(), nVar.getB(), eVar.getC() + 1, eVar.getD(), null, 16, null), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$6$5, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass5 extends m implements Function2<a.e, b.m, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.e) ZeusTransformUtils.preCheckCast(obj, a.e.class, "com.byted.broadcast.lite"), (b.m) ZeusTransformUtils.preCheckCast(obj2, b.m.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.e eVar, b.m mVar) {
                    kotlin.jvm.internal.l.d(eVar, "$receiver");
                    kotlin.jvm.internal.l.d(mVar, "it");
                    return this.a.a(eVar, new a.b(mVar.a(), mVar.getB(), 0, null, 8, null), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupCombo;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SelectGift;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$i$6$6, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01256 extends m implements Function2<a.e, b.l, bm.b.a.a<? extends a, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01256(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((a.e) ZeusTransformUtils.preCheckCast(obj, a.e.class, "com.byted.broadcast.lite"), (b.l) ZeusTransformUtils.preCheckCast(obj2, b.l.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<a, f> a(a.e eVar, b.l lVar) {
                    kotlin.jvm.internal.l.d(eVar, "$receiver");
                    kotlin.jvm.internal.l.d(lVar, "it");
                    lVar.a().a(lVar.getB());
                    return this.a.a(eVar, new a.d(lVar.a(), false, 2, null), new glide.a(eVar.e(), eVar.getC() - eVar.getD()));
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<a, b, f>.a<a.e> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.d.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.k.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.c.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass3(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.n.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass4(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.m.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass5(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.l.class), (Function2) ZeusTransformUtils.preCheckCast(new C01256(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.c) ZeusTransformUtils.preCheckCast(obj, bm.c.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.c<a, b, f> cVar) {
            kotlin.jvm.internal.l.d(cVar, "$receiver");
            cVar.a(new a.c());
            cVar.a(bm.d.a_.a(a.c.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a_.a(a.g.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass2.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a_.a(a.d.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass3.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a_.a(a.f.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass4.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a_.a(a.b.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass5.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a_.a(a.e.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass6.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(this.a);
        }
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j extends m implements Function1<bm.c<c, b, f>, ab> {
        final /* synthetic */ Function1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Function1 function1) {
            super(1);
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState$Idle;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$j$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<bm.c<c, b, f>.a<c.a>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState$Idle;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncGiftExtra;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$j$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01261 extends m implements Function2<c.a, b.o, bm.b.a.a<? extends c, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01261(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((c.a) ZeusTransformUtils.preCheckCast(obj, c.a.class, "com.byted.broadcast.lite"), (b.o) ZeusTransformUtils.preCheckCast(obj2, b.o.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<c, f> a(c.a aVar, b.o oVar) {
                    kotlin.jvm.internal.l.d(aVar, "$receiver");
                    kotlin.jvm.internal.l.d(oVar, "it");
                    return this.a.a(aVar, new c.b(oVar.a()), glide.b_.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<c, b, f>.a<c.a> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.o.class), (Function2) ZeusTransformUtils.preCheckCast(new C01261(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState$SyncGiftExtraFinish;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$j$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass2 extends m implements Function1<bm.c<c, b, f>.a<c.b>, ab> {
            public static final AnonymousClass2 a = new AnonymousClass2();

            AnonymousClass2() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState$SyncGiftExtraFinish;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncGiftExtra;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$j$2$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<c.b, b.o, bm.b.a.a<? extends c, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((c.b) ZeusTransformUtils.preCheckCast(obj, c.b.class, "com.byted.broadcast.lite"), (b.o) ZeusTransformUtils.preCheckCast(obj2, b.o.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<c, f> a(c.b bVar, b.o oVar) {
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(oVar, "it");
                    return this.a.a(bVar, new c.b(oVar.a()), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState$SyncGiftExtraFinish;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$UpdateExtraInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$j$2$2, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01272 extends m implements Function2<c.b, b.v, bm.b.a.a<? extends c, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01272(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((c.b) ZeusTransformUtils.preCheckCast(obj, c.b.class, "com.byted.broadcast.lite"), (b.v) ZeusTransformUtils.preCheckCast(obj2, b.v.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<c, f> a(c.b bVar, b.v vVar) {
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(vVar, "it");
                    Map<String, GiftExtraInfo> b = bVar.b();
                    if (b == null) {
                        throw new u("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, com.bytedance.android.livesdk.gift.model.GiftExtraInfo>");
                    }
                    Map g = aa.g(b);
                    g.put(String.valueOf(vVar.getA()), vVar.getB());
                    return this.a.a(bVar, new c.b(g), glide.b_.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<c, b, f>.a<c.b> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.o.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.v.class), (Function2) ZeusTransformUtils.preCheckCast(new C01272(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.c) ZeusTransformUtils.preCheckCast(obj, bm.c.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.c<c, b, f> cVar) {
            kotlin.jvm.internal.l.d(cVar, "$receiver");
            cVar.a(new c.a());
            cVar.a(bm.d.a_.a(c.a.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a_.a(c.b.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass2.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(this.a);
        }
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k extends m implements Function1<bm.c<e, b, f>, ab> {
        final /* synthetic */ Function1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Function1 function1) {
            super(1);
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$Idle;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<bm.c<e, b, f>.a<e.a>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$Idle;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncList;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01281 extends m implements Function2<e.a, b.p, bm.b.a.a<? extends e, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01281(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((e.a) ZeusTransformUtils.preCheckCast(obj, e.a.class, "com.byted.broadcast.lite"), (b.p) ZeusTransformUtils.preCheckCast(obj2, b.p.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<e, f> a(e.a aVar, b.p pVar) {
                    kotlin.jvm.internal.l.d(aVar, "$receiver");
                    kotlin.jvm.internal.l.d(pVar, "it");
                    return this.a.a(aVar, new e.c(pVar.getA(), false, 2, null), glide.c_.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<e, b, f>.a<e.a> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.p.class), (Function2) ZeusTransformUtils.preCheckCast(new C01281(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncList;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass2 extends m implements Function1<bm.c<e, b, f>.a<e.c>, ab> {
            public static final AnonymousClass2 a = new AnonymousClass2();

            AnonymousClass2() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncList;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncList;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$2$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<e.c, b.p, bm.b.a.a<? extends e, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((e.c) ZeusTransformUtils.preCheckCast(obj, e.c.class, "com.byted.broadcast.lite"), (b.p) ZeusTransformUtils.preCheckCast(obj2, b.p.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<e, f> a(e.c cVar, b.p pVar) {
                    kotlin.jvm.internal.l.d(cVar, "$receiver");
                    kotlin.jvm.internal.l.d(pVar, "it");
                    return this.a.a(cVar, new e.c(pVar.getA(), false, 2, null), glide.c_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncList;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncListSuccess;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$2$2, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01292 extends m implements Function2<e.c, b.q, bm.b.a.a<? extends e, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01292(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((e.c) ZeusTransformUtils.preCheckCast(obj, e.c.class, "com.byted.broadcast.lite"), (b.q) ZeusTransformUtils.preCheckCast(obj2, b.q.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<e, f> a(e.c cVar, b.q qVar) {
                    kotlin.jvm.internal.l.d(cVar, "$receiver");
                    kotlin.jvm.internal.l.d(qVar, "it");
                    return this.a.a(cVar, new e.b(qVar.getA(), true, false, 4, null), glide.b_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncList;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncPropSuccess;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$2$3, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass3 extends m implements Function2<e.c, b.t, bm.b.a.a<? extends e, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((e.c) ZeusTransformUtils.preCheckCast(obj, e.c.class, "com.byted.broadcast.lite"), (b.t) ZeusTransformUtils.preCheckCast(obj2, b.t.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<e, f> a(e.c cVar, b.t tVar) {
                    kotlin.jvm.internal.l.d(cVar, "$receiver");
                    kotlin.jvm.internal.l.d(tVar, "it");
                    GiftListData a = cVar.getA();
                    return this.a.a(cVar, new e.c(a != null ? GiftListData.a(a, null, null, tVar.a(), null, null, tVar.getB(), 27, null) : null, false, 2, null), new glide.d(tVar.getC()));
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncList;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncListSuccessWithoutNotify;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$2$4, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass4 extends m implements Function2<e.c, b.r, bm.b.a.a<? extends e, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((e.c) ZeusTransformUtils.preCheckCast(obj, e.c.class, "com.byted.broadcast.lite"), (b.r) ZeusTransformUtils.preCheckCast(obj2, b.r.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<e, f> a(e.c cVar, b.r rVar) {
                    kotlin.jvm.internal.l.d(cVar, "$receiver");
                    kotlin.jvm.internal.l.d(rVar, "it");
                    return this.a.a(cVar, new e.b(cVar.getA(), false, false, 4, null), glide.b_.a);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<e, b, f>.a<e.c> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.p.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.q.class), (Function2) ZeusTransformUtils.preCheckCast(new C01292(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.t.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass3(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.r.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass4(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncFinish;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass3 extends m implements Function1<bm.c<e, b, f>.a<e.b>, ab> {
            public static final AnonymousClass3 a = new AnonymousClass3();

            AnonymousClass3() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncFinish;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncList;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$3$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<e.b, b.p, bm.b.a.a<? extends e, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((e.b) ZeusTransformUtils.preCheckCast(obj, e.b.class, "com.byted.broadcast.lite"), (b.p) ZeusTransformUtils.preCheckCast(obj2, b.p.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<e, f> a(e.b bVar, b.p pVar) {
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(pVar, "it");
                    return this.a.a(bVar, new e.c(pVar.getA(), pVar.getD()), glide.c_.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncFinish;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncPropSuccess;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$k$3$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function2<e.b, b.t, bm.b.a.a<? extends e, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((e.b) ZeusTransformUtils.preCheckCast(obj, e.b.class, "com.byted.broadcast.lite"), (b.t) ZeusTransformUtils.preCheckCast(obj2, b.t.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<e, f> a(e.b bVar, b.t tVar) {
                    List<GiftPage> a;
                    kotlin.jvm.internal.l.d(bVar, "$receiver");
                    kotlin.jvm.internal.l.d(tVar, "it");
                    GiftListData a2 = bVar.getA();
                    GiftListData a3 = a2 != null ? GiftListData.a(a2, null, null, tVar.a(), null, null, tVar.getB(), 27, null) : null;
                    GiftListData a4 = bVar.getA();
                    return this.a.a(bVar, new e.b(a3, true, true), new glide.d(a4 != null && (a = a4.a()) != null && (((Collection) ZeusTransformUtils.preCheckCast(a, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true) ? true : tVar.getC()));
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<e, b, f>.a<e.b> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.p.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.t.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.c) ZeusTransformUtils.preCheckCast(obj, bm.c.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.c<e, b, f> cVar) {
            kotlin.jvm.internal.l.d(cVar, "$receiver");
            cVar.a(new e.a());
            cVar.a(bm.d.a_.a(e.a.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a_.a(e.c.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass2.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a_.a(e.b.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass3.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(this.a);
        }
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l extends m implements Function1<bm.c<h, b, f>, ab> {
        final /* synthetic */ Function1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Function1 function1) {
            super(1);
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState$Tab;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$l$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<bm.c<h, b, f>.a<h.a>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState$Tab;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ChangeTab;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$l$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01301 extends m implements Function2<h.a, b.C0119b, bm.b.a.a<? extends h, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01301(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((h.a) ZeusTransformUtils.preCheckCast(obj, h.a.class, "com.byted.broadcast.lite"), (b.C0119b) ZeusTransformUtils.preCheckCast(obj2, b.C0119b.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<h, f> a(h.a aVar, b.C0119b c0119b) {
                    kotlin.jvm.internal.l.d(aVar, "$receiver");
                    kotlin.jvm.internal.l.d(c0119b, "it");
                    if (!aVar.getB() && c0119b.getB()) {
                        return bm.c.a.a(this.a, aVar, (Object) null, 1, (Object) null);
                    }
                    if (c0119b.getA() != aVar.getA() && c0119b.getA() != 0) {
                        return this.a.a(aVar, new h.a(c0119b.getA(), c0119b.getB(), c0119b.getC(), false, aVar.d()), glide.b_.a);
                    }
                    return bm.c.a.a(this.a, aVar, (Object) null, 1, (Object) null);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState$Tab;", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$OpenDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$l$1$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function2<h.a, b.h, bm.b.a.a<? extends h, ? extends f>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((h.a) ZeusTransformUtils.preCheckCast(obj, h.a.class, "com.byted.broadcast.lite"), (b.h) ZeusTransformUtils.preCheckCast(obj2, b.h.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<h, f> a(h.a aVar, b.h hVar) {
                    kotlin.jvm.internal.l.d(aVar, "$receiver");
                    kotlin.jvm.internal.l.d(hVar, "it");
                    return bm.c.a.a(this.a, aVar, new h.a(0, true, false, false, ak.a()), (Object) null, 2, (Object) null);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<h, b, f>.a<h.a> aVar) {
                kotlin.jvm.internal.l.d(aVar, "$receiver");
                aVar.a(bm.d.a_.a(b.C0119b.class), (Function2) ZeusTransformUtils.preCheckCast(new C01301(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a_.a(b.h.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.c) ZeusTransformUtils.preCheckCast(obj, bm.c.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.c<h, b, f> cVar) {
            kotlin.jvm.internal.l.d(cVar, "$receiver");
            cVar.a(new h.a(0, true, false, false, ak.a()));
            cVar.a(bm.d.a_.a(h.a.class), (Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
            cVar.a(this.a);
        }
    }

    private GiftStateMachineConfig() {
    }

    public final bm<a, b, f> a(Function1<? super bm.e<? extends a, ? extends b, ? extends f>, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function12, "listener");
        return bm.a.a((Function1) ZeusTransformUtils.preCheckCast(new i(function12), Function1.class, "com.byted.broadcast.lite"));
    }

    public final bm<e, b, f> b(Function1<? super bm.e<? extends e, ? extends b, ? extends f>, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function12, "listener");
        return bm.a.a((Function1) ZeusTransformUtils.preCheckCast(new k(function12), Function1.class, "com.byted.broadcast.lite"));
    }

    public final bm<h, b, f> c(Function1<? super bm.e<? extends h, ? extends b, ? extends f>, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function12, "listener");
        return bm.a.a((Function1) ZeusTransformUtils.preCheckCast(new l(function12), Function1.class, "com.byted.broadcast.lite"));
    }

    public final bm<c, b, f> d(Function1<? super bm.e<? extends c, ? extends b, ? extends f>, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function12, "listener");
        return bm.a.a((Function1) ZeusTransformUtils.preCheckCast(new j(function12), Function1.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\n\u000b\f\r\u000e\u000f\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004J\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\b\u001a\u00020\t\u0082\u0001\u0007\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "()V", "getCurrentPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getCurrentSendPanel", "getGiftResult", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "stayWithCurrentPosition", "", "BuffSelected", "DialogGiftCombo", "Dismiss", "GiftSelected", "GroupCombo", "GroupSelected", "IdleOpen", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$Dismiss;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$IdleOpen;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GiftSelected;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$BuffSelected;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$DialogGiftCombo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupSelected;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupCombo;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class a implements g {

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$Dismiss;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends a {
            public c() {
                super(null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$IdleOpen;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$a$g */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class g extends a {
            public g() {
                super(null);
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GiftSelected;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "curPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "stayWithCurrentPosition", "", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;Z)V", "getCurPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getStayWithCurrentPosition", "()Z", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$a$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d extends a {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;
            private final boolean b;

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> e() {
                return this.a;
            }

            public /* synthetic */ d(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, boolean z, int i, kotlin.jvm.internal.g gVar) {
                this(bVar, (i & 2) != 0 ? false : z);
            }

            /* renamed from: f, reason: from getter */
            public final boolean getB() {
                return this.b;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, boolean z) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "curPanel");
                this.a = bVar;
                this.b = z;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001BE\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nR\u001b\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$BuffSelected;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "curPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "curBuffPanel", "buffPanelList", "", "needShowChangeIconAnim", "", "updateListItem", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;Ljava/util/List;ZZ)V", "getBuffPanelList", "()Ljava/util/List;", "getCurBuffPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getCurPanel", "getNeedShowChangeIconAnim", "()Z", "getUpdateListItem", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0118a extends a {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> b;
            private final boolean c;
            private final boolean d;

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> e() {
                return this.a;
            }

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> f() {
                return this.b;
            }

            /* renamed from: g, reason: from getter */
            public final boolean getC() {
                return this.c;
            }

            /* renamed from: h, reason: from getter */
            public final boolean getD() {
                return this.d;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B/\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$DialogGiftCombo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "curPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "comboNum", "", "sendNum", "sendGiftResult", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;IILcom/bytedance/android/livesdk/gift/model/SendGiftResult;)V", "getComboNum", "()I", "getCurPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getSendGiftResult", "()Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "setSendGiftResult", "(Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;)V", "getSendNum", "setSendNum", "(I)V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends a {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;
            private final int b;
            private int c;
            private com.bytedance.android.livesdk.gift.model.j d;

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> e() {
                return this.a;
            }

            /* renamed from: f, reason: from getter */
            public final int getB() {
                return this.b;
            }

            public final void a(int i) {
                this.c = i;
            }

            /* renamed from: g, reason: from getter */
            public final int getC() {
                return this.c;
            }

            public /* synthetic */ b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, int i, int i2, com.bytedance.android.livesdk.gift.model.j jVar, int i3, kotlin.jvm.internal.g gVar) {
                this(bVar, i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? (com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite") : jVar);
            }

            public final void a(com.bytedance.android.livesdk.gift.model.j jVar) {
                this.d = jVar;
            }

            /* renamed from: h, reason: from getter */
            public final com.bytedance.android.livesdk.gift.model.j getD() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, int i, int i2, com.bytedance.android.livesdk.gift.model.j jVar) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "curPanel");
                this.a = bVar;
                this.b = i;
                this.c = i2;
                this.d = jVar;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupSelected;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "curPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;)V", "getCurPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$a$f */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class f extends a {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "curPanel");
                this.a = bVar;
            }

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> e() {
                return this.a;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B7\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState$GroupCombo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "curPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "groupCount", "", "comboNum", "sendNum", "sendGiftResult", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;IIILcom/bytedance/android/livesdk/gift/model/SendGiftResult;)V", "getComboNum", "()I", "getCurPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getGroupCount", "getSendGiftResult", "()Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "setSendGiftResult", "(Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;)V", "getSendNum", "setSendNum", "(I)V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$a$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e extends a {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;
            private final int b;
            private final int c;
            private int d;
            private com.bytedance.android.livesdk.gift.model.j e;

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> e() {
                return this.a;
            }

            /* renamed from: f, reason: from getter */
            public final int getB() {
                return this.b;
            }

            /* renamed from: g, reason: from getter */
            public final int getC() {
                return this.c;
            }

            public final void a(int i) {
                this.d = i;
            }

            /* renamed from: h, reason: from getter */
            public final int getD() {
                return this.d;
            }

            public /* synthetic */ e(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, int i, int i2, int i3, com.bytedance.android.livesdk.gift.model.j jVar, int i4, kotlin.jvm.internal.g gVar) {
                this(bVar, i, i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? (com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite") : jVar);
            }

            public final void a(com.bytedance.android.livesdk.gift.model.j jVar) {
                this.e = jVar;
            }

            /* renamed from: i, reason: from getter */
            public final com.bytedance.android.livesdk.gift.model.j getE() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, int i, int i2, int i3, com.bytedance.android.livesdk.gift.model.j jVar) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "curPanel");
                this.a = bVar;
                this.b = i;
                this.c = i2;
                this.d = i3;
                this.e = jVar;
            }
        }

        public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a() {
            if (ZeusTransformUtils.instanceOf(this, d.class)) {
                return ((d) ZeusTransformUtils.preCheckCast(this, d.class, "com.byted.broadcast.lite")).e();
            }
            if (ZeusTransformUtils.instanceOf(this, glide.class)) {
                return ((f) ZeusTransformUtils.preCheckCast(this, glide.class, "com.byted.broadcast.lite")).e();
            }
            if (ZeusTransformUtils.instanceOf(this, b.class)) {
                return ((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")).e();
            }
            if (ZeusTransformUtils.instanceOf(this, e.class)) {
                return ((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite")).e();
            }
            return null;
        }

        public final com.bytedance.android.livesdk.gift.model.j b() {
            if (ZeusTransformUtils.instanceOf(this, b.class)) {
                return ((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")).getD();
            }
            if (ZeusTransformUtils.instanceOf(this, e.class)) {
                return ((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite")).getE();
            }
            return null;
        }

        public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> c() {
            if (ZeusTransformUtils.instanceOf(this, d.class)) {
                return ((d) ZeusTransformUtils.preCheckCast(this, d.class, "com.byted.broadcast.lite")).e();
            }
            if (ZeusTransformUtils.instanceOf(this, glide.class)) {
                return ((f) ZeusTransformUtils.preCheckCast(this, glide.class, "com.byted.broadcast.lite")).e();
            }
            if (ZeusTransformUtils.instanceOf(this, b.class)) {
                return ((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")).e();
            }
            if (ZeusTransformUtils.instanceOf(this, e.class)) {
                return ((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite")).e();
            }
            if (!ZeusTransformUtils.instanceOf(this, C0118a.class)) {
                return null;
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> f2 = ((C0118a) ZeusTransformUtils.preCheckCast(this, C0118a.class, "com.byted.broadcast.lite")).f();
            return f2 != null ? f2 : ((C0118a) ZeusTransformUtils.preCheckCast(this, C0118a.class, "com.byted.broadcast.lite")).e();
        }

        public final boolean d() {
            if (ZeusTransformUtils.instanceOf(this, d.class)) {
                return ((d) ZeusTransformUtils.preCheckCast(this, d.class, "com.byted.broadcast.lite")).getB();
            }
            return false;
        }
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00060\u0006J\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006J(\u0010\n\u001a$\u0012\u0004\u0012\u00020\t\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\f\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00060\u000b0\u000bJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u0082\u0001\u0003\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "()V", "allListSyncFinish", "", "getAllGiftList", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getGiftPages", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "getGiftPanelMap", "", "", "getPropPanels", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/PropPanel;", "Idle", "OnSyncFinish", "OnSyncList", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$Idle;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncList;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncFinish;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class e implements g {

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$Idle;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$e$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends e {
            public a() {
                super(null);
            }
        }

        private e() {
        }

        public /* synthetic */ e(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncList;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "giftData", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "keepCurrent", "", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;Z)V", "getGiftData", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "getKeepCurrent", "()Z", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$e$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends e {
            private final GiftListData a;
            private final boolean b;

            public /* synthetic */ c(GiftListData giftListData, boolean z, int i, kotlin.jvm.internal.g gVar) {
                this(giftListData, (i & 2) != 0 ? false : z);
            }

            /* renamed from: f, reason: from getter */
            public final GiftListData getA() {
                return this.a;
            }

            /* renamed from: g, reason: from getter */
            public final boolean getB() {
                return this.b;
            }

            public c(GiftListData giftListData, boolean z) {
                super(null);
                this.a = giftListData;
                this.b = z;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState$OnSyncFinish;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "giftData", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "notifyUi", "", "isProp", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;ZZ)V", "getGiftData", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "()Z", "getNotifyUi", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$e$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends e {
            private final GiftListData a;
            private final boolean b;
            private final boolean c;

            /* renamed from: f, reason: from getter */
            public final GiftListData getA() {
                return this.a;
            }

            /* renamed from: g, reason: from getter */
            public final boolean getB() {
                return this.b;
            }

            public /* synthetic */ b(GiftListData giftListData, boolean z, boolean z2, int i, kotlin.jvm.internal.g gVar) {
                this(giftListData, z, (i & 4) != 0 ? false : z2);
            }

            public b(GiftListData giftListData, boolean z, boolean z2) {
                super(null);
                this.a = giftListData;
                this.b = z;
                this.c = z2;
            }
        }

        public final List<GiftPage> a() {
            GiftListData a2;
            if (ZeusTransformUtils.instanceOf(this, c.class)) {
                GiftListData a3 = ((c) ZeusTransformUtils.preCheckCast(this, c.class, "com.byted.broadcast.lite")).getA();
                if (a3 != null) {
                    return a3.a();
                }
                return null;
            }
            if (!ZeusTransformUtils.instanceOf(this, b.class) || (a2 = ((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")).getA()) == null) {
                return null;
            }
            return a2.a();
        }

        public final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> b() {
            GiftListData a2;
            List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list = null;
            if (ZeusTransformUtils.instanceOf(this, c.class)) {
                GiftListData a3 = ((c) ZeusTransformUtils.preCheckCast(this, c.class, "com.byted.broadcast.lite")).getA();
                if (a3 != null) {
                    list = a3.c();
                }
            } else if (ZeusTransformUtils.instanceOf(this, b.class) && (a2 = ((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")).getA()) != null) {
                list = a2.c();
            }
            return list != null ? list : s.a();
        }

        public final Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> c() {
            GiftListData a2;
            Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> map = null;
            if (ZeusTransformUtils.instanceOf(this, c.class)) {
                GiftListData a3 = ((c) ZeusTransformUtils.preCheckCast(this, c.class, "com.byted.broadcast.lite")).getA();
                if (a3 != null) {
                    map = a3.b();
                }
            } else if (ZeusTransformUtils.instanceOf(this, b.class) && (a2 = ((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")).getA()) != null) {
                map = a2.b();
            }
            return map != null ? map : (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }

        public final boolean d() {
            if (!ZeusTransformUtils.instanceOf(this, b.class)) {
                return false;
            }
            GiftListData a2 = ((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")).getA();
            return (a2 != null ? a2.c() : null) != null;
        }

        public final List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> e() {
            GiftListData a2;
            List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> d;
            List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> d2;
            List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> list = null;
            if (ZeusTransformUtils.instanceOf(this, c.class)) {
                GiftListData a3 = ((c) ZeusTransformUtils.preCheckCast(this, c.class, "com.byted.broadcast.lite")).getA();
                if (a3 != null && (d2 = a3.d()) != null) {
                    list = s.l((Iterable) ZeusTransformUtils.preCheckCast(d2, Iterable.class, "com.byted.broadcast.lite"));
                }
            } else if (ZeusTransformUtils.instanceOf(this, b.class) && (a2 = ((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")).getA()) != null && (d = a2.d()) != null) {
                list = s.l((Iterable) ZeusTransformUtils.preCheckCast(d, Iterable.class, "com.byted.broadcast.lite"));
            }
            return list != null ? list : s.a();
        }
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "()V", "getExtrasMap", "", "", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", "Idle", "SyncGiftExtraFinish", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState$Idle;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState$SyncGiftExtraFinish;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class c implements g {

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState$Idle;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends c {
            public a() {
                super(null);
            }
        }

        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState$SyncGiftExtraFinish;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "giftExtrasMap", "", "", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", "(Ljava/util/Map;)V", "getGiftExtrasMap", "()Ljava/util/Map;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends c {
            private final Map<String, GiftExtraInfo> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Map<String, ? extends GiftExtraInfo> map) {
                super(null);
                Map<String, GiftExtraInfo> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(map2, "giftExtrasMap");
                this.a = map2;
            }

            public final Map<String, GiftExtraInfo> b() {
                return this.a;
            }
        }

        public final Map<String, GiftExtraInfo> a() {
            if (ZeusTransformUtils.instanceOf(this, b.class)) {
                return ((b) ZeusTransformUtils.preCheckCast(this, b.class, "com.byted.broadcast.lite")).b();
            }
            return null;
        }
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u0082\u0001\u0001\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "()V", "getSortRuleByPageType", "", "pageType", "Tab", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState$Tab;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class h implements g {
        private h() {
        }

        public /* synthetic */ h(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState$Tab;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$TabState;", "currentTab", "", "isDefault", "", "isScroll", "isChangeOrder", "orderRule", "", "(IZZZLjava/util/Map;)V", "getCurrentTab", "()I", "()Z", "getOrderRule", "()Ljava/util/Map;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$h$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends h {
            private final int a;
            private final boolean b;
            private final boolean c;
            private final boolean d;
            private final Map<Integer, Integer> e;

            /* renamed from: a, reason: from getter */
            public final int getA() {
                return this.a;
            }

            /* renamed from: b, reason: from getter */
            public final boolean getB() {
                return this.b;
            }

            /* renamed from: c, reason: from getter */
            public final boolean getD() {
                return this.d;
            }

            public final Map<Integer, Integer> d() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, boolean z, boolean z2, boolean z3, Map<Integer, Integer> map) {
                super(null);
                Map<Integer, Integer> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(map2, "orderRule");
                this.a = i;
                this.b = z;
                this.c = z2;
                this.d = z3;
                this.e = map2;
            }
        }

        public final int a(int i) {
            if (!ZeusTransformUtils.instanceOf(this, a.class)) {
                throw new kotlin.l();
            }
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).d().get(Integer.valueOf(i)), Integer.class, "com.byted.broadcast.lite");
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "", "()V", "ComboFinish", "PostState", "SyncList", "SyncProp", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect$PostState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect$ComboFinish;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect$SyncList;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect$SyncProp;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class f {

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect$PostState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$f$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends f {
            public static final b a = new b();

            private b() {
                super(null);
            }
        }

        private f() {
        }

        public /* synthetic */ f(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect$ComboFinish;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "needResendGift", "", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;I)V", "getNeedResendGift", "()I", "getPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$f$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends f {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;
            private final int b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, int i) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "panel");
                this.a = bVar;
                this.b = i;
            }

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a() {
                return this.a;
            }

            /* renamed from: b, reason: from getter */
            public final int getB() {
                return this.b;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect$SyncList;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$f$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends f {
            public static final c a = new c();

            private c() {
                super(null);
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect$SyncProp;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "needPost", "", "(Z)V", "getNeedPost", "()Z", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$f$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d extends f {
            private final boolean a;

            public d(boolean z) {
                super(null);
                this.a = z;
            }

            /* renamed from: a, reason: from getter */
            public final boolean getA() {
                return this.a;
            }
        }
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0018\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0017\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./01¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "", "()V", "ChangeReceiver", "ChangeTab", "ComboFinish", "HideDialog", "LazyEvent", "LocateGift", "Login", "OpenDialog", "OpenRechargeDialog", "RefreshHonor", "ResetDialog", "SelectGift", "SendGift", "SendGroupGift", "SyncGiftExtra", "SyncList", "SyncListSuccess", "SyncListSuccessWithoutNotify", "SyncProp", "SyncPropSuccess", "TriggerGroup", "UpdateExtraInfo", "UserEvent", "UserInteract", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$LazyEvent;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$OpenDialog;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$HideDialog;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SelectGift;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGift;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$RefreshHonor;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGroupGift;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ChangeTab;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$TriggerGroup;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ChangeReceiver;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ResetDialog;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ComboFinish;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncList;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncProp;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncPropSuccess;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncListSuccess;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$Login;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$OpenRechargeDialog;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$LocateGift;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncGiftExtra;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$UpdateExtraInfo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$UserInteract;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncListSuccessWithoutNotify;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class b {

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0011B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$LazyEvent;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "originEvent", "targetStateType", "Ljava/lang/Class;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;Ljava/lang/Class;)V", "curState", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$LazyEvent$LazyEventState;", "getCurState", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$LazyEvent$LazyEventState;", "setCurState", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$LazyEvent$LazyEventState;)V", "getOriginEvent", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "getTargetStateType", "()Ljava/lang/Class;", "LazyEventState", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e extends b {
            private a a;
            private final b b;
            private final Class<? extends g> c;

            /* compiled from: GiftStateMachineConfig.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$LazyEvent$LazyEventState;", "", "(Ljava/lang/String;I)V", "INITIALIZE", "FINISH", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$e$a */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public enum a {
                INITIALIZE,
                FINISH;

                public static a valueOf(String str) {
                    return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(b bVar, Class<? extends g> cls) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "originEvent");
                kotlin.jvm.internal.l.d(cls, "targetStateType");
                this.b = bVar;
                this.c = cls;
                this.a = a.INITIALIZE;
            }

            /* renamed from: b, reason: from getter */
            public final b getB() {
                return this.b;
            }

            public final Class<? extends g> c() {
                return this.c;
            }

            /* renamed from: a, reason: from getter */
            public final a getA() {
                return this.a;
            }

            public final void a(a aVar) {
                kotlin.jvm.internal.l.d(aVar, "<set-?>");
                this.a = aVar;
            }
        }

        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$OpenDialog;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$h */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class h extends b {
            public h() {
                super(null);
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$HideDialog;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d extends b {
            public d() {
                super(null);
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B1\b\u0007\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SelectGift;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "selectType", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "stayWithCurrentPosition", "", "isSecondLocate", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;ZZ)V", "()Z", "getPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getSelectType", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "getStayWithCurrentPosition", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$l */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class l extends b {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;
            private final b.a b;
            private final boolean c;
            private final boolean d;

            public l(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, b.a aVar) {
                this(bVar, aVar, false, false, 12, null);
            }

            public l(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, b.a aVar, boolean z) {
                this(bVar, aVar, z, false, 8, null);
            }

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a() {
                return this.a;
            }

            public /* synthetic */ l(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, b.a aVar, boolean z, boolean z2, int i, kotlin.jvm.internal.g gVar) {
                this(bVar, (i & 2) != 0 ? b.a.NORMAL_SELECTED : aVar, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
            }

            /* renamed from: b, reason: from getter */
            public final b.a getB() {
                return this.b;
            }

            /* renamed from: c, reason: from getter */
            public final boolean getC() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, b.a aVar, boolean z, boolean z2) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "panel");
                kotlin.jvm.internal.l.d(aVar, "selectType");
                this.a = bVar;
                this.b = aVar;
                this.c = z;
                this.d = z2;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B7\b\u0007\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000eR\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGift;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "comboCount", "", "sendType", "buffLevel", "isFirstSend", "", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;IIIZ)V", "getBuffLevel", "()I", "getComboCount", "()Z", "getPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getSendType", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$m */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class m extends b {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;
            private final int b;
            private final int c;
            private final int d;
            private final boolean e;

            public m(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, int i, int i2) {
                this(bVar, i, i2, 0, false, 24, null);
            }

            public m(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, int i, int i2, int i3) {
                this(bVar, i, i2, i3, false, 16, null);
            }

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a() {
                return this.a;
            }

            /* renamed from: b, reason: from getter */
            public final int getB() {
                return this.b;
            }

            /* renamed from: c, reason: from getter */
            public final int getC() {
                return this.c;
            }

            public /* synthetic */ m(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, int i, int i2, int i3, boolean z, int i4, kotlin.jvm.internal.g gVar) {
                this(bVar, i, i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? false : z);
            }

            /* renamed from: d, reason: from getter */
            public final boolean getE() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, int i, int i2, int i3, boolean z) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "panel");
                this.a = bVar;
                this.b = i;
                this.c = i2;
                this.d = i3;
                this.e = z;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$RefreshHonor;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$j */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class j extends b {
            public j() {
                super(null);
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SendGroupGift;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "comboCount", "", "sendType", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;II)V", "getComboCount", "()I", "getPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getSendType", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$n */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class n extends b {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;
            private final int b;
            private final int c;

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a() {
                return this.a;
            }

            /* renamed from: b, reason: from getter */
            public final int getB() {
                return this.b;
            }

            /* renamed from: c, reason: from getter */
            public final int getC() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, int i, int i2) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "panel");
                this.a = bVar;
                this.b = i;
                this.c = i2;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ChangeTab;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "currentTab", "", "isDefault", "", "isScroll", "resetDialog", "isClick", "(IZZZZ)V", "getCurrentTab", "()I", "()Z", "getResetDialog", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0119b extends b {
            private final int a;
            private final boolean b;
            private final boolean c;
            private final boolean d;
            private final boolean e;

            public C0119b(int i, boolean z) {
                this(i, z, false, false, false, 28, null);
            }

            public C0119b(int i, boolean z, boolean z2, boolean z3) {
                this(i, z, z2, z3, false, 16, null);
            }

            /* renamed from: a, reason: from getter */
            public final int getA() {
                return this.a;
            }

            /* renamed from: b, reason: from getter */
            public final boolean getB() {
                return this.b;
            }

            /* renamed from: c, reason: from getter */
            public final boolean getC() {
                return this.c;
            }

            /* renamed from: d, reason: from getter */
            public final boolean getD() {
                return this.d;
            }

            public /* synthetic */ C0119b(int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, kotlin.jvm.internal.g gVar) {
                this(i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? true : z3, (i2 & 16) != 0 ? false : z4);
            }

            public C0119b(int i, boolean z, boolean z2, boolean z3, boolean z4) {
                super(null);
                this.a = i;
                this.b = z;
                this.c = z2;
                this.d = z3;
                this.e = z4;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$TriggerGroup;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;)V", "getPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$u */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class u extends b {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public u(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "panel");
                this.a = bVar;
            }

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a() {
                return this.a;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ChangeReceiver;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "toUser", "Lcom/bytedance/android/live/base/model/user/User;", "(Lcom/bytedance/android/live/base/model/user/User;)V", "getToUser", "()Lcom/bytedance/android/live/base/model/user/User;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends b {
            private final User a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(User user) {
                super(null);
                kotlin.jvm.internal.l.d(user, "toUser");
                this.a = user;
            }

            /* renamed from: a, reason: from getter */
            public final User getA() {
                return this.a;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ResetDialog;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$k */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class k extends b {
            public static final k a = new k();

            private k() {
                super(null);
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$ComboFinish;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;)V", "getPanel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends b {
            private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
                super(null);
                kotlin.jvm.internal.l.d(bVar, "panel");
                this.a = bVar;
            }

            public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a() {
                return this.a;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncList;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "onlyLocal", "", "notifyUi", "onlyNetwork", "(ZZZ)V", "giftData", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "getGiftData", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "setGiftData", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;)V", "getNotifyUi", "()Z", "getOnlyLocal", "getOnlyNetwork", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$p */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class p extends b {
            private GiftListData a;
            private final boolean b;
            private final boolean c;
            private final boolean d;

            public p() {
                this(false, false, false, 7, null);
            }

            public p(boolean z, boolean z2) {
                this(z, z2, false, 4, null);
            }

            /* renamed from: b, reason: from getter */
            public final boolean getB() {
                return this.b;
            }

            /* renamed from: c, reason: from getter */
            public final boolean getC() {
                return this.c;
            }

            public /* synthetic */ p(boolean z, boolean z2, boolean z3, int i, kotlin.jvm.internal.g gVar) {
                this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? false : z3);
            }

            /* renamed from: d, reason: from getter */
            public final boolean getD() {
                return this.d;
            }

            public p(boolean z, boolean z2, boolean z3) {
                super(null);
                this.b = z;
                this.c = z2;
                this.d = z3;
            }

            /* renamed from: a, reason: from getter */
            public final GiftListData getA() {
                return this.a;
            }

            public final void a(GiftListData giftListData) {
                this.a = giftListData;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncProp;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$s */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class s extends b {
            public static final s a = new s();

            private s() {
                super(null);
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\tR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncPropSuccess;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "propPanel", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/PropPanel;", "isSend", "", "needPost", "(Ljava/util/List;ZZ)V", "()Z", "getNeedPost", "getPropPanel", "()Ljava/util/List;", "setPropPanel", "(Ljava/util/List;)V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$t */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class t extends b {
            private List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> a;
            private final boolean b;
            private final boolean c;

            public final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> a() {
                return this.a;
            }

            /* renamed from: b, reason: from getter */
            public final boolean getB() {
                return this.b;
            }

            public /* synthetic */ t(List list, boolean z, boolean z2, int i, kotlin.jvm.internal.g gVar) {
                this((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? false : z, (i & 4) != 0 ? true : z2);
            }

            /* renamed from: c, reason: from getter */
            public final boolean getC() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list, boolean z, boolean z2) {
                super(null);
                List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(list2, "propPanel");
                this.a = list2;
                this.b = z;
                this.c = z2;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncListSuccess;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "GiftData", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;)V", "getGiftData", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$q */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class q extends b {
            private final GiftListData a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(GiftListData giftListData) {
                super(null);
                kotlin.jvm.internal.l.d(giftListData, "GiftData");
                this.a = giftListData;
            }

            /* renamed from: a, reason: from getter */
            public final GiftListData getA() {
                return this.a;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$Login;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "loginType", "", "(I)V", "getLoginType", "()I", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$g */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class g extends b {
            private final int a;

            public g(int i) {
                super(null);
                this.a = i;
            }

            /* renamed from: a, reason: from getter */
            public final int getA() {
                return this.a;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$OpenRechargeDialog;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "chargeReason", "", "(Ljava/lang/String;)V", "getChargeReason", "()Ljava/lang/String;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$i */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class i extends b {
            private final String a;

            public i(String str) {
                super(null);
                this.a = str;
            }

            /* renamed from: a, reason: from getter */
            public final String getA() {
                return this.a;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$LocateGift;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "locateGiftInfo", "Lcom/bytedance/android/livesdk/chatroom/event/LocateGiftInfo;", "(Lcom/bytedance/android/livesdk/chatroom/event/LocateGiftInfo;)V", "getLocateGiftInfo", "()Lcom/bytedance/android/livesdk/chatroom/event/LocateGiftInfo;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$f */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class f extends b {
            private final LocateGiftInfo a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(LocateGiftInfo locateGiftInfo) {
                super(null);
                kotlin.jvm.internal.l.d(locateGiftInfo, "locateGiftInfo");
                this.a = locateGiftInfo;
            }

            /* renamed from: a, reason: from getter */
            public final LocateGiftInfo getA() {
                return this.a;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncGiftExtra;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "giftExtrasMap", "", "", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", "(Ljava/util/Map;)V", "getGiftExtrasMap", "()Ljava/util/Map;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$o */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class o extends b {
            private final Map<String, GiftExtraInfo> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(Map<String, ? extends GiftExtraInfo> map) {
                super(null);
                Map<String, GiftExtraInfo> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(map2, "giftExtrasMap");
                this.a = map2;
            }

            public final Map<String, GiftExtraInfo> a() {
                return this.a;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$UpdateExtraInfo;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "giftId", "", "extraInfo", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", "(JLcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;)V", "getExtraInfo", "()Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", "getGiftId", "()J", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$v */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class v extends b {
            private final long a;
            private final GiftExtraInfo b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public v(long j, GiftExtraInfo giftExtraInfo) {
                super(null);
                kotlin.jvm.internal.l.d(giftExtraInfo, "extraInfo");
                this.a = j;
                this.b = giftExtraInfo;
            }

            /* renamed from: a, reason: from getter */
            public final long getA() {
                return this.a;
            }

            /* renamed from: b, reason: from getter */
            public final GiftExtraInfo getB() {
                return this.b;
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$UserInteract;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$UserEvent;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$w */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class w extends b {
            public w() {
                super(null);
            }
        }

        /* compiled from: GiftStateMachineConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SyncListSuccessWithoutNotify;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "()V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$b$r */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class r extends b {
            public static final r a = new r();

            private r() {
                super(null);
            }
        }
    }

    /* compiled from: GiftStateMachineConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012*\b\u0002\u0010\u0005\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00030\u00060\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00030\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J+\u0010\u001a\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00030\u00060\u0006HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u001c\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00030\fHÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000fHÆ\u0003J\u0091\u0001\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032*\b\u0002\u0010\u0005\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00030\u00060\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00030\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010 \u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0013R!\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R3\u0010\u0005\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00030\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "", "giftPages", "", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "mGiftPanelMap", "", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "propPanels", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/PropPanel;", "mGiftAllList", "", "tabToPageMap", "isSend", "", "(Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Z)V", "getGiftPages", "()Ljava/util/List;", "()Z", "getMGiftAllList", "getMGiftPanelMap", "()Ljava/util/Map;", "getPropPanels", "getTabToPageMap", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o$d, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class GiftListData {

        /* renamed from: a, reason: from toString */
        private final List<GiftPage> giftPages;

        /* renamed from: b, reason: from toString */
        private final Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> mGiftPanelMap;

        /* renamed from: c, reason: from toString */
        private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> propPanels;

        /* renamed from: d, reason: from toString */
        private final List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> mGiftAllList;

        /* renamed from: e, reason: from toString */
        private final Map<Integer, Integer> tabToPageMap;

        /* renamed from: f, reason: from toString */
        private final boolean isSend;

        public GiftListData() {
            this(null, null, null, null, null, false, 63, null);
        }

        public static /* synthetic */ GiftListData a(GiftListData giftListData, List list, Map map, List list2, List list3, Map map2, boolean z, int i, Object obj) {
            List<GiftPage> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
            Map<Integer, Integer> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            if ((i & 1) != 0) {
                list4 = giftListData.giftPages;
            }
            List<GiftPage> list7 = list4;
            if ((i & 2) != 0) {
                map3 = giftListData.mGiftPanelMap;
            }
            Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> map5 = map3;
            if ((i & 4) != 0) {
                list5 = giftListData.propPanels;
            }
            List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list8 = list5;
            if ((i & 8) != 0) {
                list6 = giftListData.mGiftAllList;
            }
            List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> list9 = list6;
            if ((i & 16) != 0) {
                map4 = giftListData.tabToPageMap;
            }
            Map<Integer, Integer> map6 = map4;
            if ((i & 32) != 0) {
                z = giftListData.isSend;
            }
            return giftListData.a(list7, map5, list8, list9, map6, z);
        }

        public final GiftListData a(List<? extends GiftPage> list, Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> map, List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list2, List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> list3, Map<Integer, Integer> map2, boolean z) {
            List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            List list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            List list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(list4, "giftPages");
            kotlin.jvm.internal.l.d(map3, "mGiftPanelMap");
            kotlin.jvm.internal.l.d(list6, "mGiftAllList");
            kotlin.jvm.internal.l.d(map4, "tabToPageMap");
            return new GiftListData(list4, map3, list5, list6, map4, z);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, GiftListData.class)) {
                return false;
            }
            GiftListData giftListData = (GiftListData) ZeusTransformUtils.preCheckCast(other, GiftListData.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.giftPages, giftListData.giftPages) && kotlin.jvm.internal.l.a(this.mGiftPanelMap, giftListData.mGiftPanelMap) && kotlin.jvm.internal.l.a(this.propPanels, giftListData.propPanels) && kotlin.jvm.internal.l.a(this.mGiftAllList, giftListData.mGiftAllList) && kotlin.jvm.internal.l.a(this.tabToPageMap, giftListData.tabToPageMap) && this.isSend == giftListData.isSend;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            List<GiftPage> list = this.giftPages;
            int hashCode = (list != null ? list.hashCode() : 0) * 31;
            Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> map = this.mGiftPanelMap;
            int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
            List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list2 = this.propPanels;
            int hashCode3 = (hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
            List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> list3 = this.mGiftAllList;
            int hashCode4 = (hashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31;
            Map<Integer, Integer> map2 = this.tabToPageMap;
            int hashCode5 = (hashCode4 + (map2 != null ? map2.hashCode() : 0)) * 31;
            boolean z = this.isSend;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return hashCode5 + i;
        }

        public String toString() {
            return "GiftListData(giftPages=" + this.giftPages + ", mGiftPanelMap=" + this.mGiftPanelMap + ", propPanels=" + this.propPanels + ", mGiftAllList=" + this.mGiftAllList + ", tabToPageMap=" + this.tabToPageMap + ", isSend=" + this.isSend + ")";
        }

        public GiftListData(List<? extends GiftPage> list, Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> map, List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list2, List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> list3, Map<Integer, Integer> map2, boolean z) {
            List<GiftPage> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
            Map<Integer, Integer> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(list4, "giftPages");
            kotlin.jvm.internal.l.d(map3, "mGiftPanelMap");
            kotlin.jvm.internal.l.d(list6, "mGiftAllList");
            kotlin.jvm.internal.l.d(map4, "tabToPageMap");
            this.giftPages = list4;
            this.mGiftPanelMap = map3;
            this.propPanels = list5;
            this.mGiftAllList = list6;
            this.tabToPageMap = map4;
            this.isSend = z;
        }

        public /* synthetic */ GiftListData(List list, Map map, List list2, List list3, Map map2, boolean z, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite") : (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (i & 4) != 0 ? (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"), (i & 8) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite"), (i & 16) != 0 ? (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite") : (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"), (i & 32) != 0 ? false : z);
        }

        public final List<GiftPage> a() {
            return this.giftPages;
        }

        public final Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> b() {
            return this.mGiftPanelMap;
        }

        public final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> c() {
            return this.propPanels;
        }

        public final List<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> d() {
            return this.mGiftAllList;
        }

        public final Map<Integer, Integer> e() {
            return this.tabToPageMap;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getIsSend() {
            return this.isSend;
        }
    }
}
