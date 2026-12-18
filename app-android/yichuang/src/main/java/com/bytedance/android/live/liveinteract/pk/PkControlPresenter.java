package com.bytedance.android.live.liveinteract.pk;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget;
import com.bytedance.android.live.liveinteract.plantform.base.IPKService;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bo;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: PkControlPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0015\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010 J\u0012\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0016\u0010$\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001bJ\u0006\u0010&\u001a\u00020\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0006¨\u0006'"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/PkControlPresenter;", "Lcom/bytedance/android/livesdk/chatroom/presenter/WidgetPresenter;", "Lcom/bytedance/android/live/liveinteract/pk/IPKControlView;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "mDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "getMDataHolder", "()Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "setMDataHolder", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;)V", "mIsAnchor", "", "getMIsAnchor", "()Z", "mIsAnchor$delegate", "Lkotlin/Lazy;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "attachView", "", "t", "detachView", "getRefuseReason", "", "linkerMessage", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "getTipOfReply", "status", "(Ljava/lang/Integer;)I", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "replyRefuseReason", "refuseReason", "startPk", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkControlPresenter extends com.bytedance.android.livesdk.chatroom.presenter.n<IPKControlView> implements com.ss.ugc.live.b.a.c_.g {
    private com.bytedance.android.live.linkpk.c a;
    private final kotlin.g b;
    private Room e;

    private final boolean c() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.b.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    /* compiled from: PkControlPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<Boolean> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            com.bytedance.android.live.core.utils.DataCenterCommonFields a;
            com.bytedance.ies.sdk.widgets.a aVar = PkControlPresenter.this.c;
            if (aVar == null || (a = com.bytedance.android.live.core.utils.l.a(aVar)) == null) {
                return false;
            }
            return a.c();
        }
    }

    public PkControlPresenter(Room room) {
        kotlin.jvm.internal.l.d(room, "mRoom");
        this.e = room;
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        kotlin.jvm.internal.l.b(h, "LinkCrossRoomDataHolder.inst()");
        this.a = h;
        this.b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(IPKControlView iPKControlView) {
        a2((IPKControlView) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(iPKControlView, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), IPKControlView.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((IPKControlView) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), IPKControlView.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(IPKControlView iPKControlView) {
        super.a((PkControlPresenter) ZeusTransformUtils.preCheckCast((IPKControlView) ZeusTransformUtils.wrapperContextForParams(iPKControlView, IPKControlView.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"));
        com.ss.ugc.live.b.a.c_.d dVar = this.d;
        if (dVar != null) {
            dVar.a(MessageType.LINKER.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c_.d dVar2 = this.d;
        if (dVar2 != null) {
            dVar2.a(MessageType.LINK_MIC.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c_.d dVar3 = this.d;
        if (dVar3 != null) {
            dVar3.a(MessageType.LINK_MIC_BATTLE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        super.detachView();
        this.d.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            int type = ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getType();
            if (type == 104) {
                ((IPKControlView) ZeusTransformUtils.preCheckCast(getViewInterface(), IPKControlView.class, "com.byted.broadcast.lite")).b();
                return;
            }
            if (type == 205 && ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).B != bo.a.BattleEndReason_MultipleMatches3.ordinal()) {
                if (!c()) {
                    Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
                    if (this.a.j > 0 && this.a.N == 0) {
                        iVar.a(com.bytedance.android.live.linkpk.c.h().g);
                    }
                    map.put("watch_connection_duration", String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().U) / 1000));
                    IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
                    kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
                    String linkConnectionType = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getLinkConnectionType();
                    kotlin.jvm.internal.l.b(linkConnectionType, "ServiceManager.getServic….java).linkConnectionType");
                    map.put("connection_type", linkConnectionType);
                    IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
                    kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
                    String linkAnchorCount = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkAnchorCount();
                    kotlin.jvm.internal.l.b(linkAnchorCount, "ServiceManager.getServic…ass.java).linkAnchorCount");
                    map.put("anchor_cnt", linkAnchorCount);
                    com.bytedance.android.livesdk.log.h.a().a("connection_watch_duration", map, new Object[]{new com.bytedance.android.livesdk.log.model.s().a("live_detail").b("live").f("other"), iVar, this.a.l(), Room.class});
                }
                if (c() && this.a.aJ) {
                    this.a.a("cmd_pk_open_another_pk", 0);
                    this.a.aJ = false;
                    return;
                }
                if (c() && this.a.aK) {
                    this.a.aK = false;
                    return;
                }
                if (c() && !this.a.Y) {
                    com.bytedance.android.livesdk.log.model.i iVar2 = new com.bytedance.android.livesdk.log.model.i();
                    Map map2 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                    if (((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).B == c.a.g.ordinal()) {
                        map2.put("end_type", "seckill");
                    } else {
                        map2.put("end_type", "in_advance");
                    }
                    map2.put("end_anchor_type", "passive");
                    if (com.bytedance.android.live.linkpk.c.h().j > 0 && com.bytedance.android.live.linkpk.c.h().N == 0) {
                        iVar2.a(com.bytedance.android.live.linkpk.c.h().g);
                    }
                    Object b = this.a.b("data_pk_anchor_score", 0);
                    kotlin.jvm.internal.l.b(b, "mDataHolder.get(LinkCros…er.DATA_PK_LEFT_SCORE, 0)");
                    int intValue = ((Number) ZeusTransformUtils.preCheckCast(b, Number.class, "com.byted.broadcast.lite")).intValue();
                    Object b2 = this.a.b("data_pk_guest_score", 0);
                    kotlin.jvm.internal.l.b(b2, "mDataHolder.get(LinkCros…r.DATA_PK_RIGHT_SCORE, 0)");
                    int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(b2, Number.class, "com.byted.broadcast.lite")).intValue();
                    map2.put("total_diamond", String.valueOf(intValue + intValue2));
                    map2.put("invitor_diamond", String.valueOf(intValue));
                    map2.put("right_user_diamond", String.valueOf(intValue2));
                    com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.eB;
                    kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.PK_…PPORT_SEND_GIFT_TO_LINKER");
                    Boolean value = cVar.getValue();
                    kotlin.jvm.internal.l.b(value, "LivePluginProperties.PK_…SEND_GIFT_TO_LINKER.value");
                    map2.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
                    String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
                    map2.put("is_cutoff", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                    if (!com.bytedance.android.live.linkpk.c.h().bo) {
                        str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                    }
                    map2.put("is_transform", str);
                    map2.put("pk_type", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                    map2.put("pk_anchor_cnt", IHostAction.IBeautyValueChangeService.GENDER_ALL);
                    map2.put("connection_anchor_cnt", IHostAction.IBeautyValueChangeService.GENDER_ALL);
                    map2.put("guest_in", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_end", map2, new Object[]{new com.bytedance.android.livesdk.log.model.s().a("live_detail").b("live").f("other"), iVar2.e("disconnect").a(String.valueOf((System.currentTimeMillis() - this.a.U) / 1000)), this.a.l(), Room.class});
                    this.a.a("data_pk_state", c.f.a);
                }
                if (c()) {
                    dy a4 = com.bytedance.android.livesdk.chatroom.bl.b.a(this.e.getId(), ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).u);
                    kotlin.jvm.internal.l.b(a4, "MessageConstructHelper.g…Room.id, message.prompts)");
                    com.bytedance.android.livesdk.message.model.i iVar3 = (com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite");
                    iVar3.setBaseMessage(((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getBaseMessage());
                    if (this.d != null) {
                        this.d.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(iVar3, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), true);
                    }
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_hiboard_showing", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).t && ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).B != c.a.g.ordinal()) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_win, "string", "ttlive_live_interact_pk_win"));
                    }
                }
                ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).reloadChijiBanner();
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, br.class)) {
            if (((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a != null) {
                this.a.d = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.battleId;
                this.a.m = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.startTimeMs;
                this.a.j = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.duration;
                this.a.l = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.theme;
                this.a.c = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.channelId;
                if (((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.startTimeMs == 0) {
                    com.bytedance.android.live.core.b_.a.d("ttlive_pk", GsonHelper.get().toJson(bVar2));
                }
            }
            this.c.a("data_interact_debug_info", new com.bytedance.android.live.liveinteract.api.b.a.b(true, ""));
            if (c() || this.a.j != 0) {
                return;
            }
            if (((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a != null) {
                com.bytedance.android.live.linkpk.c.h().N = (int) ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.matchType;
            }
            com.bytedance.android.livesdk.log.model.i iVar4 = new com.bytedance.android.livesdk.log.model.i();
            com.bytedance.android.livesdk.log.h a5 = com.bytedance.android.livesdk.log.h.a();
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            kotlin.jvm.internal.l.b(h, "LinkCrossRoomDataHolder.inst()");
            a5.a("connection_transform", new Object[]{new com.bytedance.android.livesdk.log.model.s().b("live").f("other").a("live_detail"), iVar4, h.l(), Room.class});
        }
    }

    public final void a() {
        LiveMode liveMode;
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        if (aVar == null || (liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.UNDEFINED), LiveMode.class, "com.byted.broadcast.lite")) == null) {
            liveMode = LiveMode.UNDEFINED;
        }
        if (liveMode == LiveMode.THIRD_PARTY && !c()) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_PC_ANCHOR_INTERACT_ADAPT_ENABLE;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PC_…HOR_INTERACT_ADAPT_ENABLE");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return;
            }
        }
        if (c() && this.a.c == 0) {
            return;
        }
        ((IPKControlView) ZeusTransformUtils.preCheckCast(getViewInterface(), IPKControlView.class, "com.byted.broadcast.lite")).a();
        if (this.a.bf) {
            com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
            if (s == null) {
                com.bytedance.android.live.core.b_.a.e("PK_Link_OPT", "service is null");
            }
            if (s != null) {
                if (!s.f(4)) {
                    s.b(4);
                    com.bytedance.android.live.core.b_.a.e("PK_Link_OPT", "not in link_mode");
                }
                if (this.a.bg || !s.f(4)) {
                    return;
                }
                if (!ZeusTransformUtils.instanceOf(s.g(4), LinkCrossRoomWidget.class)) {
                    com.bytedance.android.live.core.b_.a.e("PK_Link_OPT", "not is LinkCrossRoomWidget");
                }
                LiveWidget g = s.g(4);
                if (!ZeusTransformUtils.instanceOf(g, LinkCrossRoomWidget.class)) {
                    g = null;
                }
                LinkCrossRoomWidget linkCrossRoomWidget = (LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(g, LinkCrossRoomWidget.class, "com.byted.broadcast.lite");
                if (linkCrossRoomWidget != null) {
                    linkCrossRoomWidget.k();
                }
            }
        }
    }

    public final void a(ch chVar, int i) {
        LinkOutManager h;
        kotlin.jvm.internal.l.d(chVar, "linkerMessage");
        String a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(chVar.d.fromUserId);
        IPKService a3 = IPKService.e.a();
        if (a3 == null || (h = a3.h()) == null) {
            return;
        }
        h.a(chVar.b, this.e.getId(), i, a2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r0.getMosaicStatus() == 1) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(com.bytedance.android.livesdk.message.model.ch r9) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.pk.PkControlPresenter.a(com.bytedance.android.livesdk.message.model.ch):int");
    }

    public final int a(Integer num) {
        if (num == null || num.intValue() != 2) {
            return (num != null && num.intValue() == 3) ? ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_not_supported, "string", "ttlive_interact_refuse_not_supported") : (num != null && num.intValue() == 4) ? ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_has_other_invite, "string", "ttlive_interact_refuse_has_other_invite") : (num != null && num.intValue() == 5) ? ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_personally, "string", "ttlive_interact_refuse_personally") : (num != null && num.intValue() == 6) ? ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_exception, "string", "ttlive_interact_refuse_exception") : (num != null && num.intValue() == 7) ? ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_system_not_supported, "string", "ttlive_interact_refuse_system_not_supported") : ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_default, "string", "ttlive_interact_refuse_default");
        }
        if (com.bytedance.android.live.linkpk.c.h().N == 1) {
            return ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_random_clean, "string", "ttlive_interact_refuse_random_clean");
        }
        return ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_personally, "string", "ttlive_interact_refuse_personally");
    }
}
