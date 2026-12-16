package com.oplus.eap;

import android.app.ApplicationExitInfo;
import android.os.SharedMemory;
import com.oplus.eap.IOplusEapDataCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class OplusEapDataCallback extends IOplusEapDataCallback.Stub {
    @Override // com.oplus.eap.IOplusEapDataCallback
    public void onAppCrashed(SharedMemory data) {
    }

    @Override // com.oplus.eap.IOplusEapDataCallback
    public void onExitInfoRecordAdded(ApplicationExitInfo exitInfo) {
    }
}
