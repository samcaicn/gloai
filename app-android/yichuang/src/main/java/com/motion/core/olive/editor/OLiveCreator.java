package com.motion.core.olive.editor;

import android.content.Context;
import android.util.Log;
import com.motion.core.olive.editor.creator.JpegOLiveCreatorImpl;
import com.motion.core.olive.editor.utils.FileTypeUtils;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface OLiveCreator {
    public static final String TAG = "${AppConst.TAG}OLiveCreator";

    int setVideoData(InputStream inputStream, String str, long j, String str2);

    static OLiveCreator create(Context context, String filePath) {
        if (FileTypeUtils.isJpegFile(filePath)) {
            return new JpegOLiveCreatorImpl(context, filePath);
        }
        Log.w(TAG, "do not support this mime type");
        return null;
    }
}
