package com.bytedance.android.livesdk.account.impl;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.base.model.user.l;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.TokenInfoWrapper;
import com.bytedance.android.livehostapi.platform.depend.Callback;
import com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.account.api.IAuthAbilityWrapper;
import com.bytedance.android.livesdk.auth.AccountAuthHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.b.i;
import com.bytedance.android.livesdk.u.b.s;
import com.bytedance.android.livesdk.u.c.j;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.c.a.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.processors.PublishProcessor;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: InternalLoginCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u0016\u001a\u00020\r2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0002J\"\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001a\u001a\u00020\u0011H\u0002J\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020!H\u0002J\u0012\u0010\"\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0004H\u0016J\b\u0010%\u001a\u00020\rH\u0002R'\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/account/impl/InternalLoginCallback;", "Lcom/bytedance/android/livehostapi/platform/depend/user/ILoginCallback;", "userEvent", "Lio/reactivex/subjects/PublishSubject;", "Lcom/bytedance/android/live/base/model/user/IUser;", "userUpdateSubject", "Lio/reactivex/processors/PublishProcessor;", "Lcom/bytedance/android/live/base/model/user/UserEvent;", "userUpdater", "Lkotlin/Function0;", "Lio/reactivex/Single;", "userSetter", "Lkotlin/Function1;", "", "(Lio/reactivex/subjects/PublishSubject;Lio/reactivex/processors/PublishProcessor;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "authFailInfoMap", "", "", "getAuthFailInfoMap", "()Ljava/util/Map;", "authFailInfoMap$delegate", "Lkotlin/Lazy;", "addEnterSource", "map", "", "getErrorReason", "errorMsg", "logAuthResult", "isAuth", "", "isGetCoin", "logSilentAuthFailed", "throwable", "", "onCancel", "onSuccess", "user", "reportAuthSuccessWithFetchCoinState", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.account.impl.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InternalLoginCallback implements ILoginCallback {
    private final g a;
    private final PublishSubject<h> b;
    private final PublishProcessor<l> c;
    private final Function0<Single<h>> d;
    private final Function1<h, ab> e;

    public final Map<String, String> a() {
        return (Map) ZeusTransformUtils.preCheckCast(this.a.a(), Map.class, "com.byted.broadcast.lite");
    }

    public InternalLoginCallback(PublishSubject<h> publishSubject, PublishProcessor<l> publishProcessor, Function0<? extends Single<h>> function0, Function1<? super h, ab> function1) {
        Function0<Single<h>> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        Function1<h, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(publishSubject, "userEvent");
        kotlin.jvm.internal.l.d(publishProcessor, "userUpdateSubject");
        kotlin.jvm.internal.l.d(function02, "userUpdater");
        kotlin.jvm.internal.l.d(function12, "userSetter");
        this.b = publishSubject;
        this.c = publishProcessor;
        this.d = function02;
        this.e = function12;
        this.a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
    public void onSuccess(h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(hVar2, "user");
        b();
        ((Single) ZeusTransformUtils.preCheckCast(this.d.invoke(), Single.class, "com.byted.broadcast.lite")).subscribe((SingleObserver) ZeusTransformUtils.preCheckCast(new b(this, hVar2), SingleObserver.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: InternalLoginCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/account/impl/InternalLoginCallback$onSuccess$1", "Lio/reactivex/SingleObserver;", "Lcom/bytedance/android/live/base/model/user/IUser;", "onError", "", "e", "", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "onSuccess", "result", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements SingleObserver<h> {
        final /* synthetic */ InternalLoginCallback a;
        final /* synthetic */ h b;

        public void onSubscribe(Disposable d) {
            kotlin.jvm.internal.l.d((Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, "com.byted.broadcast.lite"), "d");
        }

        b(InternalLoginCallback internalLoginCallback, h hVar) {
            h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
            this.a = internalLoginCallback;
            this.b = hVar2;
        }

        public /* synthetic */ void onSuccess(Object obj) {
            a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x01eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(com.bytedance.android.live.base.model.user.h r17) {
            /*
                Method dump skipped, instructions count: 559
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.account.impl.InternalLoginCallback.b.a(com.bytedance.android.live.base.model.user.h):void");
        }

        public void onError(Throwable e) {
            kotlin.jvm.internal.l.d(e, "e");
            com.bytedance.android.live.core.b.a.b("AuthLogger", "update user info failed", e);
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
    public void onCancel(Throwable throwable) {
        if (throwable != null) {
            this.b.onError(throwable);
            try {
                a(throwable);
            } catch (Throwable unused) {
            }
        }
        com.bytedance.android.live.core.b.a.b("AuthLogger", "auth failed", throwable);
        a(false, false, String.valueOf(throwable));
        com.bytedance.android.livesdk.chatroom.event.ab abVar = new com.bytedance.android.livesdk.chatroom.event.ab();
        abVar.a = false;
        com.bytedance.android.livesdk.ak.a.a().a(abVar);
    }

    private final void a(Throwable th) {
        i a2 = com.bytedance.android.livesdk.u.h.a().a(LoginParams.class);
        if (ZeusTransformUtils.instanceOf(a2, s.class)) {
            LoginParams loginParams = ((s) ZeusTransformUtils.preCheckCast(a2, s.class, "com.byted.broadcast.lite")).a;
            if (!kotlin.jvm.internal.l.a("silent_auth_guide", loginParams != null ? loginParams.b() : null)) {
                LoginParams loginParams2 = ((s) ZeusTransformUtils.preCheckCast(a2, s.class, "com.byted.broadcast.lite")).a;
                if (!kotlin.jvm.internal.l.a("silent_auth_guide_agreement", loginParams2 != null ? loginParams2.b() : null)) {
                    LoginParams loginParams3 = ((s) ZeusTransformUtils.preCheckCast(a2, s.class, "com.byted.broadcast.lite")).a;
                    if (!kotlin.jvm.internal.l.a("silent_lite_interaction", loginParams3 != null ? loginParams3.b() : null)) {
                        return;
                    }
                }
            }
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error", th.toString());
            IAppLog appLog = BDLiveSdk.appLog();
            if (appLog != null && appLog.isTob()) {
                String th2 = th.toString();
                if (n.b((CharSequence) ZeusTransformUtils.preCheckCast(th2, CharSequence.class, "com.byted.broadcast.lite"), '$', false, 2, (Object) null)) {
                    String str = (String) ZeusTransformUtils.preCheckCast(n.a((CharSequence) ZeusTransformUtils.preCheckCast(th2, CharSequence.class, "com.byted.broadcast.lite"), new char[]{'$'}, false, 0, 6, (Object) null).get(1), String.class, "com.byted.broadcast.lite");
                    if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("auth_host_app", str);
                    }
                }
            }
            com.bytedance.android.livesdk.u.h.a().a("livesdk_aweme_authorization_result_failed", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{LoginParams.class, j.a()});
        }
    }

    /* compiled from: InternalLoginCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/account/impl/InternalLoginCallback$reportAuthSuccessWithFetchCoinState$1", "Lcom/bytedance/android/livehostapi/platform/depend/Callback;", "", "call", "", "param", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Callback<Boolean> {
        c() {
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.Callback
        public /* synthetic */ void call(Boolean bool) {
            call(((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }

        public void call(boolean param) {
            InternalLoginCallback.a(InternalLoginCallback.this, true, param, null, 4, null);
        }
    }

    private final void b() {
        if (AccountAuthHelper.a.a()) {
            AccountAuthHelper.a.a((Callback) ZeusTransformUtils.preCheckCast(new c(), Callback.class, "com.byted.broadcast.lite"));
        } else {
            a(this, true, false, null, 4, null);
        }
    }

    static /* synthetic */ void a(InternalLoginCallback internalLoginCallback, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        internalLoginCallback.a(z, z2, str);
    }

    private final void a(boolean z, boolean z2, String str) {
        IAppLog appLog;
        q<Boolean> h;
        HashMap hashMap = new HashMap();
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String log_pb = currentRoom.getLog_pb();
            if (log_pb == null) {
                log_pb = "";
            }
            map.put(DefaultLivePlayerActivity.LOG_PB, log_pb);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String requestId = currentRoom.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            map2.put("request_id", requestId);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String ownerUserId = currentRoom.getOwnerUserId();
            if (ownerUserId == null) {
                ownerUserId = "";
            }
            map3.put("anchor_id", ownerUserId);
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String idStr = currentRoom.getIdStr();
            map4.put(DefaultLivePlayerActivity.ROOM_ID, idStr != null ? idStr : "");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
        }
        Map map5 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        map5.put("interact_authorized_type", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_get_coin", z2 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Map map6 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (!((IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite")).hostIsLogin()) {
            str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        map6.put("is_app_login", str2);
        Map map7 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        RoomContext a3 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        map7.put("user_type", (a3 == null || (h = a3.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "audience" : "anchor");
        a((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        IAuthAbility iAuthAbility = (IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(iAuthAbility, IAuthAbilityWrapper.class)) {
            TokenInfoWrapper tokenInfo = ((IAuthAbilityWrapper) ZeusTransformUtils.preCheckCast(iAuthAbility, IAuthAbilityWrapper.class, "com.byted.broadcast.lite")).getTokenInfo();
            String name = tokenInfo != null ? tokenInfo.getName() : null;
            if (name != null) {
                if ((((CharSequence) ZeusTransformUtils.preCheckCast(name, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) && n.b((CharSequence) ZeusTransformUtils.preCheckCast(name, CharSequence.class, "com.byted.broadcast.lite"), '$', false, 2, (Object) null) && (appLog = BDLiveSdk.appLog()) != null && appLog.isTob()) {
                    String str3 = (String) ZeusTransformUtils.preCheckCast(n.a((CharSequence) ZeusTransformUtils.preCheckCast(name, CharSequence.class, "com.byted.broadcast.lite"), new char[]{'$'}, false, 0, 6, (Object) null).get(1), String.class, "com.byted.broadcast.lite");
                    if (((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("auth_host_app", str3);
                    }
                }
            }
        }
        if (!z) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("aweme_authorization_fail_info", a(str));
        }
        com.bytedance.android.livesdk.u.h.a().a("livesdk_aweme_authorization_result", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{LoginParams.class, j.a()});
    }

    private final String a(String str) {
        if (str == null) {
            return "";
        }
        try {
            String substring = str.substring(n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "---error_code:", 0, false, 6, (Object) null) + 14, n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "---error_msg:", 0, false, 6, (Object) null));
            kotlin.jvm.internal.l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String str2 = (String) ZeusTransformUtils.preCheckCast(a().get(substring), String.class, "com.byted.broadcast.lite");
            return str2 != null ? str2 : substring;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* compiled from: InternalLoginCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<HashMap<String, String>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<String, String> invoke() {
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put(IHostAction.IBeautyValueChangeService.GENDER_MALE, "成功");
            hashMap.put("7", "访问频繁，可能命中风控。");
            hashMap.put("-1", "未知错误");
            hashMap.put("-2", "用户主动取消");
            hashMap.put("-3", "本地网络错误");
            hashMap.put("-12", "网络未连接");
            hashMap.put("-13", "网络连接超时");
            hashMap.put("-15", "网络io错误");
            hashMap.put("-16", "网络未知host错误");
            hashMap.put("-21", "网络ssl错误");
            hashMap.put("10001", "系统异常");
            hashMap.put("10002", "参数错误");
            hashMap.put("10003", "非法的配置（partner_client");
            hashMap.put("10004", "授权域配置错误");
            hashMap.put("10005", "缺少参数");
            hashMap.put("10006", "非法重定向url");
            hashMap.put("10007", "Authorization code 失效");
            hashMap.put("10008", "Access_Token 无效");
            hashMap.put("10009", "非法参数");
            hashMap.put("10010", "refresh token 过期");
            hashMap.put("10011", "client_key 与 应用包名 不一致");
            hashMap.put("10017", "授权鉴权失败");
            hashMap.put("10022", "青少年模式");
            hashMap.put("10023", "应用被封禁");
            hashMap.put("20001", "实名ticket不匹配，抖音登录账号与请求授权账号不一致");
            hashMap.put("2190016", "当前抖音帐号已开启儿童/青少年模式，无法授权");
            hashMap.put("2190017", "抖音已开启基本功能模式，无法授权");
            return hashMap;
        }
    }

    private final void a(Map<String, String> map) {
        String str;
        Map a2;
        String str2;
        Map a3;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        i a4 = com.bytedance.android.livesdk.u.h.a().a(com.bytedance.android.livesdk.u.c.s.class);
        String str3 = "";
        if (a4 == null || (a3 = a4.a()) == null || (str = (String) ZeusTransformUtils.preCheckCast(a3.get("enter_from_merge"), String.class, "com.byted.broadcast.lite")) == null) {
            str = "";
        }
        if (a4 != null && (a2 = a4.a()) != null && (str2 = (String) ZeusTransformUtils.preCheckCast(a2.get("enter_method"), String.class, "com.byted.broadcast.lite")) != null) {
            str3 = str2;
        }
        map2.put("enter_from_merge", str);
        map2.put("enter_method", str3);
    }
}
