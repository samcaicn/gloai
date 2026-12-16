package WV;

import android.content.res.AssetFileDescriptor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2187xX {
    public static void a(AssetFileDescriptor assetFileDescriptor, boolean z) {
        if (assetFileDescriptor.getStartOffset() >= 0) {
            if (assetFileDescriptor.getLength() != -1 && assetFileDescriptor.getLength() < 0) {
                throw new IllegalArgumentException("AssetFileDescriptor should have valid length");
            }
            if (assetFileDescriptor.getDeclaredLength() != -1 && assetFileDescriptor.getDeclaredLength() < 0) {
                throw new IllegalArgumentException("AssetFileDescriptor should have valid declared length");
            }
            if (assetFileDescriptor.getLength() == -1 && assetFileDescriptor.getStartOffset() != 0) {
                throw new UnsupportedOperationException("AssetFileDescriptor offset should be 0 for unknown length");
            }
            if (!z && assetFileDescriptor.getLength() == -1) {
                throw new UnsupportedOperationException("AssetFileDescriptor should have known length");
            }
            return;
        }
        throw new IllegalArgumentException("AssetFileDescriptor offset should be >= 0");
    }
}
