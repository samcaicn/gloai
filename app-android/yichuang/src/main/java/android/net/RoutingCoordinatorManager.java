package android.net;

import android.content.Context;
import android.net.connectivity.android.net.IRoutingCoordinator;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class RoutingCoordinatorManager {
    final Context mContext;
    final IRoutingCoordinator mService;

    public RoutingCoordinatorManager(Context context, IRoutingCoordinator service) {
        this.mContext = context;
        this.mService = service;
    }

    public void addRoute(int netId, RouteInfo route) {
        try {
            this.mService.addRoute(netId, route);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void removeRoute(int netId, RouteInfo route) {
        try {
            this.mService.removeRoute(netId, route);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void updateRoute(int netId, RouteInfo route) {
        try {
            this.mService.updateRoute(netId, route);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void addInterfaceToNetwork(int netId, String iface) {
        try {
            this.mService.addInterfaceToNetwork(netId, iface);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void removeInterfaceFromNetwork(int netId, String iface) {
        try {
            this.mService.removeInterfaceFromNetwork(netId, iface);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void addInterfaceForward(String fromIface, String toIface) {
        try {
            this.mService.addInterfaceForward(fromIface, toIface);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void removeInterfaceForward(String fromIface, String toIface) {
        try {
            this.mService.removeInterfaceForward(fromIface, toIface);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
