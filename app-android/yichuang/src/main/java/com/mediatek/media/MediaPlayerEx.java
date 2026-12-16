package com.mediatek.media;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class MediaPlayerEx {
    private static final String CLASS_NAME = "android.media.MediaPlayer";
    private static final String METHOD_NAME = "setContext";
    private static final String TAG = "MediaPlayerEx";
    private static Method sSetContext;

    static {
        try {
            sSetContext = Class.forName(CLASS_NAME).getDeclaredMethod(METHOD_NAME, Context.class);
            if (sSetContext != null) {
                sSetContext.setAccessible(true);
            }
        } catch (ClassNotFoundException e) {
            Log.e("@M_MediaPlayerEx", "ClassNotFoundException: " + e);
        } catch (NoSuchMethodException e2) {
            Log.e("@M_MediaPlayerEx", "NoSuchMethodException: " + e2);
        }
    }
}
