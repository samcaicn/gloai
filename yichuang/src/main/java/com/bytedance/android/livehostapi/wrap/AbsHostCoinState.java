package com.bytedance.android.livehostapi.wrap;

import android.content.Context;
import com.bytedance.android.livehostapi.platform.IHostCoinState;
import com.bytedance.android.livehostapi.platform.depend.Callback;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AbsHostCoinState implements IHostCoinState {
    @Override // com.bytedance.android.livehostapi.platform.IHostCoinState
    public boolean isEnableBindAccountAwardTask() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostCoinState
    public void getCoinState(Context context, Callback<Boolean> callback) {
        ((Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite")).call(false);
    }
}
