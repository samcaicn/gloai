package com.bytedance.android.livesdk.ad.c;

import android.content.Context;
import android.content.Intent;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MEIZU.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends a {
    @Override // com.bytedance.android.livesdk.ad.c.a, com.bytedance.android.livesdk.ad.c.c
    public boolean a() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.ad.c.a, com.bytedance.android.livesdk.ad.c.c
    public Intent a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra("packageName", context2.getPackageName());
        return intent;
    }
}
