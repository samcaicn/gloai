package com.oplus.wrapper.net;

import android.content.Context;
import android.net.INetworkManagementEventObserver;
import android.net.InterfaceConfiguration;
import android.net.LinkAddress;
import android.os.INetworkManagementService;
import android.util.Log;
import com.android.server.net.BaseNetworkObserver;
import com.oplus.wrapper.os.ServiceManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkManagementWrapper {
    private static final String TAG = "NMWrapper";
    private static NetworkManagementWrapper sInstance;
    private Context mContext;
    private INetworkManagementEventObserver mEventObserver;
    private INetworkManagementService mNetworkMngService = null;

    private NetworkManagementWrapper(Context context) {
        this.mContext = context;
        Log.i(TAG, "NMWrapper init");
        updateService();
    }

    public static NetworkManagementWrapper getInstance(Context context) {
        NetworkManagementWrapper networkManagementWrapper;
        synchronized (NetworkManagementWrapper.class) {
            if (sInstance == null) {
                sInstance = new NetworkManagementWrapper(context);
            }
            networkManagementWrapper = sInstance;
        }
        return networkManagementWrapper;
    }

    private void updateService() {
        this.mNetworkMngService = INetworkManagementService.Stub.asInterface(ServiceManager.getService("network_management"));
    }

    public void registerObserver(final BaseNetworkObserverWrapper wrapper) {
        try {
            if (this.mNetworkMngService != null) {
                this.mEventObserver = new BaseNetworkObserver() { // from class: com.oplus.wrapper.net.NetworkManagementWrapper.1
                    public void limitReached(String limitName, String iface) {
                        if (wrapper != null) {
                            wrapper.limitReached(limitName, iface);
                        }
                    }
                };
                this.mNetworkMngService.registerObserver(this.mEventObserver);
            }
        } catch (Exception e) {
            Log.e(TAG, "registerObserver failed");
        }
    }

    public void unregisterObserver(BaseNetworkObserverWrapper wrapper) {
        try {
            if (this.mNetworkMngService != null && this.mEventObserver != null) {
                this.mNetworkMngService.unregisterObserver(this.mEventObserver);
            }
        } catch (Exception e) {
            Log.e(TAG, "unregisterObserver failed");
        }
        this.mEventObserver = null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface BaseNetworkObserverWrapper {
        default void limitReached(String limitName, String iface) {
        }
    }

    public boolean setInterfaceAddressUp(String iface, LinkAddress address, boolean up) {
        try {
            Log.d(TAG, "setInterfaceAddressUp " + iface + "," + up);
            InterfaceConfiguration interfaceConfiguration = new InterfaceConfiguration();
            interfaceConfiguration.setInterfaceUp();
            interfaceConfiguration.setLinkAddress(address);
            this.mNetworkMngService.setInterfaceConfig(iface, interfaceConfiguration);
            return true;
        } catch (Exception e) {
            updateService();
            Log.e(TAG, "setInterfaceAddressUp failed");
            return false;
        }
    }

    public boolean setInterfaceDown(String iface) {
        try {
            Log.d(TAG, "setInterfaceDown " + iface);
            this.mNetworkMngService.setInterfaceDown(iface);
            this.mNetworkMngService.clearInterfaceAddresses(iface);
            return true;
        } catch (Exception e) {
            updateService();
            Log.e(TAG, "setInterfaceDown failed!");
            return false;
        }
    }
}
