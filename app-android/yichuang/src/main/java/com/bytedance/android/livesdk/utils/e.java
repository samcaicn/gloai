package com.bytedance.android.livesdk.utils;

import android.content.Context;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: AssetConfigHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {

    /* compiled from: AssetConfigHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a {
        public String a;
    }

    public static b a(String str) {
        if (!str.endsWith(File.separator)) {
            str = str + File.separator;
        }
        try {
            b bVar = (b) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(b(str + "config.json"), b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            bVar.a = str;
            return bVar;
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("ttlive_msg", e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074 A[Catch: IOException -> 0x0070, TRY_LEAVE, TryCatch #4 {IOException -> 0x0070, blocks: (B:38:0x006c, B:31:0x0074), top: B:37:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String b(java.lang.String r6) {
        /*
            java.lang.String r0 = "ttlive_msg"
            java.io.File r1 = new java.io.File
            r1.<init>(r6)
            boolean r1 = r1.exists()
            r2 = 0
            if (r1 == 0) goto L80
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4c
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4c
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L43
            java.lang.String r3 = "UTF-8"
            r6.<init>(r1, r3)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L43
            int r3 = r1.available()     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L69
            char[] r3 = new char[r3]     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L69
            r6.read(r3)     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L69
            r6.close()     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L69
            r1.close()     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L69
            r6.close()     // Catch: java.io.IOException -> L30
            r1.close()     // Catch: java.io.IOException -> L30
            goto L61
        L30:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            com.bytedance.android.live.core.b_.a.e(r0, r6)
            goto L61
        L39:
            r4 = move-exception
            goto L50
        L3b:
            r4 = move-exception
            r3 = r2
            goto L50
        L3e:
            r6 = move-exception
            r5 = r2
            r2 = r6
            r6 = r5
            goto L6a
        L43:
            r4 = move-exception
            r6 = r2
            r3 = r6
            goto L50
        L47:
            r6 = move-exception
            r1 = r2
            r2 = r6
            r6 = r1
            goto L6a
        L4c:
            r4 = move-exception
            r6 = r2
            r1 = r6
            r3 = r1
        L50:
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L69
            com.bytedance.android.live.core.b_.a.e(r0, r4)     // Catch: java.lang.Throwable -> L69
            if (r6 == 0) goto L5c
            r6.close()     // Catch: java.io.IOException -> L30
        L5c:
            if (r1 == 0) goto L61
            r1.close()     // Catch: java.io.IOException -> L30
        L61:
            if (r3 == 0) goto L80
            java.lang.String r2 = new java.lang.String
            r2.<init>(r3)
            goto L80
        L69:
            r2 = move-exception
        L6a:
            if (r6 == 0) goto L72
            r6.close()     // Catch: java.io.IOException -> L70
            goto L72
        L70:
            r6 = move-exception
            goto L78
        L72:
            if (r1 == 0) goto L7f
            r1.close()     // Catch: java.io.IOException -> L70
            goto L7f
        L78:
            java.lang.String r6 = r6.getMessage()
            com.bytedance.android.live.core.b_.a.e(r0, r6)
        L7f:
            throw r2
        L80:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.e.b(java.lang.String):java.lang.String");
    }

    /* compiled from: AssetConfigHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b extends a {

        @SerializedName("portrait")
        public String b;

        @SerializedName("landscape")
        public String c;

        public String a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (context2 == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConfiguration().orientation == 1 ? this.b : this.c);
            return sb.toString();
        }
    }
}
