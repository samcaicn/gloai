package com.bytedance.android.live.core.utils;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class TTLiveFileProvider extends FileProvider {
    public static final String NAME = ".ttlive_provider";
    public static boolean useHostProvider = false;

    public static void initProvider(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        useHostProvider = true;
        com.bytedance.android.livesdk.utils.l.a(str);
    }

    public static Uri getUri(Context context, String str, File file) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (useHostProvider) {
            return com.bytedance.android.livesdk.utils.l.a(context2, file);
        }
        return ZeusTransformUtils.getUriForFile(context2, str, file, "com.byted.broadcast.lite");
    }
}
