package android.app;

import android.app.IApplicationThread;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class OplusBaseApplicationThread extends IApplicationThread.Stub {
    private static final String TAG = "OplusBaseApplicationThr";
    private OplusApplicationThreadHelper oplusAppThreadHelper = new OplusApplicationThreadHelper(this);

    public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
        if (this.oplusAppThreadHelper != null && this.oplusAppThreadHelper.onTransact(code, data, reply, flags)) {
            return true;
        }
        return super.onTransact(code, data, reply, flags);
    }
}
