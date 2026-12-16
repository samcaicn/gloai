package com.bytedance.android.livesdk.rank.watchuser.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.ak;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.chatroom.event.bg;
import com.bytedance.android.livesdk.chatroom.n.o;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.message.model.aj;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdk.rank.UserRankMonitor;
import com.bytedance.android.livesdk.rank.c;
import com.bytedance.android.livesdk.rank.e;
import com.bytedance.android.livesdk.rank.event.ShowCurrentRankDialogEvent;
import com.bytedance.android.livesdk.rank.f;
import com.bytedance.android.livesdk.rank.model.j;
import com.bytedance.android.livesdk.rank.view.widget.AbsIndicatorAnimWidget;
import com.bytedance.android.livesdk.rank.watchuser.a.a;
import com.bytedance.android.livesdk.rank.watchuser.a.b;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.r;
import com.bytedance.android.livesdk.utils.u;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveRoomWatchUserWidget extends AbsIndicatorAnimWidget implements Observer<d>, com.bytedance.android.livesdk.rank.d, e, f, WeakHandler.IHandler, g {
    private static final String c = "com.bytedance.android.livesdk.rank.watchuser.view.LiveRoomWatchUserWidget";
    private static final int d = an.a(34.0f);
    private static final int e = an.a(4.0f);
    private static final int f = an.a(6.0f);
    private static final int g = an.a(8.0f);
    private int A;
    GestureDetector b;
    private Room i;
    private boolean j;
    private String k;
    private TextView l;
    private RecyclerView m;
    private Top3WatchUserView n;
    private View o;
    private View p;
    private View q;
    private a r;
    private com.bytedance.android.livesdk.rank.c.a s;
    private FragmentActivity t;
    private WeakHandler u;
    private h w;
    private c x;
    private com.ss.ugc.live.b.a.c.d y;
    private ValueAnimator z;
    private final CompositeDisposable h = new CompositeDisposable();
    private boolean v = true;
    private int B = 0;
    private int C = 0;

    public void a(j jVar) {
    }

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(Exception exc) {
    }

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(boolean z, long j, String str, String str2, int i) {
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(d dVar) {
        h hVar;
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        char c2 = 65535;
        switch (a.hashCode()) {
            case -774172322:
                if (a.equals("cmd_dismiss_dialog_end")) {
                    c2 = 0;
                    break;
                }
                break;
            case -40734400:
                if (a.equals("data_user_card_change")) {
                    c2 = 1;
                    break;
                }
                break;
            case 294674590:
                if (a.equals("data_keyboard_status_douyin")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                if (!isViewValid() || (hVar = this.w) == null) {
                    return;
                }
                hVar.dismiss();
                return;
            case 1:
                j();
                return;
            case 2:
                if (dVar.b() != null) {
                    UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? 4 : 0);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget
    public Animator startShowAnimation() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(200L);
        duration.start();
        return duration;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        c cVar = this.x;
        if (cVar != null && (cVar.a(this.dataCenter) || this.x.b(this.dataCenter))) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_watch_user_new_style, "layout", "ttlive_module_live_room_watch_user_new_style");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_watch_user, "layout", "ttlive_module_live_room_watch_user");
    }

    @Override // com.bytedance.android.livesdk.rank.view.widget.AbsIndicatorAnimWidget, com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object... objArr) {
        super.a(objArr);
        this.l = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.online_info, "id", "online_info")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.m = (RecyclerView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.watch_user_list_view, "id", "watch_user_list_view")), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.n = (Top3WatchUserView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.top_watch_user_view, "id", "top_watch_user_view")), Top3WatchUserView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.s = new com.bytedance.android.livesdk.rank.c.a();
        SSLinearLayoutManager sSLinearLayoutManager = new SSLinearLayoutManager(this.context, 0, false);
        b bVar = new b(this.context, this.dataCenter, e());
        this.r = bVar;
        bVar.setHasStableIds(true);
        this.m.setLayoutManager(sSLinearLayoutManager);
        this.m.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.m.setAdapter(this.r);
        n();
        c cVar = this.x;
        if (cVar != null && (cVar.a(this.dataCenter) || this.x.b(this.dataCenter))) {
            this.o = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.online_icon, "id", "online_icon"));
            View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.online_info_area, "id", "online_info_area"));
            this.p = findViewById;
            UIUtils.setClickListener(true, findViewById, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.-$$Lambda$LiveRoomWatchUserWidget$cuG8XLxrM4_q4OorV-njLnLWgzc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LiveRoomWatchUserWidget.this.b(view);
                }
            });
        }
        UIUtils.setClickListener(true, this.l, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.-$$Lambda$LiveRoomWatchUserWidget$q1w93fQVkZuwvAwLST1_ESwWgHE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveRoomWatchUserWidget.this.a(view);
            }
        });
        this.m.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.LiveRoomWatchUserWidget.1
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            }

            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    LiveRoomWatchUserWidget.this.u.sendMessageDelayed(LiveRoomWatchUserWidget.this.u.obtainMessage(0), 5000L);
                } else {
                    LiveRoomWatchUserWidget.this.u.removeMessages(0);
                }
            }
        });
        this.m.setVisibility(8);
        this.n.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (ak.a()) {
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (ak.a()) {
            l();
        }
    }

    @Override // com.bytedance.android.livesdk.rank.view.widget.AbsIndicatorAnimWidget, com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object... objArr) {
        super.b(objArr);
        this.s.a((e) this);
        this.i = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z = false;
        this.j = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", (String) false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        this.v = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", (String) true), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        this.k = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.n.a(this.dataCenter);
        this.r.a(this.j);
        this.r.a(this.dataCenter);
        a aVar = this.r;
        c cVar = this.x;
        aVar.b(cVar != null && cVar.a(this.dataCenter));
        this.t = (FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RoomAuthStatus roomAuthStatus = this.i.mRoomAuthStatus;
        com.bytedance.android.livesdk.rank.c.a aVar2 = this.s;
        if (roomAuthStatus != null && roomAuthStatus.countType == 1) {
            z = true;
        }
        aVar2.a(z);
        if (this.i.getStats() != null) {
            this.s.a(Pair.create(Integer.valueOf(this.i.getStats().getTotalUser()), this.i.getStats().getTotalUserStr()));
        }
        if (this.dataCenter != null) {
            this.y = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (String) null), com.ss.ugc.live.b.a.c.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (!this.j) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("anchor_id", this.i.getOwnerUserId());
                hashMap.put(IPerformanceManager.Params.room_id, this.i.getIdStr());
                hashMap.put("rank_type", new String[]{"money", "fans", "nothing", "room_money"}[3]);
                ((IHostLog) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostLog.class), IHostLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).logV3("livesdk_live_room_info", hashMap);
            } catch (Exception e2) {
                Logger.throwException(e2);
            }
        }
        k();
        this.u = new WeakHandler(this.context.getMainLooper(), this);
        this.dataCenter.b("data_anchor_ticket_count", (Observer<d>) this).b("data_current_room_ticket_count", (Observer<d>) this).b("data_login_event", (Observer<d>) this).b("data_keyboard_status_douyin", (Observer<d>) this).a("data_user_in_room", (Observer<d>) this).a("cmd_dismiss_dialog_end", (Observer<d>) this).a("data_xt_followed_change", (Observer<d>) this).a("data_user_card_change", (Observer<d>) this).a("cmd_wanna_follow_anchor", (Observer<d>) this);
        Room room = this.i;
        if (room != null && room.getOwner() != null) {
            this.s.a(this.i.getId(), this.i.getOwner().getId(), 18);
        }
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.rank.event.b.class).compose(com.bytedance.android.live.core.rxutils.j.a()).as(autoDispose()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.-$$Lambda$LiveRoomWatchUserWidget$Mrjrva9Yw8LE5xDXTn8ERFCeQsk
            public final void accept(Object obj) {
                LiveRoomWatchUserWidget.this.b((com.bytedance.android.livesdk.rank.event.b) obj);
            }
        });
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.rank.model.j.class).compose(com.bytedance.android.live.core.rxutils.j.a()).as(autoDispose()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.-$$Lambda$yv7f2kplxyFcRkUsa0Wlz6QSbDA
            public final void accept(Object obj) {
                LiveRoomWatchUserWidget.this.a((com.bytedance.android.livesdk.rank.model.j) obj);
            }
        });
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(ShowCurrentRankDialogEvent.class).compose(com.bytedance.android.live.core.rxutils.j.a()).as(autoDispose()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.-$$Lambda$HvBp9HGHRLgMuBx_K5c_bT2U9EQ
            public final void accept(Object obj) {
                LiveRoomWatchUserWidget.this.a((ShowCurrentRankDialogEvent) obj);
            }
        });
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(bg.class).compose(com.bytedance.android.live.core.rxutils.j.a()).as(autoDispose()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.-$$Lambda$u4vj39gnTDVYCaERo4fAmlesaYI
            public final void accept(Object obj) {
                LiveRoomWatchUserWidget.this.a((bg) obj);
            }
        });
        j();
    }

    private boolean f() {
        Room room = this.i;
        return room == null || !room.isHideOnlineCount();
    }

    private void j() {
        com.bytedance.android.live.base.d.b bVar = com.bytedance.android.live.base.d.b.a;
        com.bytedance.android.live.base.d.b.b();
        UIUtils.setViewVisibility(e(), 0);
        UIUtils.setViewVisibility(this.q, 0);
    }

    public void a(ShowCurrentRankDialogEvent showCurrentRankDialogEvent) {
        h hVar = this.w;
        if (hVar != null && hVar.isShowing()) {
            this.w.dismiss();
        }
        this.w = null;
        b(showCurrentRankDialogEvent.getA());
    }

    public void a(bg bgVar) {
        h hVar;
        if (!isViewValid() || (hVar = this.w) == null) {
            return;
        }
        hVar.dismiss();
    }

    private void k() {
        if (isViewValid()) {
            if (f()) {
                UIUtils.setViewVisibility(this.l, 0);
                UIUtils.setViewVisibility(this.p, 0);
                if (this.i != null) {
                    this.dataCenter.c("data_member_count", (Object) Integer.valueOf(this.i.getUserCount()));
                    RoomAuthStatus roomAuthStatus = this.i.getRoomAuthStatus();
                    if (roomAuthStatus != null && roomAuthStatus.countType == 1) {
                        a(this.i.getStats().getTotalUser(), u.b(this.i));
                    } else {
                        a(this.i.getUserCount(), u.c(this.i));
                    }
                }
            } else {
                UIUtils.setViewVisibility(this.l, 8);
                UIUtils.setViewVisibility(this.p, 8);
            }
            d();
        }
    }

    @Override // com.bytedance.android.livesdk.rank.view.widget.AbsIndicatorAnimWidget, com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        super.a_();
        this.h.clear();
        h hVar = this.w;
        if (hVar != null) {
            hVar.dismiss();
        }
        if (this.dataCenter != null) {
            this.dataCenter.a(this);
        }
        com.ss.ugc.live.b.a.c.d dVar = this.y;
        if (dVar != null) {
            dVar.a(this);
        }
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.z.cancel();
        }
        this.s.detachView();
        this.r.a();
        this.w = null;
        this.n.a();
    }

    private void l() {
        h hVar = this.w;
        if (hVar != null && hVar.isShowing()) {
            this.w.dismiss();
        }
        b(-1);
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live");
        hashMap.put("event_type", "click");
        hashMap.put("event_page", "live_detail");
        hashMap.put("event_module", "top_tab");
        com.bytedance.android.livesdk.log.h.a().a("audience_list_click", new s().b("live").f("click").a("live_detail").c("top_tab"));
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        super.onPause();
        if (com.bytedance.android.livesdk.floatwindow.g.b("msg_view") != null) {
        }
    }

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(List<com.bytedance.android.livesdk.rank.model.a> list, List<com.bytedance.android.livesdk.rank.model.a> list2) {
        List<com.bytedance.android.livesdk.rank.model.a> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final List<com.bytedance.android.livesdk.rank.model.a> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!isViewValid() || list4 == null) {
            return;
        }
        b(list3, list4);
        boolean z = true;
        if (!CollectionUtils.isEmpty(list3)) {
            for (int i = 0; i < list3.size(); i++) {
                ((com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(list3.get(i), com.bytedance.android.livesdk.rank.model.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(true);
                list4.add(i, list3.get(i));
            }
        }
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_THREE_USER_SEQ_LIST.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() && !o.a.a()) {
            z = false;
        }
        if (z) {
            list4 = list4.subList(0, Math.min(list4.size(), 3));
        }
        this.r.a(list4);
        this.m.post(new Runnable() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.-$$Lambda$LiveRoomWatchUserWidget$evtZIobzHdn0gL6zvpOBVZAIW0U
            @Override // java.lang.Runnable
            public final void run() {
                LiveRoomWatchUserWidget.this.a(list4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (isViewValid()) {
            if (ZeusTransformUtils.instanceOf(this.m.getLayoutManager(), LinearLayoutManager.class)) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(this.m.getLayoutManager(), LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (com.bytedance.android.live.uikit.c.b.a(this.context) && d * list2.size() > this.m.getWidth()) {
                    if (!linearLayoutManager.getStackFromEnd()) {
                        linearLayoutManager.setStackFromEnd(true);
                        this.m.requestLayout();
                        this.m.scrollToPosition(0);
                    }
                } else if (((LinearLayoutManager) ZeusTransformUtils.preCheckCast(this.m.getLayoutManager(), LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getStackFromEnd()) {
                    linearLayoutManager.setStackFromEnd(false);
                    this.m.requestLayout();
                }
            }
            o();
        }
    }

    private void b(List<com.bytedance.android.livesdk.rank.model.a> list, List<com.bytedance.android.livesdk.rank.model.a> list2) {
        boolean z = (CollectionUtils.isEmpty((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && CollectionUtils.isEmpty((List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) ? false : true;
        boolean f2 = f();
        if (z) {
            this.m.setVisibility(0);
        } else {
            this.m.setVisibility(8);
        }
        if (!f2 && !z) {
            UIUtils.setViewVisibility(this.q, 8);
        } else {
            UIUtils.setViewVisibility(this.q, 0);
        }
    }

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(int i, String str) {
        b(i, str, str);
    }

    private void b(int i, String str, String str2) {
        a aVar;
        if (isViewValid()) {
            if (TextUtils.isEmpty(str)) {
                if (this.A != 0) {
                    return;
                } else {
                    str = Room.USER_FROM_TIMELINE;
                }
            }
            this.dataCenter.c("data_member_count", (Object) Integer.valueOf(i));
            if (TextUtils.isEmpty(str2)) {
                str2 = Room.USER_FROM_TIMELINE;
            }
            this.dataCenter.c("data_member_count_str", (Object) str2);
            b(i, str);
            if (i != 0 || (aVar = this.r) == null) {
                return;
            }
            aVar.a();
        }
    }

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(int i, String str, String str2) {
        boolean z = false;
        if (this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", (String) false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            z = true;
        }
        b(i, z ? str2 : str, str);
        if (this.dataCenter == null || TextUtils.isEmpty(str2)) {
            return;
        }
        this.dataCenter.c("data_exact_member_count_str", (Object) str2);
    }

    @Override // com.bytedance.android.livesdk.rank.f
    public void a(String str) {
        a aVar = this.r;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        RecyclerView recyclerView;
        if (message.what != 0 || (recyclerView = this.m) == null) {
            return;
        }
        recyclerView.scrollToPosition(0);
    }

    private void b(int i, String str) {
        View view;
        c cVar = this.x;
        if (cVar != null && cVar.b(this.dataCenter)) {
            if (i < 10 && (view = this.o) != null) {
                UIUtils.setViewVisibility(view, 0);
            } else {
                UIUtils.setViewVisibility(this.o, 8);
            }
        }
        RoomAuthStatus roomAuthStatus = this.i.mRoomAuthStatus;
        String string = (roomAuthStatus == null || 1 != roomAuthStatus.countType) ? "" : ZeusTransformUtils.getResources(this.context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getString(ZeusTransformUtils.mapRes(R.string.ttlive_accumulated_user_count_suffix, "string", "ttlive_accumulated_user_count_suffix"));
        this.l.setText(str + string);
        a(i);
    }

    private void a(int i) {
        if (m()) {
            if (i < 100000) {
                this.l.setMinWidth(an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_room_watch_room_info_width, "dimen", "ttlive_room_watch_room_info_width")));
                this.l.setPadding(0, 0, 0, 0);
                return;
            } else {
                this.l.setMinWidth(0);
                TextView textView = this.l;
                int i2 = g;
                textView.setPadding(i2, 0, i2, 0);
                return;
            }
        }
        int d2 = i < 100 ? an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_room_watch_room_info_width_limit, "dimen", "ttlive_room_watch_room_info_width_limit")) : 0;
        int i3 = i < 100 ? 0 : f;
        if (this.l.getMinWidth() != d2) {
            this.l.setMinWidth(d2);
        }
        if (this.l.getPaddingLeft() == i3 && this.l.getPaddingRight() == i3) {
            return;
        }
        this.l.setPadding(i3, 0, i3, 0);
    }

    private boolean m() {
        return this.j;
    }

    @Override // com.bytedance.android.livesdk.rank.view.widget.AbsIndicatorAnimWidget
    public void d() {
        if (m()) {
            return;
        }
        UIUtils.updateLayoutMargin(findViewById(ZeusTransformUtils.mapRes(R.id.online_info_root_view, "id", "online_info_root_view")), -3, -3, e, -3);
    }

    public RecyclerView e() {
        return this.m;
    }

    @Override // com.bytedance.android.livesdk.rank.d
    public void a(c cVar) {
        this.x = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(com.bytedance.android.livesdk.rank.event.b bVar) {
        String str;
        if (this.dataCenter == null) {
            return;
        }
        if (!((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().d()) {
            ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a(this.context, LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setSource("follow").setFromType(1).build()).subscribe(new com.bytedance.android.livesdk.user.g());
            return;
        }
        User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_user_in_room"), User.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.i == null || user == null || this.dataCenter == null) {
            return;
        }
        boolean z = (user.getFansClub() == null || user.getFansClub().getData() == null || !TextUtils.equals(user.getFansClub().getData().anchorId, this.i.getOwnerUserId())) ? false : true;
        if (this.j) {
            str = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_anchor_url", (String) LiveSettingKeys.LIVE_FANS_GROUP_ANCHOR_URL.getValue()), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            str = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_audience_url", (String) LiveSettingKeys.LIVE_FANS_GROUP_URL.getValue()), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        ((com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showFansEntranceDialogForDH((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, this.i.getId(), this.i.getOwnerUserId(), z, this.v, bVar.a, "", "top", r.f(this.dataCenter));
        h hVar = this.w;
        if (hVar != null) {
            hVar.dismiss();
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(bVar2, aj.class)) {
            a(((aj) ZeusTransformUtils.preCheckCast(bVar2, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(), ((aj) ZeusTransformUtils.preCheckCast(bVar2, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
        }
    }

    private void n() {
        this.b = new GestureDetector((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new GestureDetector.OnGestureListener() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.LiveRoomWatchUserWidget.2
            private long b;

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
                if (!a()) {
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_contribution_ranklist_draw", Room.class, s.class);
                }
                return false;
            }

            private boolean a() {
                long currentTimeMillis = System.currentTimeMillis();
                boolean z = currentTimeMillis - this.b < 1000;
                if (!z) {
                    this.b = currentTimeMillis;
                }
                return z;
            }
        });
        this.m.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.LiveRoomWatchUserWidget.3
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            }

            public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                LiveRoomWatchUserWidget.this.b.onTouchEvent(motionEvent);
                return false;
            }
        });
        this.m.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.LiveRoomWatchUserWidget.4
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                LiveRoomWatchUserWidget.this.o();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        LinearLayoutManager linearLayoutManager;
        if (ZeusTransformUtils.instanceOf(this.m.getLayoutManager(), LinearLayoutManager.class) && (linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(this.m.getLayoutManager(), LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int i = this.C;
            if (findLastVisibleItemPosition > i) {
                while (i <= findLastVisibleItemPosition) {
                    a(i, this.r.a(i));
                    i++;
                }
            }
            if (findFirstVisibleItemPosition < this.B) {
                for (int i2 = findFirstVisibleItemPosition; i2 <= this.B; i2++) {
                    a(i2, this.r.a(i2));
                }
            }
            this.B = findFirstVisibleItemPosition;
            this.C = findLastVisibleItemPosition;
        }
    }

    private void a(int i, com.bytedance.android.livesdk.rank.model.a aVar) {
        if (i < 0) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("order", String.valueOf(i + 1));
        hashMap.put(ILiveRoomPlayFragment.REQUEST_PAGE, "top_single_room_rank");
        hashMap.put("to_user_id", (aVar == null || aVar.a() == null) ? "" : aVar.a().getId());
        com.bytedance.android.livesdk.log.h.a().a("audience_show", hashMap, Room.class, s.class);
    }

    private void b(int i) {
        final long currentTimeMillis = System.currentTimeMillis();
        UserRankMonitor.a.a(new HashMap());
        ((IRankService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRankService.class), IRankService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showAnnieRankDialog(this.context, Room.USER_FROM_TIMELINE, i, this.i, String.valueOf(this.A), currentTimeMillis, new Function1<Integer, Void>() { // from class: com.bytedance.android.livesdk.rank.watchuser.view.LiveRoomWatchUserWidget.5
            public /* synthetic */ Object invoke(Object obj) {
                return a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public Void a(Integer num) {
                LiveRoomWatchUserWidget.this.a(num.intValue(), currentTimeMillis);
                return null;
            }
        }, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, long j) {
        com.bytedance.android.live.core.b.a.e(c, "showNativeDialog");
    }
}
