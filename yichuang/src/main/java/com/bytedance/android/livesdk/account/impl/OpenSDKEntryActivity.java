package com.bytedance.android.livesdk.account.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostDouyinOpenSDKAuth;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: OpenSDKEntryActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/account/impl/OpenSDKEntryActivity;", "Landroid/app/Activity;", "Lcom/bytedance/sdk/open/aweme/common/handler/IApiEventHandler;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onErrorIntent", "intent", "Landroid/content/Intent;", "onReq", "req", "Lcom/bytedance/sdk/open/aweme/common/model/BaseReq;", "onResp", "resp", "Lcom/bytedance/sdk/open/aweme/common/model/BaseResp;", "account-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenSDKEntryActivity extends GeneratePluginActivity implements com.bytedance.sdk.open.aweme.a_.a.a {
    public void a(com.bytedance.sdk.open.aweme.a_.b.a aVar) {
    }

    public String getPluginPkgName() {
        return "com.byted.broadcast.lite";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super/*android.app.Activity*/.onCreate(savedInstanceState);
        com.bytedance.sdk.open.douyin.a_.a((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite")).a(getIntent(), (com.bytedance.sdk.open.aweme.a_.a.a) ZeusTransformUtils.preCheckCast(this, com.bytedance.sdk.open.aweme.a_.a.a.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.sdk.open.aweme.a_.b.b bVar) {
        l.d(bVar, "resp");
        if (bVar.getType() == 2) {
            Authorization.Response response = (Authorization.Response) ZeusTransformUtils.preCheckCast(bVar, Authorization.Response.class, "com.byted.broadcast.lite");
            if (com.bytedance.android.live.m.e.a(IAuthAbility.class) != null) {
                IService a = com.bytedance.android.live.m.e.a(IAuthAbility.class);
                if (a == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.account.impl.AuthAbilityService");
                }
                IAuthAbility douyinOpenSDKService = ((AuthAbilityService) ZeusTransformUtils.preCheckCast(a, AuthAbilityService.class, "com.byted.broadcast.lite")).getDouyinOpenSDKService();
                if (douyinOpenSDKService == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.account.impl.DouyinOpenSDKAbility");
                }
                DouyinOpenSDKAbility douyinOpenSDKAbility = (DouyinOpenSDKAbility) ZeusTransformUtils.preCheckCast(douyinOpenSDKService, DouyinOpenSDKAbility.class, "com.byted.broadcast.lite");
                if (response.isSuccess()) {
                    IHostDouyinOpenSDKAuth douyinOpenSDKAuth = TTLiveSDK.hostService().douyinOpenSDKAuth();
                    if (douyinOpenSDKAuth != null) {
                        String str = response.authCode;
                        l.b(str, "response.authCode");
                        douyinOpenSDKAuth.updateAccessCode(str, douyinOpenSDKAbility.b());
                    }
                } else if (response.isCancel()) {
                    douyinOpenSDKAbility.a((IAuthAbility.a) ZeusTransformUtils.preCheckCast((Object) null, IAuthAbility.a.class, "com.byted.broadcast.lite"));
                } else {
                    douyinOpenSDKAbility.a((IAuthAbility.a) ZeusTransformUtils.preCheckCast((Object) null, IAuthAbility.a.class, "com.byted.broadcast.lite"));
                    Toast.makeText((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("抖音授权失败，请重试", CharSequence.class, "com.byted.broadcast.lite"), 0).show();
                }
            }
        }
        finish();
    }

    public void a(Intent intent) {
        Toast.makeText((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("抖音授权错误", CharSequence.class, "com.byted.broadcast.lite"), 0).show();
    }
}
