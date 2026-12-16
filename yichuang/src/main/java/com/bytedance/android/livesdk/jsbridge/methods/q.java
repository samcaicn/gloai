package com.bytedance.android.livesdk.jsbridge.methods;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback;
import com.bytedance.android.livesdk.user.LoginParams;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* compiled from: LoginMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class q extends com.bytedance.ies.web.jsbridge2.e<a, Object> {
    private Disposable a;
    private String b;

    static /* synthetic */ Disposable a(q qVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        qVar.a = disposable2;
        return disposable2;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        if (((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == null) {
            finishWithFailure();
        }
        if (aVar.h) {
            c(aVar, gVar);
        } else {
            b(aVar, gVar);
        }
    }

    private void b(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        FragmentActivity fragmentActivity;
        final boolean z = aVar.g == 1;
        if (TTLiveSDK.hostService().user().hostUserId() != 0) {
            if (z) {
                finishWithResult(new b(0));
                return;
            } else {
                finishWithSuccess();
                return;
            }
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(context, FragmentActivity.class)) {
            fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite");
        } else if (ZeusTransformUtils.instanceOf(context, ContextWrapper.class) && ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class)) {
            fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        } else {
            throw new IllegalArgumentException("Argument \"context\" cannot be transformed to FragmentActivity in UserCenter.login() method. ");
        }
        TTLiveSDK.hostService().user().hostUserLogin(fragmentActivity, new ILoginCallback() { // from class: com.bytedance.android.livesdk.jsbridge.methods.q.1
            @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
            public void onSuccess(com.bytedance.android.live.base.model.user.h hVar) {
                if (z) {
                    q.this.finishWithResult(new b(1));
                } else {
                    q.this.finishWithSuccess();
                }
            }

            @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
            public void onCancel(Throwable th) {
                if (z) {
                    q.this.finishWithResult(new b(2));
                } else {
                    q.this.finishWithFailure(th);
                }
            }
        });
    }

    private void c(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        final boolean z = aVar.g == 1;
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            if (z) {
                finishWithResult(new b(0));
                return;
            } else {
                finishWithSuccess();
                return;
            }
        }
        if (aVar.d == null) {
            this.b = "unknown";
        } else {
            this.b = aVar.d;
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(aVar.a == null ? com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_message, "string", "ttlive_login_dialog_message")) : aVar.a).setImageUrl(aVar.b).setFromType(aVar.c).setSource(this.b).setEnterFrom(aVar.e).setActionType(aVar.f).build()).subscribe(new Observer<com.bytedance.android.live.base.model.user.h>() { // from class: com.bytedance.android.livesdk.jsbridge.methods.q.2
            public void onComplete() {
            }

            public /* synthetic */ void onNext(Object obj) {
                a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                q.a(q.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.base.model.user.h hVar) {
                if (z) {
                    q.this.finishWithResult(new b(1));
                } else {
                    q.this.finishWithSuccess();
                }
            }

            public void onError(Throwable th) {
                if (z) {
                    q.this.finishWithResult(new b(2));
                } else {
                    q.this.finishWithFailure(th);
                }
            }
        });
    }

    public void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoginMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("msg")
        String a;

        @SerializedName("image_url")
        String b;

        @SerializedName("from_type")
        int c;

        @SerializedName("source")
        String d;

        @SerializedName("enter_from")
        String e;

        @SerializedName("action_type")
        String f;

        @SerializedName("version")
        int g;

        @SerializedName("through_aweme")
        boolean h = true;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoginMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {

        @SerializedName("status")
        int a;

        b() {
        }

        b(int i) {
            this.a = i;
        }
    }
}
