package android.os;

import android.content.Context;
import android.util.Log;
import com.oplus.os.ILinearmotorVibratorService;
import com.oplus.os.LinearmotorVibrator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SystemVibratorExtImpl implements ISystemVibratorExt {
    private static final String TAG = "SystemVibratorExtImpl";
    private ILinearmotorVibratorService mLMService;
    private Vibrator mSystemVibrator;

    public SystemVibratorExtImpl(Object base) {
        this.mSystemVibrator = (Vibrator) base;
    }

    public void init(Context context) {
        this.mLMService = ILinearmotorVibratorService.Stub.asInterface(ServiceManager.getService(LinearmotorVibrator.LINEARMOTORVIBRATOR_SERVICE));
    }

    public int getVibratorStatus() {
        if (this.mLMService == null) {
            Log.w(TAG, "Failed to getVibratorStatus; no vibrator service.");
            return -1;
        }
        try {
            return this.mLMService.getVibratorStatus();
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to getVibratorStatus.", e);
            return -1;
        }
    }

    public void setVibratorStrength(int strength) {
        if (this.mLMService == null) {
            Log.w(TAG, "Failed to setVibratorStrength; no vibrator service.");
            return;
        }
        try {
            this.mLMService.setVibratorStrength(strength);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to setVibratorStrength.", e);
        }
    }

    public int getVibratorTouchStyle() {
        if (this.mLMService == null) {
            Log.w(TAG, "Failed to getVibratorTouchStyle; no vibrator service.");
            return -1;
        }
        try {
            return this.mLMService.getVibratorTouchStyle();
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to getVibratorTouchStyle.", e);
            return -1;
        }
    }

    public void setVibratorTouchStyle(int style) {
        if (this.mLMService == null) {
            Log.w(TAG, "Failed to setVibratorTouchStyle; no vibrator service.");
            return;
        }
        try {
            this.mLMService.setVibratorTouchStyle(style);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to setVibratorTouchStyle.", e);
        }
    }
}
