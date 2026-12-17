package com.bytedance.android.livesdk.chatroom.presenter;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.wgamex.IWGameXInviteManager;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.user.j;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* compiled from: LiveProfilePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends com.bytedance.ies.a.b<b> implements WeakHandler.IHandler {
    private a a;
    private boolean c;
    private boolean f;
    private com.bytedance.android.livesdk.wgamex.gameinvite.j g;
    private int d = 0;
    private int e = 20;
    private Handler b = new WeakHandler(this);

    /* compiled from: LiveProfilePresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(com.bytedance.android.livesdk.wgamex.gameinvite.j jVar);

        void a(FollowPair followPair);

        void a(Throwable th);
    }

    /* compiled from: LiveProfilePresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b extends com.bytedance.ies.a.a {
        void a();

        void a(com.bytedance.android.live.base.model.user.h hVar, boolean z);

        void a(Throwable th);
    }

    public void a(a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void a(String str, String str2, long j, String str3, String str4) {
        if (this.c) {
            return;
        }
        TTLiveSDKContext.getHostService().g().a(str, str2, j, str3, str4).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$jaj6YRGJYjYWEQE2ub4T4JgPR7o
            public final void accept(Object obj) {
                h.this.a((com.bytedance.android.live.network.response.b) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$ZEuT-nlsIB2gaLlFIWcWl7wYX0w
            public final void accept(Object obj) {
                h.this.d((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        if (getViewInterface() != null) {
            ((b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite")).a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"), ((User.b) ZeusTransformUtils.preCheckCast(bVar.extra, User.b.class, "com.byted.broadcast.lite")).a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Throwable th) throws Exception {
        if (getViewInterface() != null) {
            ((b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite")).a(th);
        }
    }

    public void a(long j, final String str, com.bytedance.ies.sdk.widgets.a aVar) {
        com.bytedance.android.livesdk.wgamex.gameinvite.b a2 = a(aVar);
        if (a2 == null) {
            return;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar, Fragment.class)) {
            ((y) ZeusTransformUtils.preCheckCast(a2.a(j, str).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(bVar, Fragment.class, "com.byted.broadcast.lite"))), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$82x_kSmHV7Mw2UtUn9qKeH2_YxY
                public final void accept(Object obj) {
                    h.this.b((com.bytedance.android.livesdk.wgamex.gameinvite.j) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$Obxqj1Sk7H9foGisrftbOmKOBio
                public final void accept(Object obj) {
                    h.this.a(str, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.livesdk.wgamex.gameinvite.j jVar) throws Exception {
        this.g = jVar;
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Throwable th) throws Exception {
        com.bytedance.android.livesdk.wgamex.gameinvite.j jVar = new com.bytedance.android.livesdk.wgamex.gameinvite.j(str, 0);
        this.g = jVar;
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(jVar);
        }
    }

    public com.bytedance.android.livesdk.wgamex.gameinvite.j a() {
        return this.g;
    }

    public void b() {
        if (getViewInterface() != null) {
            ((b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite")).a();
        }
    }

    public void a(Context context, final Room room, final String str, final String str2) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final String requestId = room.getRequestId();
        final long id = room.getId();
        if (this.f) {
            return;
        }
        this.f = true;
        final IInternalFollowTool iInternalFollowTool = (IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite");
        iInternalFollowTool.makeFollowByRoom(context2, room, new Function1() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$BIr-av-PLOb8omGqpsMQTRbPi9w
            public final Object invoke(Object obj) {
                com.bytedance.android.livesdk.user.b a2;
                a2 = h.a(str, requestId, str2, id, (Boolean) obj);
                return a2;
            }
        }).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$H43_oiKOA1nKcWNiBbqLtu_2l28
            public final void accept(Object obj) {
                h.this.a(iInternalFollowTool, context2, room, (FollowPair) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$53zRjwo4Dk6N1Q_Sl3Z7961b8dg
            public final void accept(Object obj) {
                h.this.c((Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$yK3RftCJ0TtwvGASTdTyWuEbe1g
            public final void run() {
                h.this.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.livesdk.user.b a(String str, String str2, String str3, long j, Boolean bool) {
        return ((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(f.-CC.n().a(str), b.a.class, "com.byted.broadcast.lite")).c(str2), b.b.class, "com.byted.broadcast.lite")).d("live_detail"), b.b.class, "com.byted.broadcast.lite")).e(str3), b.b.class, "com.byted.broadcast.lite")).a(j), b.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), b.b.class, "com.byted.broadcast.lite")).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(IInternalFollowTool iInternalFollowTool, Context context, Room room, FollowPair followPair) throws Exception {
        ((IInternalFollowTool) ZeusTransformUtils.wrapperContextForParams(iInternalFollowTool, IInternalFollowTool.class, "com.byted.broadcast.lite")).showToastWithFollowStateSyncCheck((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), room, followPair);
        this.f = false;
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(followPair);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Throwable th) throws Exception {
        this.f = false;
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() throws Exception {
        this.f = false;
    }

    public void a(Activity activity, final int i, final String str, final String str2, final Room room) {
        final Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        ((IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite")).makeUnFollowByRoom(activity2, room, new Function1() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$uBnOLJdGSv3arqcQrnf3h94y_XA
            public final Object invoke(Object obj) {
                com.bytedance.android.livesdk.user.j a2;
                a2 = h.a(activity2, str, i, str2, room, (Boolean) obj);
                return a2;
            }
        }).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$AmwgmsWjqrRkFH8gc3ldBgZGh8E
            public final void accept(Object obj) {
                h.this.a((FollowPair) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$uPaZL2gSz4IG0tmJ3U1SG0jyO7Q
            public final void accept(Object obj) {
                h.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.livesdk.user.j a(Activity activity, String str, int i, String str2, Room room, Boolean bool) {
        return ((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(f.-CC.p().a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")), j.b.class, "com.byted.broadcast.lite")).a(str), j.b.class, "com.byted.broadcast.lite")).a(i), j.b.class, "com.byted.broadcast.lite")).c(str2), j.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), j.b.class, "com.byted.broadcast.lite")).a(room.getId()), j.b.class, "com.byted.broadcast.lite")).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(FollowPair followPair) throws Exception {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(followPair);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(th);
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar, long j, String str) {
        com.bytedance.android.livesdk.wgamex.gameinvite.b a2 = a(aVar);
        if (a2 == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
        } else if (ZeusTransformUtils.instanceOf(getViewInterface(), Fragment.class)) {
            ((y) ZeusTransformUtils.preCheckCast(a2.a(str).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(getViewInterface(), Fragment.class, "com.byted.broadcast.lite"))), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$nRMv68dhppiYtTqfEqb82Xl11PI
                public final void accept(Object obj) {
                    h.a((com.bytedance.android.livesdk.wgamex.gameinvite.j) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$h$2i6VqjuriymJsPVE7cOeMa6gL0A
                public final void accept(Object obj) {
                    h.a((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.livesdk.wgamex.gameinvite.j jVar) throws Exception {
        if (jVar.a() == 2) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_invite_sent, "string", "ttlive_wgame_invite_sent"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        if (!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a.class) || TextUtils.isEmpty(((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a.class, "com.byted.broadcast.lite")).c())) {
            return;
        }
        au.a(((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a.class, "com.byted.broadcast.lite")).c());
    }

    public com.bytedance.android.livesdk.wgamex.gameinvite.b a(com.bytedance.ies.sdk.widgets.a aVar) {
        IWGameXInviteManager iWGameXInviteManager;
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(Integer.valueOf(aVar.hashCode()), RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext == null || !((Boolean) ZeusTransformUtils.preCheckCast(roomContext.h().c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (iWGameXInviteManager = (IWGameXInviteManager) ZeusTransformUtils.preCheckCast(roomContext.p().c(), IWGameXInviteManager.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return (com.bytedance.android.livesdk.wgamex.gameinvite.b) ZeusTransformUtils.preCheckCast(iWGameXInviteManager.a(), com.bytedance.android.livesdk.wgamex.gameinvite.b.class, "com.byted.broadcast.lite");
    }

    public void handleMsg(Message message) {
        if (message.what != 0) {
            return;
        }
        this.c = false;
        if (getViewInterface() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(message.obj, Exception.class)) {
            ((b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite")).a((Exception) ZeusTransformUtils.preCheckCast(message.obj, Exception.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(message.obj, User.class)) {
            ((b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite")).a((User) ZeusTransformUtils.preCheckCast(message.obj, User.class, "com.byted.broadcast.lite"), false);
        } else {
            ((b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite")).a(new Exception("unknown msg.what"));
        }
    }
}
