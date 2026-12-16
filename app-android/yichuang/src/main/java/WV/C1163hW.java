package WV;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1163hW {
    public Context a;
    public Uri b;

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, WV.hW] */
    public static C1163hW b(Context context, Uri uri) {
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        if (DocumentsContract.isDocumentUri(context, uri)) {
            treeDocumentId = DocumentsContract.getDocumentId(uri);
        }
        if (treeDocumentId != null) {
            Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, treeDocumentId);
            if (buildDocumentUriUsingTree != null) {
                ?? obj = new Object();
                obj.a = context;
                obj.b = buildDocumentUriUsingTree;
                return obj;
            }
            throw new NullPointerException("Failed to build documentUri from a tree: " + uri);
        }
        throw new IllegalArgumentException("Could not get document ID from Uri: " + uri);
    }

    public final boolean a() {
        Uri uri = this.b;
        ContentResolver contentResolver = this.a.getContentResolver();
        boolean z = false;
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(uri, new String[]{"document_id"}, null, null, null);
                if (cursor.getCount() > 0) {
                    z = true;
                }
                try {
                    cursor.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return z;
            } catch (Exception e2) {
                Log.w("DocumentFile", "Failed query: " + e2);
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (RuntimeException e3) {
                        throw e3;
                    } catch (Exception unused2) {
                    }
                }
                return false;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                try {
                    cursor.close();
                    throw th;
                } catch (RuntimeException e4) {
                    throw e4;
                } catch (Exception unused3) {
                    throw th;
                }
            }
            throw th;
        }
    }
}
