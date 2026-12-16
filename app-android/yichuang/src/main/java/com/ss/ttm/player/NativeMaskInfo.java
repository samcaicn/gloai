package com.ss.ttm.player;

import android.util.AndroidRuntimeException;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeMaskInfo extends MaskInfo {
    @Override // com.ss.ttm.player.MaskInfo
    public void onMaskInfoCallback(int i, int i2, String str) {
        throw new AndroidRuntimeException("Should not be here");
    }

    private static boolean isNativeMaskInfo(MaskInfo maskInfo) {
        return ZeusTransformUtils.instanceOf(maskInfo, NativeMaskInfo.class);
    }
}
