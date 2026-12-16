package com.ss.android.videoshop.log;

import android.text.TextUtils;
import com.bytedance.common.utility.Logger;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.entity.PlayEntity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoLogger {
    public static final String MONITOR_PREF = "vs_";
    public static final String MONITOR_SERVICE_NAME = "video_shop_log";
    public static final String TAG = "VideoShop";
    private static a videoLoggerImpl;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(int i, String str, StackTraceElement[] stackTraceElementArr);

        void a(PlayEntity playEntity, String str, String str2);

        void a(String str, String str2);

        void a(String str, boolean z);

        void a(JSONObject jSONObject);

        void b(String str, String str2);

        void c(String str, String str2);

        void d(String str, String str2);

        void e(String str, String str2);
    }

    public static void setLoggerImpl(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (videoLoggerImpl == null) {
            videoLoggerImpl = aVar2;
        } else if (VideoShop.isDebug()) {
            throw new RuntimeException("LoggerImpl has been set");
        }
    }

    public static void writeVideoLog(String str) {
        writeVideoLog(str, true);
    }

    public static void reportVideoLog(PlayEntity playEntity, String str, String str2) {
        a aVar = videoLoggerImpl;
        if (aVar != null) {
            aVar.a(playEntity, str, str2);
        }
    }

    public static void writeVideoLog(String str, boolean z) {
        a aVar = videoLoggerImpl;
        if (aVar != null) {
            aVar.a(str, z);
        }
    }

    public static void reportVideoTrace(JSONObject jSONObject) {
        a aVar = videoLoggerImpl;
        if (aVar != null) {
            aVar.a(jSONObject);
        }
    }

    public static void onEvent(String str) {
        onEvent(str, "");
    }

    public static void onEvent(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d(MONITOR_SERVICE_NAME, str + ":" + str2);
    }

    public static void v(String str, String str2) {
        a aVar = videoLoggerImpl;
        if (aVar != null) {
            aVar.a(MONITOR_PREF + str, str2);
            return;
        }
        Logger.v(TAG, str + ":" + str2);
    }

    public static void d(String str, String str2) {
        a aVar = videoLoggerImpl;
        if (aVar != null) {
            aVar.b(MONITOR_PREF + str, str2);
            return;
        }
        Logger.d(TAG, str + ":" + str2);
    }

    public static void i(String str, String str2) {
        a aVar = videoLoggerImpl;
        if (aVar != null) {
            aVar.c(MONITOR_PREF + str, str2);
            return;
        }
        Logger.i(TAG, str + ":" + str2);
    }

    public static void w(String str, String str2) {
        a aVar = videoLoggerImpl;
        if (aVar != null) {
            aVar.d(MONITOR_PREF + str, str2);
            return;
        }
        Logger.w(TAG, str + ":" + str2);
    }

    public static void e(String str, String str2) {
        a aVar = videoLoggerImpl;
        if (aVar != null) {
            aVar.e(MONITOR_PREF + str, str2);
            return;
        }
        Logger.e(TAG, str + ":" + str2);
    }

    public static void stackTrace(String str, StackTraceElement[] stackTraceElementArr) {
        a aVar = videoLoggerImpl;
        if (aVar != null) {
            aVar.a(3, str, stackTraceElementArr);
        }
    }
}
