package com.bytedance.android.dy.saas.auth.handler;

import android.app.Activity;
import android.os.Bundle;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultDouyinAuthorizeActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0016J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014¨\u0006\n"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/handler/DefaultDouyinAuthorizeActivity;", "Landroid/app/Activity;", "()V", "getApiEventHandler", "Lcom/bytedance/sdk/open/aweme/common/handler/IApiEventHandler;", "activity", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class DefaultDouyinAuthorizeActivity extends GeneratePluginActivity {
    public String getPluginPkgName() {
        return "com.byted.broadcast.lite";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        try {
            super/*android.app.Activity*/.onCreate(savedInstanceState);
            com.bytedance.sdk.open.douyin.a.a((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite")).a(getIntent(), a((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite")));
        } catch (Exception unused) {
        }
    }

    public com.bytedance.sdk.open.aweme.a.a.a a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        return (com.bytedance.sdk.open.aweme.a.a.a) ZeusTransformUtils.preCheckCast(new DefaultAuthApiEventHandler(activity2), com.bytedance.sdk.open.aweme.a.a.a.class, "com.byted.broadcast.lite");
    }
}
