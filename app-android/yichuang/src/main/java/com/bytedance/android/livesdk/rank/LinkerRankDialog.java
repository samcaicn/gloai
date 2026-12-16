package com.bytedance.android.livesdk.rank;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.rank.adapter.LinkerRankAdapter;
import com.bytedance.android.livesdk.rank.model.e;
import com.bytedance.android.livesdk.rank.view.TopRankListLinkerView;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.eventbus.DoFollowEvent;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.Metadata;

/* compiled from: LinkerRankDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001'\u0018\u0000 O2\u00020\u0001:\u0001OB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0002J\b\u0010?\u001a\u00020@H\u0002J\u0012\u0010A\u001a\u00020<2\b\u0010B\u001a\u0004\u0018\u00010@H\u0002J\u0012\u0010C\u001a\u00020<2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0012\u0010F\u001a\u00020<2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J&\u0010G\u001a\u0004\u0018\u00010@2\u0006\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\b\u0010L\u001a\u00020<H\u0016J\u0010\u0010M\u001a\u00020<2\u0006\u0010N\u001a\u00020@H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(R\u0011\u0010)\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u00103\u001a\n\u0012\u0004\u0012\u000205\u0018\u000104X\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006P"}, d2 = {"Lcom/bytedance/android/livesdk/rank/LinkerRankDialog;", "Lcom/bytedance/android/live/BaseDialogFragmentV2;", "()V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "adapter", "Lcom/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter;", "getAdapter", "()Lcom/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter;", "setAdapter", "(Lcom/bytedance/android/livesdk/rank/adapter/LinkerRankAdapter;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "isViewValid", "", "()Z", "setViewValid", "(Z)V", "linker", "Lcom/bytedance/android/live/base/model/user/User;", "getLinker", "()Lcom/bytedance/android/live/base/model/user/User;", "setLinker", "(Lcom/bytedance/android/live/base/model/user/User;)V", "loginObserver", "com/bytedance/android/livesdk/rank/LinkerRankDialog$loginObserver$1", "Lcom/bytedance/android/livesdk/rank/LinkerRankDialog$loginObserver$1;", "random", "Ljava/util/Random;", "getRandom", "()Ljava/util/Random;", "rankList", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;", "getRankList", "()Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;", "setRankList", "(Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;)V", "selfEmptyHints", "", "", "getSelfEmptyHints", "()[Ljava/lang/String;", "setSelfEmptyHints", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "follow", "", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/eventbus/DoFollowEvent;", "getEmptyView", "Landroid/view/View;", "init", "view", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onSendGiftClick", "v", "Companion", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LinkerRankDialog extends com.bytedance.android.live.a {
    public static final a a = new a(null);
    private com.bytedance.android.livesdk.rank.model.e b;
    private com.bytedance.ies.sdk.widgets.a c;
    private User d;
    private boolean f;
    private Activity g;
    private LinkerRankAdapter h;
    private String[] i;
    private HashMap l;
    private CompositeDisposable e = new CompositeDisposable();
    private final Random j = new Random();
    private final e k = new e();

    public void e() {
        HashMap hashMap = this.l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        e();
    }

    /* compiled from: LinkerRankDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/eventbus/DoFollowEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.g$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f<T> implements Consumer<DoFollowEvent> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((DoFollowEvent) ZeusTransformUtils.preCheckCast(obj, DoFollowEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(DoFollowEvent doFollowEvent) {
            if (ZeusTransformUtils.instanceOf(doFollowEvent, DoFollowEvent.class)) {
                LinkerRankDialog.this.a(doFollowEvent);
            }
        }
    }

    /* compiled from: LinkerRankDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/rank/LinkerRankDialog$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/livesdk/rank/LinkerRankDialog;", "activity", "Landroid/app/Activity;", "rankList", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;", "linker", "Lcom/bytedance/android/live/base/model/user/User;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final LinkerRankDialog a(Activity activity, com.bytedance.android.livesdk.rank.model.e eVar, User user, com.bytedance.ies.sdk.widgets.a aVar) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(activity2, "activity");
            LinkerRankDialog linkerRankDialog = new LinkerRankDialog();
            linkerRankDialog.a(activity2);
            linkerRankDialog.a(eVar);
            linkerRankDialog.a(user);
            linkerRankDialog.a(aVar);
            return linkerRankDialog;
        }
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.android.livesdk.rank.model.e getB() {
        return this.b;
    }

    public final void a(com.bytedance.android.livesdk.rank.model.e eVar) {
        this.b = eVar;
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.c = aVar;
    }

    public final void a(User user) {
        this.d = user;
    }

    /* renamed from: b, reason: from getter */
    public final CompositeDisposable getE() {
        return this.e;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    public final void a(Activity activity) {
        this.g = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: getActivity, reason: from getter */
    public final Activity getG() {
        return this.g;
    }

    /* renamed from: d, reason: from getter */
    public final LinkerRankAdapter getH() {
        return this.h;
    }

    /* compiled from: LinkerRankDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/rank/LinkerRankDialog$loginObserver$1", "Lcom/bytedance/android/livesdk/user/LiveEmptyObserver;", "Lcom/bytedance/android/live/base/model/user/IUser;", "onSubscribe", "", "d", "Lio/reactivex/disposables/Disposable;", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h> {
        e() {
        }

        @Override // com.bytedance.android.livesdk.user.g
        public void onSubscribe(Disposable d) {
            Disposable disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(disposable, "d");
            super.onSubscribe(disposable);
            LinkerRankDialog.this.getE().add(disposable);
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        Integer num;
        String id;
        Room room;
        super.onCreate(savedInstanceState);
        this.f = true;
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_CommonBottomDialog, "style", "ttlive_CommonBottomDialog"));
        this.e.add(com.bytedance.android.livesdk.ak.a.a().a(DoFollowEvent.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        Resources resources = an.getResources();
        String str = null;
        this.i = resources != null ? resources.getStringArray(ZeusTransformUtils.mapRes(R.array.ttlive_linker_rank_empty_hints, "array", "ttlive_linker_rank_empty_hints")) : null;
        HashMap hashMap = new HashMap();
        User user = this.d;
        if (user != null && (id = user.getId()) != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("to_user_id", id.toString());
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.ies.sdk.widgets.a aVar = this.c;
            if (aVar != null && (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (String) new Room()), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                str = room.getOwnerUserId();
            }
            map.put("to_user_type", kotlin.jvm.internal.l.a(id, str) ? "anchor" : "guest");
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.c;
        String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).changeMode2String((aVar2 == null || (num = (Integer) ZeusTransformUtils.preCheckCast(aVar2.b("data_link_state", (String) 0), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? 0 : num.intValue());
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(changeMode2String, "giftScene");
        map2.put("send_gift_scene", changeMode2String);
        com.bytedance.android.livesdk.log.h.a().a("contribution_ranklist_show", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LiveShareLog.class, new s().b("live_interact").a("live_detail").c("popup"), new v(), Room.class, com.bytedance.android.livesdk.log.model.j.a());
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(savedInstanceState);
        kotlin.jvm.internal.l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            window.setGravity(80);
            window.setLayout(-1, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_linker_rank, "layout", "ttlive_dialog_linker_rank"), container, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(inflate);
        return inflate;
    }

    private final void a(View view) {
        String str;
        List<e.a> list;
        com.bytedance.android.livesdk.rank.model.e eVar;
        e.a aVar;
        e.a aVar2;
        String str2;
        Resources resources;
        if (view != null) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.linker_user_name, "id", "linker_user_name")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (textView != null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (context == null || (resources = ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                    str2 = null;
                } else {
                    int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_linker_rank_title, "string", "ttlive_linker_rank_title");
                    Object[] objArr = new Object[1];
                    User user = this.d;
                    objArr[0] = user != null ? user.getNickName() : null;
                    str2 = resources.getString(mapRes, objArr);
                }
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            TopRankListLinkerView topRankListLinkerView = (TopRankListLinkerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.linker_view, "id", "linker_view")), TopRankListLinkerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.ies.sdk.widgets.a aVar3 = this.c;
            if (aVar3 != null) {
                topRankListLinkerView.setDataCenter(aVar3);
            }
            topRankListLinkerView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_dialog_daily_rank, "drawable", "ttlive_bg_dialog_daily_rank"));
            topRankListLinkerView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_dialog_daily_rank_anchor_bar, "drawable", "ttlive_bg_dialog_daily_rank_anchor_bar"));
            com.bytedance.android.livesdk.rank.model.e eVar2 = this.b;
            if (((eVar2 == null || (aVar2 = eVar2.b) == null) ? null : aVar2.a) == null && ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().d() && (eVar = this.b) != null && (aVar = eVar.b) != null) {
                aVar.a = User.from(((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a());
            }
            if (topRankListLinkerView != null) {
                com.bytedance.android.livesdk.rank.model.e eVar3 = this.b;
                e.a aVar4 = eVar3 != null ? eVar3.b : null;
                com.bytedance.android.livesdk.rank.model.e eVar4 = this.b;
                String str3 = eVar4 != null ? eVar4.c : null;
                com.bytedance.ies.sdk.widgets.a aVar5 = this.c;
                topRankListLinkerView.a(aVar4, str3, aVar5 != null ? (Room) ZeusTransformUtils.preCheckCast(aVar5.b("data_room", (String) new Room()), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, this.d, (Runnable) ZeusTransformUtils.preCheckCast(new d(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(context2, "context");
            this.h = new LinkerRankAdapter(context2);
            RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.linker_rank_list, "id", "linker_rank_list")), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (recyclerView != null) {
                recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new SSLinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), RecyclerView.LayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (recyclerView != null) {
                recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.h, RecyclerView.Adapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.android.livesdk.rank.model.e eVar5 = this.b;
            if (Lists.isEmpty(eVar5 != null ? eVar5.a : null)) {
                if (loadingStatusView != null) {
                    loadingStatusView.setVisibility(0);
                }
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                if (topRankListLinkerView != null) {
                    topRankListLinkerView.setVisibility(8);
                }
                if (loadingStatusView != null) {
                    loadingStatusView.setBuilder(LoadingStatusView.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(f()));
                }
                if (loadingStatusView != null) {
                    loadingStatusView.d();
                    return;
                }
                return;
            }
            if (loadingStatusView != null) {
                loadingStatusView.setVisibility(8);
            }
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            if (topRankListLinkerView != null) {
                topRankListLinkerView.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            com.bytedance.android.livesdk.rank.model.e eVar6 = this.b;
            if (eVar6 == null || (str = eVar6.c) == null) {
                str = "";
            }
            arrayList.add(str);
            com.bytedance.android.livesdk.rank.model.e eVar7 = this.b;
            if (eVar7 == null || (list = eVar7.a) == null) {
                return;
            }
            if (list.size() >= 100) {
                list.removeAll((Collection) ZeusTransformUtils.preCheckCast(list.subList(99, list.size()), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LinkerRankAdapter linkerRankAdapter = this.h;
            if (linkerRankAdapter != null) {
                linkerRankAdapter.a((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            LinkerRankAdapter linkerRankAdapter2 = this.h;
            if (linkerRankAdapter2 != null) {
                linkerRankAdapter2.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkerRankDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/rank/LinkerRankDialog$init$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LinkerRankDialog.this.dismissAllowingStateLoss();
        }
    }

    private final View f() {
        Room room;
        String string;
        String string2;
        String string3;
        String str;
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        if (aVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (String) new Room()), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            room = new Room();
        }
        User user = this.d;
        if (kotlin.jvm.internal.l.a(user != null ? user.getId() : null, ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b())) {
            String[] strArr = this.i;
            int length = strArr != null ? strArr.length : 0;
            string = "";
            if (length > 0 && strArr != null && (str = strArr[this.j.nextInt(length)]) != null) {
                string = str;
            }
            string2 = an.getResources().getString(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_current_rank_empty_hint_below, "string", "ttlive_anchor_current_rank_empty_hint_below"));
            kotlin.jvm.internal.l.b(string2, "ResUtil.getResources().g…nt_rank_empty_hint_below)");
            string3 = an.getResources().getString(ZeusTransformUtils.mapRes(R.string.ttlive_linker_rank_support_guest, "string", "ttlive_linker_rank_support_guest"));
            kotlin.jvm.internal.l.b(string3, "ResUtil.getResources().g…inker_rank_support_guest)");
        } else {
            string = an.getResources().getString(ZeusTransformUtils.mapRes(R.string.ttlive_audience_current_rank_empty_hint_top, "string", "ttlive_audience_current_rank_empty_hint_top"));
            kotlin.jvm.internal.l.b(string, "ResUtil.getResources().g…rent_rank_empty_hint_top)");
            string2 = an.getResources().getString(ZeusTransformUtils.mapRes(R.string.ttlive_audience_linker_rank_empty_hint_below, "string", "ttlive_audience_linker_rank_empty_hint_below"));
            kotlin.jvm.internal.l.b(string2, "ResUtil.getResources().g…er_rank_empty_hint_below)");
            string3 = an.getResources().getString(ZeusTransformUtils.mapRes(R.string.ttlive_linker_rank_support_guest, "string", "ttlive_linker_rank_support_guest"));
            kotlin.jvm.internal.l.b(string3, "ResUtil.getResources().g…inker_rank_support_guest)");
        }
        int mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_rank_dialog_empty, "drawable", "ttlive_bg_user_rank_dialog_empty");
        User user2 = this.d;
        if (kotlin.jvm.internal.l.a(user2 != null ? user2.getId() : null, room.getOwnerUserId())) {
            string3 = an.getResources().getString(ZeusTransformUtils.mapRes(R.string.ttlive_linker_rank_support_anchor, "string", "ttlive_linker_rank_support_anchor"));
            kotlin.jvm.internal.l.b(string3, "ResUtil.getResources().g…nker_rank_support_anchor)");
        }
        com.bytedance.android.livesdk.rank.view.a a2 = new com.bytedance.android.livesdk.rank.view.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(false, (View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(room), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(string).a(string2).c(string3).a(mapRes);
        RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
        com.bytedance.android.livesdk.rank.view.a a3 = a2.a(roomAuthStatus != null ? roomAuthStatus.enableGift : true);
        kotlin.jvm.internal.l.b(a3, "view");
        a3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return (View) ZeusTransformUtils.preCheckCast(a3, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkerRankDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements View.OnClickListener {
        final /* synthetic */ Room b;

        c(Room room) {
            this.b = room;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RoomAuthStatus.OffReason offReason;
            RoomAuthStatus.OffReason offReason2;
            RoomAuthStatus roomAuthStatus = this.b.getRoomAuthStatus();
            if (roomAuthStatus != null && !roomAuthStatus.enableGift) {
                RoomAuthStatus roomAuthStatus2 = this.b.getRoomAuthStatus();
                String str = null;
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((roomAuthStatus2 == null || (offReason2 = roomAuthStatus2.offReason) == null) ? null : offReason2.gift, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    RoomAuthStatus roomAuthStatus3 = this.b.getRoomAuthStatus();
                    if (roomAuthStatus3 != null && (offReason = roomAuthStatus3.offReason) != null) {
                        str = offReason.gift;
                    }
                    au.a(str);
                    return;
                }
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_disable_send_gift, "string", "ttlive_disable_send_gift"));
                return;
            }
            LinkerRankDialog linkerRankDialog = LinkerRankDialog.this;
            kotlin.jvm.internal.l.b(view, "it");
            linkerRankDialog.b(view);
            LinkerRankDialog.this.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(View view) {
        String str;
        Integer num;
        HashMap hashMap = new HashMap();
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (String) new Room()), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        if (room != null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String ownerUserId = room.getOwnerUserId();
            kotlin.jvm.internal.l.b(ownerUserId, "ownerUserId");
            map.put("anchor_id", ownerUserId);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(IPerformanceManager.Params.room_id, String.valueOf(room.getId()));
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            User user = this.d;
            map2.put("to_user_type", kotlin.jvm.internal.l.a(user != null ? user.getId() : null, room.getOwnerUserId()) ? "anchor" : "guest");
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.c;
        String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).changeMode2String((aVar2 == null || (num = (Integer) ZeusTransformUtils.preCheckCast(aVar2.b("data_link_state", (String) 0), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? 0 : num.intValue());
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        User user2 = this.d;
        if (user2 == null || (str = user2.getId()) == null) {
            str = "";
        }
        map3.put("to_user_id", str);
        Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(changeMode2String, "giftScene");
        map4.put("send_gift_scene", changeMode2String);
        com.bytedance.android.livesdk.log.h.a().a("contribution_ranklist_support_click", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LiveShareLog.class, s.class, Room.class);
        User user3 = this.d;
        if (user3 != null) {
            if (com.bytedance.android.live.m.e.a(IGiftCoreService.class) == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_rank_gift_not_support, "string", "ttlive_rank_gift_not_support"));
            } else {
                ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openGiftDialog(user3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DoFollowEvent doFollowEvent) {
        Room room;
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class);
        if (a2 == null) {
            kotlin.jvm.internal.l.a();
        }
        if (!((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().d()) {
            IService a3 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class);
            if (a3 == null) {
                kotlin.jvm.internal.l.a();
            }
            ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a((Context) ZeusTransformUtils.preCheckCast(this.g, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setFromType(0).setSource("follow").build()).observeOn(AndroidSchedulers.mainThread()).subscribe((Observer) ZeusTransformUtils.preCheckCast(this.k, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            dismissAllowingStateLoss();
            return;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        if (aVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (String) new Room()), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            room = new Room();
        }
        h.a(doFollowEvent.mUserId, room, (Observer) ZeusTransformUtils.preCheckCast(new b(doFollowEvent), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.g);
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("growth_deepevent", String.valueOf(1));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("live_type", LiveTypeUtils.a.a(room.getStreamType()));
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IService a4 = com.bytedance.android.live.m.e.a(IBroadcastService.class);
        if (a4 == null) {
            kotlin.jvm.internal.l.a();
        }
        map.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(a4, IBroadcastService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isPlayingGame() ? "1" : Room.USER_FROM_TIMELINE);
        hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(LiveTypeUtils.a.a(room), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_follow", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LiveShareLog.class, new s().b("live_interact").f("core").a("live_detail").c("popup"), new com.bytedance.android.livesdk.log.model.e("single_room_rank", doFollowEvent.mUserId), Room.class, u.class, com.bytedance.android.livesdk.log.model.j.a());
    }

    /* compiled from: LinkerRankDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/rank/LinkerRankDialog$follow$1", "Lio/reactivex/Observer;", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "onComplete", "", LynxVideoManagerLite.EVENT_ON_ERROR, "e", "", "onNext", "pair", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Observer<FollowPair> {
        final /* synthetic */ DoFollowEvent b;

        public void onComplete() {
        }

        public void onSubscribe(Disposable d) {
            kotlin.jvm.internal.l.d((Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "d");
        }

        b(DoFollowEvent doFollowEvent) {
            this.b = doFollowEvent;
        }

        public /* synthetic */ void onNext(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(FollowPair followPair) {
            com.bytedance.android.livesdk.rank.model.e b;
            List<e.a> list;
            User user;
            kotlin.jvm.internal.l.d(followPair, "pair");
            if ((followPair.followStatus != 1 && followPair.followStatus != 2) || (b = LinkerRankDialog.this.getB()) == null || (list = b.a) == null) {
                return;
            }
            Iterator<e.a> it = list.iterator();
            while (it.hasNext()) {
                e.a aVar = (e.a) ZeusTransformUtils.preCheckCast(it.next(), e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                User user2 = aVar.a;
                if (kotlin.jvm.internal.l.a(user2 != null ? user2.getId() : null, this.b.mUserId) && (user = aVar.a) != null) {
                    user.setFollowStatus(1);
                }
            }
            LinkerRankAdapter h = LinkerRankDialog.this.getH();
            if (h != null) {
                h.notifyDataSetChanged();
            }
        }

        public void onError(Throwable e) {
            kotlin.jvm.internal.l.d(e, "e");
            if (LinkerRankDialog.this.getF()) {
                if (ZeusTransformUtils.instanceOf(e, com.bytedance.android.live.base.c.b.class)) {
                    com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LinkerRankDialog.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(e, com.bytedance.android.live.base.c.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c());
                } else {
                    com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LinkerRankDialog.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.string.ttlive_live_follow_failed, "string", "ttlive_live_follow_failed"));
                }
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.f = false;
        this.e.dispose();
        this.g = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.preCheckCast((Object) null, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
