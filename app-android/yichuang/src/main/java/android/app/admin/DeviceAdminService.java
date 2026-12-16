package android.app.admin;

import android.app.Service;
import android.app.admin.IDeviceAdminService;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class DeviceAdminService extends Service {
    private final IDeviceAdminServiceImpl mImpl = new IDeviceAdminServiceImpl();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.mImpl.asBinder();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private class IDeviceAdminServiceImpl extends IDeviceAdminService.Stub {
        private IDeviceAdminServiceImpl() {
        }
    }
}
