package com.bytedance.android.live.core.utils.b_.a_;

import android.content.Context;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VIVO.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g implements com.bytedance.android.live.core.utils.b_.c {
    @Override // com.bytedance.android.live.core.utils.b_.c
    public boolean a(Context context) {
        try {
            return ((Boolean) ZeusTransformUtils.preCheckCast(Reflect.on("android.util.FtFeature").call("isFeatureSupport", new Class[]{Integer.class}, new Object[]{32}).get(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (ReflectException unused) {
            return false;
        }
    }
}
