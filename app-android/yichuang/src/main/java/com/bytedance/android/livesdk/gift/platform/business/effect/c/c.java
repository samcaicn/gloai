package com.bytedance.android.livesdk.gift.platform.business.effect.c;

import android.text.TextUtils;
import com.bytedance.android.live.core.resources.AssetsModel;
import java.util.List;

/* compiled from: GetResourceRequestFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public static com.ss.ugc.live.a.a.c a(AssetsModel assetsModel) {
        return a(assetsModel, 0);
    }

    public static com.ss.ugc.live.a.a.c a(AssetsModel assetsModel, int i) {
        if (!b(assetsModel)) {
            return null;
        }
        com.bytedance.android.live.core.resources.a resourceModel = assetsModel.getResourceModel();
        String[] strArr = new String[resourceModel.a().size()];
        resourceModel.a().toArray(strArr);
        return new com.ss.ugc.live.a.a.c(assetsModel.getId(), strArr, assetsModel.getMD5(), i, true);
    }

    private static boolean b(AssetsModel assetsModel) {
        com.bytedance.android.live.core.resources.a resourceModel;
        List a;
        return (assetsModel == null || TextUtils.isEmpty(assetsModel.getMD5()) || (resourceModel = assetsModel.getResourceModel()) == null || (a = resourceModel.a()) == null || a.isEmpty()) ? false : true;
    }
}
