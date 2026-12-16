package android.nwpower;

import android.nwpower.IOAppNetControl;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Slog;
import com.oplus.content.OplusFeatureConfigManager;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OAppNetControlManager implements IOAppNetControlManager {
    private static final String OAPPNETCONTROL_SERVICE = "oappnetcontrol";
    private static OAppNetControlManager sInstance;
    private final IOAppNetControl mService = IOAppNetControl.Stub.asInterface(ServiceManager.getService(OAPPNETCONTROL_SERVICE));
    private static final boolean BG_APP_NET_CONTROL_SWITCH_ENABLE = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.radio.nwpower_bg_app_net_control_switch_enable");
    private static final boolean PROC_NET_CONTROL_SWITCH_ENABLE = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.radio.nwpower_proc_net_control_switch_enable");

    public static OAppNetControlManager getInstance() {
        OAppNetControlManager oAppNetControlManager;
        synchronized (OAppNetControlManager.class) {
            if (sInstance == null) {
                sInstance = new OAppNetControlManager();
            }
            oAppNetControlManager = sInstance;
        }
        return oAppNetControlManager;
    }

    protected OAppNetControlManager() {
        Slog.d("OAppNetControlManager", "Service init ok!");
    }

    @Override // android.nwpower.IOAppNetControlManager
    public boolean getStaticOAppNetControlEnable() {
        return BG_APP_NET_CONTROL_SWITCH_ENABLE || PROC_NET_CONTROL_SWITCH_ENABLE;
    }

    @Override // android.nwpower.IOAppNetControlManager
    public void setFirewall(int uid, boolean allow) {
        if (this.mService == null) {
            return;
        }
        try {
            this.mService.setFirewall(uid, allow);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Override // android.nwpower.IOAppNetControlManager
    public void setFirewallWithArgs(int uid, boolean allow, int netrestore, int scenes) {
        if (this.mService == null) {
            return;
        }
        try {
            this.mService.setFirewallWithArgs(uid, allow, netrestore, scenes);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Override // android.nwpower.IOAppNetControlManager
    public void destroySocket(int uid) {
        if (this.mService == null) {
            return;
        }
        try {
            this.mService.destroySocket(uid);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Override // android.nwpower.IOAppNetControlManager
    public void legacyDestroySocket() {
        if (this.mService == null) {
            return;
        }
        try {
            this.mService.legacyDestroySocket();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Override // android.nwpower.IOAppNetControlManager
    public int networkDisableWhiteList(List<String> appConfigUids, int enable) {
        if (this.mService == null || appConfigUids == null || appConfigUids.size() == 0) {
            return 1;
        }
        try {
            int returnValue = this.mService.networkDisableWhiteList(appConfigUids, enable);
            return returnValue;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Override // android.nwpower.IOAppNetControlManager
    public void destroySocketForProc(int uid, int pid) {
        if (this.mService == null) {
            return;
        }
        try {
            this.mService.destroySocketForProc(uid, pid);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Override // android.nwpower.IOAppNetControlManager
    public void notifyUnFreezeForProc(int uid, int pid) {
        if (this.mService == null) {
            return;
        }
        try {
            this.mService.notifyUnFreezeForProc(uid, pid);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Override // android.nwpower.IOAppNetControlManager
    public long[] requestAppFireWallHistoryStamp(int uid) {
        if (this.mService == null) {
            return new long[]{0, 0, 0};
        }
        try {
            return this.mService.requestAppFireWallHistoryStamp(uid);
        } catch (RemoteException e) {
            return new long[]{0, 0, 0};
        }
    }
}
