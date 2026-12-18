package com.bytedance.android.livesdk.jsbridge.methods;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.user.j;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UserActionMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class aj extends com.bytedance.ies.web.jsbridge2.e<JSONObject, Object> {
    private Disposable a;

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String optString = jSONObject.optString("type");
        JSONObject optJSONObject = jSONObject.optJSONObject("args");
        if (optJSONObject == null) {
            finishWithFailure();
            return;
        }
        if (TextUtils.equals("follow", optString)) {
            a(optJSONObject, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        } else if (TextUtils.equals("unfollow", optString)) {
            b(optJSONObject, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        } else {
            finishWithFailure();
        }
    }

    public void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class)) {
                jSONObject.put("error_code", ((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b());
                if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                    au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
                }
            }
            finishWithFailure(th);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void a(JSONObject jSONObject, Context context) throws Exception {
        long j;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String string = jSONObject.getString("user_id");
        try {
            j = Long.parseLong(jSONObject.getString(DefaultLivePlayerActivity.ROOM_ID));
        } catch (Exception e) {
            com.bytedance.android.livesdk.u.j.b().a(5, e.getStackTrace());
            j = 0;
        }
        String optString = jSONObject.optString("enter_from", "search_result");
        String optString2 = jSONObject.optString("source", "recommend");
        String optString3 = jSONObject.optString("from_label");
        String optString4 = jSONObject.optString(IHostAction.BUNDLE_URL);
        String optString5 = jSONObject.optString("sec_user_id");
        FollowPair followPair = new FollowPair();
        followPair.setType(FollowPair.Type.FromWeb);
        followPair.setUserId(string);
        followPair.setSecUserId(optString5);
        followPair.setRoomId(j);
        followPair.setUrl(optString4);
        followPair.setFromLabel(optString3);
        followPair.setFollow(true);
        a(followPair, context2, optString, optString2);
    }

    private void b(final JSONObject jSONObject, Context context) throws Exception {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final String optString = jSONObject.optString("enter_from", "search_result");
        final String optString2 = jSONObject.optString("enter_from", "recommend");
        final String string = jSONObject.getString("user_id");
        final long parseLong = Long.parseLong(jSONObject.optString(DefaultLivePlayerActivity.ROOM_ID, IHostAction.IBeautyValueChangeService.GENDER_MALE));
        final String optString3 = jSONObject.optString("from_label", "");
        final String optString4 = jSONObject.optString(IHostAction.BUNDLE_URL, "");
        final String optString5 = jSONObject.optString("sec_user_id");
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_dlg_unfollow, "string", "ttlive_dlg_unfollow")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$wWAyRLwiI8fdJgWWM8DFq1bxtqo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                aj.this.a(jSONObject, string, parseLong, optString5, optString4, optString3, context2, optString, optString2, dialogInterface, i);
            }
        }, context2, optString3, "", string, false, new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$EQez8z09ljqoCvXXwwhhcjvWtPM
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                aj.this.a(dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(JSONObject jSONObject, String str, long j, String str2, String str3, String str4, Context context, String str5, String str6, DialogInterface dialogInterface, int i) {
        int i2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            i2 = jSONObject.getInt("follow_status");
        } catch (Throwable unused) {
            i2 = 0;
        }
        FollowPair followPair = new FollowPair();
        followPair.setFollowStatus(i2);
        followPair.setType(FollowPair.Type.FromWeb);
        followPair.setUserId(str);
        followPair.setRoomId(j);
        followPair.setSecUserId(str2);
        followPair.setUrl(str3);
        followPair.setFromLabel(str4);
        a(followPair, context2, str5, str6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
            jSONObject.put("cancel", 1);
            finishWithResult(jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void a(final FollowPair followPair, Context context, final String str, final String str2) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (followPair == null) {
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            if (ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
                this.a = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_message, "string", "ttlive_login_dialog_message"))).setFromType(-1).setEnterFrom(str).setSource("follow").setActionType("follow").build()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$WnyuHbjdRcyH80GnapO39G1LY-I
                    public final void accept(Object obj) {
                        aj.this.a(followPair, context2, str, str2, (com.bytedance.android.live.base.model.user.h) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$09p9qS8AeUfBNAAbLCIbvQ_uP2E
                    public final void accept(Object obj) {
                        aj.this.finishWithFailure((Throwable) obj);
                    }
                });
                return;
            }
            return;
        }
        if (followPair.isFollow()) {
            this.a = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(glide.n().a(followPair.getUserId()), b.a.class, "com.byted.broadcast.lite")).a(followPair.getRoomId()), b.b.class, "com.byted.broadcast.lite")).e(followPair.getFromLabel()), b.b.class, "com.byted.broadcast.lite")).c()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$C-Fquf7FULyXCInHULQpYCntjnI
                public final void accept(Object obj) {
                    aj.this.c((FollowPair) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$2aJFYduHuhSVQgaBpXbezYMHDdk
                public final void accept(Object obj) {
                    aj.this.a((Throwable) obj);
                }
            });
            this.a = ((IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite")).makeFollowByRoom(context2, ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), new Function1() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$WEu2O4yDjoKSsnh3DAC1G4sUhj8
                public final Object invoke(Object obj) {
                    com.bytedance.android.livesdk.user.b a;
                    a = aj.a(followPair, (Boolean) obj);
                    return a;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$xmPDnqp74B7_fPSaXQw_-HVqNQE
                public final void accept(Object obj) {
                    aj.this.b((FollowPair) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$2aJFYduHuhSVQgaBpXbezYMHDdk
                public final void accept(Object obj) {
                    aj.this.a((Throwable) obj);
                }
            });
        } else if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            this.a = ((IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite")).makeUnFollowByRoom((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), new Function1() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$q6Kbgli6yoNcN019LoxxPye48NQ
                public final Object invoke(Object obj) {
                    com.bytedance.android.livesdk.user.j a;
                    a = aj.a(followPair, context2, (Boolean) obj);
                    return a;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$ce_GedYs88SJV-F_pg8hXPFUnUY
                public final void accept(Object obj) {
                    aj.this.a((FollowPair) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$aj$2aJFYduHuhSVQgaBpXbezYMHDdk
                public final void accept(Object obj) {
                    aj.this.a((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(FollowPair followPair, Context context, String str, String str2, com.bytedance.android.live.base.model.user.h hVar) throws Exception {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a(followPair, context2, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(FollowPair followPair) throws Exception {
        finishWithSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.livesdk.user.b a(FollowPair followPair, Boolean bool) {
        return ((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(glide.n().a(followPair.getUserId()), b.a.class, "com.byted.broadcast.lite")).a(followPair.getRoomId()), b.b.class, "com.byted.broadcast.lite")).e(followPair.getFromLabel()), b.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), b.b.class, "com.byted.broadcast.lite")).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(FollowPair followPair) throws Exception {
        finishWithSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.livesdk.user.j a(FollowPair followPair, Context context, Boolean bool) {
        return ((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(glide.p().a(followPair.getUserId()), j.b.class, "com.byted.broadcast.lite")).a(followPair.getRoomId()), j.b.class, "com.byted.broadcast.lite")).c(followPair.getFromLabel()), j.b.class, "com.byted.broadcast.lite")).a(followPair.followStatus), j.b.class, "com.byted.broadcast.lite")).a((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")), j.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), j.b.class, "com.byted.broadcast.lite")).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(FollowPair followPair) throws Exception {
        finishWithSuccess();
    }
}
