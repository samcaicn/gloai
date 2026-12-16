package com.bytedance.android.livesdk.roommanage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.uikit.recyclerview.a;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.ui.ae;
import com.bytedance.android.livesdk.chatroom.ui.x;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LiveRoomManageListView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 C2\u00020\u0001:\u0001CB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u000201H\u0002J\u0014\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000704H\u0002J\u0010\u00105\u001a\u0002012\u0006\u00106\u001a\u00020%H\u0002J\u000e\u00107\u001a\u0002012\u0006\u00106\u001a\u00020%J\b\u00108\u001a\u000201H\u0014J\b\u00109\u001a\u000201H\u0014J\u0010\u0010:\u001a\u0002012\b\u0010;\u001a\u0004\u0018\u00010<J\u0010\u0010:\u001a\u0002012\b\u0010;\u001a\u0004\u0018\u00010=J\u0010\u0010:\u001a\u0002012\b\u0010;\u001a\u0004\u0018\u00010>J\u001c\u0010?\u001a\u000201\"\u0004\b\u0000\u0010@2\f\u0010A\u001a\b\u0012\u0004\u0012\u0002H@0BH\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u00020%8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010.R\u0010\u0010/\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/bytedance/android/livesdk/roommanage/LiveRoomManageListView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "mRoomId", "", "mOwnerId", "", "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V", "clickCallback", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "getClickCallback", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "setClickCallback", "(Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "isAnchor", "", "()Z", "mActivityType", "mAdminAdapter", "Lcom/bytedance/android/livesdk/admin/ui/AdminListAdapter;", "mAdminPresenter", "Lcom/bytedance/android/livesdk/admin/presenter/AdminPresenter;", "mAdminView", "Lcom/bytedance/android/livesdk/admin/view/IAdminView;", "mBannedAdapter", "Lcom/bytedance/android/livesdk/kickout/ui/BannedListAdapter;", "mBannedPresenter", "Lcom/bytedance/android/livesdk/kickout/BannedPresenter;", "mBannedView", "Lcom/bytedance/android/livesdk/kickout/IBannedView;", "mBottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/View;", "mEmptyHint", "", "mEmptyTitle", "mHasMore", "mIsViewValid", "mLoadMoreListener", "Lcom/bytedance/android/live/uikit/recyclerview/LoadMoreRecyclerViewAdapter$ILoadMore;", "mMaxAdminCount", "mOffset", "mParamId", "Ljava/lang/Long;", "mTitleText", "doFetchAdminList", "", "doGetBannedList", "getCommonLogPara", "", "initStatusView", "mManageType", "initView", "onAttachedToWindow", "onDetachedFromWindow", "onEvent", Api.KEY_V1, "Lcom/bytedance/android/livesdk/admin/event/AdminSetEvent;", "Lcom/bytedance/android/livesdk/kickout/event/BanTalkEvent;", "Lcom/bytedance/android/livesdk/kickout/event/UserKickOutEvent;", "registerRxBus", "T", "clazz", "Ljava/lang/Class;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.roommanage.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveRoomManageListView extends FrameLayout {
    public static final a a = new a(null);
    private int b;
    private int c;
    private String d;
    private boolean e;
    private x.b f;
    private final CompositeDisposable g;
    private com.bytedance.android.livesdk.admin.c.a h;
    private com.bytedance.android.livesdk.admin.d.a i;
    private int j;
    private final com.bytedance.android.livesdk.admin.e.a k;
    private String l;
    private int m;
    private boolean n;
    private long o;
    private com.bytedance.android.livesdk.kickout.a p;
    private com.bytedance.android.livesdk.kickout.c.a q;
    private final com.bytedance.android.livesdk.kickout.b r;
    private final a.a s;
    private final Long t;
    private final String u;
    private HashMap v;

    public View b(int i) {
        if (this.v == null) {
            this.v = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.v.get(Integer.valueOf(i)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.v.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveRoomManageListView(android.content.Context r3, java.lang.Long r4, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.t = r4
            r2.u = r5
            io.reactivex.disposables.CompositeDisposable r4 = new io.reactivex.disposables.CompositeDisposable
            r4.<init>()
            r2.g = r4
            r4 = 10
            r2.j = r4
            com.bytedance.android.livesdk.roommanage.f$c r4 = new com.bytedance.android.livesdk.roommanage.f$c
            r4.<init>()
            java.lang.Class<com.bytedance.android.livesdk.admin.e.a> r5 = com.bytedance.android.livesdk.admin.e.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.livesdk.admin.e.a r4 = (com.bytedance.android.livesdk.admin.e.a) r4
            r2.k = r4
            com.bytedance.android.livesdk.roommanage.f$d r4 = new com.bytedance.android.livesdk.roommanage.f$d
            r4.<init>()
            java.lang.Class<com.bytedance.android.livesdk.kickout.b> r5 = com.bytedance.android.livesdk.kickout.b.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.livesdk.kickout.b r4 = (com.bytedance.android.livesdk.kickout.b) r4
            r2.r = r4
            com.bytedance.android.livesdk.roommanage.f$e r4 = new com.bytedance.android.livesdk.roommanage.f$e
            r4.<init>()
            java.lang.Class<com.bytedance.android.live.uikit.recyclerview.a$a> r5 = com.bytedance.android.live.uikit.recyclerview.a.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.live.uikit.recyclerview.a$a r4 = (com.bytedance.android.live.uikit.recyclerview.a.a) r4
            r2.s = r4
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_dialog_room_manage_list_layout_new
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_dialog_room_manage_list_layout_new"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r0 = 1
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r0, r1)
            int r3 = com.byted.broadcast.lite.R.id.room_manage_title_back
            java.lang.String r4 = "id"
            java.lang.String r5 = "room_manage_title_back"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.b(r3)
            java.lang.Class<android.widget.LinearLayout> r4 = android.widget.LinearLayout.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            com.bytedance.android.livesdk.roommanage.f$1 r4 = new com.bytedance.android.livesdk.roommanage.f$1
            r4.<init>()
            java.lang.Class<android.view.View$OnClickListener> r5 = android.view.View.OnClickListener.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.view.View$OnClickListener r4 = (android.view.View.OnClickListener) r4
            r3.setOnClickListener(r4)
            java.lang.Class<com.bytedance.android.livesdk.admin.a.a> r3 = com.bytedance.android.livesdk.admin.a.a.class
            r2.a(r3)
            java.lang.Class<com.bytedance.android.livesdk.kickout.a.a> r3 = com.bytedance.android.livesdk.kickout.a.a.class
            r2.a(r3)
            java.lang.Class<com.bytedance.android.livesdk.kickout.a.b> r3 = com.bytedance.android.livesdk.kickout.a.b.class
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.roommanage.LiveRoomManageListView.<init>(android.content.Context, java.lang.Long, java.lang.String):void");
    }

    /* compiled from: LiveRoomManageListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/roommanage/LiveRoomManageListView$Companion;", "", "()V", "REQUEST_COUNT", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: getClickCallback, reason: from getter */
    public final x.b getF() {
        return this.f;
    }

    public final void setClickCallback(x.b bVar) {
        this.f = (x.b) ZeusTransformUtils.wrapperContextForParams(bVar, x.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final boolean a() {
        com.bytedance.android.livesdk.al.d hostService;
        com.bytedance.android.livesdk.user.f g;
        com.bytedance.android.live.base.model.user.h a2;
        String id;
        String str = this.u;
        if (str == null || (hostService = TTLiveSDKContext.getHostService()) == null || (g = hostService.g()) == null || (a2 = g.a()) == null || (id = a2.getId()) == null) {
            return false;
        }
        return l.a(str, id);
    }

    public final void a(int i) {
        if (this.t == null || this.u == null) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_content, "id", "room_manage_list_content")), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(recyclerView, "room_manage_list_content");
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new SSLinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1, false), RecyclerView.LayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c = ZeusTransformUtils.mapRes(R.string.ttlive_live_empty_setting_hint, "string", "ttlive_live_empty_setting_hint");
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_content, "id", "room_manage_list_content")), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(recyclerView2, "room_manage_list_content");
        recyclerView2.setVisibility(0);
        if (1 == i) {
            this.b = ZeusTransformUtils.mapRes(R.string.ttlive_live_empty_manager_list_hint_new, "string", "ttlive_live_empty_manager_list_hint_new");
            this.d = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_admin_list, "string", "ttlive_admin_list"));
            this.h = new com.bytedance.android.livesdk.admin.c.a(this.k);
            this.i = new com.bytedance.android.livesdk.admin.d.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.u, this.t.longValue());
            RecyclerView recyclerView3 = (RecyclerView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_content, "id", "room_manage_list_content")), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(recyclerView3, "room_manage_list_content");
            recyclerView3.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.i, RecyclerView.Adapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            b();
        } else {
            if (2 == i) {
                this.l = "activity_banned_talk";
                this.b = ZeusTransformUtils.mapRes(R.string.ttlive_live_empty_silence_list_hint_new, "string", "ttlive_live_empty_silence_list_hint_new");
                this.d = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_banedspeak_list, "string", "ttlive_banedspeak_list"));
                LiveRoomManageAppLogger.d(a());
            } else if (3 == i) {
                this.l = "activity_kick_out";
                this.b = ZeusTransformUtils.mapRes(R.string.ttlive_live_empty_kick_list_hint_new, "string", "ttlive_live_empty_kick_list_hint_new");
                this.d = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_setting_block_list, "string", "ttlive_setting_block_list"));
                LiveRoomManageAppLogger.e(a());
            }
            com.bytedance.android.livesdk.kickout.a aVar = new com.bytedance.android.livesdk.kickout.a();
            this.p = aVar;
            aVar.a(this.r);
            this.q = new com.bytedance.android.livesdk.kickout.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.l, this.t.longValue(), this.u);
            RecyclerView recyclerView4 = (RecyclerView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_content, "id", "room_manage_list_content")), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(recyclerView4, "room_manage_list_content");
            recyclerView4.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.q, RecyclerView.Adapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.android.livesdk.kickout.c.a aVar2 = this.q;
            if (aVar2 != null) {
                aVar2.a(this.s);
            }
            this.m = 0;
            this.o = this.t.longValue();
            c();
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_title, "id", "room_manage_list_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(textView, "room_manage_list_title");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        c(i);
    }

    private final <T> void a(Class<T> cls) {
        this.g.add(com.bytedance.android.livesdk.ak.a.a().a(cls).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomManageListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "t", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.f$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f<T> implements Consumer<T> {
        f() {
        }

        public final void accept(T t) {
            if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.livesdk.admin.a.a.class)) {
                LiveRoomManageListView liveRoomManageListView = LiveRoomManageListView.this;
                if (t == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.admin.event.AdminSetEvent");
                }
                liveRoomManageListView.a((com.bytedance.android.livesdk.admin.a.a) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.admin.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.livesdk.kickout.a.a.class)) {
                LiveRoomManageListView liveRoomManageListView2 = LiveRoomManageListView.this;
                if (t == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.kickout.event.BanTalkEvent");
                }
                liveRoomManageListView2.a((com.bytedance.android.livesdk.kickout.a.a) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.kickout.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.livesdk.kickout.a.b.class)) {
                LiveRoomManageListView liveRoomManageListView3 = LiveRoomManageListView.this;
                if (t == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.kickout.event.UserKickOutEvent");
                }
                liveRoomManageListView3.a((com.bytedance.android.livesdk.kickout.a.b) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.kickout.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    private final void c(int i) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.liveuikit_layout_loading_error, "layout", "liveuikit_layout_loading_error"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        inflate.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(i), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        ae a2 = new ae(context).a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_admin_place_holder_empty, "drawable", "ttlive_ic_admin_place_holder_empty"));
        String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(this.b);
        l.b(string, "context.getString(mEmptyTitle)");
        ae a3 = a2.a(string);
        String string2 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(this.c);
        l.b(string2, "context.getString(mEmptyHint)");
        ae b2 = a3.b(string2);
        b2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LoadingStatusView.a c2 = LoadingStatusView.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((View) ZeusTransformUtils.preCheckCast(b2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(inflate);
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context2, "context");
        loadingStatusView.setBuilder(c2.b(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_default_list_progressbar_size, "dimen", "ttlive_default_list_progressbar_size"))));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomManageListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ int b;

        b(int i) {
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (1 == this.b) {
                LiveRoomManageListView.this.b();
            } else {
                LiveRoomManageListView.this.c();
            }
        }
    }

    /* compiled from: LiveRoomManageListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\"\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/roommanage/LiveRoomManageListView$mAdminView$1", "Lcom/bytedance/android/livesdk/admin/view/IAdminView;", "onAdminFailed", "", "admin", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onAdminListResponse", "userBean", "Lcom/bytedance/android/livesdk/admin/model/AdminUserBean;", "onAdminSuccess", "user", "Lcom/bytedance/android/live/base/model/user/User;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements com.bytedance.android.livesdk.admin.e.a {
        public void a(boolean z, User user) {
            l.d(user, "user");
        }

        public void a(boolean z, Exception exc) {
        }

        c() {
        }

        public void a(com.bytedance.android.livesdk.admin.b.c cVar, Exception exc) {
            if (LiveRoomManageListView.this.e && LiveRoomManageListView.this.i != null) {
                if (exc != null || cVar == null) {
                    com.bytedance.android.livesdk.admin.d.a aVar = LiveRoomManageListView.this.i;
                    if (aVar == null) {
                        l.a();
                    }
                    if (aVar.getItemCount() == 0) {
                        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveRoomManageListView.this.b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
                    }
                    o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveRoomManageListView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return;
                }
                if (!CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(cVar.a(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    ((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveRoomManageListView.this.b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
                    LiveRoomManageListView.this.j = cVar.b();
                    com.bytedance.android.livesdk.admin.d.a aVar2 = LiveRoomManageListView.this.i;
                    if (aVar2 == null) {
                        l.a();
                    }
                    aVar2.a(cVar);
                    return;
                }
                LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveRoomManageListView.this.b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (loadingStatusView == null) {
                    l.a();
                }
                loadingStatusView.d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        com.bytedance.android.livesdk.admin.c.a aVar;
        Long l;
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return;
        }
        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        String str = this.u;
        if (str == null || (aVar = this.h) == null || (l = this.t) == null) {
            return;
        }
        aVar.a(str, l.longValue());
    }

    public final void a(com.bytedance.android.livesdk.admin.a.a aVar) {
        com.bytedance.android.livesdk.admin.d.a aVar2;
        if (!this.e || aVar == null || aVar.a() || (aVar2 = this.i) == null) {
            return;
        }
        if (aVar2 == null) {
            l.a();
        }
        aVar2.a(aVar.b());
        com.bytedance.android.livesdk.admin.d.a aVar3 = this.i;
        if (aVar3 == null || aVar3.getItemCount() != 0) {
            return;
        }
        LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (loadingStatusView == null) {
            l.a();
        }
        loadingStatusView.d();
    }

    /* compiled from: LiveRoomManageListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH\u0016J\"\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/roommanage/LiveRoomManageListView$mBannedView$1", "Lcom/bytedance/android/livesdk/kickout/IBannedView;", "hideLoading", "", "onBannedFailed", "banned", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onBannedListResponse", "userEntity", "Lcom/bytedance/android/livesdk/kickout/model/BannedUserListExtra;", "onBannedSuccess", "showLoading", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements com.bytedance.android.livesdk.kickout.b {
        public void a(boolean z, Exception exc) {
        }

        public void b(boolean z) {
        }

        d() {
        }

        public void a(com.bytedance.android.livesdk.kickout.b.a aVar, Exception exc) {
            com.bytedance.android.livesdk.kickout.c.a aVar2;
            if (LiveRoomManageListView.this.e && LiveRoomManageListView.this.q != null) {
                if (exc != null || aVar == null) {
                    com.bytedance.android.livesdk.kickout.c.a aVar3 = LiveRoomManageListView.this.q;
                    if (aVar3 == null) {
                        l.a();
                    }
                    if (aVar3.getItemCount() == 0) {
                        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveRoomManageListView.this.b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
                        LiveRoomManageListView.this.m = 0;
                    }
                    o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveRoomManageListView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return;
                }
                LiveRoomManageListView.this.n = aVar.hasMore;
                if (!LiveRoomManageListView.this.n) {
                    com.bytedance.android.livesdk.kickout.c.a aVar4 = LiveRoomManageListView.this.q;
                    if (aVar4 == null) {
                        l.a();
                    }
                    aVar4.b(false);
                    com.bytedance.android.livesdk.kickout.c.a aVar5 = LiveRoomManageListView.this.q;
                    if (aVar5 == null) {
                        l.a();
                    }
                    aVar5.a(false);
                }
                List list = aVar.a;
                if ((list == null || list.size() <= 0) && (aVar2 = LiveRoomManageListView.this.q) != null && aVar2.getItemCount() == 0) {
                    ((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveRoomManageListView.this.b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
                }
            }
        }

        public void a() {
            if (LiveRoomManageListView.this.e && LiveRoomManageListView.this.q != null) {
                com.bytedance.android.livesdk.kickout.c.a aVar = LiveRoomManageListView.this.q;
                if (aVar == null) {
                    l.a();
                }
                if (aVar.e() != 0) {
                    com.bytedance.android.livesdk.kickout.c.a aVar2 = LiveRoomManageListView.this.q;
                    if (aVar2 == null) {
                        l.a();
                    }
                    aVar2.c();
                    return;
                }
                ((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveRoomManageListView.this.b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
            }
        }

        public void b() {
            if (LiveRoomManageListView.this.e && LiveRoomManageListView.this.q != null) {
                com.bytedance.android.livesdk.kickout.c.a aVar = LiveRoomManageListView.this.q;
                if (aVar == null) {
                    l.a();
                }
                if (aVar.e() != 0) {
                    com.bytedance.android.livesdk.kickout.c.a aVar2 = LiveRoomManageListView.this.q;
                    if (aVar2 == null) {
                        l.a();
                    }
                    aVar2.d();
                    return;
                }
                ((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveRoomManageListView.this.b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
        }
    }

    /* compiled from: LiveRoomManageListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "loadMore"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.roommanage.f$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e implements a.a {
        e() {
        }

        public final void a(boolean z) {
            if (!LiveRoomManageListView.this.n || LiveRoomManageListView.this.p == null) {
                return;
            }
            LiveRoomManageListView.this.m++;
            com.bytedance.android.livesdk.kickout.a aVar = LiveRoomManageListView.this.p;
            if (aVar == null) {
                l.a();
            }
            aVar.a(LiveRoomManageListView.this.o, LiveRoomManageListView.this.l, LiveRoomManageListView.this.m, 20);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            ((LoadingStatusView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
            return;
        }
        com.bytedance.android.livesdk.kickout.a aVar = this.p;
        if (aVar != null) {
            if (aVar == null) {
                l.a();
            }
            aVar.a(this.o, this.l, this.m, 20);
        }
    }

    public final void a(com.bytedance.android.livesdk.kickout.a.b bVar) {
        com.bytedance.android.livesdk.kickout.c.a aVar;
        if (!this.e || bVar == null || bVar.a() || (aVar = this.q) == null) {
            return;
        }
        if (aVar == null) {
            l.a();
        }
        aVar.a(bVar.b());
        com.bytedance.android.livesdk.kickout.c.a aVar2 = this.q;
        if (aVar2 == null || aVar2.getItemCount() != 0) {
            return;
        }
        LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (loadingStatusView == null) {
            l.a();
        }
        loadingStatusView.d();
    }

    public final void a(com.bytedance.android.livesdk.kickout.a.a aVar) {
        com.bytedance.android.livesdk.kickout.c.a aVar2;
        if (!this.e || aVar == null || aVar.a() || (aVar2 = this.q) == null) {
            return;
        }
        if (aVar2 == null) {
            l.a();
        }
        aVar2.a(aVar.b());
        com.bytedance.android.livesdk.kickout.c.a aVar3 = this.q;
        if (aVar3 == null || aVar3.getItemCount() != 0) {
            return;
        }
        LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (loadingStatusView == null) {
            l.a();
        }
        loadingStatusView.d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        this.g.dispose();
    }

    private final Map<String, String> getCommonLogPara() {
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map.put("anchor_id", String.valueOf(this.u));
        map.put(IPerformanceManager.Params.room_id, String.valueOf(this.t));
        return map;
    }
}
