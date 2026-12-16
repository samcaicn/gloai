package android.hardware.display;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusosDisplayManager extends OplusBaseDisplayManager implements IOplusosDisplayManager {
    public static final String KEY_GAME_LOCK_SWITCH = "game_lock_switch";
    public static final int MSG_GAME_SPACE = 0;
    private static final String TAG = "OplusosDisplayManager";

    @Override // android.hardware.display.IOplusosDisplayManager
    public boolean setStateChanged(int msgId, Bundle extraData) throws RemoteException {
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        Slog.d(TAG, "setStateChanged +++ msgId=" + msgId + " data=" + extraData);
        try {
            data.writeInterfaceToken(IOplusBaseDisplayManager.DESCRIPTOR);
            data.writeInt(msgId);
            data.writeBundle(extraData);
            this.mRemote.transact(IOplusosDisplayManager.SET_AI_BRIGHT_SCENE_STATE_CHANGED_, data, reply, 0);
            reply.readException();
            boolean success = Boolean.valueOf(reply.readString()).booleanValue();
            data.recycle();
            reply.recycle();
            Slog.d(TAG, "setStateChanged --- msgId=" + msgId + " data=" + extraData + " success=" + success);
            return success;
        } catch (Throwable th) {
            data.recycle();
            reply.recycle();
            throw th;
        }
    }

    public boolean setAutoBrightnessAdj(float value) {
        return OplusDisplayManager.getInstance().setAutoBrightnessAdj(value);
    }

    public void connectWifiDisplay(String address) {
        try {
            OplusDisplayManager.getInstance().connectWifiDisplay(address);
        } catch (RemoteException e) {
            Slog.d(TAG, "connectWifiDisplay error " + e.getMessage());
        }
    }

    public void startWifiDisplayScan() {
        try {
            OplusDisplayManager.getInstance().startWifiDisplayScan();
        } catch (RemoteException e) {
            Slog.d(TAG, "startWifiDisplayScan error " + e.getMessage());
        }
    }

    public void stopWifiDisplayScan() {
        try {
            OplusDisplayManager.getInstance().stopWifiDisplayScan();
        } catch (RemoteException e) {
            Slog.d(TAG, "stopWifiDisplayScan error " + e.getMessage());
        }
    }

    public void setTemporaryAutoBrightnessAdjustment(float adjustment) {
        try {
            OplusDisplayManager.getInstance().setTemporaryAutoBrightnessAdjustment(adjustment);
        } catch (RemoteException e) {
            Slog.d(TAG, "setTemporaryAutoBrightnessAdjustment error " + e.getMessage());
        }
    }

    public void setTemporaryBrightness(int displayId, float brightness) {
        try {
            OplusDisplayManager.getInstance().setTemporaryBrightness(displayId, brightness);
        } catch (RemoteException e) {
            Slog.d(TAG, "setTemporaryBrightness error " + e.getMessage());
        }
    }

    public void setDisplayPowerMode(int mode) {
        try {
            OplusDisplayManager.getInstance().setDisplayPowerMode(mode);
        } catch (RemoteException e) {
            Slog.d(TAG, "setTemporaryBrightness error " + e.getMessage());
        }
    }

    public void setGameColorSpaceData(String pkgName, int status, int mode, String data) {
        OplusDisplayManager.getInstance().setGameColorSpaceData(pkgName, status, mode, data);
    }

    public boolean isGameColorSpaceBlackList(String pkgName) {
        return OplusDisplayManager.getInstance().isGameColorSpaceBlackList(pkgName);
    }

    public boolean isGameSceneBeautifyWhiteList(String pkgName) {
        return OplusDisplayManager.getInstance().isGameSceneBeautifyWhiteList(pkgName);
    }
}
