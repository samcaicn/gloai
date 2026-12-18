package com.bytedance.android.livesdk.gift.platform.core;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.byted.broadcast.lite.R;
import com.bytedance.android.IGiftWidget;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.DoSendGiftEvent;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.SendGiftErrorEvent;
import com.bytedance.android.livesdk.chatroom.event.as;
import com.bytedance.android.livesdk.chatroom.event.bg;
import com.bytedance.android.livesdk.chatroom.event.p;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveGiftQueueConfig;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.bk;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.airdropgift.AirdropGiftDialogFragment;
import com.bytedance.android.livesdk.gift.platform.business.dialog.a;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget;
import com.bytedance.android.livesdk.gift.platform.business.jsbridge.GiftJsBridgeMethodFactory;
import com.bytedance.android.livesdk.gift.platform.business.normal.NormalGiftAnimWidget;
import com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftAnimationBehavior;
import com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior;
import com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget;
import com.bytedance.android.livesdk.gift.platform.core.e;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.ui.b;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.gift.platform.core.utils.SendGiftUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.eo;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftWidget extends IGiftWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, e.a {
    private static final String a = "com.bytedance.android.livesdk.gift.platform.core.GiftWidget";
    private e b;
    private boolean c;
    private Room d;
    private User e;
    private JSONObject f;
    private VideoGiftWidget g;
    private NormalGiftAnimWidget h;
    private GiftTrayWidget i;
    private GiftTrayWidget j;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a k;
    private AirdropGiftDialogFragment l;
    private com.bytedance.android.livesdk.gift.platform.core.ui.b m;
    private long n;
    private ToolbarGiftBehavior o;
    private ToolbarGiftAnimationBehavior p;
    private n q;
    private Disposable r;
    private long s = 0;
    private List<com.bytedance.android.live.liveinteract.plantform.model.d> t = new ArrayList();

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    static /* synthetic */ void a(GiftWidget giftWidget, Throwable th, Runnable runnable) {
        giftWidget.a(th, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    private boolean c() {
        return ((LiveGiftQueueConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_QUEUE_CONFIG.getValue(), LiveGiftQueueConfig.class, "com.byted.broadcast.lite")).getA() || !(w() || com.bytedance.android.livesdk.utils.b.b.a());
    }

    public void a(final com.bytedance.ies.sdk.widgets.d dVar) {
        VideoGiftWidget videoGiftWidget;
        if (dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c = 65535;
        switch (a2.hashCode()) {
            case -1357019912:
                if (a2.equals("data_pre_show_keyboard")) {
                    c = 0;
                    break;
                }
                break;
            case -1328547149:
                if (a2.equals("cmd_show_special_group_gift")) {
                    c = 1;
                    break;
                }
                break;
            case -1326907447:
                if (a2.equals("cmd_reset_video_gift")) {
                    c = 2;
                    break;
                }
                break;
            case -1093702240:
                if (a2.equals("data_online_changed_list")) {
                    c = 3;
                    break;
                }
                break;
            case -763908145:
                if (a2.equals("cmd_clear_gift_message")) {
                    c = 4;
                    break;
                }
                break;
            case -171438776:
                if (a2.equals("cmd_show_gift_relay_dialog")) {
                    c = 5;
                    break;
                }
                break;
            case 279172201:
                if (a2.equals("cmd_show_screen")) {
                    c = 6;
                    break;
                }
                break;
            case 908414801:
                if (a2.equals("cmd_gift_entry_click")) {
                    c = 7;
                    break;
                }
                break;
            case 948744782:
                if (a2.equals("cmd_stop_special_gift")) {
                    c = '\b';
                    break;
                }
                break;
            case 1055337807:
                if (a2.equals("cmd_show_notify_special_gift")) {
                    c = '\t';
                    break;
                }
                break;
            case 1954026424:
                if (a2.equals("cmd_do_send_gift")) {
                    c = '\n';
                    break;
                }
                break;
            case 2110232702:
                if (a2.equals("data_scale_video_gift")) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (this.containerView != null) {
                    this.containerView.requestFocus();
                    return;
                }
                return;
            case 1:
                bb bbVar = (bb) ZeusTransformUtils.preCheckCast(dVar.b(), bb.class, "com.byted.broadcast.lite");
                if (isViewValid()) {
                    GiftLogUtils.a("处理小礼物的连发特效", String.valueOf(bbVar.g()), (String) null);
                    a(bbVar);
                    return;
                }
                return;
            case 2:
                VideoGiftWidget videoGiftWidget2 = this.g;
                if (videoGiftWidget2 != null) {
                    videoGiftWidget2.b();
                    return;
                }
                return;
            case 3:
                this.t = (List) ZeusTransformUtils.preCheckCast(dVar.b(), List.class, "com.byted.broadcast.lite");
                return;
            case 4:
                m();
                return;
            case 5:
                j();
                return;
            case 6:
                this.g.a(((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(true), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return;
            case 7:
                ToolbarGiftBehavior toolbarGiftBehavior = this.o;
                if (toolbarGiftBehavior != null) {
                    toolbarGiftBehavior.onClick(null);
                    return;
                }
                return;
            case '\b':
                f();
                return;
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                this.containerView.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$GiftWidget$iKv4P7by6vqmwg_xCAbFNkY-5qQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        GiftWidget.this.b(dVar);
                    }
                });
                return;
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                DoSendGiftEvent doSendGiftEvent = (DoSendGiftEvent) ZeusTransformUtils.preCheckCast(dVar.b(), DoSendGiftEvent.class, "com.byted.broadcast.lite");
                a(doSendGiftEvent.getB(), doSendGiftEvent.getC(), doSendGiftEvent.getA());
                return;
            case 11:
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(dVar.b(), Pair.class, "com.byted.broadcast.lite");
                if (pair == null || (videoGiftWidget = this.g) == null) {
                    return;
                }
                videoGiftWidget.a(((Float) ZeusTransformUtils.preCheckCast(pair.first, Float.class, "com.byted.broadcast.lite")).floatValue(), ((Integer) ZeusTransformUtils.preCheckCast(pair.second, Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.ies.sdk.widgets.d dVar) {
        bb bbVar = (bb) ZeusTransformUtils.preCheckCast(dVar.b(), bb.class, "com.byted.broadcast.lite");
        if (isViewValid()) {
            GiftLogUtils.a("处理直播间跳转mock的礼物动画", String.valueOf(bbVar.g()), String.valueOf(bbVar.getMessageId()));
            a(bbVar);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_gift, "layout", "ttlive_widget_gift");
    }

    public void a(Object... objArr) {
        this.b = new e();
    }

    public void b(Object... objArr) {
        com.bytedance.android.livesdk.message.i.a().a(c());
        ((y) ZeusTransformUtils.preCheckCast(((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).registerExternalMethodFactory(GiftJsBridgeMethodFactory.a).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a();
        this.c = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.d = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.b.a2((e.a) this);
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.walletCenter().c();
        }
        d();
        this.q = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).toolbarManagerHelper().a();
        this.o = new ToolbarGiftBehavior(this.context);
        this.p = new ToolbarGiftAnimationBehavior(this.c, w());
        this.q.a(ToolbarButton.GIFT, this.o);
        ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).toolbarManagerHelper().b().a(ToolbarButton.BROADCAST_GIFT, this.o);
        GiftEffectManager.a.b(this.dataCenter);
        this.q.a(ToolbarButton.GIFT_ANIMATION, this.p);
        GiftLogUtils.a("Load GiftWidget,ToolbarManager load Gift and FastGift behavior");
        a(bg.class);
        a(p.class);
        a(as.class);
        a(SendGiftErrorEvent.class);
        this.c = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.d = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.dataCenter.b("cmd_clear_gift_message", this).a("cmd_stop_special_gift", this).a("cmd_show_special_group_gift", this).a("cmd_show_notify_special_gift", this).a("cmd_do_send_gift", this).a("cmd_show_gift_relay_dialog", this).a("cmd_gift_entry_click", this).a("data_pre_show_keyboard", this).a("data_scale_video_gift", this).a("cmd_reset_video_gift", this).a("cmd_show_screen", this).a("data_online_changed_list", this);
        GiftEffectManager.a.a(this.dataCenter, this.context, this.d.getId());
        ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).registerObserve();
        this.r = ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).observePkState().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$GiftWidget$DDHBaOHMGo9UKivBksNAChRqOHQ
            public final void accept(Object obj) {
                GiftWidget.this.a((c.f) obj);
            }
        }, com.bytedance.android.live.core.rxutils.j.b());
        JSONObject jSONObject = new JSONObject();
        this.f = jSONObject;
        try {
            jSONObject.put("source", this.d.getUserFrom());
            this.f.put("live_source", this.dataCenter.e("log_live_feed_layout"));
            this.f.put("request_id", this.d.getRequestId());
            this.f.put(DefaultLivePlayerActivity.LOG_PB, this.d.getLog_pb());
            this.f.put("enter_from", this.dataCenter.e("log_enter_live_source"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        ((r) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).get(r.class), r.class, "com.byted.broadcast.lite")).a(this.dataCenter);
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c.f fVar) throws Exception {
        VideoGiftWidget videoGiftWidget = this.g;
        if (videoGiftWidget != null) {
            videoGiftWidget.a(fVar);
        }
    }

    private void d() {
        enableSubWidgetManager();
        if (com.bytedance.android.livesdk.gift.util.a.b() != null) {
            com.bytedance.android.livesdk.gift.util.a.b().a(this.context, this.dataCenter);
        }
        a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    private void e() {
        Room currentRoom;
        com.bytedance.android.live.room.b_.a crossRoomGift = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCrossRoomGift();
        if (crossRoomGift == null || (currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom()) == null || crossRoomGift.d() || TextUtils.isEmpty(crossRoomGift.a()) || crossRoomGift.b() == null || crossRoomGift.c() <= 0) {
            return;
        }
        try {
            String queryParameter = Uri.parse(crossRoomGift.a()).getQueryParameter(DefaultLivePlayerActivity.ROOM_ID);
            if (StringUtils.isEmpty(queryParameter)) {
                throw new IllegalStateException("schema not contain room id");
            }
            if (currentRoom.getId() != Long.parseLong(queryParameter)) {
                return;
            }
            try {
                String queryParameter2 = Uri.parse(crossRoomGift.a()).getQueryParameter("gift_id");
                if (StringUtils.isEmpty(queryParameter2)) {
                    throw new IllegalStateException("schema not contain enableGift id");
                }
                long parseLong = Long.parseLong(queryParameter2);
                User b = crossRoomGift.b();
                if (GiftManager.inst().findGiftById(parseLong) == null) {
                    return;
                }
                bb bbVar = new bb();
                CommonMessageData commonMessageData = new CommonMessageData();
                commonMessageData.messageId = crossRoomGift.c();
                bbVar.setBaseMessage(commonMessageData);
                bbVar.a(parseLong);
                bbVar.a(b);
                this.dataCenter.a("cmd_show_notify_special_gift", bbVar);
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.a(6, a, e.getStackTrace());
            }
        } catch (Exception e2) {
            com.bytedance.android.live.core.b_.a.a(6, a, e2.getStackTrace());
        }
    }

    private <T> void a(Class<T> cls) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$GiftWidget$sEKJNxVm0m6IDdPQFb_Zgv48J04
            public final void accept(Object obj) {
                GiftWidget.this.a(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) throws Exception {
        if (ZeusTransformUtils.instanceOf(obj, bg.class)) {
            a((bg) ZeusTransformUtils.preCheckCast(obj, bg.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, p.class)) {
            a((p) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(obj, as.class)) {
            a((as) ZeusTransformUtils.preCheckCast(obj, as.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(obj, SendGiftErrorEvent.class)) {
            a((SendGiftErrorEvent) ZeusTransformUtils.preCheckCast(obj, SendGiftErrorEvent.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a aVar = this.k;
        if (aVar != null && aVar.isShowing()) {
            this.k.dismiss();
        }
        this.q.b(ToolbarButton.GIFT, this.o);
        this.q.b(ToolbarButton.BROADCAST_GIFT, this.o);
        this.q.b(ToolbarButton.GIFT_ANIMATION, this.p);
        m();
        j();
        k();
        Disposable disposable = this.r;
        if (disposable != null && !disposable.isDisposed()) {
            this.r.dispose();
        }
        this.dataCenter.a(this);
        ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).removeObserve();
        this.b.detachView();
        GiftLogUtils.a("GiftWidget unLoad");
        this.k = null;
        this.l = null;
        this.m = null;
        GiftEffectManager.a.a(this.dataCenter);
        GiftManager.inst().clearAnchorGiftList();
    }

    private void a(long j, int i, String str) {
        if (isViewValid()) {
            if (((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"));
            } else {
                this.b.a((String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite"), j, null, i, str);
            }
        }
    }

    private void f() {
        this.g.c();
    }

    private void a(User user, LocateGiftInfo locateGiftInfo, int i) {
        Room room;
        if (!isViewValid() || (room = this.d) == null) {
            return;
        }
        if (room.getRoomAuthStatus() != null && !this.d.getRoomAuthStatus().enableGift) {
            if (this.d.getRoomAuthStatus().offReason != null && !TextUtils.isEmpty(this.d.getRoomAuthStatus().offReason.gift)) {
                au.a(this.d.getRoomAuthStatus().offReason.gift);
                return;
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_disable_send_gift, "string", "ttlive_disable_send_gift"));
                return;
            }
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a aVar = this.k;
        if (aVar != null && aVar.isShowing()) {
            if (com.bytedance.android.livesdk.gift.util.f.c() != locateGiftInfo.getTargetPageType()) {
                com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.C0119b(locateGiftInfo.getTargetPageType(), locateGiftInfo.getTargetPageType() == 0));
            }
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.f(locateGiftInfo));
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().childrenManagerForbidWalletFunctions()) {
            com.bytedance.android.live.uikit.c.a.a(this.context, ZeusTransformUtils.mapRes(R.string.ttlive_children_manager_wallet_info, "string", "ttlive_children_manager_wallet_info"));
            return;
        }
        if (((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"));
            return;
        }
        if (((bk) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_VBOOST_OPT.getValue(), bk.class, "com.byted.broadcast.lite")).a) {
            ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).startVBoost(2, ((bk) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_VBOOST_OPT.getValue(), bk.class, "com.byted.broadcast.lite")).d);
        }
        this.e = user == null ? this.d.getOwner() : user;
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (i == 100) {
            a(user);
            return;
        }
        a.InterfaceC0117a interfaceC0117a = new a.InterfaceC0117a() { // from class: com.bytedance.android.livesdk.gift.platform.core.GiftWidget.1
            @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.a.InterfaceC0117a
            public boolean a(com.bytedance.android.livesdk.gift.model.j jVar, int i2, boolean z, long j) {
                if (z) {
                    if (j != -63) {
                        jVar.a(j);
                    }
                    GiftWidget.this.a(jVar, i2);
                }
                return GiftWidget.this.isViewValid();
            }

            @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.a.InterfaceC0117a
            public boolean a(Exception exc, Runnable runnable) {
                GiftWidget.a(GiftWidget.this, exc, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
                return GiftWidget.this.isViewValid();
            }
        };
        this.dataCenter.a("data_gift_group_id", Long.valueOf(this.n));
        if (ZeusTransformUtils.instanceOf(this.context, FragmentActivity.class)) {
            User user2 = this.e;
            String id = user2 != null ? user2.getId() : "";
            Room room2 = this.d;
            boolean equals = id.equals(room2 != null ? room2.getOwnerUserId() : "");
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.p(false, true));
            com.bytedance.android.livesdk.gift.util.a.a(GiftStateMachineConfig.b.s.a);
            r rVar = (r) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).get(r.class), r.class, "com.byted.broadcast.lite");
            if (!GiftManager.inst().isAllowSendToGuest()) {
                this.e = this.d.getOwner();
            }
            rVar.a(this.context, this.dataCenter, this.e, (locateGiftInfo.getTargetGift() == null || locateGiftInfo.getTargetGift().d() == -1) && i == 1);
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.h());
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.a(this.e));
            com.bytedance.android.livesdk.gift.util.f.a(interfaceC0117a);
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a a2 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.a(this.context, booleanValue, equals, i, locateGiftInfo, this.c, this.dataCenter, interfaceC0117a, rVar);
            this.k = a2;
            a2.a(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$GiftWidget$3H0XSw2wepN6j0VOwYWqk2fzir4
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    GiftWidget.this.b(dialogInterface);
                }
            });
            this.s = System.currentTimeMillis();
            rVar.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(0, null));
            this.k.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "GiftDialogFragmentV2");
            l();
            Context context = this.context;
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            Room room3 = this.d;
            JSONObject jSONObject = this.f;
            User user3 = this.e;
            GiftLogUtils.a(context, aVar2, room3, jSONObject, user3 != null ? user3.getId() : "", i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface) {
        this.k = null;
        GiftLogUtils.a(this.s);
    }

    private void a(User user) {
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        User user2 = this.e;
        String id = user2 != null ? user2.getId() : "";
        Room room = this.d;
        boolean equals = TextUtils.equals(id, room != null ? room.getOwnerUserId() : "");
        com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i iVar = (com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).get(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i.class), com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i.class, "com.byted.broadcast.lite");
        iVar.a(this.context, this.dataCenter, this.e);
        this.l = AirdropGiftDialogFragment.a(this.context, equals, iVar, booleanValue, new a.InterfaceC0117a() { // from class: com.bytedance.android.livesdk.gift.platform.core.GiftWidget.2
            @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.a.InterfaceC0117a
            public boolean a(com.bytedance.android.livesdk.gift.model.j jVar, int i, boolean z, long j) {
                if (z) {
                    GiftWidget.this.a(jVar, i);
                }
                return GiftWidget.this.isViewValid();
            }

            @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.a.InterfaceC0117a
            public boolean a(Exception exc, Runnable runnable) {
                GiftWidget.a(GiftWidget.this, exc, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
                return GiftWidget.this.isViewValid();
            }
        }, this.dataCenter, new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$GiftWidget$7oGR9WuGfo9JjS828n-Z5hatAog
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GiftWidget.this.a(dialogInterface);
            }
        });
        if (ZeusTransformUtils.instanceOf(this.context, FragmentActivity.class)) {
            this.l.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "AirdropGiftDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        this.l = null;
    }

    private void j() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a aVar = this.k;
        if (aVar != null && aVar.getIsViewValid()) {
            this.k.dismissAllowingStateLoss();
            this.k = null;
            return;
        }
        AirdropGiftDialogFragment airdropGiftDialogFragment = this.l;
        if (airdropGiftDialogFragment == null || !airdropGiftDialogFragment.getIsViewValid()) {
            return;
        }
        this.l.dismissAllowingStateLoss();
        this.l = null;
    }

    public void a(com.bytedance.android.livesdk.gift.model.j jVar, int i) {
        com.bytedance.android.livesdk.gift.model.c findGiftById;
        if (isViewValid()) {
            com.bytedance.android.livesdk.gift.platform.core.ui.b bVar = this.m;
            if ((bVar == null || !bVar.isShowing()) && (findGiftById = GiftManager.inst().findGiftById(jVar.d())) != null) {
                if (findGiftById.getType() == 2 || findGiftById.getType() == 8 || findGiftById.getType() == 4) {
                    String str = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite");
                    boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    if (com.bytedance.android.livesdk.gift.util.a.b() != null && com.bytedance.android.livesdk.gift.util.a.b().f() != null) {
                        this.e = com.bytedance.android.livesdk.gift.util.a.b().f();
                    }
                    com.bytedance.android.livesdk.gift.platform.core.ui.b bVar2 = new com.bytedance.android.livesdk.gift.platform.core.ui.b((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), this.d, this.e, this.c, booleanValue, jVar, str, i);
                    this.m = bVar2;
                    bVar2.a(this.n);
                    this.m.a(this.dataCenter);
                    this.m.a(new b.c() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$GiftWidget$tKI_oF0GKD4NfsidUUmoQMGKcvo
                        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.b.c
                        public final void onGiftSendFailure(Exception exc, Runnable runnable) {
                            GiftWidget.this.a(exc, runnable);
                        }
                    });
                    this.m.setCanceledOnTouchOutside(true);
                    this.m.show();
                }
            }
        }
    }

    private void k() {
        com.bytedance.android.livesdk.gift.platform.core.ui.b bVar = this.m;
        if (bVar == null || !bVar.isShowing()) {
            return;
        }
        this.m.dismiss();
        this.m = null;
    }

    public void a(bg bgVar) {
        if (isViewValid()) {
            if (bgVar.c() != null && com.bytedance.android.livesdk.gift.util.a.a() != null) {
                com.bytedance.android.livesdk.gift.util.a.a().i().a(bgVar.c());
            }
            this.n = bgVar.b();
            User a2 = bgVar.a();
            if (a2 == null) {
                String f = bgVar.f();
                Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.t.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                    if (dVar != null && dVar.a() != null && TextUtils.equals(dVar.a().getId(), f)) {
                        a2 = dVar.a();
                        break;
                    }
                }
            }
            a(a2, bgVar.e(), bgVar.d());
        }
    }

    private void a(p pVar) {
        if (pVar != null && pVar.a() == 2 && pVar.b() == 1) {
            com.bytedance.android.livesdk.ao.b.cI.setValue(true);
        } else if (pVar != null && pVar.a() == 2 && pVar.b() == 2) {
            com.bytedance.android.livesdk.ao.b.cI.setValue(false);
        }
    }

    private void a(as asVar) {
        j();
    }

    private void a(SendGiftErrorEvent sendGiftErrorEvent) {
        a(sendGiftErrorEvent.getThrowable(), sendGiftErrorEvent.getRunnable());
    }

    private void l() {
        com.bytedance.android.livesdk.ak.a.a().a(new p(1, 2));
        com.bytedance.android.livesdk.ao.b.cH.setValue(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (!isViewValid() || this.context == null) {
            return;
        }
        SendGiftUtils.a.a(this.context, this.dataCenter, th, runnable2, 1);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.e.a
    public void a(bb bbVar, boolean z) {
        com.bytedance.android.livesdk.gift.model.c findGiftById;
        GiftTrayWidget giftTrayWidget;
        if (isViewValid()) {
            long j = bbVar.j();
            Room room = this.d;
            if (room != null && room.getOwner() != null && (bbVar.n() == null || TextUtils.isEmpty(bbVar.n().getId()) || bbVar.n().getId().equals(this.d.getOwner().getId()))) {
                this.dataCenter.a("data_anchor_ticket_count", Long.valueOf(j));
                if (bbVar.k() > 0) {
                    this.dataCenter.a("data_current_room_ticket_count", Long.valueOf(bbVar.k()));
                }
            }
            if (!z || bbVar.m || bbVar.l() == 1) {
                if (bbVar.s() != null) {
                    findGiftById = bbVar.s();
                } else {
                    findGiftById = GiftManager.inst().findGiftById(bbVar.g());
                }
                if (findGiftById == null) {
                    com.bytedance.android.live.core.b_.a.e(a, "用户本地没有该礼物， giftMessageId = " + bbVar.getMessageId() + ",  giftId = " + bbVar.g() + ", logId = " + bbVar.e());
                    return;
                }
                com.bytedance.android.live.gift.b giftType = GiftManager.inst().getGiftType(findGiftById);
                if (a(bbVar, giftType) || GiftEffectManager.a((Object) bbVar, this.d)) {
                    return;
                }
                switch (AnonymousClass3.a[giftType.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        if (!c()) {
                            NormalGiftAnimWidget normalGiftAnimWidget = this.h;
                            if (normalGiftAnimWidget != null) {
                                normalGiftAnimWidget.a(bbVar);
                            }
                        } else {
                            GiftTrayWidget giftTrayWidget2 = this.i;
                            if (giftTrayWidget2 != null) {
                                giftTrayWidget2.a(bbVar);
                            }
                        }
                        if (n() && (giftTrayWidget = this.j) != null) {
                            giftTrayWidget.a(bbVar);
                            break;
                        }
                        break;
                    case 8:
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        this.g.a(bbVar);
                        break;
                }
                this.b.a(bbVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.GiftWidget$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.bytedance.android.live.gift.b_.values().length];
            a = iArr;
            try {
                iArr[com.bytedance.android.live.gift.b_.h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.bytedance.android.live.gift.b_.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.bytedance.android.live.gift.b_.b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.bytedance.android.live.gift.b_.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[com.bytedance.android.live.gift.b_.d.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[com.bytedance.android.live.gift.b_.i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[com.bytedance.android.live.gift.b_.j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[com.bytedance.android.live.gift.b_.e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[com.bytedance.android.live.gift.b_.f.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private boolean a(bb bbVar, com.bytedance.android.live.gift.b bVar) {
        com.bytedance.android.live.gift.c a2 = com.bytedance.android.livesdk.gift.platform.core.manager.a.a().a(bVar);
        if (a2 == null) {
            return false;
        }
        a2.a(bbVar);
        return a2.a();
    }

    private void m() {
        if (!c()) {
            this.h.b();
        }
        com.bytedance.android.livesdk.message.i.a().c();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.e.a
    public void a(com.bytedance.android.livesdk.gift.model.j jVar) {
        SendGiftUtils.a.a(jVar, isViewValid(), this.dataCenter);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.e.a
    public void a(com.bytedance.android.livesdk.message.model.c cVar) {
        if (GiftEffectManager.a(cVar, this.d)) {
            return;
        }
        this.g.a(cVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.e.a
    public void a(eo eoVar) {
        if (eoVar.b == 1) {
            int i = eoVar.a;
            if (i == 1) {
                al.a().a(ToolbarButton.GIFT, eoVar.a());
            } else {
                if (i != 2) {
                    return;
                }
                al.a().a(ToolbarButton.FAST_GIFT, eoVar.a());
            }
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.e.a
    public void b(Throwable th) {
        a(th, (Runnable) null);
    }

    private void a(bb bbVar) {
        if (bbVar == null) {
            return;
        }
        bbVar.a(true);
        a(bbVar, false);
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.gift.util.a.b() == null || context2 == null || !ZeusTransformUtils.instanceOf(this.contentView, ViewGroup.class)) {
            return;
        }
        List<d> h = com.bytedance.android.livesdk.gift.util.a.b().h();
        VideoGiftWidget videoGiftWidget = new VideoGiftWidget();
        this.g = videoGiftWidget;
        h.add(new d(null, videoGiftWidget, 4, false));
        if (c()) {
            this.i = new GiftTrayWidget();
            if (!n()) {
                h.add(new d(null, this.i, 2, false));
            }
        } else {
            this.h = new NormalGiftAnimWidget();
            if (!n()) {
                h.add(new d(null, this.h, 2, true));
            }
        }
        Collections.sort(h, new Comparator() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$GiftWidget$KG4JRAVEIGtUniOXT05_0KjoSi4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a2;
                a2 = GiftWidget.a((d) obj, (d) obj2);
                return a2;
            }
        });
        if (ZeusTransformUtils.instanceOf(this.contentView, ViewGroup.class)) {
            for (int i = 0; i < h.size(); i++) {
                d dVar = (d) ZeusTransformUtils.preCheckCast(h.get(i), d.class, "com.byted.broadcast.lite");
                ViewGroup b = dVar.b();
                if (b == null) {
                    b = a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i);
                }
                b.setId(i);
                ((ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView, ViewGroup.class, "com.byted.broadcast.lite")).addView(b);
                this.subWidgetManager.a(i, dVar.a(), dVar.d());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(d dVar, d dVar2) {
        return dVar.c() - dVar2.c();
    }

    private FrameLayout a(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context2);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setId(i);
        return frameLayout;
    }

    public Widget a() {
        if (!n()) {
            return null;
        }
        if (this.j == null) {
            this.j = new GiftTrayWidget();
        }
        return this.j;
    }

    private boolean n() {
        return !w() && com.bytedance.android.livesdk.utils.b.b.a(this.c, this.d.isMediaRoom());
    }
}
