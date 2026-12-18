package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import android.util.LongSparseArray;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.GiftStructInfo;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.manager.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.StateMachine;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import kotlin.u;

/* compiled from: GiftListViewModelNew.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u000b*\u0002\u001e!\u0018\u0000 Y2\u00020\u0001:\u0001YB\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010'\u001a\u00020\u0013H\u0016J\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00180)J\u0006\u0010*\u001a\u00020\rJ\u0018\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030,0)2\u0006\u0010-\u001a\u00020\u001aJ\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180)J\u0014\u0010/\u001a\u0006\u0012\u0002\b\u00030,2\u0006\u00100\u001a\u000201H\u0002J+\u00102\u001a\u00020\u00132!\u00103\u001a\u001d\u0012\u0013\u0012\u001104¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\u00130\u0011H\u0002J\u0010\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020<H\u0002J\u0016\u0010=\u001a\u00020\u00132\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?0)H\u0002J\u0010\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u000eH\u0014JC\u0010B\u001a\u00020\u00132\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00180)2\b\b\u0002\u0010D\u001a\u00020<2!\u00103\u001a\u001d\u0012\u0013\u0012\u001104¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\u00130\u0011H\u0002J\b\u0010E\u001a\u00020\u0013H\u0014J*\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020<2\b\b\u0002\u0010L\u001a\u00020<H\u0002J4\u0010M\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030,0)2\u0010\u0010N\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030,0O2\u0006\u0010P\u001a\u00020\u001a2\u0006\u0010Q\u001a\u00020<H\u0002J\b\u0010R\u001a\u00020\u0013H\u0002J\u0010\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020<H\u0002J\b\u0010U\u001a\u00020\u0013H\u0002J\"\u0010V\u001a\u00020<2\b\u0010W\u001a\u0004\u0018\u0001012\u0006\u0010I\u001a\u00020J2\u0006\u00109\u001a\u00020:H\u0002J\b\u0010X\u001a\u00020\u0013H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0010\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0017X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0010\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/AbsGiftViewModelNew;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "giftViewModelManager", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;Landroid/arch/lifecycle/LifecycleOwner;)V", "getGiftViewModelManager", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "listStateMachine", "Lcom/bytedance/android/livesdk/utils/StateMachine;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "listener", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mPositionMap", "", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "Landroid/util/LongSparseArray;", "", "getMPositionMap$livegift_impl_release", "()Ljava/util/Map;", "mSyncGiftListCallback", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew$mSyncGiftListCallback$1", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew$mSyncGiftListCallback$1;", "mSyncPropListCallback", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew$mSyncPropListCallback$1", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew$mSyncPropListCallback$1;", "toUser", "Lcom/bytedance/android/live/base/model/user/User;", "weakDataCenter", "Ljava/lang/ref/WeakReference;", "clear", "getDisplayList", "", "getListState", "getPageByTab", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "pageTab", "getPageList", "getWrappedGiftPanel", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "loadLocalList", "callback", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "Lkotlin/ParameterName;", "name", "giftData", "locateGift", "locateGiftInfo", "Lcom/bytedance/android/livesdk/chatroom/event/LocateGiftInfo;", "needLocateDefault", "", "notifySyncPropListSuccess", "props", "Lcom/bytedance/android/livesdk/gift/model/Prop;", "onAction", "event", "onLoadGiftPageListFinish", "giftPages", "isLocal", "postState", "searchGiftPanel", "needLocateGiftId", "", "selectType", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "stayWithCurrentPosition", "isSecondLocate", "sortPanelList", "panelList", "", "redPacketPosition", "isAscending", "syncGiftList", "syncProp", "needPost", "syncPropList", "tryLocateInPropAndGift", "targetGift", "updatePositionMap", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftListViewModelNew extends AbsGiftViewModelNew {
    public static final a a = new a(null);
    private final Map<GiftPage, LongSparseArray<Integer>> b;
    private final c c;
    private final d d;
    private User e;
    private final WeakReference<com.bytedance.ies.sdk.widgets.a> f;
    private final Function1<bm.e<? extends GiftStateMachineConfig.e, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f>, ab> g;
    private final bm<GiftStateMachineConfig.e, GiftStateMachineConfig.b, GiftStateMachineConfig.f> h;
    private final com.bytedance.ies.sdk.widgets.a i;
    private final r j;

    /* compiled from: GiftListViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$ListState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<bm.e<? extends GiftStateMachineConfig.e, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f>, ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.e) ZeusTransformUtils.preCheckCast(obj, bm.e.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.e<? extends GiftStateMachineConfig.e, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f> eVar) {
            l.d(eVar, "it");
            if (!ZeusTransformUtils.instanceOf(eVar, bm.e.b.class)) {
                eVar = null;
            }
            bm.e.b bVar = (bm.e.b) ZeusTransformUtils.preCheckCast(eVar, bm.e.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                GiftStateMachineConfig.f fVar = (GiftStateMachineConfig.f) ZeusTransformUtils.preCheckCast(bVar.d(), GiftStateMachineConfig.f.class, "com.byted.broadcast.lite");
                if (l.a(fVar, GiftStateMachineConfig.f.b_.a)) {
                    GiftListViewModelNew.this.e();
                } else if (l.a(fVar, GiftStateMachineConfig.f.c_.a)) {
                    GiftListViewModelNew.this.e();
                } else if (ZeusTransformUtils.instanceOf(fVar, GiftStateMachineConfig.f.d_.class)) {
                    GiftListViewModelNew.this.a(((GiftStateMachineConfig.f.d) ZeusTransformUtils.preCheckCast(fVar, GiftStateMachineConfig.f.d_.class, "com.byted.broadcast.lite")).getA());
                }
            }
        }
    }

    /* compiled from: GiftListViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function1<GiftStateMachineConfig.GiftListData, ab> {
        final /* synthetic */ GiftStateMachineConfig.b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(GiftStateMachineConfig.b bVar) {
            super(1);
            this.b = bVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GiftStateMachineConfig.GiftListData) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.GiftListData.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GiftStateMachineConfig.GiftListData giftListData) {
            l.d(giftListData, "it");
            ((GiftStateMachineConfig.b.p) ZeusTransformUtils.preCheckCast(this.b, GiftStateMachineConfig.b.p.class, "com.byted.broadcast.lite")).a(giftListData);
            GiftPage.updatePageNameMap(giftListData.a());
            GiftListViewModelNew.this.h.a(this.b);
            GiftListViewModelNew.this.c.a(((GiftStateMachineConfig.b.p) ZeusTransformUtils.preCheckCast(this.b, GiftStateMachineConfig.b.p.class, "com.byted.broadcast.lite")).getC());
            if (((GiftStateMachineConfig.b.p) ZeusTransformUtils.preCheckCast(this.b, GiftStateMachineConfig.b.p.class, "com.byted.broadcast.lite")).getB()) {
                return;
            }
            GiftListViewModelNew.this.j();
        }
    }

    public static final /* synthetic */ void a(GiftListViewModelNew giftListViewModelNew, List list) {
        giftListViewModelNew.a((List<? extends Prop>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: i, reason: from getter */
    public final r getJ() {
        return this.j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftListViewModelNew(com.bytedance.ies.sdk.widgets.a r3, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r r4, androidx.lifecycle.LifecycleOwner r5) {
        /*
            r2 = this;
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
            java.lang.String r0 = "giftViewModelManager"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r5)
            r2.i = r3
            r2.j = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.Class<java.util.Map> r5 = java.util.Map.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            java.util.Map r4 = (java.util.Map) r4
            r2.b = r4
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$c r4 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$c
            r4.<init>()
            r2.c = r4
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$d r4 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$d
            r4.<init>()
            r2.d = r4
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r3)
            r2.f = r5
            com.bytedance.android.livesdk.gift.platform.core.manager.f r3 = com.bytedance.android.livesdk.gift.platform.core.manager.f.a()
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.core.manager.f$a> r5 = com.bytedance.android.livesdk.gift.platform.core.manager.f.a_.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.livesdk.gift.platform.core.manager.f$a r4 = (com.bytedance.android.livesdk.gift.platform.core.manager.f.a) r4
            r3.a(r4)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$b r3 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$b
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function1> r4 = kotlin.jvm.functions.Function1.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.g = r3
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o r4 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.a
            com.bytedance.android.livesdk.utils.StateMachine r3 = r4.b(r3)
            r2.h = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftListViewModelNew.<init>(com.bytedance.ies.sdk.widgets.a, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.r, androidx.lifecycle.LifecycleOwner):void");
    }

    /* compiled from: GiftListViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew$Companion;", "", "()V", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: GiftListViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew$mSyncGiftListCallback$1", "Lcom/bytedance/android/live/gift/SyncGiftListCallback;", "notifyUi", "", "getNotifyUi", "()Z", "setNotifyUi", "(Z)V", "onSyncGiftFailure", "", "onSyncGiftPageListFinish", "giftPages", "", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.bytedance.android.live.gift.e {
        private boolean b = true;

        /* compiled from: GiftListViewModelNew.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "invoke", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew$mSyncGiftListCallback$1$onSyncGiftFailure$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends m implements Function1<GiftStateMachineConfig.GiftListData, ab> {
            a() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((GiftStateMachineConfig.GiftListData) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.GiftListData.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(GiftStateMachineConfig.GiftListData giftListData) {
                l.d(giftListData, "it");
                GiftListViewModelNew.this.h.a(new GiftStateMachineConfig.b.q(giftListData));
            }
        }

        /* compiled from: GiftListViewModelNew.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$GiftListData;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b extends m implements Function1<GiftStateMachineConfig.GiftListData, ab> {
            b() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((GiftStateMachineConfig.GiftListData) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.GiftListData.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(GiftStateMachineConfig.GiftListData giftListData) {
                l.d(giftListData, "it");
                GiftListViewModelNew.this.h.a(new GiftStateMachineConfig.b.q(giftListData));
            }
        }

        c() {
        }

        public final void a(boolean z) {
            this.b = z;
        }

        public void a(List<? extends GiftPage> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "giftPages");
            if (!this.b) {
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(GiftListViewModelNew.this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).a(), Collection.class, "com.byted.broadcast.lite");
                if (!(collection == null || collection.isEmpty())) {
                    GiftListViewModelNew.this.h.a(GiftStateMachineConfig.b.r.a);
                    return;
                }
            }
            GiftListViewModelNew.a(GiftListViewModelNew.this, list2, false, (Function1) ZeusTransformUtils.preCheckCast(new b(), Function1.class, "com.byted.broadcast.lite"), 2, null);
        }

        public void a() {
            GiftStateMachineConfig.GiftListData a2;
            List<GiftPage> a3;
            if (this.b) {
                GiftStateMachineConfig.e eVar = (GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(GiftListViewModelNew.this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite");
                if (!ZeusTransformUtils.instanceOf(eVar, GiftStateMachineConfig.e.c.class) || (a2 = ((GiftStateMachineConfig.e.c) ZeusTransformUtils.preCheckCast(eVar, GiftStateMachineConfig.e.c.class, "com.byted.broadcast.lite")).getA()) == null || (a3 = a2.a()) == null) {
                    return;
                }
                GiftListViewModelNew.a(GiftListViewModelNew.this, a3, false, (Function1) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite"), 2, null);
                return;
            }
            GiftListViewModelNew.this.h.a(GiftStateMachineConfig.b.r.a);
        }
    }

    public final Map<GiftPage, LongSparseArray<Integer>> d() {
        return this.b;
    }

    /* compiled from: GiftListViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew$mSyncPropListCallback$1", "Lcom/bytedance/android/livesdk/gift/platform/core/manager/PropManager$SyncPropListListener;", "onSyncPropListFailed", "", "onSyncPropListSuccess", "props", "", "Lcom/bytedance/android/livesdk/gift/model/Prop;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements glide.a {
        d() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.manager.f.a
        public void a() {
            GiftListViewModelNew.a(GiftListViewModelNew.this, (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.manager.f.a
        public void a(List<Prop> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            GiftListViewModelNew giftListViewModelNew = GiftListViewModelNew.this;
            if (list2 == null) {
                list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            GiftListViewModelNew.a(giftListViewModelNew, list2);
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Object y = ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            Comparable comparable = (Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e()), Comparable.class, "com.byted.broadcast.lite");
            Object y2 = ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(t2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).y();
            if (y2 != null) {
                return kotlin.a.a.a(comparable, (Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y2, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e()), Comparable.class, "com.byted.broadcast.lite"));
            }
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            if (ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.g.class) || ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.d.class)) {
                e();
            }
        }
    }

    private final void a(Function1<? super GiftStateMachineConfig.GiftListData, ab> function1) {
        List<GiftPage> giftPageList;
        Function1<? super GiftStateMachineConfig.GiftListData, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        GiftManager inst = GiftManager.inst();
        l.b(inst, "GiftManager.inst()");
        if (inst.isGiftListLoaded()) {
            if (!this.j.p()) {
                GiftManager inst2 = GiftManager.inst();
                l.b(inst2, "GiftManager.inst()");
                giftPageList = inst2.getGiftPageList();
                l.b(giftPageList, "GiftManager.inst().giftPageList");
            } else {
                if (this.e == null) {
                    function12.invoke(new GiftStateMachineConfig.GiftListData(null, null, null, null, null, false, 63, null));
                    return;
                }
                GiftManager inst3 = GiftManager.inst();
                User user = this.e;
                giftPageList = inst3.getGiftPageList(user != null ? Long.valueOf(user.getLiveRoomId()) : null);
                l.b(giftPageList, "GiftManager.inst().getGi…eList(toUser?.liveRoomId)");
            }
            a((List<? extends GiftPage>) giftPageList, true, function12);
            return;
        }
        function12.invoke(new GiftStateMachineConfig.GiftListData(null, null, ((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).b(), null, null, false, 59, null));
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.l$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Object y = ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(t2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            Comparable comparable = (Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e()), Comparable.class, "com.byted.broadcast.lite");
            Object y2 = ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).y();
            if (y2 != null) {
                return kotlin.a.a.a(comparable, (Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y2, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e()), Comparable.class, "com.byted.broadcast.lite"));
            }
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
        }
    }

    private final void a(List<? extends Prop> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite");
            if (prop.count > 0 || prop.propType == 4) {
                list3.add(new com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g(prop));
            }
        }
        this.h.a(new GiftStateMachineConfig.b.t(list3, false, false, 6, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        String str;
        String str2;
        Boolean bool;
        com.bytedance.ies.sdk.widgets.a aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(this.f.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite");
        boolean z = false;
        if (aVar != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) != null) {
            z = bool.booleanValue();
        }
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            if (this.j.p()) {
                this.e = this.j.f();
                GiftManager inst = GiftManager.inst();
                com.bytedance.android.live.gift.e eVar = (com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(this.c, com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite");
                long id = currentRoom.getId();
                User user = this.e;
                long liveRoomId = user != null ? user.getLiveRoomId() : 0L;
                if (currentRoom.getOwner() != null) {
                    User owner = currentRoom.getOwner();
                    l.b(owner, "room.owner");
                    str2 = owner.getSecUid();
                } else {
                    str2 = "";
                }
                User user2 = this.e;
                inst.syncGiftList(eVar, id, liveRoomId, 4, 3, z, str2, user2 != null ? user2.getSecUid() : null);
                return;
            }
            GiftManager inst2 = GiftManager.inst();
            com.bytedance.android.live.gift.e eVar2 = (com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(this.c, com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite");
            long id2 = currentRoom.getId();
            if (currentRoom.getOwner() != null) {
                User owner2 = currentRoom.getOwner();
                l.b(owner2, "room.owner");
                str = owner2.getSecUid();
            } else {
                str = "";
            }
            inst2.syncGiftList(eVar2, id2, 3, z, str);
        }
    }

    private final void k() {
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            com.bytedance.android.livesdk.gift.platform.core.manager.f.a().b(currentRoom.getId());
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftViewModelNew
    public void c() {
        super.c();
        com.bytedance.android.livesdk.gift.platform.core.manager.f.a().b((glide.a) ZeusTransformUtils.preCheckCast(this.d, glide.a_.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void a(GiftListViewModelNew giftListViewModelNew, List list, boolean z, Function1 function1, int i, Object obj) {
        List<? extends GiftPage> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Function1<? super GiftStateMachineConfig.GiftListData, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            z = false;
        }
        giftListViewModelNew.a(list2, z, function12);
    }

    private final void a(List<? extends GiftPage> list, boolean z, Function1<? super GiftStateMachineConfig.GiftListData, ab> function1) {
        boolean z2;
        Map<GiftPluginType, IGiftPlugin> map;
        boolean z3;
        Map<GiftPluginType, IGiftPlugin> map2;
        GiftContext a2;
        q<Map<Long, GiftStructInfo>> m;
        Map map3;
        Boolean bool;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        GiftStateMachineConfig.GiftListData giftListData = new GiftStateMachineConfig.GiftListData(null, null, null, null, null, false, 63, null);
        com.bytedance.ies.sdk.widgets.a aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(this.f.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite");
        boolean booleanValue = (aVar == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue();
        IGiftInternalService b2 = com.bytedance.android.livesdk.gift.util.a.b();
        Map<GiftPluginType, IGiftPlugin> e2 = b2 != null ? b2.e() : null;
        int i = -1;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            if (!Lists.isEmpty(giftPage.gifts)) {
                if (this.j.b() || this.j.u()) {
                    GiftManager.filterNotSupportGift((Collection) ZeusTransformUtils.preCheckCast(giftPage.gifts, Collection.class, "com.byted.broadcast.lite"), booleanValue);
                } else {
                    GiftManager.filterInteractNotSupportGift((Collection) ZeusTransformUtils.preCheckCast(giftPage.gifts, Collection.class, "com.byted.broadcast.lite"), booleanValue);
                }
                GiftManager.filterNotDisplayedOnPanel((Collection) ZeusTransformUtils.preCheckCast(giftPage.gifts, Collection.class, "com.byted.broadcast.lite"));
                GiftManager.inst().filterEffectGift((Collection) ZeusTransformUtils.preCheckCast(giftPage.gifts, Collection.class, "com.byted.broadcast.lite"));
                if (e2 != null) {
                    Iterator<IGiftPlugin> it2 = e2.values().iterator();
                    while (it2.hasNext()) {
                        ((IGiftPlugin) ZeusTransformUtils.preCheckCast(it2.next(), IGiftPlugin.class, "com.byted.broadcast.lite")).a(giftPage);
                    }
                }
                if (giftPage.pageType != 5) {
                    List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                    Iterator<com.bytedance.android.livesdk.gift.model.c> it3 = giftPage.gifts.iterator();
                    while (it3.hasNext()) {
                        com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                        if (z || (a2 = com.bytedance.android.livesdk.gift.util.a.a()) == null || (m = a2.m()) == null || (map3 = (Map) ZeusTransformUtils.preCheckCast(m.c(), Map.class, "com.byted.broadcast.lite")) == null) {
                            z3 = booleanValue;
                            map2 = e2;
                        } else {
                            l.b(cVar, "gift");
                            z3 = booleanValue;
                            map2 = e2;
                        }
                        l.b(cVar, "gift");
                        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a3 = a(cVar);
                        a3.b = giftPage.pageType;
                        if (cVar.getType() == 3) {
                            i = list3.size();
                        }
                        list3.add(a3);
                        booleanValue = z3;
                        e2 = map2;
                    }
                    z2 = booleanValue;
                    map = e2;
                    giftListData.b().put(giftPage, ak.c(new n[]{t.a(0, list3), t.a(1, a(list3, i, true)), t.a(2, a(list3, i, false))}));
                    if (giftPage.display) {
                        giftListData.d().add(list3);
                        giftListData.e().put(Integer.valueOf(giftPage.pageType), Integer.valueOf(giftListData.d().size() - 1));
                    }
                    l();
                    booleanValue = z2;
                    e2 = map;
                }
            }
            z2 = booleanValue;
            map = e2;
            booleanValue = z2;
            e2 = map;
        }
        giftListData.e().put(5, Integer.valueOf(giftListData.d().size()));
        GiftStateMachineConfig.GiftListData a4 = GiftStateMachineConfig.GiftListData.a(giftListData, list2, null, ((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).b(), null, null, false, 58, null);
        if (com.bytedance.android.livesdk.gift.util.f.c() == 0) {
            GiftPage giftPage2 = (GiftPage) ZeusTransformUtils.preCheckCast(s.c(list2, 0), GiftPage.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.C0119b(giftPage2 != null ? giftPage2.pageType : 0, true, false, false, false, 20, null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
        function12.invoke(a4);
    }

    private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a(List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> list, int i, boolean z) {
        List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> d2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(s.c(list2, i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
        if (z) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(s.a((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite"), (Comparator) ZeusTransformUtils.preCheckCast(new f(), Comparator.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj : iterable) {
                Object y = ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).y();
                if (y == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                }
                if (((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() != 3) {
                    collection.add(obj);
                }
            }
            d2 = s.d((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite"));
        } else {
            Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(s.a((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite"), (Comparator) ZeusTransformUtils.preCheckCast(new g(), Comparator.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite");
            Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj2 : iterable2) {
                Object y2 = ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).y();
                if (y2 == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                }
                if (((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y2, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() != 3) {
                    collection2.add(obj2);
                }
            }
            d2 = s.d((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite"));
        }
        if (bVar != null) {
            d2.add(i, bVar);
        }
        return d2;
    }

    private final void l() {
        Set<GiftPage> keySet;
        List list;
        Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> c2 = ((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).c();
        if (c2 == null || (keySet = c2.keySet()) == null) {
            return;
        }
        this.b.clear();
        Iterator<GiftPage> it = keySet.iterator();
        while (it.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            Map map = (Map) ZeusTransformUtils.preCheckCast(c2.get(giftPage), Map.class, "com.byted.broadcast.lite");
            if (map == null || (list = (List) ZeusTransformUtils.preCheckCast(map.get(Integer.valueOf(com.bytedance.android.livesdk.gift.util.f.b(giftPage.pageType))), List.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            if (!Lists.isEmpty(list)) {
                LongSparseArray<Integer> longSparseArray = new LongSparseArray<>();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(list.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                    if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                        longSparseArray.append(bVar.s(), Integer.valueOf(i + 1));
                    }
                }
                this.b.put(giftPage, longSparseArray);
            }
        }
    }

    private final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a(com.bytedance.android.livesdk.gift.model.c cVar) {
        Map<GiftPluginType, IGiftPlugin> e2;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<com.bytedance.android.livesdk.gift.model.c> b2 = ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).b(cVar);
        IGiftInternalService b3 = com.bytedance.android.livesdk.gift.util.a.b();
        if (b3 != null && (e2 = b3.e()) != null) {
            Iterator<IGiftPlugin> it = e2.values().iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a2 = ((IGiftPlugin) ZeusTransformUtils.preCheckCast(it.next(), IGiftPlugin.class, "com.byted.broadcast.lite")).a(cVar);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return b2;
    }

    private final void a(LocateGiftInfo locateGiftInfo) {
        GiftPage giftPage;
        List<com.bytedance.android.livesdk.gift.model.c> list;
        com.bytedance.android.livesdk.gift.model.c cVar;
        w<GiftContext.DefaultGiftStruct> p;
        GiftContext.DefaultGiftStruct defaultGiftStruct;
        b.a aVar = b.a.LOCATED;
        if (a(locateGiftInfo.getTargetGift(), aVar, locateGiftInfo)) {
            return;
        }
        int actionWhenNotExist = locateGiftInfo.getActionWhenNotExist();
        if (actionWhenNotExist == 1) {
            au.a(locateGiftInfo.getTipsWhenNotExist());
            return;
        }
        if (actionWhenNotExist == 2 && m()) {
            com.bytedance.android.livesdk.gift.model.c cVar2 = new com.bytedance.android.livesdk.gift.model.c();
            GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
            cVar2.a((a2 == null || (p = a2.p()) == null || (defaultGiftStruct = (GiftContext.DefaultGiftStruct) ZeusTransformUtils.preCheckCast(p.a(), GiftContext.DefaultGiftStruct.class, "com.byted.broadcast.lite")) == null) ? this.j.o() : defaultGiftStruct.getGiftId());
            if (a(cVar2, aVar, locateGiftInfo) || (giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(s.c(f(), 0), GiftPage.class, "com.byted.broadcast.lite")) == null || (list = giftPage.gifts) == null || (cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(s.c(list, 0), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            a(cVar.d(), b.a.DEFAULT_SELECTED, locateGiftInfo.getStayWithCurrentPosition(), locateGiftInfo.isSecondLocate());
        }
    }

    private final boolean m() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_GIFT_SELECT_AND_DOODLE_SETTING;
        l.b(settingKey, "LiveSettingKeys.LIVE_GIF…SELECT_AND_DOODLE_SETTING");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        return ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 3)) && this.j.k() && this.j.r();
    }

    private final boolean a(com.bytedance.android.livesdk.gift.model.c cVar, b.a aVar, LocateGiftInfo locateGiftInfo) {
        if (cVar == null) {
            return false;
        }
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> it = ((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).b().iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g gVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(gVar.y(), Prop.class)) {
                Prop prop = (Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite");
                if (prop == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
                }
                if (prop.gift != null) {
                    com.bytedance.android.livesdk.gift.model.c cVar2 = prop.gift;
                    l.b(cVar2, "prop.gift");
                    if (cVar2.d() > 0) {
                        com.bytedance.android.livesdk.gift.model.c cVar3 = prop.gift;
                        l.b(cVar3, "prop.gift");
                        if (cVar3.d() == cVar.d() && prop.count > 0) {
                            gVar.b(true);
                            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.C0119b(5, true, false, false, false, 28, null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
                            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.l((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(gVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite"), aVar, false, false, 12, null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
                            return true;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return a(cVar.d(), aVar, locateGiftInfo.getStayWithCurrentPosition(), locateGiftInfo.isSecondLocate());
    }

    private final boolean a(long j, b.a aVar, boolean z, boolean z2) {
        Map<GiftPage, Map<Integer, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>>> c2 = ((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).c();
        List<GiftPage> a2 = ((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).a();
        if (a2 != null) {
            Iterator<GiftPage> it = a2.iterator();
            while (it.hasNext()) {
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage.display) {
                    Map map = (Map) ZeusTransformUtils.preCheckCast(c2.get(giftPage), Map.class, "com.byted.broadcast.lite");
                    List list = map != null ? (List) ZeusTransformUtils.preCheckCast(map.get(0), List.class, "com.byted.broadcast.lite") : null;
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                            if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                                Object y = bVar.y();
                                if (y == null) {
                                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                                }
                                if (((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d() == j) {
                                    Object y2 = bVar.y();
                                    if (y2 == null) {
                                        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                                    }
                                    if (((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y2, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() == 3) {
                                        return false;
                                    }
                                    bVar.b(true);
                                    com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.C0119b(giftPage.pageType, false, false, false, false, 22, null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
                                    com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.l(bVar, aVar, z, z2), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
                                    return true;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    public void e() {
        a().setValue(this.h.a());
    }

    public final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a(int i) {
        List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> list;
        List<GiftPage> a2 = ((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).a();
        if (i == 5) {
            List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> b2 = ((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).b();
            return b2 != null ? b2 : (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        if (a2 != null) {
            Iterator<GiftPage> it = a2.iterator();
            while (it.hasNext()) {
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage.pageType == i) {
                    Map map = (Map) ZeusTransformUtils.preCheckCast(((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).c().get(giftPage), Map.class, "com.byted.broadcast.lite");
                    return (map == null || (list = (List) ZeusTransformUtils.preCheckCast(map.get(Integer.valueOf(com.bytedance.android.livesdk.gift.util.f.b(i))), List.class, "com.byted.broadcast.lite")) == null) ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : list;
                }
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public final List<GiftPage> f() {
        List<GiftPage> a2 = ((GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite")).a();
        return a2 != null ? a2 : (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftViewModelNew
    public void a(GiftStateMachineConfig.b bVar) {
        l.d(bVar, "event");
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.p.class)) {
            if (((GiftStateMachineConfig.b.p) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.p.class, "com.byted.broadcast.lite")).getD()) {
                this.h.a(bVar);
                this.c.a(((GiftStateMachineConfig.b.p) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.p.class, "com.byted.broadcast.lite")).getC());
                j();
                return;
            }
            a((Function1<? super GiftStateMachineConfig.GiftListData, ab>) ZeusTransformUtils.preCheckCast(new e(bVar), Function1.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.s.class)) {
            k();
        } else if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.f.class)) {
            a(((GiftStateMachineConfig.b.f) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.f.class, "com.byted.broadcast.lite")).getA());
        }
    }

    public final List<GiftPage> g() {
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(f(), Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            if (((GiftPage) ZeusTransformUtils.preCheckCast(obj, GiftPage.class, "com.byted.broadcast.lite")).display) {
                collection.add(obj);
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    public final GiftStateMachineConfig.e h() {
        return (GiftStateMachineConfig.e) ZeusTransformUtils.preCheckCast(this.h.a(), GiftStateMachineConfig.e.class, "com.byted.broadcast.lite");
    }
}
