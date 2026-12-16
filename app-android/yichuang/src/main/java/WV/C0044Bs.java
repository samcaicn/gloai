package WV;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Bs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0044Bs {
    public static String a(ContentResolver contentResolver, String str) {
        Uri uri = AbstractC2080vs.a;
        ContentProviderClient acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (acquireUnstableContentProviderClient != null) {
                try {
                    Cursor query = acquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                    try {
                        if (query != null) {
                            if (query.moveToFirst()) {
                                String string = query.getString(1);
                                query.close();
                                acquireUnstableContentProviderClient.release();
                                return string;
                            }
                            query.close();
                            acquireUnstableContentProviderClient.release();
                            return null;
                        }
                        throw new Exception("ContentProvider query returned null cursor");
                    } finally {
                    }
                } catch (RemoteException e) {
                    throw new Exception("ContentProvider query failed", e);
                }
            } else {
                throw new Exception("Unable to acquire ContentProviderClient");
            }
        } catch (Throwable th) {
            acquireUnstableContentProviderClient.release();
            throw th;
        }
    }

    public static HashMap b(ContentResolver contentResolver, String[] strArr, C2336zs c2336zs) {
        Uri uri = AbstractC2080vs.b;
        ContentProviderClient acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        if (acquireUnstableContentProviderClient != null) {
            try {
                try {
                    Cursor query = acquireUnstableContentProviderClient.query(uri, null, null, strArr, null);
                    try {
                        if (query != null) {
                            HashMap hashMap = new HashMap(query.getCount(), 1.0f);
                            while (query.moveToNext()) {
                                hashMap.put(query.getString(0), query.getString(1));
                            }
                            if (query.isAfterLast()) {
                                query.close();
                                acquireUnstableContentProviderClient.release();
                                return hashMap;
                            }
                            throw new Exception("Cursor read incomplete (ContentProvider dead?)");
                        }
                        throw new Exception("ContentProvider query returned null cursor");
                    } finally {
                    }
                } catch (Throwable th) {
                    acquireUnstableContentProviderClient.release();
                    throw th;
                }
            } catch (RemoteException e) {
                throw new Exception("ContentProvider query failed", e);
            }
        } else {
            throw new Exception("Unable to acquire ContentProviderClient");
        }
    }
}
