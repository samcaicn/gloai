package com.bytedance.android.monitorV2.webview.util;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.monitorV2.util.c;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.InputStream;

/* compiled from: MonitorJsUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static String a = "webview_monitor_js_file_v2/slardar_sdk.js";
    private static String b = "webview_monitor_js_file_v2/slardar_bridge.js";
    private static String c = "";
    private static String d = "";
    private static String e = "";
    private static String f = " javascript:( ";
    private static String g = " )() ";
    private static String h = " function(){ ";
    private static String i = " } ";

    public static String a(Context context, String str, String str2, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(c)) {
            if (TextUtils.isEmpty(str)) {
                c = a(context2, a, true);
            } else {
                c = a(context2, str, false);
            }
        }
        if (TextUtils.isEmpty(d)) {
            d = a(context2, b, true);
        }
        e = str2;
        if (str2 == null) {
            str2 = "";
        }
        e = str2;
        if (!z) {
            c = "";
            e = "";
            d = "";
        }
        return f + h + c + d + e + i + g;
    }

    private static String a(Context context, String str, boolean z) {
        InputStream fileInputStream;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        byte[] bArr = new byte[BytePatchException.ErrorCode.modifySameFile];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        InputStream inputStream = null;
        try {
            try {
                try {
                    if (z) {
                        fileInputStream = context2.getAssets().open(str);
                    } else {
                        fileInputStream = new FileInputStream(str);
                    }
                    inputStream = fileInputStream;
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                } catch (Exception e2) {
                    c.a(e2);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e3) {
                        c.a(e3);
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            c.a(e4);
        }
        return byteArrayOutputStream.toString();
    }
}
