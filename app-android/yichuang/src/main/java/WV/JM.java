package WV;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JM extends U5 {
    public static Boolean e;
    public static Boolean f;
    public static final ComponentName b = new ComponentName("com.android.settings", "com.samsung.android.settings.display.SecProcessTextManageAppsFragment");
    public static final ComponentName d = new ComponentName("com.samsung.android.honeyboard", "com.samsung.android.writingtoolkit.view.WritingToolkitActivity");
    public static final int c = Resources.getSystem().getIdentifier("writing_toolkit", "id", "android");

    public static boolean e() {
        int i;
        Boolean bool = e;
        if (bool != null) {
            return bool.booleanValue();
        }
        if ("SAMSUNG".equalsIgnoreCase(Build.MANUFACTURER) && (i = Build.VERSION.SDK_INT) >= 34 && i <= 35) {
            boolean z = !AbstractC0721ah.a.getPackageManager().queryIntentActivities(new Intent().setComponent(b), 65536).isEmpty();
            e = Boolean.valueOf(z);
            return z;
        }
        e = Boolean.FALSE;
        return false;
    }

    @Override // WV.U5
    public final boolean a() {
        return !e();
    }

    @Override // WV.U5
    public final List b(List list) {
        if (e()) {
            try {
                String string = Settings.Global.getString(AbstractC0721ah.a.getContentResolver(), "process_text_manager_apps");
                if (string != null && !string.isEmpty()) {
                    List asList = Arrays.asList(string.split("#"));
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < list.size(); i++) {
                        ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        if (activityInfo != null && (asList.contains(activityInfo.packageName) || asList.contains(resolveInfo.activityInfo.name))) {
                            arrayList.add(resolveInfo);
                        }
                    }
                    return arrayList;
                }
                return new ArrayList();
            } catch (SecurityException unused) {
            }
        }
        return list;
    }

    @Override // WV.U5
    public final ArrayList c() {
        if (!e()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new UN(0, 0, null, AbstractC0763bK.n, null, null, 196608, 1, null, null, new Intent().setComponent(b), true, false));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    @Override // WV.U5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.util.ArrayList r12, boolean r13, boolean r14, final java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.JM.d(java.util.ArrayList, boolean, boolean, java.lang.String):void");
    }
}
