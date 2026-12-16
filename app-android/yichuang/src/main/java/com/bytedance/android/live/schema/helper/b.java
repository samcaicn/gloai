package com.bytedance.android.live.schema.helper;

import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.core.utils.au;

/* compiled from: ParsingUriParamHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0007, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.net.Uri r2, java.lang.String r3) {
        /*
            r0 = 0
            if (r2 != 0) goto L9
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L11
            if (r1 != 0) goto L17
        L9:
            java.lang.String r2 = r2.getQueryParameter(r3)     // Catch: java.lang.Throwable -> L11
            if (r2 == 0) goto L10
            r0 = 1
        L10:
            return r0
        L11:
            r2 = move-exception
            java.lang.String r3 = "ParsingUriParamHelper"
            com.bytedance.android.live.core.b.a.b(r3, r2)
        L17:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.schema.helper.b.a(android.net.Uri, java.lang.String):boolean");
    }

    public static String b(Uri uri, String str) {
        if (uri != null && !TextUtils.isEmpty(str)) {
            try {
                return uri.getQueryParameter(str);
            } catch (Throwable th) {
                a.b("ParsingUriParamHelper", th);
            }
        }
        return null;
    }

    public static int a(String str, int i, boolean z, String str2) {
        try {
            return Color.parseColor(str);
        } catch (Throwable th) {
            if (z) {
                au.a("[error] schemaName = " + str2 + " colorStr=" + str);
            }
            a.b("ParsingUriParamHelper", th);
            return i;
        }
    }

    public static Uri a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Uri.parse(str);
        } catch (Throwable th) {
            a.b("ParsingUriParamHelper", th);
            return null;
        }
    }
}
