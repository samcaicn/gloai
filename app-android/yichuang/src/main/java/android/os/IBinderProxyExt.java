package android.os;

import java.util.function.IntBinaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IBinderProxyExt {
    default int overrideFlags(int code, int flags) {
        return flags;
    }

    default void setFlagOverrideFunction(IntBinaryOperator flagMapping) {
    }

    default boolean transact(IBinder iBinder, int code, Parcel data, Parcel reply, int flags) {
        return false;
    }

    default void onBinderCall(int flags, Throwable tr) {
    }

    default boolean isPerfMonitorEnable() {
        return false;
    }

    default void transactEnd(int code, int flags) {
    }

    default void traceBegin(int code, int flags) throws RemoteException {
    }

    default void traceEnd(int flags) {
    }
}
