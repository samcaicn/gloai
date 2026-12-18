package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import android.util.Log;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraList;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bg;
import com.bytedance.android.livesdk.utils.StateMachine;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: GiftExtraViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0001'B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\fH\u0014J\b\u0010\u001b\u001a\u00020\u0011H\u0014J\u0016\u0010\u001c\u001a\u00020\u00112\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001eJ=\u0010\u001c\u001a\u00020\u00112\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001e2#\u0010 \u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010!¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00110\u000fJ\u0010\u0010%\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u000e\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftExtraViewModel;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/AbsGiftViewModelNew;", "giftViewModelManager", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;Landroid/arch/lifecycle/LifecycleOwner;)V", "getGiftViewModelManager", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "listStateMachine", "Lcom/bytedance/android/livesdk/utils/StateMachine;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "listener", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "", "getExtrasMap", "", "", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", "getGiftExtraInfoById", "giftId", "", "onAction", "event", "postState", "syncGiftExtra", "giftIds", "", "ids", "callback", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraList;", "Lkotlin/ParameterName;", "name", "giftExtras", "transitionState", "giftExtraList", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftExtraViewModel extends AbsGiftViewModelNew {
    public static final a a = new a(null);
    private final Function1<bm.e<? extends GiftStateMachineConfig.c, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f>, ab> b;
    private final bm<GiftStateMachineConfig.c, GiftStateMachineConfig.b, GiftStateMachineConfig.f> c;
    private final r d;

    /* compiled from: GiftExtraViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftExtraState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<bm.e<? extends GiftStateMachineConfig.c, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f>, ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.e) ZeusTransformUtils.preCheckCast(obj, bm.e.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.e<? extends GiftStateMachineConfig.c, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f> eVar) {
            l.d(eVar, "it");
            if (!ZeusTransformUtils.instanceOf(eVar, bm.e.b.class)) {
                eVar = null;
            }
            bm.e.b bVar = (bm.e.b) ZeusTransformUtils.preCheckCast(eVar, bm.e.b.class, "com.byted.broadcast.lite");
            if (bVar == null || !l.a((GiftStateMachineConfig.f) ZeusTransformUtils.preCheckCast(bVar.d(), GiftStateMachineConfig.f.class, "com.byted.broadcast.lite"), GiftStateMachineConfig.f.b_.a)) {
                return;
            }
            GiftExtraViewModel.this.d();
        }
    }

    /* compiled from: GiftExtraViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraList;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<GiftExtraList, ab> {
        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GiftExtraList) ZeusTransformUtils.preCheckCast(obj, GiftExtraList.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GiftExtraList giftExtraList) {
            GiftExtraViewModel.this.a(giftExtraList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftExtraViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraList;", "accept", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftExtraViewModel$syncGiftExtra$3$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<GiftExtraList>> {
        final /* synthetic */ GiftExtraViewModel a;
        final /* synthetic */ List b;
        final /* synthetic */ Function1 c;

        d(GiftExtraViewModel giftExtraViewModel, List list, Function1 function1) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = giftExtraViewModel;
            this.b = list2;
            this.c = function12;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<GiftExtraList> dVar) {
            this.c.invoke(dVar != null ? (GiftExtraList) ZeusTransformUtils.preCheckCast(dVar.data, GiftExtraList.class, "com.byted.broadcast.lite") : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftExtraViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraList;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends m implements Function1<GiftExtraList, ab> {
        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GiftExtraList) ZeusTransformUtils.preCheckCast(obj, GiftExtraList.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GiftExtraList giftExtraList) {
            GiftExtraViewModel.this.a(giftExtraList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftExtraViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraList;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends m implements Function1<GiftExtraList, ab> {
        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GiftExtraList) ZeusTransformUtils.preCheckCast(obj, GiftExtraList.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GiftExtraList giftExtraList) {
            GiftExtraViewModel.this.a(giftExtraList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftExtraViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "error", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            StringBuilder sb = new StringBuilder();
            sb.append("=======error======");
            sb.append(th != null ? th.getMessage() : null);
            Log.e("GiftManager", sb.toString());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftExtraViewModel(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r r3, androidx.lifecycle.LifecycleOwner r4) {
        /*
            r2 = this;
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            androidx.lifecycle.LifecycleOwner r4 = (androidx.lifecycle.LifecycleOwner) r4
            java.lang.String r0 = "giftViewModelManager"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r4)
            r2.d = r3
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h$b r3 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h$b
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function1> r4 = kotlin.jvm.functions.Function1.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.b = r3
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o r4 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.a
            com.bytedance.android.livesdk.utils.StateMachine r3 = r4.d(r3)
            r2.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftExtraViewModel.<init>(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.r, androidx.lifecycle.LifecycleOwner):void");
    }

    /* compiled from: GiftExtraViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftExtraViewModel$Companion;", "", "()V", "REQUEST_EXTRA_WHEN_OPEN_GIFTDIALOG", "", "REQUEST_EXTRA_WHEN_SELECT_GIFT", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftViewModelNew
    public void a(GiftStateMachineConfig.b bVar) {
        l.d(bVar, "event");
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.h.class)) {
            a(this, null, (Function1) ZeusTransformUtils.preCheckCast(new c(), Function1.class, "com.byted.broadcast.lite"), 1, null);
        } else if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.v.class)) {
            this.c.a(bVar);
        }
    }

    public final GiftExtraInfo a(long j) {
        Map<String, GiftExtraInfo> a2 = ((GiftStateMachineConfig.c) ZeusTransformUtils.preCheckCast(this.c.a(), GiftStateMachineConfig.c.class, "com.byted.broadcast.lite")).a();
        if (a2 != null) {
            return (GiftExtraInfo) ZeusTransformUtils.preCheckCast(a2.get(String.valueOf(j)), GiftExtraInfo.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void d() {
        a().setValue(this.c.a());
    }

    public final Map<String, GiftExtraInfo> e() {
        return ((GiftStateMachineConfig.c) ZeusTransformUtils.preCheckCast(this.c.a(), GiftStateMachineConfig.c.class, "com.byted.broadcast.lite")).a();
    }

    public final void a(List<Long> list) {
        List<Long> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.size() <= 0) {
            a(this, null, (Function1) ZeusTransformUtils.preCheckCast(new e(), Function1.class, "com.byted.broadcast.lite"), 1, null);
        } else {
            a(list2, (Function1<? super GiftExtraList, ab>) ZeusTransformUtils.preCheckCast(new f(), Function1.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(GiftExtraList giftExtraList) {
        Map map;
        GiftContext a2;
        q<Map<Long, Long>> o;
        Map map2;
        if (giftExtraList != null) {
            Map<String, GiftExtraInfo> a3 = ((GiftStateMachineConfig.c) ZeusTransformUtils.preCheckCast(this.c.a(), GiftStateMachineConfig.c.class, "com.byted.broadcast.lite")).a();
            if (a3 == null || (map = ak.c(a3)) == null) {
                map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            }
            List<GiftExtraInfo> giftExtras = giftExtraList.getGiftExtras();
            l.b(giftExtras, "extraList.giftExtras");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(giftExtras, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                GiftExtraInfo giftExtraInfo = (GiftExtraInfo) ZeusTransformUtils.preCheckCast(it.next(), GiftExtraInfo.class, "com.byted.broadcast.lite");
                String valueOf = String.valueOf(giftExtraInfo.giftId);
                l.b(giftExtraInfo, "it");
                map.put(valueOf, giftExtraInfo);
                SubscribeGiftPackInfo subscribeGiftPackInfo = giftExtraInfo.subscribeGiftPackInfo;
                if (subscribeGiftPackInfo != null && (a2 = com.bytedance.android.livesdk.gift.util.a.a()) != null && (o = a2.o()) != null && (map2 = (Map) ZeusTransformUtils.preCheckCast(o.c(), Map.class, "com.byted.broadcast.lite")) != null) {
                }
            }
            this.c.a(new GiftStateMachineConfig.b.o(map));
        }
    }

    public static /* synthetic */ void a(GiftExtraViewModel giftExtraViewModel, List list, Function1 function1, int i, Object obj) {
        List<Long> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Function1<? super GiftExtraList, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            list2 = (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite");
        }
        giftExtraViewModel.a(list2, function12);
    }

    public final void a(List<Long> list, Function1<? super GiftExtraList, ab> function1) {
        w<Room> a2;
        String str;
        String id;
        List list2;
        List<com.bytedance.android.livesdk.gift.model.c> list3;
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "callback");
        com.bytedance.live.datacontext.DataContext a3 = j.a(RoomContext.class);
        if (!ZeusTransformUtils.instanceOf(a3, RoomContext.class)) {
            a3 = null;
        }
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a3, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext == null || (a2 = roomContext.a()) == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        List<GiftPage> giftPageList = GiftManager.inst().getGiftPageList();
        boolean z = true;
        if (list4 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                long longValue = ((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, "com.byted.broadcast.lite")).longValue();
                if (z) {
                    sb.append(longValue);
                    z = false;
                } else {
                    sb.append(",");
                    sb.append(longValue);
                }
            }
        } else if (giftPageList != null) {
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(giftPageList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            boolean z2 = true;
            while (it2.hasNext()) {
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it2.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage == null || (list3 = giftPage.gifts) == null) {
                    list2 = null;
                } else {
                    Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite");
                    Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                    for (Object obj : iterable) {
                        com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                        l.b(cVar, "it");
                        if ((cVar.M() & 1) == 1) {
                            collection.add(obj);
                        }
                    }
                    list2 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
                }
                if (list2 != null) {
                    Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it3.hasNext()) {
                        com.bytedance.android.livesdk.gift.model.c cVar2 = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                        if (z2) {
                            l.b(cVar2, "gift");
                            sb.append(cVar2.d());
                            z2 = false;
                        } else {
                            sb.append(",");
                            l.b(cVar2, "gift");
                            sb.append(cVar2.d());
                        }
                    }
                }
            }
        }
        if (sb.length() <= 0) {
            function12.invoke(new GiftExtraList());
            return;
        }
        long id2 = ((Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")).getId();
        User owner = ((Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")).getOwner();
        String str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        if (owner == null || (str = owner.getId()) == null) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        if (this.d.p()) {
            User f2 = this.d.f();
            id2 = f2 != null ? f2.getLiveRoomId() : 0L;
            User f3 = this.d.f();
            if (f3 == null || (str = f3.getId()) == null) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
        }
        long j = id2;
        User owner2 = ((Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")).getOwner();
        if (owner2 != null && (id = owner2.getId()) != null) {
            str2 = id;
        }
        getC().add(((GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite")).getGiftExtraInfo(sb.toString(), j, bg.a(str), bg.a(str2), ((Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")).getId()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(this, list4, function12), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite")));
    }
}
