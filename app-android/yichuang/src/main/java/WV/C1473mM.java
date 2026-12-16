package WV;

import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1473mM {
    public static final HashMap b;
    public InterfaceC1218iM[] a;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("delete_variations_seed", 0);
        hashMap.put("fast_variations_seed", 1);
        hashMap.put("noop", 2);
        hashMap.put("disable_android_autofill", 3);
        hashMap.put("disable_origin_trials", 5);
        hashMap.put("disable_safe_browsing", 6);
        hashMap.put("reset_component_updater", 7);
        hashMap.put("disable_supervision_checks", 8);
        b = hashMap;
    }

    public static boolean b(String str) {
        Context context = AbstractC0721ah.a;
        if (context.getPackageManager().getComponentEnabledSetting(new ComponentName(str, "org.chromium.android_webview.SafeModeState")) == 1) {
            return true;
        }
        return false;
    }

    public static HashSet c(String str) {
        HashSet hashSet = new HashSet();
        Uri build = new Uri.Builder().scheme("content").authority(str + ".SafeModeContentProvider").path("/safe-mode-actions").build();
        Cursor query = AbstractC0721ah.a.getContentResolver().query(build, null, null, null, null);
        if (query != null) {
            try {
                if (query.getCount() != 0) {
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("actions");
                    while (query.moveToNext()) {
                        hashSet.add(query.getString(columnIndexOrThrow));
                    }
                    query.close();
                    Log.i("cr_WebViewSafeMode", String.format(Locale.US, "Received SafeModeActions: %s", hashSet));
                    return hashSet;
                }
            } catch (Throwable th) {
                if (query != null) {
                    try {
                        query.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        }
        Log.i("cr_WebViewSafeMode", "ContentProvider doesn't support querying '" + String.valueOf(build) + "'");
        if (query != null) {
            query.close();
        }
        return hashSet;
    }

    public final void a(HashSet hashSet) {
        String str;
        InterfaceC1218iM[] interfaceC1218iMArr;
        int i;
        int i2;
        C1670pR c1670pR;
        String str2;
        StringBuilder sb;
        HashMap hashMap = b;
        if (this.a != null) {
            try {
                HashSet hashSet2 = new HashSet();
                InterfaceC1218iM[] interfaceC1218iMArr2 = this.a;
                int length = interfaceC1218iMArr2.length;
                int i3 = 0;
                str = "";
                int i4 = 0;
                while (i3 < length) {
                    try {
                        InterfaceC1218iM interfaceC1218iM = interfaceC1218iMArr2[i3];
                        hashSet2.add(interfaceC1218iM.a());
                        if (hashSet.contains(interfaceC1218iM.a())) {
                            str = interfaceC1218iM.a();
                            C1670pR e = C1670pR.e();
                            try {
                                str2 = "cr_WebViewSafeMode";
                                interfaceC1218iMArr = interfaceC1218iMArr2;
                                sb = new StringBuilder();
                                c1670pR = e;
                            } catch (Throwable th) {
                                th = th;
                                c1670pR = e;
                            }
                            try {
                                sb.append("Starting to execute ");
                                sb.append(str);
                                Log.i(str2, sb.toString());
                                if (interfaceC1218iM.b()) {
                                    i = length;
                                    i2 = i3;
                                    Log.i("cr_WebViewSafeMode", "Finished executing " + str + " (success)");
                                } else {
                                    i = length;
                                    i2 = i3;
                                    Log.e("cr_WebViewSafeMode", "Finished executing " + str + " (failure)");
                                    i4 = 2;
                                }
                                c1670pR.close();
                                if (hashMap.get(str) != null) {
                                    AbstractC1663pK.h(((Integer) hashMap.get(str)).intValue(), 9, "Android.WebView.SafeMode.ActionName");
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    c1670pR.close();
                                } catch (Throwable unused) {
                                }
                                throw th;
                            }
                        } else {
                            interfaceC1218iMArr = interfaceC1218iMArr2;
                            i = length;
                            i2 = i3;
                        }
                        i3 = i2 + 1;
                        interfaceC1218iMArr2 = interfaceC1218iMArr;
                        length = i;
                    } catch (Throwable th3) {
                        th = th3;
                        if (!"".equals(str) && hashMap.get(str) != null) {
                            AbstractC1663pK.h(((Integer) hashMap.get(str)).intValue(), 9, "Android.WebView.SafeMode.ActionName");
                        }
                        AbstractC1663pK.h(1, 3, "Android.WebView.SafeMode.ExecutionResult");
                        throw th;
                    }
                }
                if (i4 != 2) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (!hashSet2.contains((String) it.next())) {
                            i4 = 3;
                            break;
                        }
                    }
                }
                AbstractC1663pK.h(i4, 3, "Android.WebView.SafeMode.ExecutionResult");
            } catch (Throwable th4) {
                th = th4;
                str = "";
            }
        } else {
            throw new IllegalStateException("Must registerActions() before calling executeActions()");
        }
    }
}
