package org.chromium.base;

import WV.AbstractC0416Qb;
import WV.AbstractC0721ah;
import WV.AbstractC1960u;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ApkAssets {
    public static String a;

    public static long[] open(String str, String str2) {
        boolean z;
        if (Arrays.binarySearch(AbstractC0416Qb.a, str) >= 0) {
            str = AbstractC1960u.a(str, "+com.google.android.webview+");
        }
        AssetFileDescriptor assetFileDescriptor = null;
        a = null;
        try {
            try {
                Context context = AbstractC0721ah.a;
                if (!TextUtils.isEmpty(str2)) {
                    if (BundleUtils.isBundle() && BundleUtils.c(str2) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        context = BundleUtils.a(str2);
                    }
                }
                assetFileDescriptor = context.getAssets().openNonAssetFd(str);
                long[] jArr = {assetFileDescriptor.getParcelFileDescriptor().detachFd(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength()};
                try {
                    assetFileDescriptor.close();
                    return jArr;
                } catch (IOException e) {
                    Log.e("cr_ApkAssets", "Unable to close AssetFileDescriptor", e);
                    return jArr;
                }
            } catch (Throwable th) {
                if (assetFileDescriptor != null) {
                    try {
                        assetFileDescriptor.close();
                    } catch (IOException e2) {
                        Log.e("cr_ApkAssets", "Unable to close AssetFileDescriptor", e2);
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            a = "Error while loading asset " + str + " from " + str2 + ": " + String.valueOf(e3);
            if (!TextUtils.isEmpty(e3.getMessage()) && !e3.getMessage().equals(str)) {
                Log.e("cr_ApkAssets", a);
            }
            long[] jArr2 = {-1, -1, -1};
            if (assetFileDescriptor != null) {
                try {
                    assetFileDescriptor.close();
                } catch (IOException e4) {
                    Log.e("cr_ApkAssets", "Unable to close AssetFileDescriptor", e4);
                }
            }
            return jArr2;
        }
    }

    public static String takeLastErrorString() {
        String str = a;
        a = null;
        return str;
    }
}
