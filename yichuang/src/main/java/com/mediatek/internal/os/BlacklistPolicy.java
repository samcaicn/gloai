package com.mediatek.internal.os;

import com.mediatek.internal.os.DispatchPolicyImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class BlacklistPolicy extends DispatchPolicyImpl implements AppDispatchPolicy {
    @Override // com.mediatek.internal.os.AppDispatchPolicy
    public boolean checkPackageName(String packageName) {
        return !DispatchPolicyImpl.PackageList.find(packageName);
    }
}
