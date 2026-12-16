package com.bytedance.android.livesdk.ad.a;

import android.content.Context;
import androidx.core.content.PermissionChecker;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DefaultChecker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c implements d {
    @Override // com.bytedance.android.livesdk.ad.a.d
    public boolean a(Context context, String str) {
        return PermissionChecker.checkSelfPermission((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str) == 0;
    }
}
