package com.bytedance.android.livesdk.chatroom.backtrack;

import android.content.Context;
import android.os.Environment;
import com.byted.broadcast.lite.R;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: AnchorBacktrackFileUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private static final String a = "b";

    private static String b(Context context) {
        File externalCacheDir;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || (externalCacheDir = context2.getExternalCacheDir()) == null) {
            return null;
        }
        return externalCacheDir.getAbsolutePath();
    }

    public static String a(Context context) {
        try {
            String b = b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
            if (b == null) {
                return null;
            }
            String str = b + File.separator + "backtrack";
            if (a(str)) {
                return str;
            }
            return null;
        } catch (Exception e) {
            Logger.e(a, "get backtrack cache file path error: " + e.toString());
            return null;
        }
    }

    public static String a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return null;
            }
            String str2 = externalStorageDirectory.getAbsolutePath() + File.separator + context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_directory_name, "string", "ttlive_live_record_directory_name")) + File.separator + context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_backtrack_dir_name, "string", "ttlive_live_backtrack_dir_name"));
            if (!a(str2)) {
                return null;
            }
            return str2 + File.separator + str;
        } catch (Exception e) {
            Logger.e(a, "get backtrack file path error: " + e.toString());
            return null;
        }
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
}
