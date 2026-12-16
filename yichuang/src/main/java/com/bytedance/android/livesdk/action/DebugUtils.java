package com.bytedance.android.livesdk.action;

import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import com.bytedance.android.livesdk.widget.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DebugUtils {
    public static final String TAG = "LiveAction";
    private static boolean debug = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void i(String str) {
        if (debug) {
            Log.i(TAG, str);
        }
    }

    static void w(String str) {
        if (debug) {
            Log.w(TAG, str);
        }
    }

    static void w(String str, Throwable th) {
        if (debug) {
            Log.w(TAG, str, th);
            Log.w(TAG, "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    static void e(String str) {
        if (debug) {
            Log.e(TAG, str);
        }
    }

    static void e(String str, Throwable th) {
        if (debug) {
            Log.e(TAG, str, th);
            Log.e(TAG, "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    public static void showDebugInfoDialog(Context context, String str, String str2) {
        new j.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).a(str).b(str2).a(2, "确定", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.action.-$$Lambda$DebugUtils$N_7wURd4EwChVgeOf9Lw6yOGwUA
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }).a().show();
    }
}
