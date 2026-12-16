package android.bluetooth;

import android.bluetooth.BluetoothProfile;
import android.content.AttributionSource;
import android.content.Context;
import android.os.SystemProperties;
import android.util.Log;
import com.soc.bt.BluetoothLeCallControl;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class BluetoothAdapterSocExtImpl implements IBluetoothAdapterSocExt {
    private static final boolean DBG;
    public static final String TAG = "BluetoothAdapterSocExtImpl";
    private static BluetoothAdapterSocExtImpl sAdapter;

    static {
        DBG = !SystemProperties.getBoolean("ro.build.release_type", false) || SystemProperties.getBoolean("persist.sys.assert.panic", false);
        sAdapter = null;
    }

    public static synchronized BluetoothAdapterSocExtImpl getInstance(Object obj) {
        BluetoothAdapterSocExtImpl bluetoothAdapterSocExtImpl;
        synchronized (BluetoothAdapterSocExtImpl.class) {
            bluetoothAdapterSocExtImpl = getInstance();
        }
        return bluetoothAdapterSocExtImpl;
    }

    public static synchronized BluetoothAdapterSocExtImpl getInstance() {
        BluetoothAdapterSocExtImpl bluetoothAdapterSocExtImpl;
        synchronized (BluetoothAdapterSocExtImpl.class) {
            if (sAdapter == null) {
                sAdapter = new BluetoothAdapterSocExtImpl();
            }
            bluetoothAdapterSocExtImpl = sAdapter;
        }
        return bluetoothAdapterSocExtImpl;
    }

    public void closeProfileProxy(int profile, BluetoothProfile proxy) {
        switch (profile) {
            case 27:
                BluetoothLeCallControl tbs = (BluetoothLeCallControl) proxy;
                tbs.close();
                return;
            default:
                return;
        }
    }

    public boolean getProfileProxy(Context context, BluetoothProfile.ServiceListener listener, int profile) {
        if (context == null || listener == null || profile != 27) {
            return false;
        }
        return true;
    }

    public boolean isBroadcastActive(IBluetooth service, ReentrantReadWriteLock serviceLock, AttributionSource attributionSource) {
        Log.w(TAG, "mtk not support api isBroadcastActive");
        return false;
    }
}
