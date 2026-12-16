package com.bytedance.android.livesdk.rank.view.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.ak;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.chatroom.event.bg;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdk.rank.UserRankMonitor;
import com.bytedance.android.livesdk.rank.e;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import kotlin.u;

/* compiled from: LandscapeRankInfoWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 C2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0001CB\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0012\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0016J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eJ\u001f\u0010\u001f\u001a\u00020\u00182\u0010\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\u00020\u00182\u0010\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0002\u0010#J$\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\fH\u0016J4\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u00100\u001a\u00020\nH\u0016J\b\u00101\u001a\u00020\u0018H\u0002J\b\u00102\u001a\u00020\u0018H\u0016J\u001a\u00103\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u00010\fH\u0016J\u0018\u00105\u001a\u00020\u00182\u000e\u00106\u001a\n\u0018\u000107j\u0004\u0018\u0001`8H\u0016J(\u00109\u001a\u00020\u00182\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;H\u0016J\u0012\u0010>\u001a\u00020\u00182\b\u0010?\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020-H\u0002J\b\u0010B\u001a\u00020\u0018H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/bytedance/android/livesdk/rank/view/widget/LandscapeRankInfoWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/rank/IWatchUserListView;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/bytedance/android/livesdk/rank/ISetUtilWrapper;", "()V", "activity", "Landroidx/fragment/app/FragmentActivity;", "currUserCount", "", "currentUserCount", "", "enterLiveSource", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "userRankDialog", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "utilWrapper", "Lcom/bytedance/android/livesdk/rank/IRankUtilWrapper;", "watchUserPresenter", "Lcom/bytedance/android/livesdk/rank/presenter/WatchUserPresenter;", "getLayoutId", "logOnlineInfoClick", "", "logRoomInfo", "onChanged", "kvData", "onEvent", Api.KEY_V1, "Lcom/bytedance/android/livesdk/chatroom/event/WannaSendGiftEvent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMsgUserCountRefresh", "rawCount", "countStr", "exactCountStr", "onNewUserCountAdapter", "isHidden", "", "realCount", "", "middleStr", "longStr", "displayType", "onOnlineInfoClick", "onUnload", "onUserCountRefresh", "userCountStr", "onUserListError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onUserListRefresh", "seats", "", "Lcom/bytedance/android/livesdk/rank/model/CurrentRankItem;", "userList", "setRankUtilWrapper", "utilForRank", "showNativeDialog", "timeStamp", "showUserDialog", "Companion", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LandscapeRankInfoWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.bytedance.android.livesdk.rank.d, e {
    public static final a a = new a(null);
    private Room b;
    private FragmentActivity c;
    private com.bytedance.android.livesdk.rank.c.a d;
    private h e;
    private com.bytedance.android.livesdk.rank.c f;
    private int g;
    private String h;
    private String i = Room.USER_FROM_TIMELINE;

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(Exception exc) {
    }

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(List<? extends com.bytedance.android.livesdk.rank.model.a> list, List<? extends com.bytedance.android.livesdk.rank.model.a> list2) {
    }

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(boolean z, long j, String str, String str2, int i) {
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    /* compiled from: LandscapeRankInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", Api.KEY_V1, "Lcom/bytedance/android/livesdk/chatroom/event/WannaSendGiftEvent;", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Consumer<bg> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((bg) ZeusTransformUtils.preCheckCast(obj, bg.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(bg bgVar) {
            l.d(bgVar, Api.KEY_V1);
            LandscapeRankInfoWidget.this.a(bgVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeRankInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "rankType", "", "invoke", "(Ljava/lang/Integer;)Ljava/lang/Void;"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends m implements Function1 {
        final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j) {
            super(1);
            this.b = j;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final Void a(Integer num) {
            LandscapeRankInfoWidget.this.a(this.b);
            return null;
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LandscapeRankInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/rank/view/widget/LandscapeRankInfoWidget$Companion;", "", "()V", "TAG", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object[] objArr) {
        this.d = new com.bytedance.android.livesdk.rank.c.a();
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object[] objArr) {
        String str;
        Integer valueOf;
        RoomStats stats;
        User owner;
        RoomAuthStatus roomAuthStatus;
        RoomStats stats2;
        RoomAuthStatus roomAuthStatus2;
        RoomStats stats3;
        RoomStats stats4;
        RoomStats stats5;
        RoomAuthStatus roomAuthStatus3;
        this.b = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        Object e = aVar.e("log_enter_live_source");
        if (e == null) {
            e = "";
        }
        this.h = (String) ZeusTransformUtils.preCheckCast(e, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context = this.context;
        if (context == null) {
            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
        this.c = (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.livesdk.rank.c.a aVar2 = this.d;
        if (aVar2 == null) {
            l.c("watchUserPresenter");
        }
        Room room = this.b;
        aVar2.a((room == null || (roomAuthStatus3 = room.mRoomAuthStatus) == null || roomAuthStatus3.countType != 1) ? false : true);
        com.bytedance.android.livesdk.rank.c.a aVar3 = this.d;
        if (aVar3 == null) {
            l.c("watchUserPresenter");
        }
        Room room2 = this.b;
        int valueOf2 = (room2 == null || (stats5 = room2.getStats()) == null) ? 0 : Integer.valueOf(stats5.getTotalUser());
        Room room3 = this.b;
        if (room3 == null || (stats4 = room3.getStats()) == null || (str = stats4.totalUserStr) == null) {
            str = "";
        }
        aVar3.a(Pair.create(valueOf2, str));
        com.bytedance.android.livesdk.rank.c.a aVar4 = this.d;
        if (aVar4 == null) {
            l.c("watchUserPresenter");
        }
        aVar4.a((e) ZeusTransformUtils.preCheckCast(this, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Room room4 = this.b;
        String str2 = null;
        if (room4 != null && (roomAuthStatus2 = room4.getRoomAuthStatus()) != null && roomAuthStatus2.countType == 1) {
            Room room5 = this.b;
            if (room5 != null && (stats3 = room5.getStats()) != null) {
                valueOf = Integer.valueOf(stats3.getTotalUser());
            }
            valueOf = null;
        } else {
            Room room6 = this.b;
            if (room6 != null) {
                valueOf = Integer.valueOf(room6.getUserCount());
            }
            valueOf = null;
        }
        Room room7 = this.b;
        if (room7 != null && (roomAuthStatus = room7.getRoomAuthStatus()) != null && roomAuthStatus.countType == 1) {
            Room room8 = this.b;
            if (room8 != null && (stats2 = room8.getStats()) != null) {
                str2 = stats2.totalUserStr;
            }
        } else {
            Room room9 = this.b;
            if (room9 != null && (stats = room9.getStats()) != null) {
                str2 = stats.userCountStr;
            }
        }
        a(valueOf != null ? valueOf.intValue() : 0, str2 != null ? str2 : "");
        Room room10 = this.b;
        if (room10 != null && (owner = room10.getOwner()) != null) {
            com.bytedance.android.livesdk.rank.c.a aVar5 = this.d;
            if (aVar5 == null) {
                l.c("watchUserPresenter");
            }
            Room room11 = this.b;
            aVar5.a(room11 != null ? room11.getId() : 0L, owner.getId(), 18);
        }
        this.dataCenter.a("cmd_dismiss_dialog_end", (Observer<com.bytedance.ies.sdk.widgets.d>) ZeusTransformUtils.preCheckCast(this, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(bg.class).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        View view = this.contentView;
        l.b(view, "contentView");
        ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_online_visitor, "id", "tv_online_visitor")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        e();
    }

    /* compiled from: LandscapeRankInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ak.a()) {
                LandscapeRankInfoWidget.this.c();
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        com.bytedance.android.livesdk.rank.c.a aVar = this.d;
        if (aVar == null) {
            l.c("watchUserPresenter");
        }
        aVar.detachView();
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 != null) {
            aVar2.a((Observer<com.bytedance.ies.sdk.widgets.d>) ZeusTransformUtils.preCheckCast(this, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        h hVar = this.e;
        if (hVar != null) {
            hVar.dismissAllowingStateLoss();
        }
        this.e = (h) ZeusTransformUtils.preCheckCast((Object) null, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = Room.USER_FROM_TIMELINE;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_landscape_rank_info, "layout", "ttlive_layout_landscape_rank_info");
    }

    public final void a(bg bgVar) {
        l.d(bgVar, Api.KEY_V1);
        h hVar = this.e;
        if (hVar != null) {
            hVar.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        h hVar = this.e;
        if (hVar != null) {
            if (!hVar.isShowing()) {
                hVar = null;
            }
            if (hVar != null) {
                hVar.dismiss();
            }
        }
        f();
        this.dataCenter.c("cmd_show_landscape_rank_info_dialog", new Object());
        d();
    }

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(int i, String str) {
        String a2;
        RoomAuthStatus roomAuthStatus;
        if (isViewValid()) {
            this.g = i;
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                str = this.i;
            } else {
                this.i = str != null ? str : Room.USER_FROM_TIMELINE;
            }
            this.dataCenter.c("data_member_count", (Object) Integer.valueOf(i));
            this.dataCenter.c("data_member_count_str", (Object) (str != null ? str : ""));
            Room room = this.b;
            if (room != null && (roomAuthStatus = room.mRoomAuthStatus) != null && 1 == roomAuthStatus.countType) {
                Context context = this.context;
                l.b(context, "context");
                a2 = l.a(str, ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getString(ZeusTransformUtils.mapRes(R.string.ttlive_accumulated_user_count_suffix, "string", "ttlive_accumulated_user_count_suffix")));
            } else {
                a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_online_visitor_count, "string", "ttlive_online_visitor_count"), new Object[]{str});
            }
            View view = this.contentView;
            l.b(view, "contentView");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_online_visitor, "id", "tv_online_visitor")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(textView, "contentView.tv_online_visitor");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.android.livesdk.rank.e
    public void a(int i, String str, String str2) {
        a(i, str);
        if (this.dataCenter == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return;
        }
        this.dataCenter.c("data_exact_member_count_str", (Object) str2);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        h hVar;
        if (isViewValid()) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(dVar != null ? dVar.a() : null, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (charSequence == null || charSequence.length() == 0) {
                return;
            }
            String a2 = dVar != null ? dVar.a() : null;
            if (a2 != null && a2.hashCode() == -774172322 && a2.equals("cmd_dismiss_dialog_end") && this.isViewValid && (hVar = this.e) != null) {
                hVar.dismiss();
            }
        }
    }

    private final void d() {
        com.bytedance.android.livesdk.log.h.a().a("audience_list_click", new s().b("live").f("click").a("live_detail").c("top_tab"));
    }

    private final void e() {
        String str;
        try {
            String[] strArr = {"money", "fans", "nothing", "room_money"};
            n[] nVarArr = new n[3];
            Room room = this.b;
            nVarArr[0] = t.a("anchor_id", room != null ? room.getOwnerUserId() : null);
            Room room2 = this.b;
            if (room2 == null || (str = room2.getIdStr()) == null) {
                str = "";
            }
            nVarArr[1] = t.a(IPerformanceManager.Params.room_id, str);
            nVarArr[2] = t.a("rank_type", strArr[3]);
            ((IHostLog) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostLog.class), IHostLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).logV3("livesdk_live_room_info", kotlin.collections.ak.a(nVarArr));
        } catch (Exception e) {
            Logger.throwException((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.android.livesdk.rank.d
    public void a(com.bytedance.android.livesdk.rank.c cVar) {
        this.f = (com.bytedance.android.livesdk.rank.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.rank.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void f() {
        long currentTimeMillis = System.currentTimeMillis();
        UserRankMonitor.a.a((Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        IRankService iRankService = (IRankService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRankService.class), IRankService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iRankService != null) {
            iRankService.showAnnieRankDialog(this.context, Room.USER_FROM_TIMELINE, -1, this.b, String.valueOf(this.g), currentTimeMillis, (Function1) ZeusTransformUtils.preCheckCast(new d(currentTimeMillis), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j) {
        com.bytedance.android.live.core.b.a.e("LandscapeRankInfoWidget", "showNativeDialog");
    }
}
