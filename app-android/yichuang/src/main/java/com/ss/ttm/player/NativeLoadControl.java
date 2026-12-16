package com.ss.ttm.player;

import android.util.AndroidRuntimeException;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeLoadControl extends LoadControl {
    @Override // com.ss.ttm.player.LoadControl
    public int onTrackSelected(int i) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @Override // com.ss.ttm.player.LoadControl
    public int onCodecStackSelected(int i) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @Override // com.ss.ttm.player.LoadControl
    public int onFilterStackSelected(int i) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @Override // com.ss.ttm.player.LoadControl
    public boolean shouldStartPlayback(long j, float f2, boolean z) {
        throw new AndroidRuntimeException("Should not be here");
    }

    private static boolean isNativeLoadControl(LoadControl loadControl) {
        return ZeusTransformUtils.instanceOf(loadControl, NativeLoadControl.class);
    }
}
