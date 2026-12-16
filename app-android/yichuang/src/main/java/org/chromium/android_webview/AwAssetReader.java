package org.chromium.android_webview;

import WV.AbstractC0721ah;
import WV.AbstractC1427le;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwAssetReader {
    public static long[] open(String str) {
        AssetFileDescriptor assetFileDescriptor = null;
        try {
            try {
                assetFileDescriptor = AbstractC1427le.b(AbstractC0721ah.a).getAssets().openNonAssetFd(str);
                long[] jArr = {assetFileDescriptor.getParcelFileDescriptor().detachFd(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength()};
                try {
                    assetFileDescriptor.close();
                    return jArr;
                } catch (IOException e) {
                    Log.e("cr_AwAssetReader", "Unable to close AssetFileDescriptor", e);
                    return jArr;
                }
            } catch (IOException e2) {
                Log.e("cr_AwAssetReader", "Error while loading asset " + str + ": " + String.valueOf(e2));
                long[] jArr2 = {-1, -1, -1};
                if (assetFileDescriptor != null) {
                    try {
                        assetFileDescriptor.close();
                    } catch (IOException e3) {
                        Log.e("cr_AwAssetReader", "Unable to close AssetFileDescriptor", e3);
                    }
                }
                return jArr2;
            }
        } catch (Throwable th) {
            if (assetFileDescriptor != null) {
                try {
                    assetFileDescriptor.close();
                } catch (IOException e4) {
                    Log.e("cr_AwAssetReader", "Unable to close AssetFileDescriptor", e4);
                }
            }
            throw th;
        }
    }
}
