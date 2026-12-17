package com.bytedance.android.livesdk.gift.platform.core;

import android.os.Bundle;
import com.bytedance.android.livesdk.gift.model.GiftBanner;
import com.bytedance.android.livesdk.gift.platform.business.GiftInternalServiceImpl;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.config.DefaultConfigFactory;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftComboWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftLazyActionManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftPluginActionManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.model.PrivilegeEntranceInfo;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.aa;
import com.bytedance.live.datacontext.k;
import com.bytedance.live.datacontext.IConstantMember;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IEventMember;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.n;

/* compiled from: GiftContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001jB\u0005¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\f\u0010\u0007R!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R-\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0018\u0010\u0019R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0019R-\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020 0\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b!\u0010\u0019R!\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\t\u001a\u0004\b%\u0010\u0019R!\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\t\u001a\u0004\b*\u0010+R!\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\t\u001a\u0004\b0\u00101R!\u00103\u001a\b\u0012\u0004\u0012\u0002040\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b5\u0010\u0007R!\u00107\u001a\b\u0012\u0004\u0012\u0002080(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\t\u001a\u0004\b9\u0010+R'\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170<0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\t\u001a\u0004\b=\u0010\u0012R-\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020A0@0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\t\u001a\u0004\bB\u0010\u0019R!\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010\t\u001a\u0004\bF\u0010\u0012R!\u0010H\u001a\b\u0012\u0004\u0012\u00020I0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\t\u001a\u0004\bH\u0010\u0007R!\u0010K\u001a\b\u0012\u0004\u0012\u00020L0.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\t\u001a\u0004\bM\u00101R!\u0010O\u001a\b\u0012\u0004\u0012\u00020P0.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\t\u001a\u0004\bQ\u00101R!\u0010S\u001a\b\u0012\u0004\u0012\u00020T0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u0010\t\u001a\u0004\bU\u0010\u0019R-\u0010W\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u0010\t\u001a\u0004\bX\u0010\u0019R!\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b]\u0010\t\u001a\u0004\b\\\u0010\u0007R!\u0010^\u001a\b\u0012\u0004\u0012\u00020_0.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\t\u001a\u0004\b`\u00101R!\u0010b\u001a\b\u0012\u0004\u0012\u00020I0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u0010\t\u001a\u0004\bc\u0010\u0012R-\u0010e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020g0f0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bi\u0010\t\u001a\u0004\bh\u0010\u0012¨\u0006k"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/GiftContext;", "Lcom/bytedance/live/datacontext/DataContext;", "()V", "currentSelectedGiftPosition", "Lcom/bytedance/live/datacontext/IMutableNullable;", "", "getCurrentSelectedGiftPosition", "()Lcom/bytedance/live/datacontext/IMutableNullable;", "currentSelectedGiftPosition$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "getGift", "gift$delegate", "giftActionManager", "Lcom/bytedance/live/datacontext/IEventMember;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "getGiftActionManager", "()Lcom/bytedance/live/datacontext/IEventMember;", "giftActionManager$delegate", "giftBuffIdToOriginIdMap", "Lcom/bytedance/live/datacontext/IConstantNonNull;", "", "", "getGiftBuffIdToOriginIdMap", "()Lcom/bytedance/live/datacontext/IConstantNonNull;", "giftBuffIdToOriginIdMap$delegate", "giftConfigStore", "Lcom/bytedance/android/livesdk/gift/platform/business/config/GiftConfigStore;", "getGiftConfigStore", "giftConfigStore$delegate", "giftIdMapToInfo", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftStructInfo;", "getGiftIdMapToInfo", "giftIdMapToInfo$delegate", "giftInternalService", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftInternalService;", "getGiftInternalService", "giftInternalService$delegate", "giftLazyActionManager", "Lcom/bytedance/live/datacontext/IConstantNullable;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftLazyActionManager;", "getGiftLazyActionManager", "()Lcom/bytedance/live/datacontext/IConstantNullable;", "giftLazyActionManager$delegate", "giftListResultLogId", "Lcom/bytedance/live/datacontext/IMutableNonNull;", "", "getGiftListResultLogId", "()Lcom/bytedance/live/datacontext/IMutableNonNull;", "giftListResultLogId$delegate", "giftLogExtra", "Landroid/os/Bundle;", "getGiftLogExtra", "giftLogExtra$delegate", "giftPluginActionManager", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftPluginActionManager;", "getGiftPluginActionManager", "giftPluginActionManager$delegate", "giftStructChangeEvent", "", "getGiftStructChangeEvent", "giftStructChangeEvent$delegate", "giftViewModelMap", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/AbsGiftViewModelNew;", "getGiftViewModelMap", "giftViewModelMap$delegate", "hideDialog", "", "getHideDialog", "hideDialog$delegate", "isContinuous", "", "isContinuous$delegate", "lastEventTimeStamp", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftEventTime;", "getLastEventTimeStamp", "lastEventTimeStamp$delegate", "lastSendGiftId", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftContext$DefaultGiftStruct;", "getLastSendGiftId", "lastSendGiftId$delegate", "liveGiftComboWidget", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftComboWidget;", "getLiveGiftComboWidget", "liveGiftComboWidget$delegate", "newGiftProp", "getNewGiftProp", "newGiftProp$delegate", "privilegeEntranceInfo", "Lcom/bytedance/android/livesdk/gift/platform/core/model/PrivilegeEntranceInfo;", "getPrivilegeEntranceInfo", "privilegeEntranceInfo$delegate", "rowLocation", "Lcom/bytedance/android/livesdk/gift/platform/core/RowLocation;", "getRowLocation", "rowLocation$delegate", "toggleVideoGiftView", "getToggleVideoGiftView", "toggleVideoGiftView$delegate", "updateGiftBanner", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdk/gift/model/GiftBanner;", "getUpdateGiftBanner", "updateGiftBanner$delegate", "DefaultGiftStruct", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftContext extends com.bytedance.live.datacontext.DataContext {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftInternalService", "getGiftInternalService()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftActionManager", "getGiftActionManager()Lcom/bytedance/live/datacontext/IEventMember;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftViewModelMap", "getGiftViewModelMap()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftPluginActionManager", "getGiftPluginActionManager()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftLazyActionManager", "getGiftLazyActionManager()Lcom/bytedance/live/datacontext/IConstantNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftConfigStore", "getGiftConfigStore()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "updateGiftBanner", "getUpdateGiftBanner()Lcom/bytedance/live/datacontext/IEventMember;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "hideDialog", "getHideDialog()Lcom/bytedance/live/datacontext/IEventMember;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftLogExtra", "getGiftLogExtra()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "privilegeEntranceInfo", "getPrivilegeEntranceInfo()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "gift", "getGift()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "toggleVideoGiftView", "getToggleVideoGiftView()Lcom/bytedance/live/datacontext/IEventMember;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftIdMapToInfo", "getGiftIdMapToInfo()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftStructChangeEvent", "getGiftStructChangeEvent()Lcom/bytedance/live/datacontext/IEventMember;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftBuffIdToOriginIdMap", "getGiftBuffIdToOriginIdMap()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "lastSendGiftId", "getLastSendGiftId()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "newGiftProp", "getNewGiftProp()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "liveGiftComboWidget", "getLiveGiftComboWidget()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "rowLocation", "getRowLocation()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "giftListResultLogId", "getGiftListResultLogId()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "isContinuous", "isContinuous()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "currentSelectedGiftPosition", "getCurrentSelectedGiftPosition()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(GiftContext.class), "lastEventTimeStamp", "getLastEventTimeStamp()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite")};
    private final z b = com.bytedance.live.datacontext.a.a(this, new GiftInternalServiceImpl(new r(), null), (Function1) ZeusTransformUtils.preCheckCast(b.a, Function1.class, "com.byted.broadcast.lite"));
    private final z c = k.a(this, (Function1) null, 1, (Object) null);
    private final z d = com.bytedance.live.datacontext.a.a(this, new HashMap(), (Function1) ZeusTransformUtils.preCheckCast(e.a, Function1.class, "com.byted.broadcast.lite"));
    private final z e = com.bytedance.live.datacontext.a.a(this, (Function1) ZeusTransformUtils.preCheckCast(d.a, Function1.class, "com.byted.broadcast.lite"));
    private final z f = com.bytedance.live.datacontext.a.a(this, (Function1) ZeusTransformUtils.preCheckCast(c.a, Function1.class, "com.byted.broadcast.lite"));
    private final z g = com.bytedance.live.datacontext.a.a(this, new DefaultConfigFactory().a(), (Function1) null, 2, (Object) null);
    private final z h = k.a(this, (Function1) null, 1, (Object) null);
    private final z i = k.a(this, (Function1) null, 1, (Object) null);
    private final z j = aa.a(this, (Function1) null, 1, (Object) null);
    private final z k = aa.a(this, (Function1) null, 1, (Object) null);
    private final z l = aa.a(this, (Function1) null, 1, (Object) null);
    private final z m = k.a(this, (Function1) null, 1, (Object) null);
    private final z n = com.bytedance.live.datacontext.a.a(this, (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"), (Function1) null, 2, (Object) null);
    private final z o = k.a(this, (Function1) null, 1, (Object) null);
    private final z p = com.bytedance.live.datacontext.a.a(this, (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"), (Function1) null, 2, (Object) null);
    private final z q = aa.a(this, new DefaultGiftStruct(0, 0), (Function1) null, 2, (Object) null);
    private final z r = com.bytedance.live.datacontext.a.a(this, (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"), (Function1) null, 2, (Object) null);
    private final z s = com.bytedance.live.datacontext.a.a(this, new LiveGiftComboWidget(), (Function1) null, 2, (Object) null);
    private final z t = aa.a(this, new RowLocation(1, 2), (Function1) null, 2, (Object) null);
    private final z u = aa.a(this, "", (Function1) null, 2, (Object) null);
    private final z v = aa.a(this, (Function1) null, 1, (Object) null);
    private final z w = aa.a(this, (Function1) null, 1, (Object) null);
    private final z x = aa.a(this, new GiftEventTime(0, 0, 0, 0, 0), (Function1) null, 2, (Object) null);

    public final q<IGiftInternalService> a() {
        return (q) ZeusTransformUtils.preCheckCast(this.b.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[0]), q.class, "com.byted.broadcast.lite");
    }

    public final t<GiftStateMachineConfig.b> b() {
        return (t) ZeusTransformUtils.preCheckCast(this.c.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[1]), t.class, "com.byted.broadcast.lite");
    }

    public final q<Map<String, AbsGiftViewModelNew>> c() {
        return (q) ZeusTransformUtils.preCheckCast(this.d.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[2]), q.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IConstantNullable<GiftPluginActionManager> d() {
        return (com.bytedance.live.datacontext.IConstantNullable) ZeusTransformUtils.preCheckCast(this.e.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[3]), com.bytedance.live.datacontext.IConstantNullable.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IConstantNullable<GiftLazyActionManager> e() {
        return (com.bytedance.live.datacontext.IConstantNullable) ZeusTransformUtils.preCheckCast(this.f.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[4]), com.bytedance.live.datacontext.IConstantNullable.class, "com.byted.broadcast.lite");
    }

    public final q<GiftConfigStore> f() {
        return (q) ZeusTransformUtils.preCheckCast(this.g.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[5]), q.class, "com.byted.broadcast.lite");
    }

    public final t<n<Long, GiftBanner>> g() {
        return (t) ZeusTransformUtils.preCheckCast(this.h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[6]), t.class, "com.byted.broadcast.lite");
    }

    public final t<ab> h() {
        return (t) ZeusTransformUtils.preCheckCast(this.i.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[7]), t.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IMutableNullable<Bundle> i() {
        return (com.bytedance.live.datacontext.IMutableNullable) ZeusTransformUtils.preCheckCast(this.j.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[8]), com.bytedance.live.datacontext.IMutableNullable.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IMutableNullable<PrivilegeEntranceInfo> j() {
        return (com.bytedance.live.datacontext.IMutableNullable) ZeusTransformUtils.preCheckCast(this.k.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[9]), com.bytedance.live.datacontext.IMutableNullable.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IMutableNullable<com.bytedance.android.livesdk.gift.model.c> k() {
        return (com.bytedance.live.datacontext.IMutableNullable) ZeusTransformUtils.preCheckCast(this.l.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[10]), com.bytedance.live.datacontext.IMutableNullable.class, "com.byted.broadcast.lite");
    }

    public final t<Boolean> l() {
        return (t) ZeusTransformUtils.preCheckCast(this.m.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[11]), t.class, "com.byted.broadcast.lite");
    }

    public final q<Map<Long, GiftStructInfo>> m() {
        return (q) ZeusTransformUtils.preCheckCast(this.n.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[12]), q.class, "com.byted.broadcast.lite");
    }

    public final t<List<Long>> n() {
        return (t) ZeusTransformUtils.preCheckCast(this.o.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[13]), t.class, "com.byted.broadcast.lite");
    }

    public final q<Map<Long, Long>> o() {
        return (q) ZeusTransformUtils.preCheckCast(this.p.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[14]), q.class, "com.byted.broadcast.lite");
    }

    public final w<DefaultGiftStruct> p() {
        return (w) ZeusTransformUtils.preCheckCast(this.q.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[15]), w.class, "com.byted.broadcast.lite");
    }

    public final q<Map<Long, Long>> q() {
        return (q) ZeusTransformUtils.preCheckCast(this.r.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[16]), q.class, "com.byted.broadcast.lite");
    }

    public final q<LiveGiftComboWidget> r() {
        return (q) ZeusTransformUtils.preCheckCast(this.s.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[17]), q.class, "com.byted.broadcast.lite");
    }

    public final w<RowLocation> s() {
        return (w) ZeusTransformUtils.preCheckCast(this.t.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[18]), w.class, "com.byted.broadcast.lite");
    }

    public final w<String> t() {
        return (w) ZeusTransformUtils.preCheckCast(this.u.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[19]), w.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IMutableNullable<Boolean> u() {
        return (com.bytedance.live.datacontext.IMutableNullable) ZeusTransformUtils.preCheckCast(this.v.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[20]), com.bytedance.live.datacontext.IMutableNullable.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.live.datacontext.IMutableNullable<Integer> v() {
        return (com.bytedance.live.datacontext.IMutableNullable) ZeusTransformUtils.preCheckCast(this.w.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[21]), com.bytedance.live.datacontext.IMutableNullable.class, "com.byted.broadcast.lite");
    }

    public final w<GiftEventTime> w() {
        return (w) ZeusTransformUtils.preCheckCast(this.x.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[22]), w.class, "com.byted.broadcast.lite");
    }

    /* compiled from: GiftContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftInternalService;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<com.bytedance.live.datacontext.ConstantMemberConfig<IGiftInternalService>, ab> {
        public static final b a = new b();

        b() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/IConstantMember;", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftInternalService;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.core.b$b$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<p<IGiftInternalService>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((p) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(p<IGiftInternalService> pVar) {
                p pVar2 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, "com.byted.broadcast.lite");
                l.d(pVar2, "it");
                ((IGiftInternalService) ZeusTransformUtils.preCheckCast(pVar2.c(), IGiftInternalService.class, "com.byted.broadcast.lite")).i();
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.live.datacontext.ConstantMemberConfig) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.ConstantMemberConfig.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.live.datacontext.ConstantMemberConfig<IGiftInternalService> cVar) {
            l.d(cVar, "$receiver");
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: GiftContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftLazyActionManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<com.bytedance.live.datacontext.ConstantMemberConfig<GiftLazyActionManager>, ab> {
        public static final c a = new c();

        c() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/IConstantMember;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftLazyActionManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.core.b$c$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<p<GiftLazyActionManager>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((p) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(p<GiftLazyActionManager> pVar) {
                p pVar2 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, "com.byted.broadcast.lite");
                l.d(pVar2, "it");
                GiftLazyActionManager giftLazyActionManager = (GiftLazyActionManager) ZeusTransformUtils.preCheckCast(pVar2.c(), GiftLazyActionManager.class, "com.byted.broadcast.lite");
                if (giftLazyActionManager != null) {
                    giftLazyActionManager.a();
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.live.datacontext.ConstantMemberConfig) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.ConstantMemberConfig.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.live.datacontext.ConstantMemberConfig<GiftLazyActionManager> cVar) {
            l.d(cVar, "$receiver");
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: GiftContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftPluginActionManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function1<com.bytedance.live.datacontext.ConstantMemberConfig<GiftPluginActionManager>, ab> {
        public static final d a = new d();

        d() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/IConstantMember;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftPluginActionManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.core.b$d$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<p<GiftPluginActionManager>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((p) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(p<GiftPluginActionManager> pVar) {
                p pVar2 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, "com.byted.broadcast.lite");
                l.d(pVar2, "it");
                GiftPluginActionManager giftPluginActionManager = (GiftPluginActionManager) ZeusTransformUtils.preCheckCast(pVar2.c(), GiftPluginActionManager.class, "com.byted.broadcast.lite");
                if (giftPluginActionManager != null) {
                    giftPluginActionManager.a();
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.live.datacontext.ConstantMemberConfig) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.ConstantMemberConfig.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.live.datacontext.ConstantMemberConfig<GiftPluginActionManager> cVar) {
            l.d(cVar, "$receiver");
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: GiftContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/AbsGiftViewModelNew;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function1<com.bytedance.live.datacontext.ConstantMemberConfig<Map<String, ? extends AbsGiftViewModelNew>>, ab> {
        public static final e a = new e();

        e() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GiftContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/IConstantMember;", "", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/AbsGiftViewModelNew;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.core.b$e$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<p<Map<String, ? extends AbsGiftViewModelNew>>, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((p) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(p<Map<String, AbsGiftViewModelNew>> pVar) {
                p pVar2 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, "com.byted.broadcast.lite");
                l.d(pVar2, "it");
                Iterator it = ((Map) ZeusTransformUtils.preCheckCast(pVar2.c(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
                while (it.hasNext()) {
                    ((AbsGiftViewModelNew) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), AbsGiftViewModelNew.class, "com.byted.broadcast.lite")).c();
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.live.datacontext.ConstantMemberConfig) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.ConstantMemberConfig.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.live.datacontext.ConstantMemberConfig<Map<String, AbsGiftViewModelNew>> cVar) {
            l.d(cVar, "$receiver");
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: GiftContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/GiftContext$DefaultGiftStruct;", "", "giftId", "", "buffLevel", "", "(JI)V", "getBuffLevel", "()I", "getGiftId", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.b$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class DefaultGiftStruct {

        /* renamed from: a, reason: from toString */
        private final long giftId;

        /* renamed from: b, reason: from toString */
        private final int buffLevel;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, DefaultGiftStruct.class)) {
                return false;
            }
            DefaultGiftStruct defaultGiftStruct = (DefaultGiftStruct) ZeusTransformUtils.preCheckCast(other, DefaultGiftStruct.class, "com.byted.broadcast.lite");
            return this.giftId == defaultGiftStruct.giftId && this.buffLevel == defaultGiftStruct.buffLevel;
        }

        public int hashCode() {
            return (hashCode.hashCode(this.giftId) * 31) + this.buffLevel;
        }

        public String toString() {
            return "DefaultGiftStruct(giftId=" + this.giftId + ", buffLevel=" + this.buffLevel + ")";
        }

        public DefaultGiftStruct(long j, int i) {
            this.giftId = j;
            this.buffLevel = i;
        }

        /* renamed from: a, reason: from getter */
        public final long getGiftId() {
            return this.giftId;
        }
    }
}
