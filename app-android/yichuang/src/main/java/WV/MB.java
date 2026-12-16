package WV;

import org.chromium.media.MediaCodecBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MB implements Runnable {
    public final int a;
    public final /* synthetic */ MediaCodecBridge b;

    public MB(MediaCodecBridge mediaCodecBridge, int i) {
        this.b = mediaCodecBridge;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaCodecBridge mediaCodecBridge = this.b;
        int i = this.a;
        synchronized (mediaCodecBridge) {
            if (mediaCodecBridge.l != i) {
                return;
            }
            mediaCodecBridge.j = false;
        }
    }
}
