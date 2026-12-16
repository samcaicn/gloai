package WV;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cB, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0818cB {
    public final boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Integer d;
    public final Set e;

    public C0818cB(Context context) {
        Bundle bundle;
        boolean z;
        Boolean bool;
        Bundle bundle2;
        Integer num;
        Set set;
        Boolean bool2 = null;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("cr_ManifestMetadata", "App could not find itself by package name!");
            bundle = null;
        }
        if (bundle == null) {
            z = true;
        } else {
            z = bundle.getBoolean("android.webkit.WebView.MetricsOptOut");
        }
        this.a = z;
        if (bundle != null && bundle.containsKey("android.webkit.WebView.EnableSafeBrowsing")) {
            bool = Boolean.valueOf(bundle.getBoolean("android.webkit.WebView.EnableSafeBrowsing"));
        } else {
            bool = null;
        }
        this.c = bool;
        try {
            bundle2 = context.getPackageManager().getServiceInfo(new ComponentName(context, "android.webkit.MetaDataHolderService"), 640).metaData;
        } catch (PackageManager.NameNotFoundException unused2) {
            bundle2 = null;
        }
        if (bundle2 != null && bundle2.containsKey("android.webkit.WebView.MultiProfileNameTagKey")) {
            num = Integer.valueOf(bundle2.getInt("android.webkit.WebView.MultiProfileNameTagKey"));
        } else {
            num = null;
        }
        this.d = num;
        if (bundle2 != null && bundle2.containsKey("android.webkit.WebView.UseWebViewResourceContext")) {
            bool2 = Boolean.valueOf(bundle2.getBoolean("android.webkit.WebView.UseWebViewResourceContext"));
        }
        this.b = bool2;
        if (bundle2 != null && bundle2.containsKey("REQUESTED_WITH_HEADER_ORIGIN_ALLOW_LIST")) {
            try {
                set = new HashSet(Arrays.asList(context.getResources().getStringArray(bundle2.getInt("REQUESTED_WITH_HEADER_ORIGIN_ALLOW_LIST"))));
            } catch (Resources.NotFoundException e) {
                throw new IllegalArgumentException("Value of meta-data REQUESTED_WITH_HEADER_ORIGIN_ALLOW_LIST in service android.webkit.MetaDataHolderService must be a resource ID referencing a string-array resource.", e);
            }
        } else {
            set = Collections.EMPTY_SET;
        }
        this.e = set;
    }
}
