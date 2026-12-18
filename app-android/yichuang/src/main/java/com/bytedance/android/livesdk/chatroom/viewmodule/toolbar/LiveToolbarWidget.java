package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.w;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdNetWorkCallback;
import com.bytedance.android.livehostapi.business.depend.livead.model.CardCountRequest;
import com.bytedance.android.livehostapi.business.depend.livead.model.CardCountResp;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveRoomFollowMoveDownUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.mutex.ToolbarMutexHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.livead.LiveAdServiceImpl;
import com.bytedance.android.livesdk.message.model.eo;
import com.bytedance.android.livesdk.view.LivePlaceHolderView;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveToolbarWidget extends RoomRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c_.g {
    static final int a = ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_common, "layout", "ttlive_view_toolbar_common");
    protected Map<ExtendedToolbarButton, View> d;
    protected ak e;
    protected ViewGroup g;
    private boolean k;
    protected List<ToolbarButton> b = new ArrayList();
    private List<View> i = new ArrayList();
    protected Map<ToolbarButton, View> c = new HashMap();
    protected boolean f = false;
    private boolean j = false;
    private CompositeDisposable l = new CompositeDisposable();

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c = 65535;
        switch (a2.hashCode()) {
            case -1755796428:
                if (a2.equals("cmd_hide_other_toolbar")) {
                    c = 0;
                    break;
                }
                break;
            case -1548871708:
                if (a2.equals("cmd_hide_in_douyin_commerce")) {
                    c = 1;
                    break;
                }
                break;
            case 309908432:
                if (a2.equals("data_media_introduction_showing")) {
                    c = 2;
                    break;
                }
                break;
            case 1060055221:
                if (a2.equals("data_keyboard_status")) {
                    c = 3;
                    break;
                }
                break;
            case 1939188655:
                if (a2.equals("data_screen_record_is_open")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                a(((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return;
            case 1:
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.contentView.setVisibility(4);
                    return;
                } else {
                    this.contentView.setVisibility(0);
                    return;
                }
            case 2:
                this.contentView.setVisibility(((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 4 : 0);
                return;
            case 3:
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.contentView.setVisibility(4);
                    return;
                } else {
                    this.contentView.setVisibility(0);
                    this.k = false;
                    return;
                }
            case 4:
                if (!((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !this.k) {
                    r3 = 0;
                }
                this.contentView.setVisibility(r3);
                return;
            default:
                return;
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_toolbar, "layout", "ttlive_view_live_toolbar");
    }

    public void a(Object... objArr) {
        this.g = (ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), ViewGroup.class, "com.byted.broadcast.lite");
    }

    public void b(Object... objArr) {
        j();
        f();
        e();
        ak a2 = al.a();
        this.e = a2;
        this.d = a2.c();
        this.e.a(this.dataCenter);
        ak b = al.b();
        b.a(this.dataCenter);
        AudienceVideoResolutionManager.a(this.dataCenter, b);
        this.dataCenter.a("data_screen_record_is_open", this).a("data_keyboard_status", this).a("cmd_hide_other_toolbar", this).a("data_media_introduction_showing", this).a("data_broadcast_pause_state", this).b("cmd_hide_in_douyin_commerce", this);
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(MessageType.TOOLBAR_ITEM_MESSAGE.getIntType(), this);
        }
        a(this.b);
        b();
        com.bytedance.android.livesdk.al.h.k().e().a(this.dataCenter, this.context);
        this.f = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.l.add(this.e.a().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$LiveToolbarWidget$YFcYwZPq8jn4eRfXhhY_V7QqCtg
            public final void accept(Object obj) {
                LiveToolbarWidget.this.a((n.d) obj);
            }
        }));
        if (!w() && !this.f) {
            UIUtils.updateLayoutMargin(this.containerView, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 14.0f), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f));
            if (com.bytedance.android.livesdk.utils.b.a.a(false)) {
                this.g.setPadding(0, 0, 0, 0);
                UIUtils.updateLayoutMargin(this.g, -3, -3, 0, -3);
            }
            if (LiveRoomFollowMoveDownUtils.a.b()) {
                UIUtils.updateLayoutMargin(this.containerView, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f));
            }
        }
        if (w()) {
            UIUtils.updateLayoutMargin(this.g, -3, -3, com.bytedance.android.live.core.utils.an.a(12.0f), -3);
        }
        a(b);
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(n.d dVar) throws Exception {
        View view;
        if (dVar.c && (view = (View) ZeusTransformUtils.preCheckCast(this.c.get(dVar.a), View.class, "com.byted.broadcast.lite")) != null && ZeusTransformUtils.instanceOf(dVar.a, ExtendedToolbarButton.LocalIcon.class)) {
            a(((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(dVar.a, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite"), ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon(), view);
        }
    }

    private void d() {
        a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$LiveToolbarWidget$aXM2GoeTJmnygsr2m9c5ZTTR6gc
            public final void accept(Object obj) {
                LiveToolbarWidget.this.a((Room) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room) {
        this.dataCenter.a("cmd_specific_widget_loaded", LiveToolbarWidget.class.getName());
        if (!NewCommonSlotOpt.a() || BottomToolbarViewModel.a.a(this.dataCenter) == null || room == null) {
            return;
        }
        BottomToolbarViewModel.a.a(this.dataCenter).a(room);
    }

    private void a(final ak akVar) {
        Disposable subscribe = this.e.b().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$LiveToolbarWidget$Rywmc1F9QJt22-lC_BAFq6EemIE
            public final void accept(Object obj) {
                LiveToolbarWidget.this.a((n.e) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$LiveToolbarWidget$3QoBpJb2EYp9xjJV4sbKjyZoA1w
            public final void accept(Object obj) {
                LiveToolbarWidget.b((Throwable) obj);
            }
        });
        Disposable subscribe2 = akVar.b().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$LiveToolbarWidget$zNtc-SrGSOiQUFl6qAJ3FM58c_Y
            public final void accept(Object obj) {
                LiveToolbarWidget.a(ak.this, (n.e) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$LiveToolbarWidget$sc8saQeTLs5mI0QUtfu09X3NL3A
            public final void accept(Object obj) {
                LiveToolbarWidget.a((Throwable) obj);
            }
        });
        this.l.add(subscribe);
        this.l.add(subscribe2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(n.e eVar) throws Exception {
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(eVar.a), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            if (eVar.b) {
                view.setAlpha(0.64f);
            } else {
                view.setAlpha(1.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
        Logger.e(th.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ak akVar, n.e eVar) throws Exception {
        View view = (View) ZeusTransformUtils.preCheckCast(akVar.c().get(eVar.a), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            if (eVar.b) {
                view.setAlpha(0.64f);
            } else {
                view.setAlpha(1.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        Logger.e(th.getMessage());
    }

    public void a_() {
        this.l.clear();
        this.dataCenter.a(this);
        c();
        this.b.clear();
        al.f();
    }

    public void q_() {
        super.q_();
        this.l.clear();
        al.g();
    }

    public void a(List<ToolbarButton> list) {
        com.bytedance.android.livesdk.al.h.k().e().a(this.dataCenter, (List<ToolbarButton>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public void b() {
        LayoutInflater a2 = LivePlaceHolderView.a(LayoutInflater.from(this.context));
        for (int i = 0; i < this.b.size(); i++) {
            ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(this.b.get(i), ToolbarButton.class, "com.byted.broadcast.lite");
            ExtendedToolbarButton.LocalIcon a3 = ExtendedToolbarButton.a(toolbarButton);
            a3.a(i);
            View a4 = a(a2, toolbarButton, this.g);
            this.d.put(a3, a4);
            ViewParent parent = a4.getParent();
            if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(a4);
            }
            this.g.addView(a4);
            this.e.a(a3, a4);
        }
    }

    public void c() {
        Iterator<ToolbarButton> it = this.b.iterator();
        while (it.hasNext()) {
            ExtendedToolbarButton.LocalIcon a2 = ExtendedToolbarButton.a((ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite"));
            View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(a2), View.class, "com.byted.broadcast.lite");
            if (view != null) {
                this.g.removeView(view);
                this.e.b(a2, view);
            }
        }
    }

    public View a(LayoutInflater layoutInflater, ToolbarButton toolbarButton, ViewGroup viewGroup) {
        View findViewById;
        View view = (View) ZeusTransformUtils.preCheckCast(this.c.get(toolbarButton), View.class, "com.byted.broadcast.lite");
        if (view == null) {
            view = ZeusTransformUtils.inflate(layoutInflater, toolbarButton.getLayoutId(), viewGroup, false, "com.byted.broadcast.lite");
            if (toolbarButton.getLayoutId() == a) {
                this.c.put(toolbarButton, view);
            }
        }
        if (toolbarButton.getLayoutId() == a && (findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"))) != null) {
            if (this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && toolbarButton.equals(ToolbarButton.MINI_APP)) {
                findViewById.setBackgroundResource(toolbarButton.getBroadcastDrawableUnfolded());
            } else {
                findViewById.setBackgroundResource(toolbarButton.getDrawableUnfolded());
            }
        }
        a(toolbarButton, view);
        view.setTag(toolbarButton);
        view.setVisibility(8);
        if (com.bytedance.android.livesdk.utils.b.a.a(w()) && !this.f) {
            UIUtils.updateLayoutMargin(view, com.bytedance.android.live.core.utils.an.a(14.0f), -3, 0, -3);
        }
        LiveAccessibilityHelper.a(view, toolbarButton);
        return view;
    }

    private void a(ToolbarButton toolbarButton, final View view) {
        ak akVar = this.e;
        if (akVar != null) {
            n.b c = akVar.c(toolbarButton);
            if (ZeusTransformUtils.instanceOf(c, n.a.class)) {
                n.a aVar = (n.a) ZeusTransformUtils.preCheckCast(c, n.a.class, "com.byted.broadcast.lite");
                Maybe<String> a2 = aVar.a();
                CompositeDisposable compositeDisposable = this.l;
                Maybe observeOn = a2.observeOn(AndroidSchedulers.mainThread());
                view.getClass();
                compositeDisposable.add(observeOn.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$KVTKZMlDPPBz8o4Y9jP2xk_K224
                    public final void accept(Object obj) {
                        view.setContentDescription((String) obj);
                    }
                }));
                Maybe<Drawable> b = aVar.b();
                CompositeDisposable compositeDisposable2 = this.l;
                Maybe observeOn2 = b.observeOn(AndroidSchedulers.mainThread());
                view.getClass();
                compositeDisposable2.add(observeOn2.subscribe(new $$Lambda$PLhIOt1bA9Iv2w0Pttis6J8WrI0(view)));
            }
        }
    }

    public void a(boolean z) {
        a(z, this.b);
    }

    public void a(boolean z, List<ToolbarButton> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (z) {
            if (this.j) {
                return;
            }
            this.j = true;
            this.i.clear();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite");
                View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(ExtendedToolbarButton.a(toolbarButton)), View.class, "com.byted.broadcast.lite");
                if (view != null && toolbarButton != ToolbarButton.GAME_EXIT && toolbarButton != ToolbarButton.MORE && view.getVisibility() == 0) {
                    view.setVisibility(8);
                    this.i.add(view);
                }
            }
            return;
        }
        if (this.j) {
            this.j = false;
            Iterator<View> it2 = this.i.iterator();
            while (it2.hasNext()) {
                ((View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite")).setVisibility(0);
            }
            this.i.clear();
        }
    }

    private void e() {
        al.a().a(new ToolbarMutexHelper((ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView, ViewGroup.class, "com.byted.broadcast.lite"), this.dataCenter));
    }

    private void f() {
        if (this.dataCenter != null && this.dataCenter.f("data_live_broadcast_preview_info")) {
            boolean z = false;
            if (((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                com.bytedance.android.live.broadcast.api.model.o oVar = (com.bytedance.android.live.broadcast.api.model.o) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_live_broadcast_preview_info", new com.bytedance.android.live.broadcast.api.model.o()), com.bytedance.android.live.broadcast.api.model.o.class, "com.byted.broadcast.lite");
                ToolbarBroadcastStatus toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite");
                Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
                if (oVar != null) {
                    toolbarBroadcastStatus.a(oVar.a());
                    toolbarBroadcastStatus.e(oVar.c() > 0);
                    toolbarBroadcastStatus.d(oVar.b() > 0);
                    if (room != null && room.getOwner() != null && room.getOwner().isEnableShowCommerceSale()) {
                        z = true;
                    }
                    toolbarBroadcastStatus.b(z);
                }
                this.dataCenter.a("data_live_mini_app_commerce_status", toolbarBroadcastStatus);
            }
        }
    }

    private void j() {
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.f = booleanValue;
        if (booleanValue) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            String id = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId();
            CardCountRequest cardCountRequest = new CardCountRequest();
            cardCountRequest.setSecUid(id);
            if (room != null) {
                cardCountRequest.setRoomId(room.getIdStr());
            }
            if (TTLiveService.getLiveService() == null) {
                return;
            }
            new LiveAdServiceImpl().getCardCount(cardCountRequest, new ILiveAdNetWorkCallback<CardCountResp>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget.1
                @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdNetWorkCallback
                public void onError(Throwable th) {
                }

                @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdNetWorkCallback
                public /* synthetic */ void onSuccess(CardCountResp cardCountResp) {
                    a((CardCountResp) ZeusTransformUtils.preCheckCast(cardCountResp, CardCountResp.class, "com.byted.broadcast.lite"));
                }

                public void a(CardCountResp cardCountResp) {
                    if (LiveToolbarWidget.this.dataCenter.f("data_live_broadcast_preview_info")) {
                        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveToolbarWidget.this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                            ((com.bytedance.android.live.broadcast.api.model.o) ZeusTransformUtils.preCheckCast(LiveToolbarWidget.this.dataCenter.b("data_live_broadcast_preview_info", new com.bytedance.android.live.broadcast.api.model.o()), com.bytedance.android.live.broadcast.api.model.o.class, "com.byted.broadcast.lite")).a(cardCountResp.getTotal());
                            ToolbarBroadcastStatus toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(LiveToolbarWidget.this.dataCenter.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite");
                            if (toolbarBroadcastStatus.getG()) {
                                return;
                            }
                            toolbarBroadcastStatus.c(cardCountResp.getTotal() > 0);
                            LiveToolbarWidget.this.dataCenter.a("data_live_mini_app_commerce_status", toolbarBroadcastStatus);
                        }
                    }
                }
            });
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, eo.class)) {
            a((eo) ZeusTransformUtils.preCheckCast(bVar2, eo.class, "com.byted.broadcast.lite"));
        }
    }

    private void a(eo eoVar) {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (eoVar.a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), room != null ? room.getId() : 0L)) {
            if (eoVar.a != 4 && !com.bytedance.android.live.core.utils.af.a(com.bytedance.android.livesdk.chatroom.textmessage.e.b(eoVar.e.c))) {
                b(eoVar);
            } else {
                c(eoVar);
            }
        }
    }

    private void b(final eo eoVar) {
        new com.bytedance.android.live.core.utils.w().a(com.bytedance.android.livesdk.chatroom.textmessage.e.b(eoVar.e.c), new w.a() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget.2
            public void a() {
                LiveToolbarWidget.this.c(eoVar);
            }

            public void b() {
                LiveToolbarWidget.this.c(eoVar);
            }

            public void c() {
                LiveToolbarWidget.this.c(eoVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(eo eoVar) {
        eo.a aVar = eoVar.e;
        IconBubbleCommand a2 = eoVar.a();
        int i = eoVar.a;
        if (i == 1) {
            al.a().a(ToolbarButton.GIFT, a2);
            return;
        }
        if (i == 2) {
            al.a().a(ToolbarButton.FAST_GIFT, a2);
        } else if (i == 4) {
            al.a().a(ToolbarButton.MORE, a2);
        } else {
            if (i != 6) {
                return;
            }
            al.a().a(ToolbarButton.BROADCAST_EFFECT, a2);
        }
    }
}
