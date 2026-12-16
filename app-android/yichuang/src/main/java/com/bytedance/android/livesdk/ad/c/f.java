package com.bytedance.android.livesdk.ad.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OPPO.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends a {
    @Override // com.bytedance.android.livesdk.ad.c.a, com.bytedance.android.livesdk.ad.c.c
    public boolean a() {
        if (Build.VERSION.SDK_INT == 23) {
            return true;
        }
        return super.a();
    }

    @Override // com.bytedance.android.livesdk.ad.c.a, com.bytedance.android.livesdk.ad.c.c
    public Intent a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.PermissionManagerActivity"));
        intent.putExtra("pkg_name", context2.getPackageName());
        intent.putExtra("app_name", b(context2));
        intent.putExtra("class_name", f.class.getSimpleName());
        return intent;
    }

    private String b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ApplicationInfo applicationInfo = context2.getApplicationInfo();
        int i = applicationInfo.labelRes;
        if (i != 0) {
            return context2.getString(i);
        }
        if (applicationInfo.nonLocalizedLabel != null) {
            return applicationInfo.nonLocalizedLabel.toString();
        }
        return String.valueOf(context2.getPackageManager().getApplicationLabel(applicationInfo));
    }
}
