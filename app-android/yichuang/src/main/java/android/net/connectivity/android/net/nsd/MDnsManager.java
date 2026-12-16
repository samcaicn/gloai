package android.net.connectivity.android.net.nsd;

import android.net.connectivity.android.net.mdns.aidl.DiscoveryInfo;
import android.net.connectivity.android.net.mdns.aidl.GetAddressInfo;
import android.net.connectivity.android.net.mdns.aidl.IMDns;
import android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener;
import android.net.connectivity.android.net.mdns.aidl.RegistrationInfo;
import android.net.connectivity.android.net.mdns.aidl.ResolutionInfo;
import android.os.RemoteException;
import android.os.ServiceSpecificException;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class MDnsManager {
    public static final String MDNS_SERVICE = "mdns";
    private static final int NETID_UNSET = 0;
    private static final int NO_RESULT = -1;
    private static final String TAG = MDnsManager.class.getSimpleName();
    private final IMDns mMdns;

    public MDnsManager(IMDns mdns) {
        this.mMdns = mdns;
    }

    public void startDaemon() {
        try {
            this.mMdns.startDaemon();
        } catch (RemoteException | ServiceSpecificException | UnsupportedOperationException e) {
            Log.e(TAG, "Start mdns failed.", e);
        }
    }

    public void stopDaemon() {
        try {
            this.mMdns.stopDaemon();
        } catch (RemoteException | ServiceSpecificException | UnsupportedOperationException e) {
            Log.e(TAG, "Stop mdns failed.", e);
        }
    }

    public boolean registerService(int id, String serviceName, String registrationType, int port, byte[] txtRecord, int interfaceIdx) {
        RegistrationInfo info = new RegistrationInfo(id, -1, serviceName, registrationType, port, txtRecord, interfaceIdx);
        try {
            this.mMdns.registerService(info);
            return true;
        } catch (RemoteException | ServiceSpecificException | UnsupportedOperationException e) {
            Log.e(TAG, "Register service failed.", e);
            return false;
        }
    }

    public boolean discover(int id, String registrationType, int interfaceIdx) {
        DiscoveryInfo info = new DiscoveryInfo(id, -1, "", registrationType, "", interfaceIdx, 0);
        try {
            this.mMdns.discover(info);
            return true;
        } catch (RemoteException | ServiceSpecificException | UnsupportedOperationException e) {
            Log.e(TAG, "Discover service failed.", e);
            return false;
        }
    }

    public boolean resolve(int id, String serviceName, String registrationType, String domain, int interfaceIdx) {
        ResolutionInfo info = new ResolutionInfo(id, -1, serviceName, registrationType, domain, "", "", 0, new byte[0], interfaceIdx);
        try {
            this.mMdns.resolve(info);
            return true;
        } catch (RemoteException | ServiceSpecificException | UnsupportedOperationException e) {
            Log.e(TAG, "Resolve service failed.", e);
            return false;
        }
    }

    public boolean getServiceAddress(int id, String hostname, int interfaceIdx) {
        GetAddressInfo info = new GetAddressInfo(id, -1, hostname, "", interfaceIdx, 0);
        try {
            this.mMdns.getServiceAddress(info);
            return true;
        } catch (RemoteException | ServiceSpecificException | UnsupportedOperationException e) {
            Log.e(TAG, "Get service address failed.", e);
            return false;
        }
    }

    public boolean stopOperation(int id) {
        try {
            this.mMdns.stopOperation(id);
            return true;
        } catch (RemoteException | ServiceSpecificException | UnsupportedOperationException e) {
            Log.e(TAG, "Stop operation failed.", e);
            return false;
        }
    }

    public void registerEventListener(IMDnsEventListener listener) {
        try {
            this.mMdns.registerEventListener(listener);
        } catch (RemoteException | ServiceSpecificException | UnsupportedOperationException e) {
            Log.e(TAG, "Register listener failed.", e);
        }
    }

    public void unregisterEventListener(IMDnsEventListener listener) {
        try {
            this.mMdns.unregisterEventListener(listener);
        } catch (RemoteException | ServiceSpecificException | UnsupportedOperationException e) {
            Log.e(TAG, "Unregister listener failed.", e);
        }
    }
}
