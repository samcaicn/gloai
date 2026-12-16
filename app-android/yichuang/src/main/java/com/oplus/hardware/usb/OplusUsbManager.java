package com.oplus.hardware.usb;

import android.hardware.usb.UsbDevice;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Singleton;
import android.util.Slog;
import com.oplus.hardware.usb.IOplusUsbManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusUsbManager {
    private static final Singleton<IOplusUsbManager> INSTANCE = new Singleton<IOplusUsbManager>() { // from class: com.oplus.hardware.usb.OplusUsbManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusUsbManager m907create() {
            try {
                IBinder binder = ServiceManager.getService("usb").getExtension();
                return IOplusUsbManager.Stub.asInterface(binder);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    };
    private static final String TAG = "OplusUsbManager";
    public static final int USB_MODE_DEVICE = 0;
    public static final int USB_MODE_HOST = 1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static final class InstanceHolder {
        private static final OplusUsbManager INSTANCE = new OplusUsbManager();

        private InstanceHolder() {
        }
    }

    private OplusUsbManager() {
    }

    private static IOplusUsbManager getService() {
        return (IOplusUsbManager) INSTANCE.get();
    }

    public static OplusUsbManager getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public void setCurrentFunctions(long functions) {
        if (getService() != null) {
            try {
                getService().setCurrentFunctions(functions);
                return;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "setCurrentFunctions failed because service has not been created");
    }

    public void grantPermission(UsbDevice device, String packageName) {
        if (getService() != null) {
            try {
                getService().grantPermission(device, packageName);
                return;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "grantPermission failed because service has not been created");
    }

    public String getUsbCurrentEyeDiagram(int model) {
        if (getService() != null) {
            try {
                return getService().getUsbCurrentEyeDiagram(model);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "getUsbCurrentEyeDiagram failed because service has not been created");
        return null;
    }

    public int setUsbEyeDiagram(int model, String eyeDiagram, boolean isDefaultEyeDiagram) {
        if (getService() != null) {
            try {
                return getService().setUsbEyeDiagram(model, eyeDiagram, isDefaultEyeDiagram);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "setUsbEyeDiagram failed because service has not been created");
        return -1;
    }
}
