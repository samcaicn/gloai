package android.debug;

import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class IDebugLogManager {
    public static String TAG_BASE = "alwayson.";

    public abstract void setLogDump() throws RemoteException;

    public abstract void setLogLevel(int i) throws RemoteException;

    public abstract void setLogOff() throws RemoteException;

    public abstract void setLogOn(long j, String str) throws RemoteException;
}
