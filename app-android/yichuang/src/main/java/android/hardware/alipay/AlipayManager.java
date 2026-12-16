package android.hardware.alipay;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AlipayManager {
    public static final String ALIPAY_SERVICE = "alipay";
    public static final int AUTH_TYPE_FACE = 4;
    public static final int AUTH_TYPE_FINGERPRINT = 1;
    public static final int AUTH_TYPE_IRIS = 2;
    public static final int AUTH_TYPE_NOT_SUPPORT = 0;
    public static final int AUTH_TYPE_OPTICAL_FINGERPRINT = 17;
    public static final int OPLUS_DEFAULT_FINGERPRINT_ICON_DIAMETER = 190;
    public static final int OPLUS_DEFAULT_FINGERPRINT_ICON_LOCATION_X = 445;
    public static final int OPLUS_DEFAULT_FINGERPRINT_ICON_LOCATION_Y = 1967;
    public static final String OPLUS_DEFAULT_MODEL = "OPLUS-Default";
    private static final String TAG = "AlipayManager";
    private Context mContext;
    private IAlipayService mService;
    private IBinder mToken = new Binder();

    public AlipayManager(Context context, IAlipayService service) {
        this.mContext = context;
        this.mService = service;
        if (this.mService == null) {
            Slog.v(TAG, "AlipayService was null");
        }
    }

    public byte[] alipayInvokeCommand(byte[] inbuf) {
        if (this.mService != null) {
            try {
                byte[] outbuf = this.mService.alipayInvokeCommand(inbuf);
                return outbuf;
            } catch (RemoteException e) {
                Log.v(TAG, "Remote exception in alipayInvokeCommand(): ", e);
                return null;
            }
        }
        Log.w(TAG, "alipayInvokeCommand(): Service not connected!");
        return null;
    }

    public int cancel(String reqId) {
        if (this.mService != null) {
            try {
                int result = this.mService.cancel(reqId);
                return result;
            } catch (RemoteException e) {
                Log.v(TAG, "Remote exception in cancel(): ", e);
                return -1;
            }
        }
        Log.w(TAG, "cancel(): Service not connected!");
        return -1;
    }

    public int getSupportBIOTypes() {
        if (this.mService != null) {
            try {
                int type = this.mService.getSupportBIOTypes();
                return type;
            } catch (RemoteException e) {
                Log.v(TAG, "Remote exception in getSupportBIOTypes(): ", e);
                return 0;
            }
        }
        Log.w(TAG, "Service not connected!");
        return 0;
    }

    public int getSupportIFAAVersion() {
        if (this.mService != null) {
            try {
                int type = this.mService.getSupportIFAAVersion();
                return type;
            } catch (RemoteException e) {
                Log.v(TAG, "Remote exception in getSupportIFAAVersion(): ", e);
                return 0;
            }
        }
        Log.w(TAG, "Service not connected!");
        return 0;
    }

    public String getDeviceModel() {
        if (this.mService != null) {
            try {
                String model = this.mService.getDeviceModel();
                return model;
            } catch (RemoteException e) {
                Log.v(TAG, "Remote exception in getDeviceModel(): ", e);
                return "OPLUS-Default";
            }
        }
        Log.w(TAG, "Service not connected!");
        return "OPLUS-Default";
    }

    public int getFingerprintIconDiameter() {
        if (this.mService != null) {
            try {
                int iconDiameter = this.mService.getFingerprintIconDiameter();
                return iconDiameter;
            } catch (RemoteException e) {
                Log.v(TAG, "Remote exception in getFingerprintIconDiameter(): ", e);
                return 190;
            }
        }
        Log.w(TAG, "Service not connected!");
        return 190;
    }

    public int getFingerprintIconExternalCircleXY(String coordinate) {
        int coord;
        if ("X".equals(coordinate)) {
            coord = OPLUS_DEFAULT_FINGERPRINT_ICON_LOCATION_X;
        } else {
            coord = OPLUS_DEFAULT_FINGERPRINT_ICON_LOCATION_Y;
        }
        if (this.mService != null) {
            try {
                int coord2 = this.mService.getFingerprintIconExternalCircleXY(coordinate);
                return coord2;
            } catch (RemoteException e) {
                Log.v(TAG, "Remote exception in getFingerprintIconExternalCircleXY(): ", e);
                return coord;
            }
        }
        Log.w(TAG, "Service not connected!");
        return coord;
    }
}
