package android.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IBinderExt {
    default int onTransactStart(int code, int flags) {
        return 0;
    }

    default int onTransactStart(int code, int flags, boolean isRpc) {
        return onTransactStart(code, flags);
    }

    default void onTransactEnded(int cookie, int flags, int parcelRequestSize, int parcelReplySize) {
    }

    default void onTransactThrewException(int cookie, Exception e) {
    }
}
