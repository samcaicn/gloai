package WV;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.util.Log;
import org.chromium.media.MediaCodecBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NB extends MediaCodec.Callback {
    public MediaCodecBridge a;

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        Log.e("cr_MediaCodecBridge", "MediaCodec.onCryptoError: " + cryptoException.getMessage());
        this.a.f(MediaCodecBridge.c(cryptoException));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        Log.e("cr_MediaCodecBridge", "MediaCodec.onError: " + codecException.getDiagnosticInfo());
        this.a.f(MediaCodecBridge.b(codecException));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        MediaCodecBridge mediaCodecBridge = this.a;
        synchronized (mediaCodecBridge) {
            if (mediaCodecBridge.j) {
                return;
            }
            mediaCodecBridge.m.add(new MediaCodecBridge.DequeueInputResult(0, i));
            mediaCodecBridge.e();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        MediaCodecBridge mediaCodecBridge = this.a;
        synchronized (mediaCodecBridge) {
            if (mediaCodecBridge.j) {
                return;
            }
            mediaCodecBridge.n.add(new MediaCodecBridge.DequeueOutputResult(0, i, bufferInfo.flags, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs));
            mediaCodecBridge.e();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        MediaCodecBridge mediaCodecBridge = this.a;
        synchronized (mediaCodecBridge) {
            mediaCodecBridge.n.add(new MediaCodecBridge.DequeueOutputResult(3, -1, 0, 0, 0, 0L));
            mediaCodecBridge.f.add(new MediaCodecBridge.MediaFormatWrapper(mediaFormat));
            mediaCodecBridge.e();
        }
    }
}
