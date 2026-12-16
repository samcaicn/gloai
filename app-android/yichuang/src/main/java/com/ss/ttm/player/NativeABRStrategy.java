package com.ss.ttm.player;

import android.util.AndroidRuntimeException;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeABRStrategy extends ABRStrategy {
    public NativeABRStrategy(long j) {
        setWeakNativeObj(j);
    }

    @Override // com.ss.ttm.player.ABRStrategy
    public int probeBitrate(int i) {
        throw new AndroidRuntimeException("Should not be here");
    }

    public static boolean isNativeABRStrategy(ABRStrategy aBRStrategy) {
        return ZeusTransformUtils.instanceOf(aBRStrategy, NativeABRStrategy.class);
    }
}
