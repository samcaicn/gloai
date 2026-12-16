package android.content;

import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IClipboardManagerExt {
    default boolean adjustBeforeGetPrimaryClip(Context context, String pkg, int userId) throws RemoteException {
        return false;
    }

    default ClipData hookGetPrimaryClip(String pkg, int userId) throws RemoteException {
        return null;
    }

    default void checkBeforeSetPrimaryClip(String pkg, ClipData clipData) {
    }
}
