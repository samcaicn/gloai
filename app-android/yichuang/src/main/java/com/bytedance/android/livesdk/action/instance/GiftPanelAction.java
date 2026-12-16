package com.bytedance.android.livesdk.action.instance;

import android.os.Bundle;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

@ActionMethod("webcast_inroom_giftpanel")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftPanelAction extends BaseActionMethod<Void> {
    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void onTerminate() {
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void invoke(Map map) throws Exception {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        int i = 1;
        long j = -1;
        if (map2 != null) {
            try {
                Object obj = map2.get("tab");
                if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
                    i = ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite")).intValue();
                } else if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                    i = Integer.parseInt((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
                }
                Object obj2 = map2.get("gift_id");
                if (ZeusTransformUtils.instanceOf(obj2, String.class)) {
                    j = Long.parseLong((String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
                } else if (ZeusTransformUtils.instanceOf(obj2, Integer.class) || ZeusTransformUtils.instanceOf(obj2, Long.class)) {
                    j = ((Long) ZeusTransformUtils.preCheckCast(obj2, Long.class, "com.byted.broadcast.lite")).longValue();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        int i2 = i;
        long j2 = j;
        if (e.a(IGiftCoreService.class) != null) {
            if (j2 > 0) {
                ((IGiftCoreService) ZeusTransformUtils.preCheckCast(e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog(i2, j2, false, "", (Bundle) null);
            } else {
                ((IGiftCoreService) ZeusTransformUtils.preCheckCast(e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog(i2);
            }
        }
        finishWithResult(null);
    }
}
