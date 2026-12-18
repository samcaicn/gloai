package com.bytedance.android.live.core.utils.b_.a_;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OPPO.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e implements com.bytedance.android.live.core.utils.b_.c {
    @Override // com.bytedance.android.live.core.utils.b_.c
    public boolean a(Context context) {
        try {
            return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
