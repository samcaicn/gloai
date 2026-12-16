package WV;

import android.app.Activity;
import android.os.Build;
import java.util.HashMap;
import org.chromium.ui.permissions.PermissionCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.j2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1261j2 {
    public final PermissionCallback a;
    public final HashMap b = new HashMap();

    public C1261j2(L0 l0, String[] strArr, PermissionCallback permissionCallback) {
        boolean shouldShowRequestPermissionRationale;
        if (Build.VERSION.SDK_INT >= 30) {
            for (String str : strArr) {
                HashMap hashMap = this.b;
                Activity activity = (Activity) l0.d.get();
                if (activity == null) {
                    shouldShowRequestPermissionRationale = false;
                } else {
                    shouldShowRequestPermissionRationale = activity.shouldShowRequestPermissionRationale(str);
                }
                hashMap.put(str, Boolean.valueOf(shouldShowRequestPermissionRationale));
            }
        }
        this.a = permissionCallback;
    }
}
