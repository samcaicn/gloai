package com.bytedance.android.livesdk.ad.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: XIAOMI.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends a {
    @Override // com.bytedance.android.livesdk.ad.c.a, com.bytedance.android.livesdk.ad.c.c
    public boolean a() {
        return super.a();
    }

    @Override // com.bytedance.android.livesdk.ad.c.a, com.bytedance.android.livesdk.ad.c.c
    public Intent a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity"));
        intent.putExtra("extra_pkgname", context2.getPackageName());
        return intent;
    }
}
