package com.bytedance.android.livesdk.jsbridge.methods;

import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import org.json.JSONObject;

/* compiled from: UserInfoMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ak extends com.bytedance.android.live.browser.jsbridge.b.g<JSONObject, com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel> {
    static /* synthetic */ void a(ak akVar, com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel rVar, com.bytedance.android.livesdk.user.f fVar, com.bytedance.android.live.base.model.user.k kVar, com.bytedance.android.live.base.model.user.h hVar) {
        akVar.a(rVar, (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite"), kVar, (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        if (jSONObject.has("through_aweme") ? jSONObject.getBoolean("through_aweme") : true) {
            b();
        } else {
            a();
        }
    }

    private void a() {
        com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel rVar = new com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel();
        long hostUserId = TTLiveSDK.hostService().user().hostUserId();
        if (hostUserId != 0) {
            rVar.a(1);
        } else {
            rVar.a(0);
        }
        if (hostUserId != 0) {
            rVar.a(String.valueOf(hostUserId));
        }
        rVar.a(r.a.a);
        finishWithResult(rVar);
    }

    private void b() {
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        com.bytedance.android.live.base.model.user.k userAttr = user.a().getUserAttr();
        com.bytedance.android.live.base.model.user.h a = user.a();
        com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel rVar = new com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel();
        if (user.d()) {
            rVar.a(1);
        } else {
            rVar.a(0);
        }
        if (user.d() && TextUtils.isEmpty(a.getId())) {
            user.k().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<com.bytedance.android.live.base.model.user.h>(this, rVar, user, userAttr, a) { // from class: com.bytedance.android.livesdk.jsbridge.methods.ak.1
                final /* synthetic */ com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel a;
                final /* synthetic */ com.bytedance.android.livesdk.user.f b;
                final /* synthetic */ com.bytedance.android.live.base.model.user.k c;
                final /* synthetic */ com.bytedance.android.live.base.model.user.h d;
                final /* synthetic */ ak e;

                public void onSubscribe(Disposable disposable) {
                }

                {
                    com.bytedance.android.livesdk.user.f fVar = (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.wrapperContextForParams(user, com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
                    com.bytedance.android.live.base.model.user.h hVar = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(a, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
                    this.e = this;
                    this.b = fVar;
                    this.c = userAttr;
                    this.d = hVar;
                }

                public /* synthetic */ void onSuccess(Object obj) {
                    a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
                }

                public void a(com.bytedance.android.live.base.model.user.h hVar) {
                    ak.a(this.e, this.a, this.b, this.c, (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
                }

                public void onError(Throwable th) {
                    ak.a(this.e, this.a, this.b, this.c, this.d);
                }
            });
        } else {
            a(rVar, user, userAttr, a);
        }
    }

    private void a(com.bytedance.android.live.browser.jsbridge.base.UserInfoResultModel rVar, com.bytedance.android.livesdk.user.f fVar, com.bytedance.android.live.base.model.user.k kVar, com.bytedance.android.live.base.model.user.h hVar) {
        com.bytedance.android.livesdk.user.f fVar2 = (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        if (fVar2.d()) {
            rVar.b(String.valueOf(hVar2.getShortId()));
            rVar.a(String.valueOf(hVar2.getId()));
            rVar.c(hVar2.getSecUid());
            rVar.d(hVar2.getNickName());
        }
        rVar.b(Integer.valueOf((kVar == null || !kVar.a()) ? 0 : 1));
        rVar.a(r.a.a);
        finishWithResult(rVar);
    }
}
