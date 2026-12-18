package com.bytedance.android.livesdk.ceremony.viewmodel;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ceremony.model.DynamicBorderModel;
import com.bytedance.android.livesdk.ceremony.model.StaticBorderModel;
import com.bytedance.android.livesdk.ceremony.model.VerticalPrizeNoticeModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.ai;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.cv;
import com.bytedance.android.livesdk.message.model.dd;
import com.bytedance.android.livesdk.message.model.dt;
import com.bytedance.android.livesdk.message.model.dz;
import com.bytedance.android.livesdk.message.model.ea;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: CeremonyViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001=B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010'\u001a\u00020(J\n\u0010)\u001a\u0004\u0018\u00010\u001cH\u0002J\u0010\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020/H\u0002J\u0006\u00100\u001a\u00020(J\u0018\u00101\u001a\u00020(2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u00020(H\u0014J\u0012\u00107\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u000108H\u0016J\u0018\u00109\u001a\u00020(2\b\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010<\u001a\u00020;R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0019\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016¨\u0006>"}, d2 = {"Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "assetManager", "Lcom/bytedance/android/livesdk/gift/platform/business/effect/assets/IAssetsManager;", "getAssetManager", "()Lcom/bytedance/android/livesdk/gift/platform/business/effect/assets/IAssetsManager;", "assetManager$delegate", "Lkotlin/Lazy;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "dynamicBorderModel", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "Lcom/bytedance/android/livesdk/ceremony/model/DynamicBorderModel;", "getDynamicBorderModel", "()Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "isInit", "", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoomContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "setRoomContext", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", "staticBorderModel", "Lcom/bytedance/android/livesdk/ceremony/model/StaticBorderModel;", "getStaticBorderModel", "verticalPrizeNoticeModel", "Lcom/bytedance/android/livesdk/ceremony/model/VerticalPrizeNoticeModel;", "getVerticalPrizeNoticeModel", "enterRoom", "", "getRoom", "handlePrizeMessage", "message", "Lcom/bytedance/android/livesdk/message/model/PrizeNoticeMessage;", "handleRoomBorderMessage", "borderInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomBorderInfo;", "initMessageManager", "loadResource", "assetId", "", "callback", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel$LoadResourceCallback;", "onCleared", "onMessage", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "sendGiftShowLog", "giftId", "", "effectId", "LoadResourceCallback", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ceremony.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CeremonyViewModel extends ViewModel implements g {
    private final com.bytedance.ies.sdk.widgets.e<VerticalPrizeNoticeModel> a;
    private final com.bytedance.ies.sdk.widgets.e<StaticBorderModel> b;
    private final com.bytedance.ies.sdk.widgets.e<DynamicBorderModel> c;
    private final kotlin.g d;
    private com.ss.ugc.live.b.a.c_.d e;
    private Room f;
    private boolean g;
    private RoomContext h;
    private com.bytedance.ies.sdk.widgets.a i;

    /* compiled from: CeremonyViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel$LoadResourceCallback;", "", "onLoadSuccess", "", "filePath", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ceremony.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(String str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CeremonyViewModel() {
        /*
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel.<init>():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.bytedance.android.livesdk.gift.platform.business.effect.assets.f f() {
        return (com.bytedance.android.livesdk.gift.platform.business.effect.assets.f) ZeusTransformUtils.preCheckCast(this.d.a(), com.bytedance.android.livesdk.gift.platform.business.effect.assets.f.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ CeremonyViewModel(RoomContext roomContext, com.bytedance.ies.sdk.widgets.a aVar, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (RoomContext) ZeusTransformUtils.preCheckCast((Object) null, RoomContext.class, "com.byted.broadcast.lite") : roomContext, (i & 2) != 0 ? (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite") : aVar);
    }

    public CeremonyViewModel(RoomContext roomContext, com.bytedance.ies.sdk.widgets.a aVar) {
        this.h = roomContext;
        this.i = aVar;
        this.a = new com.bytedance.ies.sdk.widgets.e<>();
        this.b = new com.bytedance.ies.sdk.widgets.e<>();
        this.c = new com.bytedance.ies.sdk.widgets.e<>();
        this.d = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
        this.f = g();
    }

    public final com.bytedance.ies.sdk.widgets.e<VerticalPrizeNoticeModel> a() {
        return this.a;
    }

    public final com.bytedance.ies.sdk.widgets.e<StaticBorderModel> b() {
        return this.b;
    }

    public final com.bytedance.ies.sdk.widgets.e<DynamicBorderModel> c() {
        return this.c;
    }

    /* compiled from: CeremonyViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/gift/platform/business/effect/assets/IAssetsManager;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ceremony.b.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<com.bytedance.android.livesdk.gift.platform.business.effect.assets.f> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.livesdk.gift.platform.business.effect.assets.f invoke() {
            IService a2 = com.bytedance.android.live.m.e.a(IGiftService.class);
            l.b(a2, "ServiceManager.getServic…IGiftService::class.java)");
            return ((IGiftService) ZeusTransformUtils.preCheckCast(a2, IGiftService.class, "com.byted.broadcast.lite")).getAssetsManager();
        }
    }

    public final void d() {
        r<com.ss.ugc.live.b.a.c_.d> i;
        com.ss.ugc.live.b.a.c_.d dVar;
        if (this.g) {
            return;
        }
        RoomContext roomContext = this.h;
        com.ss.ugc.live.b.a.c_.d dVar2 = null;
        if (roomContext == null || (i = roomContext.i()) == null || (dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(i.c(), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite")) == null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.i;
            if (aVar != null) {
                dVar2 = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
            }
        } else {
            dVar2 = dVar;
        }
        this.e = dVar2;
        if (dVar2 != null) {
            dVar2.a(MessageType.PRIZE_NOTICE_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c_.d dVar3 = this.e;
        if (dVar3 != null) {
            dVar3.a(MessageType.ROOM_BORDER_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        this.g = true;
    }

    private final Room g() {
        w<Room> a2;
        Room room;
        RoomContext roomContext = this.h;
        if (roomContext != null && (a2 = roomContext.a()) != null && (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) != null) {
            return room;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.i;
        if (aVar != null) {
            return (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        RoomBorderInfo roomBorderInfo;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, dd.class)) {
            a((dd) ZeusTransformUtils.preCheckCast(bVar2, dd.class, "com.byted.broadcast.lite"));
        } else {
            if (!ZeusTransformUtils.instanceOf(bVar2, dt.class) || (roomBorderInfo = ((dt) ZeusTransformUtils.preCheckCast(bVar2, dt.class, "com.byted.broadcast.lite")).a) == null) {
                return;
            }
            a(roomBorderInfo);
        }
    }

    public final void e() {
        RoomBorderInfo roomBorderInfo;
        Room room = this.f;
        if (room == null || (roomBorderInfo = room.borderInfo) == null) {
            return;
        }
        a(roomBorderInfo);
    }

    private final void a(dd ddVar) {
        Boolean bool;
        w<Boolean> c2;
        RoomContext roomContext = this.h;
        if (roomContext == null || (c2 = roomContext.c()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(c2.a(), Boolean.class, "com.byted.broadcast.lite")) == null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.i;
            bool = aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite") : null;
        }
        if (bool != null ? bool.booleanValue() : true) {
            a(ddVar.a, (a) ZeusTransformUtils.preCheckCast(new c(ddVar), a.class, "com.byted.broadcast.lite"));
            return;
        }
        dz dzVar = new dz();
        ea eaVar = new ea();
        eaVar.a(ddVar.c);
        eaVar.a(3L);
        cv cvVar = new cv();
        ai aiVar = new ai();
        aiVar.a = ddVar.d;
        aiVar.b = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(aiVar);
        cvVar.b = (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
        cvVar.a = "#FFFFFF";
        eaVar.b = cvVar;
        dzVar.a(eaVar);
        dzVar.a("");
        Random random = new Random();
        CommonMessageData commonMessageData = new CommonMessageData();
        Room room = this.f;
        commonMessageData.roomId = room != null ? room.getId() : 0L;
        commonMessageData.messageId = random.nextInt(10000000);
        dzVar.baseMessage = commonMessageData;
        com.ss.ugc.live.b.a.c_.d dVar = this.e;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(dzVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CeremonyViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel$handlePrizeMessage$1", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel$LoadResourceCallback;", "onLoadSuccess", "", "filePath", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ceremony.b.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements a {
        final /* synthetic */ dd b;

        c(dd ddVar) {
            this.b = ddVar;
        }

        @Override // com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel.a
        public void a(String str) {
            l.d(str, "filePath");
            CeremonyViewModel.this.a().setValue(new VerticalPrizeNoticeModel(this.b.a, str, this.b.b));
            CeremonyViewModel.this.a((String) null, String.valueOf(this.b.a));
        }
    }

    private final void a(RoomBorderInfo roomBorderInfo) {
        Boolean bool;
        w<Boolean> c2;
        RoomContext roomContext = this.h;
        if (roomContext == null || (c2 = roomContext.c()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(c2.a(), Boolean.class, "com.byted.broadcast.lite")) == null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.i;
            bool = aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite") : null;
        }
        if (bool != null ? bool.booleanValue() : true) {
            long j = roomBorderInfo.borderType;
            if (j != 1) {
                if (j == 2) {
                    a(roomBorderInfo.dynamicBorderInfo.assetId, (a) ZeusTransformUtils.preCheckCast(new d(roomBorderInfo, this), a.class, "com.byted.broadcast.lite"));
                }
            } else {
                com.bytedance.ies.sdk.widgets.e<StaticBorderModel> eVar = this.b;
                RoomBorderInfo.StaticBorderInfo staticBorderInfo = roomBorderInfo.staticBorderInfo;
                l.b(staticBorderInfo, "staticBorderInfo");
                eVar.setValue(new StaticBorderModel(staticBorderInfo, roomBorderInfo.duration));
            }
        }
    }

    /* compiled from: CeremonyViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel$handleRoomBorderMessage$1$1", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel$LoadResourceCallback;", "onLoadSuccess", "", "filePath", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ceremony.b.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements a {
        final /* synthetic */ RoomBorderInfo a;
        final /* synthetic */ CeremonyViewModel b;

        d(RoomBorderInfo roomBorderInfo, CeremonyViewModel ceremonyViewModel) {
            this.a = roomBorderInfo;
            this.b = ceremonyViewModel;
        }

        @Override // com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel.a
        public void a(String str) {
            l.d(str, "filePath");
            this.b.c().setValue(new DynamicBorderModel(str, this.a.duration));
            this.b.a((String) null, String.valueOf(this.a.dynamicBorderInfo.assetId));
        }
    }

    /* compiled from: CeremonyViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel$loadResource$loadResourceResult$1", "Lcom/bytedance/android/livesdk/gift/platform/business/effect/assets/SimpleGetResourceResult;", "onResult", "", "resourceId", "", "path", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ceremony.b.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends com.bytedance.android.livesdk.gift.platform.business.effect.assets.g {
        final /* synthetic */ a a;

        f(a aVar) {
            this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
        public void a(long j, String str) {
            super.a(j, str);
            if (str != null) {
                this.a.a(str);
            }
        }
    }

    private final void a(long j, a aVar) {
        q<Boolean> h;
        Boolean bool;
        f fVar = new f((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (f().c(j) == null) {
            f().a((glide.a) ZeusTransformUtils.preCheckCast(new e(j, fVar), glide.a_.class, "com.byted.broadcast.lite"));
            RoomContext roomContext = this.h;
            Boolean bool2 = null;
            if (roomContext == null || (h = roomContext.h()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")) == null) {
                com.bytedance.ies.sdk.widgets.a aVar2 = this.i;
                if (aVar2 != null) {
                    bool2 = Boolean.valueOf(com.bytedance.android.live.core.utils.l.b(aVar2, false, 1, (Object) null));
                }
            } else {
                bool2 = bool;
            }
            f().a(4, bool2 != null ? bool2.booleanValue() : false);
            return;
        }
        f().a(j, (com.bytedance.android.livesdk.gift.platform.business.effect.assets.e) ZeusTransformUtils.preCheckCast(fVar, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e.class, "com.byted.broadcast.lite"), 4);
    }

    /* compiled from: CeremonyViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel$loadResource$1", "Lcom/bytedance/android/livesdk/gift/platform/business/effect/assets/IAssetsManager$SyncAssetsListListener;", "onSyncAssetsListFailed", "", "onSyncAssetsListSuccess", "assetsModels", "", "Lcom/bytedance/android/live/core/resources/AssetsModel;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ceremony.b.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements glide.a {
        final /* synthetic */ long b;
        final /* synthetic */ f c;

        e(long j, f fVar) {
            this.b = j;
            this.c = fVar;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f.a
        public void a(List<AssetsModel> list) {
            CeremonyViewModel.this.f().a(this.b, (com.bytedance.android.livesdk.gift.platform.business.effect.assets.e) ZeusTransformUtils.preCheckCast(this.c, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e.class, "com.byted.broadcast.lite"), 4);
        }
    }

    public void onCleared() {
        super.onCleared();
        this.g = false;
    }

    public final void a(String str, String str2) {
        Boolean bool;
        l.d(str2, "effectId");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        i a3 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (a2 != null) {
            a2.a(map);
        }
        if (a3 != null) {
            a3.a(map);
        }
        Room room = this.f;
        if (room != null) {
            map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
            map.put("anchor_id", room.getOwnerUserId().toString());
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.i;
        map.put("is_anchor", (aVar == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (str != null) {
            map.put("gift_id", str);
        }
        map.put("effect_id", str2);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_gift_effect_show", map, new Object[0]);
    }
}
