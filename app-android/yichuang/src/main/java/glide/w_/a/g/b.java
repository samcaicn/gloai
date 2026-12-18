package glide.w_.a.g;

import android.hardware.Camera;
import android.location.LocationManager;
import android.os.Build;
import androidx.core.content.PermissionChecker;
import com.meicam.sdk.NvsStreamingContext;
import com.six.common.app.CommonApp;
import java.lang.reflect.Field;

/* compiled from: PermissionCheckUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static boolean a() {
        Camera camera = null;
        try {
            Camera open = Camera.open();
            try {
                open.setParameters(open.getParameters());
                if (Build.VERSION.SDK_INT >= 23) {
                    if (a.c()) {
                        if (open != null) {
                            open.release();
                        }
                        return true;
                    }
                    if (a.d()) {
                        if (open == null) {
                            open = Camera.open();
                        }
                        Field declaredField = open.getClass().getDeclaredField("mHasPermission");
                        declaredField.setAccessible(true);
                        Boolean bool = (Boolean) declaredField.get(open);
                        if (open != null) {
                            open.release();
                        }
                        return bool.booleanValue();
                    }
                }
                return e("android.permission.CAMERA");
            } catch (Exception unused) {
                camera = open;
                if (camera == null) {
                    return false;
                }
                camera.release();
                return false;
            }
        } catch (Exception unused2) {
        }
    }

    public static boolean b(String str) {
        try {
            ((LocationManager) CommonApp.e().getSystemService(NvsStreamingContext.COMPILE_LOCATION)).getAllProviders();
            return e(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean c(String str) {
        if (Build.VERSION.SDK_INT < 26 && !d()) {
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1888586689:
                    if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                        c = 0;
                        break;
                    }
                    break;
                case -63024214:
                    if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                        c = 1;
                        break;
                    }
                    break;
                case 463403621:
                    if (str.equals("android.permission.CAMERA")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    return b(str);
                case 2:
                    return a();
                default:
                    return e(str);
            }
        }
        return e(str);
    }

    public static boolean d() {
        try {
            if (a.c()) {
                return false;
            }
            return !a.d();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean e(String str) {
        return PermissionChecker.checkSelfPermission(CommonApp.e(), str) == 0;
    }
}
