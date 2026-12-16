package android.os;

import android.internal.hidl.base.V1_0.IBase;
import android.internal.hidl.manager.V1_0.IServiceManager;
import android.internal.hidl.manager.V1_0.IServiceNotification;
import android.internal.hidl.manager.V1_2.IServiceManager;
import android.util.Log;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
final class HwNoService extends IServiceManager.Stub implements IHwBinder, IHwInterface {
    private static final String TAG = "HwNoService";

    public String toString() {
        return "[HwNoService]";
    }

    public IBase get(String fqName, String name) throws RemoteException {
        Log.i(TAG, "get " + fqName + "/" + name + " with no hwservicemanager");
        return null;
    }

    public boolean add(String name, IBase service) throws RemoteException {
        Log.i(TAG, "get " + name + " with no hwservicemanager");
        return false;
    }

    public byte getTransport(String fqName, String name) throws RemoteException {
        Log.i(TAG, "getTransoport " + fqName + "/" + name + " with no hwservicemanager");
        return (byte) 0;
    }

    public ArrayList<String> list() throws RemoteException {
        Log.i(TAG, "list with no hwservicemanager");
        return new ArrayList<>();
    }

    public ArrayList<String> listByInterface(String fqName) throws RemoteException {
        Log.i(TAG, "listByInterface with no hwservicemanager");
        return new ArrayList<>();
    }

    public boolean registerForNotifications(String fqName, String name, IServiceNotification callback) throws RemoteException {
        Log.i(TAG, "registerForNotifications with no hwservicemanager");
        return true;
    }

    public ArrayList<IServiceManager.InstanceDebugInfo> debugDump() throws RemoteException {
        Log.i(TAG, "debugDump with no hwservicemanager");
        return new ArrayList<>();
    }

    public void registerPassthroughClient(String fqName, String name) throws RemoteException {
        Log.i(TAG, "registerPassthroughClient with no hwservicemanager");
    }

    public boolean unregisterForNotifications(String fqName, String name, IServiceNotification callback) throws RemoteException {
        Log.i(TAG, "unregisterForNotifications with no hwservicemanager");
        return true;
    }

    public boolean registerClientCallback(String fqName, String name, IBase server, android.internal.hidl.manager.V1_2.IClientCallback cb) throws RemoteException {
        Log.i(TAG, "registerClientCallback for " + fqName + "/" + name + " with no hwservicemanager");
        return true;
    }

    public boolean unregisterClientCallback(IBase server, android.internal.hidl.manager.V1_2.IClientCallback cb) throws RemoteException {
        Log.i(TAG, "unregisterClientCallback with no hwservicemanager");
        return true;
    }

    public boolean addWithChain(String name, IBase service, ArrayList<String> chain) throws RemoteException {
        Log.i(TAG, "addWithChain with no hwservicemanager");
        return true;
    }

    public ArrayList<String> listManifestByInterface(String fqName) throws RemoteException {
        Log.i(TAG, "listManifestByInterface for " + fqName + " with no hwservicemanager");
        return new ArrayList<>();
    }

    public boolean tryUnregister(String fqName, String name, IBase service) throws RemoteException {
        Log.i(TAG, "tryUnregister for " + fqName + "/" + name + " with no hwservicemanager");
        return true;
    }
}
