package android.app;

import android.content.pm.ApplicationInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.customize.OplusCustomizePackageManager;
import android.util.Log;
import com.oplus.customize.coreapp.aidl.IOplusCoreAppService;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusEnterpriseAndOperatorFeature implements IOplusEnterpriseAndOperatorFeature {
    private static final String TAG = "OplusEnterpriseAndOperatorFeature";

    @Override // android.app.IOplusEnterpriseAndOperatorFeature
    public void addCustomMdmJarToPath(List<String> outPaths) {
        outPaths.add("/system_ext/framework/oplusex/com.oplus.CustCore/OplusMdmInterface.jar");
        outPaths.add("/system_ext/framework/oplusex/com.oplus.CustCore/OplusMdmAdapter.jar");
    }

    @Override // android.app.IOplusEnterpriseAndOperatorFeature
    public boolean isPackageContainsOplusCertificates(String packageName) throws RemoteException {
        IOplusCoreAppService service;
        IBinder mRemote = ServiceManager.getService("opluscoreappservice");
        if (mRemote == null || (service = IOplusCoreAppService.Stub.asInterface(mRemote)) == null) {
            return false;
        }
        return service.isPackageContainsOplusCertificates(packageName);
    }

    @Override // android.app.IOplusEnterpriseAndOperatorFeature
    public void addCustomMdmJarToPath(ActivityThread activityThread, ApplicationInfo aInfo, List<String> outZipPaths) {
        if (activityThread != null) {
            try {
                boolean isCertPackage = OplusCustomizePackageManager.getInstance(activityThread.getSystemContext()).isOplusCertificatePackage(aInfo.packageName);
                if (isCertPackage) {
                    Log.d(TAG, "addCustomMdmJarToPath :" + aInfo.packageName);
                    addCustomMdmJarToPath(outZipPaths);
                }
            } catch (Exception e) {
                Log.w(TAG, "addCustomMdmJarToPath error", e);
            }
        }
    }
}
