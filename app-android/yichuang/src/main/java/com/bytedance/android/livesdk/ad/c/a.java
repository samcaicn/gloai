package com.bytedance.android.livesdk.ad.c;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DefaultManufacturer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements c {
    @Override // com.bytedance.android.livesdk.ad.c.c
    public boolean a() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ad.c.c
    public boolean b() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.ad.c.c
    public Intent a(Context context) {
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getPackageName()));
    }
}
