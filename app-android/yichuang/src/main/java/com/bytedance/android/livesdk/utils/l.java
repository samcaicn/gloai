package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;

/* compiled from: CommonUriParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    static String[] a = {"com.google.android.packageinstaller", "com.android.hwcamera", "com.android.gallery3d"};
    static final b b;
    private static String c = "com.ss.android.uri.key";

    /* compiled from: CommonUriParser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    interface b {
        Uri a(Context context, File file);
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c = str;
    }

    static {
        if (Build.VERSION.SDK_INT < 24) {
            b = new a();
        } else {
            b = new c();
        }
    }

    /* compiled from: CommonUriParser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class c implements b {
        c() {
        }

        @Override // com.bytedance.android.livesdk.utils.l.b
        public Uri a(Context context, File file) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Uri uri = null;
            if (context2 == null || file == null) {
                return null;
            }
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    e.printStackTrace();
                    throw new IllegalStateException("UriParser parse error, the file can't create" + file.toString());
                }
            }
            try {
                uri = ZeusTransformUtils.getUriForFile(context2, l.c, file, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                a(context2, uri);
                return uri;
            } catch (Throwable th) {
                Log.e("CommonUriParser", th.toString());
                return uri;
            }
        }

        private static void a(Context context, Uri uri) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (context2 == null || uri == null) {
                return;
            }
            for (String str : l.a) {
                ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).grantUriPermission(str, uri, 1);
                ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).grantUriPermission(str, uri, 2);
            }
        }
    }

    /* compiled from: CommonUriParser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class a implements b {
        a() {
        }

        @Override // com.bytedance.android.livesdk.utils.l.b
        public Uri a(Context context, File file) {
            if (file == null) {
                return null;
            }
            return Uri.fromFile(file);
        }
    }

    public static Uri a(Context context, File file) {
        return b.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), file);
    }
}
