package WV;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.os.RemoteException;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1685pg {
    public final /* synthetic */ C1812rg a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [WV.yP] */
    public final Object a() {
        HashMap hashMap;
        C1812rg c1812rg = this.a;
        ContentProviderClient acquireUnstableContentProviderClient = c1812rg.a.acquireUnstableContentProviderClient(c1812rg.b);
        Map map = Collections.EMPTY_MAP;
        try {
            if (acquireUnstableContentProviderClient == null) {
                Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return map;
            }
            try {
                Cursor query = acquireUnstableContentProviderClient.query(c1812rg.b, C1812rg.i, null, null, null);
                try {
                    if (query == null) {
                        Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                        if (query != null) {
                            query.close();
                        }
                        acquireUnstableContentProviderClient.release();
                        return map;
                    }
                    int count = query.getCount();
                    if (count == 0) {
                        query.close();
                        acquireUnstableContentProviderClient.release();
                        return map;
                    }
                    if (count <= 256) {
                        hashMap = new C2243yP(count);
                    } else {
                        hashMap = new HashMap(count, 1.0f);
                    }
                    while (query.moveToNext()) {
                        hashMap.put(query.getString(0), query.getString(1));
                    }
                    if (!query.isAfterLast()) {
                        Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                        query.close();
                        acquireUnstableContentProviderClient.release();
                        return map;
                    }
                    query.close();
                    acquireUnstableContentProviderClient.release();
                    return hashMap;
                } catch (Throwable th) {
                    if (query != null) {
                        try {
                            query.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th;
                }
            } catch (RemoteException e) {
                Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e);
                acquireUnstableContentProviderClient.release();
                return map;
            }
        } catch (Throwable th2) {
            acquireUnstableContentProviderClient.release();
            throw th2;
        }
    }
}
