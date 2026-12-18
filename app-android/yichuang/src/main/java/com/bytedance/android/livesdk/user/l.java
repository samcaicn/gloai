package com.bytedance.android.livesdk.user;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.MethodChannelServiceWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.depend.user.FollowChangedCallback;
import com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback;
import com.bytedance.android.livehostapi.platform.depend.user.IResultCallback;
import com.bytedance.android.livehostapi.platform.depend.user.UserChangedCallbackWrapper;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.log.filter.s;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.widget.k;
import com.bytedance.android.livesdkapi.depend.event.FollowStateChangeEvent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.uicomponent.modaldialog.Action;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.processors.PublishProcessor;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UserCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l implements f {
    private com.bytedance.android.live.base.model.user.h a;
    private com.bytedance.android.live.core.a_.a<String, com.bytedance.android.live.base.model.user.h> b;
    private IHostUser c;
    private UserApi d;
    private FollowApi e;
    private boolean f;
    private com.bytedance.android.live.base.model.user.k g;
    private final PublishProcessor<com.bytedance.android.live.base.model.user.l> h;
    private final PublishSubject<com.bytedance.android.live.base.model.user.h> i;
    private final PublishSubject<FollowPair> j;
    private final PublishSubject<com.bytedance.android.live.base.model.user.k> k;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
    }

    static /* synthetic */ void a(l lVar, com.bytedance.android.live.base.model.user.h hVar) {
        lVar.b((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.user.f
    public void a(com.bytedance.android.live.base.model.user.h hVar) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hVar2 != null) {
            this.b.a(hVar2.getId(), hVar2);
        }
    }

    @Override // com.bytedance.android.livesdk.user.f
    public boolean a(h hVar) {
        return this.c.interceptOperation(hVar.a());
    }

    @Override // com.bytedance.android.livesdk.user.f
    public void a(FollowPair followPair) {
        com.bytedance.android.live.base.model.user.h hVar = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(this.b.a(followPair.getUserId()), com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hVar != null) {
            hVar.setFollowStatus(followPair.getFollowStatus());
        }
        this.j.onNext(followPair);
    }

    @Override // com.bytedance.android.livesdk.user.f
    public void a(boolean z) {
        this.c.markAsOutOfDate(z);
    }

    @Override // com.bytedance.android.livesdk.user.f
    public com.bytedance.android.live.base.model.user.h a() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.user.f
    public String b() {
        return this.a.getId();
    }

    @Override // com.bytedance.android.livesdk.user.f
    public String a(String str) {
        com.bytedance.android.live.base.model.user.h hVar = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(this.b.a(str), com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hVar != null) {
            return hVar.getUnionId();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.user.f
    public String c() {
        return this.a.getUnionId();
    }

    @Override // com.bytedance.android.livesdk.user.f
    public boolean d() {
        return ((com.bytedance.android.livesdk.account.a.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.account.a.b.class), com.bytedance.android.livesdk.account.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).shouldTreatAsLoggedIn();
    }

    @Override // com.bytedance.android.livesdk.user.f
    public boolean g() {
        com.bytedance.android.live.base.model.user.k kVar;
        if (d() && (kVar = this.g) != null) {
            return kVar.b();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.user.f
    public boolean h() {
        return r() && g();
    }

    private boolean r() {
        boolean a = com.bytedance.android.livesdk.chatroom.j.b.a();
        if ((!a && !((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) || !d()) {
            return false;
        }
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLinkMode();
        return (a || (linkMode != 32 ? !(linkMode != 8 ? linkMode != 2 || (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ev.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() && !a) : !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ev.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() && !a) : !(!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ev.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() && !a))) && (!a || (a && com.bytedance.android.livesdk.chatroom.j.b.a(LiveRoomPermission.a.a())));
    }

    @Override // com.bytedance.android.livesdk.user.f
    public void a(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        a(str, (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str2, str3, str4, z, false, "", "", (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(String str, DialogInterface.OnClickListener onClickListener, Context context, final String str2, final String str3, final String str4, boolean z, final boolean z2, final String str5, final String str6, DialogInterface.OnCancelListener onCancelListener) {
        final DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final DialogInterface.OnCancelListener onCancelListener2 = (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return;
        }
        final IHostLog iHostLog = (IHostLog) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostLog.class), IHostLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (z) {
            HashMap hashMap = new HashMap();
            hashMap.put("follow_source", str2);
            hashMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, str3);
            hashMap.put("enter_from", str3);
            hashMap.put(Api.KEY_USER_ID, String.valueOf(str4));
            if (z2) {
                hashMap.put("event_type", "show");
                hashMap.put("event_belong", "video");
                hashMap.put("event_module", "toast");
                if (!StringUtils.isEmpty(str5)) {
                    hashMap.put("event_page", str5);
                }
                if (!StringUtils.isEmpty(str6)) {
                    hashMap.put("enter_from", str6);
                }
            }
            if (iHostLog != null) {
                iHostLog.logV3("unfollow_popup", hashMap);
            }
        }
        ((IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getUnFollowDialogText(str4).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$a6by2o528uBBc-CyGzzIkcbSGOg
            public final void accept(Object obj) {
                l.a(context2, onCancelListener2, str2, str4, str3, z2, str5, str6, iHostLog, onClickListener2, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Context context, DialogInterface.OnCancelListener onCancelListener, final String str, final String str2, final String str3, final boolean z, final String str4, final String str5, IHostLog iHostLog, DialogInterface.OnClickListener onClickListener, String str6) throws Exception {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final DialogInterface.OnCancelListener onCancelListener2 = (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final IHostLog iHostLog2 = (IHostLog) ZeusTransformUtils.wrapperContextForParams(iHostLog, IHostLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k.a a = com.bytedance.android.livesdk.widget.k.a().a(context2);
        a.c(str6);
        a.b(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$XE2WaI349GOOxZTa2XIKFR_q1-s
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                l.a(onCancelListener2, dialogInterface, i);
            }
        }).b(0, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$KNvn-OyLsnjUgw5hc1HnIN7qyiw
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                l.a(str, str2, str3, z, str4, str5, iHostLog2, onClickListener2, dialogInterface, i);
            }
        }).b(new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$XePoqHps94uT1q_JmmlgunkXqnA
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                l.a(dialogInterface);
            }
        }).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface.OnCancelListener onCancelListener, DialogInterface dialogInterface, int i) {
        DialogInterface.OnCancelListener onCancelListener2 = (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        dialogInterface2.dismiss();
        if (onCancelListener2 != null) {
            onCancelListener2.onCancel(dialogInterface2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, String str2, String str3, boolean z, String str4, String str5, IHostLog iHostLog, DialogInterface.OnClickListener onClickListener, DialogInterface dialogInterface, int i) {
        IHostLog iHostLog2 = (IHostLog) ZeusTransformUtils.wrapperContextForParams(iHostLog, IHostLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            new JSONObject().put(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, str);
        } catch (JSONException unused) {
        }
        HashMap hashMap = new HashMap();
        hashMap.put("follow_source", str);
        hashMap.put(Api.KEY_USER_ID, String.valueOf(str2));
        hashMap.put("enter_from", str3);
        hashMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, str3);
        if (z) {
            hashMap.put("event_type", "click");
            hashMap.put("event_belong", "video");
            hashMap.put("event_module", "toast");
            if (!StringUtils.isEmpty(str4)) {
                hashMap.put("event_page", str4);
            }
            if (!StringUtils.isEmpty(str5)) {
                hashMap.put("enter_from", str5);
            }
        }
        if (iHostLog2 != null) {
            iHostLog2.logV3("unfollow_popup_confirm", hashMap);
        }
        if (onClickListener2 != null) {
            onClickListener2.onClick(dialogInterface2, i);
        }
        dialogInterface2.dismiss();
    }

    @Override // com.bytedance.android.livesdk.user.f
    public void a(int i) {
        this.c.setRoomAttrsAdminFlag(i);
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Observable<com.bytedance.android.live.base.model.user.h> a(Context context, LoginParams loginParams) {
        FragmentActivity fragmentActivity;
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConfiguration().orientation == 2) {
            com.bytedance.android.livesdk.log.h.a = Room.USER_FROM_TIMELINE;
            com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "user login cause to hide interaction");
            com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(1, "login"));
        }
        if (ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else if (ZeusTransformUtils.instanceOf(context2, ContextWrapper.class) && ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FragmentActivity.class)) {
            fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            fragmentActivity = (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            throw new IllegalArgumentException("Argument \"context\" cannot be transformed to FragmentActivity in UserCenter.login() method. ");
        }
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(LoginParams.class);
        if (ZeusTransformUtils.instanceOf(a, s.class)) {
            ((s) ZeusTransformUtils.preCheckCast(a, s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(loginParams);
        }
        final com.bytedance.android.livesdk.account.a.b bVar = (com.bytedance.android.livesdk.account.a.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.account.a.b.class), com.bytedance.android.livesdk.account.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (BDLiveSdk.getAppInfo().isDebug() && this.f) {
            com.bytedance.android.live.core.b_.a.e("AuthLogger", "previous auth routine not finished, maybe host do not invoke callback.");
        }
        this.f = true;
        PublishSubject create = PublishSubject.create();
        final com.bytedance.android.livesdk.account.impl.e eVar = new com.bytedance.android.livesdk.account.impl.e(create, this.h, new Function0() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$0f-LBHeeUGhtwk9MSJTgoNwqz9Y
            public final Object invoke() {
                return l.this.j();
            }
        }, new Function1() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$Ktk7zFJSwKHB2soN73N9YqOKpfQ
            public final Object invoke(Object obj) {
                ab f;
                f = l.this.f((com.bytedance.android.live.base.model.user.h) obj);
                return f;
            }
        });
        bVar.requestUserLogIn(fragmentActivity, loginParams, new Function0() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$yA1f9BK1JLMqKahnLUHo_5OvaXU
            public final Object invoke() {
                ab a2;
                a2 = l.this.a(bVar, eVar);
                return a2;
            }
        }, new Function1() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$hD4mAKnndhRk8FrCWjEXOieGVxY
            public final Object invoke(Object obj) {
                ab a2;
                a2 = l.this.a(context2, eVar, (Throwable) obj);
                return a2;
            }
        });
        return create.observeOn(AndroidSchedulers.mainThread());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ab f(com.bytedance.android.live.base.model.user.h hVar) {
        b((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ab a(com.bytedance.android.livesdk.account.a.b bVar, ILoginCallback iLoginCallback) {
        com.bytedance.android.livesdk.account.a.b bVar2 = (com.bytedance.android.livesdk.account.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.account.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILoginCallback iLoginCallback2 = (ILoginCallback) ZeusTransformUtils.wrapperContextForParams(iLoginCallback, ILoginCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = false;
        if (!bVar2.shouldTreatAsLoggedIn()) {
            com.bytedance.android.live.core.b_.a.e("AuthLogger", "auth result call success but token not usable");
        }
        iLoginCallback2.onSuccess(new User());
        return ab.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ab a(Context context, ILoginCallback iLoginCallback, Throwable th) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILoginCallback iLoginCallback2 = (ILoginCallback) ZeusTransformUtils.wrapperContextForParams(iLoginCallback, ILoginCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String message = th.getMessage();
        if (!TextUtils.isEmpty(message) && message.contains("1056") && message.contains("on_auth_conflict_show")) {
            a(context2, message);
        }
        this.f = false;
        iLoginCallback2.onCancel(th);
        return ab.a;
    }

    private void a(Context context, String str) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String[] split = str.split(Constants.KEY_SEPARATOR);
        String str2 = split.length > 1 ? split[1] : null;
        String str3 = split.length > 2 ? split[2] : null;
        ArrayList arrayList = new ArrayList();
        Action action = new Action();
        action.a("取消");
        action.a(new Action.a() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$FVjCwSzgjReTx6nEeXKV9Lzmr4E
            @Override // com.bytedance.android.uicomponent.modaldialog.Action.a
            public final void onAction(CommonAlertDialog commonAlertDialog) {
                l.this.a(commonAlertDialog);
            }
        });
        arrayList.add(action);
        Action action2 = new Action();
        action2.a("去更换账号");
        action2.a(new Action.a() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$weI1yR0PSBuL3US4cL1vytBaWsM
            @Override // com.bytedance.android.uicomponent.modaldialog.Action.a
            public final void onAction(CommonAlertDialog commonAlertDialog) {
                l.this.a(context2, commonAlertDialog);
            }
        });
        arrayList.add(action2);
        new CommonAlertDialog.a(context2).a("抖音授权提示").b("\"" + str3 + "\"已绑定抖音帐号\"" + str2 + "\"，请选择该抖音帐号进行授权；\n需在抖音中打开【我/更多/设置/切换帐号】中更换为该帐号").a(arrayList).k().setCanceledOnTouchOutside(true);
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(CommonAlertDialog commonAlertDialog) {
        d("cancel");
        commonAlertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context, CommonAlertDialog commonAlertDialog) {
        ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).actionHandler().handle((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new UrlBuilder("snssdk1128://user/").build());
        d("go_exchange_account");
        commonAlertDialog.dismiss();
    }

    private void s() {
        HashMap hashMap = new HashMap();
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
        hashMap.put("action_type", "click");
        hashMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, (String) ZeusTransformUtils.preCheckCast(a.a().get(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hashMap.put(IPerformanceManager.Params.room_id, (String) ZeusTransformUtils.preCheckCast(a.a().get(IPerformanceManager.Params.room_id), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hashMap.put("anchor_id", (String) ZeusTransformUtils.preCheckCast(a.a().get("anchor_id"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hashMap.put("enter_method", (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hashMap.put("enter_from_merge", (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_authorization_account_conflict_pop_show", hashMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s(), Room.class);
    }

    private void d(String str) {
        HashMap hashMap = new HashMap();
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
        hashMap.put("action_type", "click");
        hashMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, (String) ZeusTransformUtils.preCheckCast(a.a().get(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hashMap.put(IPerformanceManager.Params.room_id, (String) ZeusTransformUtils.preCheckCast(a.a().get(IPerformanceManager.Params.room_id), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hashMap.put("anchor_id", (String) ZeusTransformUtils.preCheckCast(a.a().get("anchor_id"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hashMap.put("enter_method", (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hashMap.put("enter_from_merge", (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        hashMap.put("click_button", str);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_authorization_account_conflict_pop_click", hashMap, LiveShareLog.class, new com.bytedance.android.livesdk.log.model.s(), Room.class);
    }

    @Override // com.bytedance.android.livesdk.user.f
    public boolean e() {
        com.bytedance.android.livesdk.account.a.b bVar = (com.bytedance.android.livesdk.account.a.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.account.a.b.class), com.bytedance.android.livesdk.account.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return bVar != null && bVar.enableRevokeAuthorizationInRoom();
    }

    @Override // com.bytedance.android.livesdk.user.f
    public void f() {
        String str;
        com.bytedance.android.livesdk.account.a.b bVar = (com.bytedance.android.livesdk.account.a.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.account.a.b.class), com.bytedance.android.livesdk.account.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar != null) {
            str = bVar.getOpenId();
            bVar.revokeAuthorization();
        } else {
            str = "";
        }
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog == null || !appLog.isTob()) {
            return;
        }
        b(new i());
        try {
            MethodChannelServiceWrapper methodChannelServiceWrapper = (MethodChannelServiceWrapper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(MethodChannelServiceWrapper.class), MethodChannelServiceWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (methodChannelServiceWrapper != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("is_auth", Room.USER_FROM_TIMELINE);
                hashMap.put("open_uid", str);
                methodChannelServiceWrapper.invokeMethod("onAuthCallback", hashMap);
            }
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.b("UserCenterLogout", th);
        }
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Single<com.bytedance.android.live.network.response.b<User, User.b>> b(String str) {
        return a(str, a(str));
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Single<com.bytedance.android.live.network.response.b<User, User.b>> a(String str, String str2) {
        return this.d.queryUser(str, "").subscribeOn(Schedulers.io()).doOnSuccess(new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$BDoMMXFr9wbxGZjNB99neWlL8js
            public final void accept(Object obj) {
                l.this.d((com.bytedance.android.live.network.response.b) obj);
            }
        }).doOnError(new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$dtyvP04bJGKGVVbptPQn66vsqaw
            public final void accept(Object obj) {
                l.c((Throwable) obj);
            }
        }).observeOn(AndroidSchedulers.mainThread());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.bytedance.android.live.network.response.b bVar) throws Exception {
        this.i.onNext(bVar.data);
        a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Single<com.bytedance.android.live.network.response.b<User, User.b>> a(String str, String str2, long j, String str3, String str4) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_open_id", str);
        hashMap.put("user_union_id", str2);
        hashMap.put("current_room_id", String.valueOf(j));
        hashMap.put("anchor_open_id", str3);
        hashMap.put("anchor_union_id", str4);
        hashMap.put("with_host_info", "1");
        return this.d.queryUser(hashMap).subscribeOn(Schedulers.io()).doOnSuccess(new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$KlRIVrWQZ4-7WGb_9-fQpcFziPQ
            public final void accept(Object obj) {
                l.this.c((com.bytedance.android.live.network.response.b) obj);
            }
        }).observeOn(AndroidSchedulers.mainThread());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.bytedance.android.live.network.response.b bVar) throws Exception {
        this.i.onNext(bVar.data);
        a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Flowable<com.bytedance.android.live.base.model.user.l> i() {
        return this.h;
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Single<com.bytedance.android.live.base.model.user.h> j() {
        com.bytedance.android.live.base.model.user.h hVar = this.a;
        if (hVar != null && !TextUtils.isEmpty(hVar.getId())) {
            return this.d.queryUser(this.a.getId(), this.a.getUnionId()).subscribeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$T1I--A7eGFtJMPkTACcF0AU5jkI
                public final Object apply(Object obj) {
                    com.bytedance.android.live.base.model.user.h b;
                    b = l.b((com.bytedance.android.live.network.response.b) obj);
                    return b;
                }
            }).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$e280oRed5pvrF3B6hBEa7xexhD0
                public final void accept(Object obj) {
                    l.this.e((com.bytedance.android.live.base.model.user.h) obj);
                }
            }).doOnError(new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$yBsZXhO5Ds76NS63LXi91asjgRs
                public final void accept(Object obj) {
                    l.b((Throwable) obj);
                }
            });
        }
        return k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.base.model.user.h b(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(com.bytedance.android.live.base.model.user.h hVar) throws Exception {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i.onNext(hVar2);
        this.a = hVar2;
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Single<com.bytedance.android.live.base.model.user.h> k() {
        return this.d.queryMe().subscribeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$dO6CBmcL5QULvA1elPXiix4-vQw
            public final Object apply(Object obj) {
                com.bytedance.android.live.base.model.user.h a;
                a = l.a((com.bytedance.android.live.network.response.b) obj);
                return a;
            }
        }).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$bijum_-xImpJVoTXElNaxr6GOOg
            public final void accept(Object obj) {
                l.this.d((com.bytedance.android.live.base.model.user.h) obj);
            }
        }).doOnError(new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$mPG1yXLIcDTUvW7rjWFx5sa9taQ
            public final void accept(Object obj) {
                l.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.base.model.user.h a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.bytedance.android.live.base.model.user.h hVar) throws Exception {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i.onNext(hVar2);
        this.a = hVar2;
    }

    @Override // com.bytedance.android.livesdk.user.f
    public void a(com.bytedance.android.live.base.model.user.k kVar) {
        this.g = kVar;
        this.k.onNext(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c(com.bytedance.android.live.base.model.user.h hVar) throws Exception {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (hVar2 == null || this.a == null || !TextUtils.equals(hVar2.getId(), this.a.getId())) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Observable<com.bytedance.android.live.base.model.user.h> l() {
        return this.i.filter(new Predicate() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$6T8TnGjITq3huiwCRP8fW0fGGmQ
            public final boolean test(Object obj) {
                boolean c;
                c = l.this.c((com.bytedance.android.live.base.model.user.h) obj);
                return c;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(String str, FollowPair followPair) throws Exception {
        return TextUtils.equals(followPair.getUserId(), str);
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Observable<FollowPair> c(final String str) {
        return this.j.filter(new Predicate() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$vNmadRaUBPUWAK69hK7CvRsWOq8
            public final boolean test(Object obj) {
                boolean a;
                a = l.a(str, (FollowPair) obj);
                return a;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Observable<FollowPair> m() {
        return this.j;
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Observable<FollowPair> a(b bVar) {
        return a(1, bVar.a, bVar.f, bVar.b, bVar.g);
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Observable<FollowPair> a(e eVar) {
        return a(1, eVar.a, eVar.f, eVar.b, eVar.g);
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Observable<FollowPair> a(j jVar) {
        return a((l) jVar);
    }

    @Override // com.bytedance.android.livesdk.user.f
    public Observable<FollowPair> a(k kVar) {
        return a((l) kVar);
    }

    public l(IHostUser iHostUser) {
        IHostUser iHostUser2 = (IHostUser) ZeusTransformUtils.wrapperContextForParams(iHostUser, IHostUser.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = new i();
        this.b = new com.bytedance.android.live.core.a_.c();
        this.f = false;
        this.h = PublishProcessor.create();
        this.i = PublishSubject.create();
        this.j = PublishSubject.create();
        this.k = PublishSubject.create();
        if (iHostUser2 == null) {
            return;
        }
        this.c = iHostUser2;
        this.d = (UserApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(UserApi.class), UserApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = (FollowApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(FollowApi.class), FollowApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        iHostUser2.registerCurrentUserUpdateListener(new UserChangedCallbackWrapper() { // from class: com.bytedance.android.livesdk.user.l.1
            public void onUserChangedWithSource(boolean z, String str) {
                if (z || !"revokeToken".equals(str)) {
                    return;
                }
                l.a(l.this, new i());
                l.this.h.onNext(new com.bytedance.android.live.base.model.user.l(h.a.b, l.this.a()));
            }

            public void onUserChanged(boolean z) {
                l.a(l.this, new i());
                l.this.k().subscribe(new g());
                l.this.h.onNext(new com.bytedance.android.live.base.model.user.l(h.a.b, l.this.a()));
            }
        });
        iHostUser2.registerFollowStatusListener(new FollowChangedCallback() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$555ZGeZ2E2FQVhCtYLNkX5tf7S0
            public final void onFollowStatusChanged(FollowPair followPair) {
                l.this.b(followPair);
            }
        });
        com.bytedance.android.live.base.model.user.h hVar = this.a;
        if ((hVar == null || TextUtils.isEmpty(hVar.getId())) && !d()) {
            return;
        }
        j().subscribe(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(FollowPair followPair) {
        this.j.onNext(followPair);
        com.bytedance.android.livesdk.ak.a.a().a(new FollowStateChangeEvent(followPair));
    }

    private void b(com.bytedance.android.live.base.model.user.h hVar) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hVar2 != null) {
            this.a = hVar2;
            this.h.onNext(new com.bytedance.android.live.base.model.user.l(h.a.c, hVar2));
            this.b.a(hVar2.getId(), hVar2);
            this.i.onNext(hVar2);
            return;
        }
        this.a = new i();
    }

    private <T extends a> Observable<FollowPair> a(final T t) {
        final j jVar = (j) ZeusTransformUtils.preCheckCast(t, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$nvB43_dM5iwGytqIX8tMKaiIbMU
            public final void subscribe(ObservableEmitter observableEmitter) {
                l.this.a(jVar, t, observableEmitter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(j jVar, a aVar, ObservableEmitter observableEmitter) throws Exception {
        this.c.unFollowWithConfirm(jVar.e, jVar.c, jVar.a, new IResultCallback(this, aVar, jVar, (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.livesdk.user.l.2
            final /* synthetic */ a a;
            final /* synthetic */ j b;
            final /* synthetic */ ObservableEmitter c;
            final /* synthetic */ l d;

            {
                ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(r6, ObservableEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.d = this;
                this.c = observableEmitter2;
            }

            public void onConfirm() {
                this.d.a(0, this.a.a, this.b.f, this.a.b, this.b.g).subscribe(new Observer<FollowPair>() { // from class: com.bytedance.android.livesdk.user.l.2.1
                    public void onSubscribe(Disposable disposable) {
                    }

                    public /* synthetic */ void onNext(Object obj) {
                        a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    public void a(FollowPair followPair) {
                        AnonymousClass2.this.c.onNext(followPair);
                        AnonymousClass2.this.c.onComplete();
                    }

                    public void onError(Throwable th) {
                        AnonymousClass2.this.c.onError(th);
                    }

                    public void onComplete() {
                        AnonymousClass2.this.c.onComplete();
                    }
                });
            }

            public void onCancel() {
                this.c.onComplete();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Observable<FollowPair> a(final int i, final String str, final long j, String str2, boolean z) {
        Observable<FollowPair> a = ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(this.e.relationUpdate(str, str2, j, i, z ? 1 : 0).compose(com.bytedance.android.live.core.rxutils.j.a()).map(new Function() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$7qJrMWGd9NWVhkVPuVzh_I9H6vY
            public final Object apply(Object obj) {
                FollowPair a2;
                a2 = l.a(str, (com.bytedance.android.live.network.response.d) obj);
                return a2;
            }
        }).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        a.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$KlzoM7UPB8zPr4EeTCBFULvEzVg
            public final void accept(Object obj) {
                l.this.a(str, i, j, (FollowPair) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.user.-$$Lambda$l$L525NyWbzd6YH5e0eOoCOwXIxZ4
            public final void accept(Object obj) {
                l.this.a(i, str, j, (Throwable) obj);
            }
        });
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FollowPair a(String str, com.bytedance.android.live.network.response.d dVar) throws Exception {
        int i = ((c) ZeusTransformUtils.preCheckCast(dVar.data, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
        FollowPair followPair = new FollowPair();
        if (i == 1) {
            followPair.followStatus = 1;
        } else if (i == 2) {
            followPair.followStatus = 2;
        } else {
            followPair.followStatus = 0;
        }
        followPair.setUserId(str);
        return followPair;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void a(java.lang.String r8, int r9, long r10, com.bytedance.android.livesdkapi.depend.model.follow.FollowPair r12) throws java.lang.Exception {
        /*
            r7 = this;
            java.lang.Class<com.bytedance.android.live.room.m> r0 = com.bytedance.android.live.room.m.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.m.e.a(r0)
            java.lang.Class<com.bytedance.android.live.room.m> r1 = com.bytedance.android.live.room.m.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.bytedance.android.live.room.m r0 = (com.bytedance.android.live.room.m) r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.getCurrentRoom()
            if (r0 == 0) goto L38
            if (r8 == 0) goto L38
            java.lang.String r1 = r0.getOwnerUserId()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L30
            com.bytedance.android.live.base.model.user.User r2 = r0.getOwner()
            if (r2 == 0) goto L30
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            java.lang.String r1 = r0.getId()
        L30:
            boolean r0 = r8.equals(r1)
            if (r0 == 0) goto L38
            r0 = 1
            goto L39
        L38:
            r0 = 0
        L39:
            com.bytedance.android.livehostapi.platform.IHostUser r1 = r7.c
            int r2 = r12.followStatus
            java.lang.String r3 = r12.getUserId()
            r1.onFollowStatusChanged(r2, r3, r0)
            io.reactivex.subjects.PublishSubject<com.bytedance.android.livesdkapi.depend.model.follow.FollowPair> r0 = r7.j
            r0.onNext(r12)
            com.bytedance.android.live.base.model.user.h r0 = r7.a
            if (r0 == 0) goto L5b
            int r2 = r12.followStatus
            com.bytedance.android.live.base.model.user.h r12 = r7.a
            java.lang.String r3 = r12.getId()
            r1 = r9
            r4 = r8
            r5 = r10
            com.bytedance.android.livesdk.y.a.a(r1, r2, r3, r4, r5)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.user.l.a(java.lang.String, int, long, com.bytedance.android.livesdkapi.depend.model.follow.FollowPair):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, String str, long j, Throwable th) throws Exception {
        com.bytedance.android.live.base.model.user.h hVar = this.a;
        if (hVar != null) {
            com.bytedance.android.livesdk.y.a.a(i, hVar.getId(), str, j, th);
        }
    }
}
