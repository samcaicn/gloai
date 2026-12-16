package com.cdv.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.cdv.utils.NvAndroidBitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvAndroidThumbnail {
    private static final String TAG = "NvAndroidThumbnail";

    public static Bitmap createThumbnail(Context context, String str, boolean z, int i, int i2) {
        Cursor query;
        ContentResolver contentResolver;
        long j;
        int columnIndex;
        Bitmap createRotatedBitmap;
        if (context == null || str == null || str.isEmpty()) {
            return null;
        }
        ContentResolver contentResolver2 = context.getContentResolver();
        if (contentResolver2 == null) {
            return null;
        }
        boolean startsWith = str.startsWith("content://");
        NvAndroidBitmap.Size size = new NvAndroidBitmap.Size(i, i2);
        if (startsWith) {
            query = contentResolver2.query(Uri.parse(str), new String[]{"_id"}, null, null, null);
        } else {
            query = contentResolver2.query(z ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=?", new String[]{str}, null);
        }
        if (query == null || !query.moveToFirst()) {
            if (query != null) {
                query.close();
            }
            return createThumbnailFromFile(context, str, z, size);
        }
        int columnIndex2 = query.getColumnIndex("_id");
        if (columnIndex2 < 0) {
            query.close();
        } else {
            long j2 = query.getLong(columnIndex2);
            query.close();
            if (Build.VERSION.SDK_INT < 29) {
                Uri uri = z ? MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI : MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI;
                String[] strArr = {"_data"};
                StringBuilder sb = new StringBuilder();
                sb.append(z ? "video_id" : "image_id");
                sb.append("=?");
                contentResolver = contentResolver2;
                j = j2;
                Cursor query2 = contentResolver2.query(uri, strArr, sb.toString(), new String[]{String.valueOf(j2)}, null);
                if (query2 != null && query2.moveToFirst() && (columnIndex = query2.getColumnIndex("_data")) >= 0) {
                    String string = query2.getString(columnIndex);
                    query2.close();
                    if (!string.isEmpty() && (createRotatedBitmap = NvAndroidBitmap.createRotatedBitmap(context, string, size, 2, false)) != null) {
                        return transformSystemGeneratedBitmap(context, createRotatedBitmap, str, z);
                    }
                    query2 = null;
                }
                if (query2 != null) {
                    query2.close();
                }
            } else {
                contentResolver = contentResolver2;
                j = j2;
            }
            ContentResolver contentResolver3 = contentResolver;
            Bitmap thumbnail = z ? MediaStore.Video.Thumbnails.getThumbnail(contentResolver3, j, 1, null) : MediaStore.Images.Thumbnails.getThumbnail(contentResolver3, j, 1, null);
            if (thumbnail != null) {
                return transformSystemGeneratedBitmap(context, thumbnail, str, z);
            }
            Log.w(TAG, String.format("Fail to get thumbnail file for media '%d'!", Long.valueOf(j)));
        }
        return createThumbnailFromFile(context, str, z, size);
    }

    private static Bitmap createThumbnailFromFile(Context context, String str, boolean z, NvAndroidBitmap.Size size) {
        if (!z) {
            return NvAndroidBitmap.createRotatedBitmap(context, str, size, 2, false);
        }
        Bitmap createVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, 1);
        if (createVideoThumbnail == null) {
            Log.e(TAG, String.format("Failed to create video thumbnail bitmap for '%s'!", str));
        }
        return createVideoThumbnail;
    }

    private static Bitmap transformSystemGeneratedBitmap(Context context, Bitmap bitmap, String str, boolean z) {
        NvAndroidBitmap.ImageInfo imageInfo;
        if (bitmap == null) {
            return null;
        }
        if (z || Build.VERSION.SDK_INT >= 29 || (imageInfo = NvAndroidBitmap.getImageInfo(context, str)) == null) {
            return bitmap;
        }
        try {
            return NvAndroidBitmap.transformBitmap(bitmap, imageInfo.orientation);
        } catch (Exception e2) {
            e2.printStackTrace();
            return bitmap;
        }
    }
}
