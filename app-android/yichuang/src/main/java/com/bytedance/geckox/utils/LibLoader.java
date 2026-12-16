package com.bytedance.geckox.utils;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.librarian.Librarian;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LibLoader {
    private static Context sContext;

    public static void init(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            sContext = context2;
        }
    }

    public static void loadLib(String str) {
        Context context = sContext;
        if (context == null) {
            System.loadLibrary(str);
        } else {
            Librarian.loadLibraryForModule(str, context);
        }
    }
}
