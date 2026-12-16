package com.facebook.common.j;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import java.net.MalformedURLException;
import java.net.URL;
import javax.annotation.Nullable;

/* compiled from: UriUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private static final Uri a = Uri.withAppendedPath(ContactsContract.AUTHORITY_URI, "display_photo");

    @Nullable
    public static URL a(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return new URL(uri.toString());
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean b(@Nullable Uri uri) {
        String k = k(uri);
        return "https".equals(k) || HttpHost.DEFAULT_SCHEME_NAME.equals(k);
    }

    public static boolean c(@Nullable Uri uri) {
        return "file".equals(k(uri));
    }

    public static boolean d(@Nullable Uri uri) {
        return "content".equals(k(uri));
    }

    public static boolean e(Uri uri) {
        return d(uri) && "com.android.contacts".equals(uri.getAuthority()) && !uri.getPath().startsWith(a.getPath());
    }

    public static boolean f(Uri uri) {
        String uri2 = uri.toString();
        return uri2.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || uri2.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString());
    }

    public static boolean g(@Nullable Uri uri) {
        return "asset".equals(k(uri));
    }

    public static boolean h(@Nullable Uri uri) {
        return "res".equals(k(uri));
    }

    public static boolean i(@Nullable Uri uri) {
        return "android.resource".equals(k(uri));
    }

    public static boolean j(@Nullable Uri uri) {
        return "data".equals(k(uri));
    }

    @Nullable
    public static String k(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.getScheme();
    }

    @Nullable
    public static String a(ContentResolver contentResolver, Uri uri) {
        int columnIndex;
        Cursor cursor = null;
        r1 = null;
        r1 = null;
        String string = null;
        if (d(uri)) {
            try {
                Cursor query = ZeusProviderTransform.query(contentResolver, uri, (String[]) null, (String) null, (String[]) null, (String) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (query != null) {
                    try {
                        if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_data")) != -1) {
                            string = query.getString(columnIndex);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (query == null) {
                    return string;
                }
                query.close();
                return string;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (c(uri)) {
                return uri.getPath();
            }
            return null;
        }
    }

    public static Uri a(int i) {
        return new Uri.Builder().scheme("res").path(String.valueOf(i)).build();
    }
}
