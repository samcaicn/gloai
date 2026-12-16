package com.ttnet.org.chromium.base;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class ContentUriUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "ContentUriUtils";
    private static FileProviderUtil sFileProviderUtil;
    private static final Object sLock = new Object();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface FileProviderUtil {
        Uri getContentUriFromFile(File file);
    }

    private static /* synthetic */ void $closeResource(Throwable th, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2 = (AutoCloseable) ZeusTransformUtils.wrapperContextForParams(autoCloseable, AutoCloseable.class, "com.byted.broadcast.lite");
        if (th == null) {
            autoCloseable2.close();
            return;
        }
        try {
            autoCloseable2.close();
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    private ContentUriUtils() {
    }

    public static boolean contentUriExists(String str) {
        AssetFileDescriptor assetFileDescriptor = getAssetFileDescriptor(str);
        boolean z = assetFileDescriptor != null;
        if (assetFileDescriptor != null) {
            try {
                assetFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
        return z;
    }

    public static boolean delete(String str) {
        return ZeusProviderTransform.delete(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getContentResolver(), Uri.parse(str), null, null, "com.byted.broadcast.lite") > 0;
    }

    private static AssetFileDescriptor getAssetFileDescriptor(String str) {
        StringBuilder sb;
        String str2;
        ContentResolver contentResolver = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getContentResolver();
        Uri parse = Uri.parse(str);
        try {
            try {
                if (isVirtualDocument(parse)) {
                    String[] streamTypes = contentResolver.getStreamTypes(parse, "*/*");
                    if (streamTypes != null && streamTypes.length > 0) {
                        AssetFileDescriptor openTypedAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(parse, streamTypes[0], null);
                        if (openTypedAssetFileDescriptor == null || openTypedAssetFileDescriptor.getStartOffset() == 0) {
                            return openTypedAssetFileDescriptor;
                        }
                        try {
                            openTypedAssetFileDescriptor.close();
                        } catch (IOException unused) {
                        }
                        throw new SecurityException("Cannot open files with non-zero offset type.");
                    }
                } else {
                    ParcelFileDescriptor openFileDescriptor = contentResolver.openFileDescriptor(parse, DownloadFileUtils.MODE_READ);
                    if (openFileDescriptor != null) {
                        return new AssetFileDescriptor(openFileDescriptor, 0L, -1L);
                    }
                }
            } catch (FileNotFoundException e2) {
                e = e2;
                sb = new StringBuilder();
                str2 = "Cannot find content uri: ";
                sb.append(str2);
                sb.append(str);
                android.util.Log.w(TAG, sb.toString(), e);
                return null;
            }
        } catch (SecurityException e3) {
            e = e3;
            sb = new StringBuilder();
            str2 = "Cannot open content uri: ";
            sb.append(str2);
            sb.append(str);
            android.util.Log.w(TAG, sb.toString(), e);
            return null;
        } catch (Exception e4) {
            e = e4;
            sb = new StringBuilder();
            str2 = "Unknown content uri: ";
            sb.append(str2);
            sb.append(str);
            android.util.Log.w(TAG, sb.toString(), e);
            return null;
        }
        return null;
    }

    public static Uri getContentUriFromFile(File file) {
        synchronized (sLock) {
            FileProviderUtil fileProviderUtil = sFileProviderUtil;
            if (fileProviderUtil == null) {
                return null;
            }
            return fileProviderUtil.getContentUriFromFile(file);
        }
    }

    public static String getDisplayName(Uri uri, Context context, String str) {
        String[] streamTypes;
        String extensionFromMimeType;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (uri == null) {
            return "";
        }
        ContentResolver contentResolver = context2.getContentResolver();
        try {
            Cursor query = ZeusProviderTransform.query(contentResolver, uri, null, null, null, null, "com.byted.broadcast.lite");
            if (query != null) {
                try {
                    if (query.getCount() >= 1) {
                        query.moveToFirst();
                        int columnIndex = query.getColumnIndex(str);
                        if (columnIndex == -1) {
                            if (query != null) {
                                $closeResource(null, query);
                            }
                            return "";
                        }
                        String string = query.getString(columnIndex);
                        if (hasVirtualFlag(query) && (streamTypes = contentResolver.getStreamTypes(uri, "*/*")) != null && streamTypes.length > 0 && (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(streamTypes[0])) != null) {
                            string = string + "." + extensionFromMimeType;
                        }
                        if (query != null) {
                            $closeResource(null, query);
                        }
                        return string;
                    }
                } finally {
                }
            }
            if (query != null) {
                $closeResource(null, query);
            }
        } catch (NullPointerException unused) {
        }
        return "";
    }

    public static String getMimeType(String str) {
        ContentResolver contentResolver = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getContentResolver();
        Uri parse = Uri.parse(str);
        if (!isVirtualDocument(parse)) {
            return ZeusProviderTransform.getType(contentResolver, parse, "com.byted.broadcast.lite");
        }
        String[] streamTypes = contentResolver.getStreamTypes(parse, "*/*");
        if (streamTypes == null || streamTypes.length <= 0) {
            return null;
        }
        return streamTypes[0];
    }

    private static boolean hasVirtualFlag(Cursor cursor) {
        int columnIndex;
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, "com.byted.broadcast.lite");
        return Build.VERSION.SDK_INT >= 24 && (columnIndex = cursor2.getColumnIndex("flags")) > -1 && (cursor2.getLong(columnIndex) & 512) != 0;
    }

    public static boolean isContentUri(String str) {
        Uri parse;
        return (str == null || (parse = Uri.parse(str)) == null || !"content".equals(parse.getScheme())) ? false : true;
    }

    private static boolean isVirtualDocument(Uri uri) {
        if (Build.VERSION.SDK_INT < 19 || uri == null || !DocumentsContract.isDocumentUri((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), uri)) {
            return false;
        }
        try {
            Cursor query = ZeusProviderTransform.query(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getContentResolver(), uri, null, null, null, null, "com.byted.broadcast.lite");
            if (query != null) {
                try {
                    if (query.getCount() >= 1) {
                        query.moveToFirst();
                        boolean hasVirtualFlag = hasVirtualFlag(query);
                        if (query != null) {
                            $closeResource(null, query);
                        }
                        return hasVirtualFlag;
                    }
                } finally {
                }
            }
            if (query != null) {
                $closeResource(null, query);
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }

    public static String maybeGetDisplayName(String str) {
        try {
            String displayName = getDisplayName(Uri.parse(str), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "_display_name");
            if (TextUtils.isEmpty(displayName)) {
                return null;
            }
            return displayName;
        } catch (Exception e2) {
            android.util.Log.w(TAG, "Cannot open content uri: " + str, e2);
            return null;
        }
    }

    public static int openContentUriForRead(String str) {
        AssetFileDescriptor assetFileDescriptor = getAssetFileDescriptor(str);
        if (assetFileDescriptor != null) {
            return assetFileDescriptor.getParcelFileDescriptor().detachFd();
        }
        return -1;
    }

    public static void setFileProviderUtil(FileProviderUtil fileProviderUtil) {
        FileProviderUtil fileProviderUtil2 = (FileProviderUtil) ZeusTransformUtils.wrapperContextForParams(fileProviderUtil, FileProviderUtil.class, "com.byted.broadcast.lite");
        synchronized (sLock) {
            sFileProviderUtil = fileProviderUtil2;
        }
    }
}
