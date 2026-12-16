package com.bytedance.android.dy.saas.auth.handler;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.bytedance.android.dy.saas.auth.account.AccountManager;
import com.bytedance.sdk.open.aweme.a.b.b;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DefaultAuthApiEventHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/handler/DefaultAuthApiEventHandler;", "Lcom/bytedance/sdk/open/aweme/common/handler/IApiEventHandler;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "onErrorIntent", "", "intent", "Landroid/content/Intent;", "onReq", "req", "Lcom/bytedance/sdk/open/aweme/common/model/BaseReq;", "onResp", "resp", "Lcom/bytedance/sdk/open/aweme/common/model/BaseResp;", "Companion", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.handler.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultAuthApiEventHandler implements com.bytedance.sdk.open.aweme.a.a.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2016a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final Activity f2017b;

    public void a(com.bytedance.sdk.open.aweme.a.b.a aVar) {
    }

    /* compiled from: DefaultAuthApiEventHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/handler/DefaultAuthApiEventHandler$Companion;", "", "()V", "TAG", "", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.auth.handler.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public DefaultAuthApiEventHandler(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        this.f2017b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
    }

    public void a(b bVar) {
        if (bVar == null || bVar.getType() != 2) {
            return;
        }
        Authorization.Response response = (Authorization.Response) ZeusTransformUtils.preCheckCast(bVar, Authorization.Response.class, "com.byted.broadcast.lite");
        Bundle bundle = response.extras;
        String string = bundle != null ? bundle.getString("aweme_auth_host_app", "") : null;
        Log.e("AuthApiEventHandler", "onResp: isSuccess=" + response.isSuccess() + ", auth code is " + response.authCode);
        Bundle bundle2 = response.extras;
        String string2 = bundle2 != null ? bundle2.getString("aweme_auth_host_app", "") : null;
        if (response.isSuccess()) {
            Log.d("AuthApiEventHandler", "授权成功，获得权限：" + response.grantedPermissions);
            AccountManager.a(AccountManager.f1964a, response.authCode, null, string, 2, null);
        } else if (response.isCancel()) {
            AccountManager.f1964a.a((String) null, "user cancel ---auth_pattern : |" + string2 + "| ---error_code:" + response.errorCode + "---error_msg:" + response.errorMsg, string);
            StringBuilder sb = new StringBuilder();
            sb.append("取消授权");
            sb.append(response.grantedPermissions);
            Log.d("AuthApiEventHandler", sb.toString());
        } else {
            AccountManager.f1964a.a((String) null, "unknown ---auth_pattern : |" + string2 + "| ---error_code:" + response.errorCode + "---error_msg:" + response.errorMsg, string);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("授权失败");
            sb2.append(response.errorMsg);
            Log.e("AuthApiEventHandler", sb2.toString());
        }
        this.f2017b.finish();
    }

    public void a(Intent intent) {
        AccountManager.a(AccountManager.f1964a, null, "onErrorIntent", null, 4, null);
    }
}
