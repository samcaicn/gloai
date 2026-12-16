package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.android.net.ITestNetworkManager;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class TestNetworkManager {
    private static final boolean BRING_UP = true;
    private static final boolean CARRIER_UP = true;
    public static final String CLAT_INTERFACE_PREFIX = "v4-";
    private static final boolean TAP = false;
    public static final String TEST_TAP_PREFIX = "testtap";
    public static final String TEST_TUN_PREFIX = "testtun";
    private static final boolean TUN = true;
    private static final boolean USE_IPV6_PROV_DELAY = false;
    private final ITestNetworkManager mService;
    private static final String TAG = TestNetworkManager.class.getSimpleName();
    private static final LinkAddress[] NO_ADDRS = new LinkAddress[0];

    public TestNetworkManager(ITestNetworkManager service) {
        this.mService = (ITestNetworkManager) Objects.requireNonNull(service, "missing ITestNetworkManager");
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void teardownTestNetwork(Network network) {
        try {
            this.mService.teardownTestNetwork(network.netId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private void setupTestNetwork(String iface, LinkProperties lp, boolean isMetered, int[] administratorUids, IBinder binder) {
        try {
            this.mService.setupTestNetwork(iface, lp, isMetered, administratorUids, binder);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setupTestNetwork(LinkProperties lp, boolean isMetered, IBinder binder) {
        Objects.requireNonNull(lp, "Invalid LinkProperties");
        setupTestNetwork(lp.getInterfaceName(), lp, isMetered, new int[0], binder);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setupTestNetwork(String iface, IBinder binder) {
        setupTestNetwork(iface, null, true, new int[0], binder);
    }

    public void setupTestNetwork(String iface, int[] administratorUids, IBinder binder) {
        setupTestNetwork(iface, null, true, administratorUids, binder);
    }

    @Deprecated
    public TestNetworkInterface createTunInterface(LinkAddress[] linkAddrs) {
        return createTunInterface(Arrays.asList(linkAddrs));
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public TestNetworkInterface createTunInterface(Collection<LinkAddress> linkAddrs) {
        try {
            LinkAddress[] arr = new LinkAddress[linkAddrs.size()];
            return this.mService.createInterface(true, true, true, false, (LinkAddress[]) linkAddrs.toArray(arr), null);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public TestNetworkInterface createTapInterface() {
        try {
            return this.mService.createInterface(false, true, true, false, NO_ADDRS, null);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TestNetworkInterface createTapInterface(LinkAddress[] linkAddrs) {
        try {
            return this.mService.createInterface(false, true, true, false, linkAddrs, null);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TestNetworkInterface createTapInterface(boolean bringUp) {
        try {
            return this.mService.createInterface(false, true, bringUp, false, NO_ADDRS, null);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TestNetworkInterface createTapInterface(boolean bringUp, String iface) {
        try {
            return this.mService.createInterface(false, true, bringUp, false, NO_ADDRS, iface);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TestNetworkInterface createTapInterface(boolean carrierUp, boolean bringUp) {
        try {
            return this.mService.createInterface(false, carrierUp, bringUp, false, NO_ADDRS, null);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TestNetworkInterface createTapInterface(boolean carrierUp, boolean bringUp, boolean disableIpv6ProvisioningDelay) {
        try {
            return this.mService.createInterface(false, carrierUp, bringUp, disableIpv6ProvisioningDelay, NO_ADDRS, null);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public TestNetworkInterface createTapInterface(boolean disableIpv6ProvisioningDelay, LinkAddress[] linkAddrs) {
        try {
            return this.mService.createInterface(false, true, true, disableIpv6ProvisioningDelay, linkAddrs, null);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setCarrierEnabled(TestNetworkInterface iface, boolean enabled) {
        try {
            this.mService.setCarrierEnabled(iface, enabled);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
