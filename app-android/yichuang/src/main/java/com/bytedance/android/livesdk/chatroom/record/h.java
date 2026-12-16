package com.bytedance.android.livesdk.chatroom.record;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: LiveRecordUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h {
    private static final String a = "h";
    private static String b;

    public static boolean a(boolean z, Room room) {
        return false;
    }

    public static boolean b(boolean z, Room room) {
        return false;
    }

    private static String a(Context context) {
        File externalCacheDir;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || (externalCacheDir = context2.getExternalCacheDir()) == null) {
            return null;
        }
        return externalCacheDir.getAbsolutePath();
    }

    public static String a(Context context, String str) {
        String a2 = a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        if (a2 == null) {
            return null;
        }
        String str2 = a2 + File.separator + "record";
        if (!a(str2)) {
            return null;
        }
        return str2 + File.separator + str;
    }

    public static String b(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(b)) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return null;
            }
            b = externalStorageDirectory.getAbsolutePath() + File.separator + context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_directory_name, "string", "ttlive_live_record_directory_name")) + File.separator + context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_record, "string", "ttlive_live_record_record"));
        }
        if (!a(b)) {
            return null;
        }
        return b + File.separator + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(Context context, String str) {
        String a2 = a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        if (a2 == null) {
            return null;
        }
        String str2 = a2 + File.separator + "thumbnail";
        if (!a(str2)) {
            return null;
        }
        return str2 + File.separator + str;
    }

    private static boolean a(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        if (file.exists() && !file.delete()) {
            Logger.e(a, "Can not delete file: " + file.getAbsolutePath());
            return false;
        }
        return file.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Bitmap bitmap, String str) throws IOException {
        File file = new File(str);
        if (!file.createNewFile()) {
            bitmap.recycle();
            throw new IOException("Can not create screenshot file");
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 75, fileOutputStream);
        fileOutputStream.close();
        bitmap.recycle();
    }
}
