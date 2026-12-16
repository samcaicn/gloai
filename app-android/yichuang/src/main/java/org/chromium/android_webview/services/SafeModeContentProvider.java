package org.chromium.android_webview.services;

import WV.AbstractC0721ah;
import WV.AbstractC1409lM;
import WV.C1473mM;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SafeModeContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Set<String> stringSet;
        if ("/safe-mode-actions".equals(uri.getPath())) {
            String[] strArr3 = {"actions"};
            synchronized (SafeModeService.b) {
                try {
                    Context context = AbstractC0721ah.a;
                    HashMap hashMap = C1473mM.b;
                    C1473mM c1473mM = AbstractC1409lM.a;
                    String packageName = context.getPackageName();
                    c1473mM.getClass();
                    if (!C1473mM.b(packageName)) {
                        stringSet = new HashSet<>();
                    } else if (SafeModeService.b()) {
                        SafeModeService.a(Arrays.asList(new String[0]));
                        stringSet = new HashSet<>();
                    } else {
                        stringSet = AbstractC0721ah.a.getSharedPreferences("webview_safemode_prefs", 0).getStringSet("SAFEMODE_ACTIONS", Collections.EMPTY_SET);
                        if (stringSet.isEmpty()) {
                            Log.w("cr_WebViewSafeMode", "Config is empty even though SafeMode is enabled; disabling SafeMode");
                            SafeModeService.a(Arrays.asList(new String[0]));
                        }
                    }
                } finally {
                }
            }
            MatrixCursor matrixCursor = new MatrixCursor(strArr3, stringSet.size());
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                matrixCursor.addRow(new Object[]{it.next()});
            }
            return matrixCursor;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
