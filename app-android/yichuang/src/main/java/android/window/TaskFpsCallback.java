package android.window;

import android.annotation.SystemApi;
import android.os.RemoteException;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class TaskFpsCallback {
    public abstract void onFpsReported(float f);

    private static void dispatchOnFpsReported(ITaskFpsCallback listener, float fps) {
        try {
            listener.onFpsReported(fps);
        } catch (RemoteException e) {
        }
    }
}
