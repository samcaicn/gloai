package android.app.admin;

import com.android.internal.os.IResultReceiver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface DevicePolicySafetyChecker {
    int getUnsafeOperationReason(int i);

    boolean isSafeOperation(int i);

    void onFactoryReset(IResultReceiver iResultReceiver);

    default UnsafeStateException newUnsafeStateException(int operation, int reason) {
        return new UnsafeStateException(operation, reason);
    }
}
