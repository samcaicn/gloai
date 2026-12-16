package android.security;

import android.os.RemoteException;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
interface CheckedRemoteRequest<R> {
    R execute() throws RemoteException;
}
