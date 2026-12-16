package WV;

import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import org.chromium.android_webview.services.AwNetLogService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.u8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC1970u8 extends Binder implements InterfaceC0124Eu {
    public static final /* synthetic */ int b = 0;
    public final /* synthetic */ AwNetLogService a;

    public BinderC1970u8(AwNetLogService awNetLogService) {
        this.a = awNetLogService;
        attachInterface(this, "org.chromium.android_webview.common.services.INetLogService");
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.Comparator] */
    @Override // WV.InterfaceC0124Eu
    public final ParcelFileDescriptor I(long j, String str) {
        File file = AwNetLogService.b;
        file.mkdir();
        long currentTimeMillis = System.currentTimeMillis() - 2592000000L;
        file.mkdir();
        File[] listFiles = file.listFiles();
        int i = 0;
        long j2 = 0;
        for (File file2 : listFiles) {
            if (AwNetLogService.a(file2.getName()).longValue() < currentTimeMillis) {
                if (!file2.delete()) {
                    AbstractC2269yp.a("Failed to delete file: ", file2.getAbsolutePath(), "cr_AwNetLogs");
                }
            } else {
                j2 = file2.length() + j2;
            }
        }
        if (j2 > 1048576000) {
            Arrays.sort(listFiles, new Object());
            while (j2 > 1048576000) {
                long length = listFiles[i].length();
                if (listFiles[i].delete()) {
                    j2 -= length;
                } else {
                    AbstractC2269yp.a("Failed to delete file: ", listFiles[i].getAbsolutePath(), "cr_AwNetLogs");
                }
                i++;
            }
        }
        this.a.getClass();
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            if (AbstractC0721ah.a.getPackageManager().getPackageUid(str, 131072) == Binder.getCallingUid()) {
                File file3 = new File(AwNetLogService.b, Binder.getCallingPid() + "_" + j + "_" + str + ".json");
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file3, 738197504);
                } catch (FileNotFoundException unused) {
                    Log.e("cr_AwNetLogs", "Failed to open log file ".concat(String.valueOf(file3)));
                }
                AbstractC1663pK.c("Android.WebView.DevUi.NetLogsCalled", true);
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("cr_AwNetLogs", "Unable to resolve package name's UID.", e);
        }
        return parcelFileDescriptor;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.android_webview.common.services.INetLogService");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.android_webview.common.services.INetLogService");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        ParcelFileDescriptor I = I(parcel.readLong(), parcel.readString());
        parcel2.writeNoException();
        if (I != null) {
            parcel2.writeInt(1);
            I.writeToParcel(parcel2, 1);
        } else {
            parcel2.writeInt(0);
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
