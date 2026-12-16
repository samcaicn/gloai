package org.chromium.media;

import WV.AbstractC1463mC;
import WV.PB;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MediaCodecBridgeBuilder {
    public static MediaCodecBridge createAudioDecoder(String str, MediaCrypto mediaCrypto, int i, int i2, byte[] bArr, byte[] bArr2, byte[] bArr3, boolean z, boolean z2) {
        try {
            Log.i("cr_MediaCodecBridge", "create MediaCodec audio decoder, mime " + str);
            boolean z3 = false;
            PB b = MediaCodecUtil.b(str, 0, mediaCrypto);
            MediaCodec mediaCodec = b.a;
            if (mediaCodec == null) {
                return null;
            }
            MediaCodecBridge mediaCodecBridge = new MediaCodecBridge(mediaCodec, b.c, z2);
            MediaFormat createAudioFormat = MediaFormat.createAudioFormat(str, i, i2);
            AbstractC1463mC.c(createAudioFormat, new byte[][]{bArr, bArr2, bArr3});
            if (z) {
                createAudioFormat.setInteger("is-adts", 1);
            }
            try {
                try {
                    mediaCodec.configure(createAudioFormat, (Surface) null, mediaCrypto, 0);
                    z3 = true;
                } catch (IllegalArgumentException e) {
                    Log.e("cr_MediaCodecBridge", "Cannot configure the audio codec", e);
                } catch (Exception e2) {
                    Log.e("cr_MediaCodecBridge", "Cannot configure the audio codec", e2);
                }
            } catch (MediaCodec.CryptoException e3) {
                Log.e("cr_MediaCodecBridge", "Cannot configure the audio codec: DRM error", e3);
            } catch (IllegalStateException e4) {
                Log.e("cr_MediaCodecBridge", "Cannot configure the audio codec", e4);
            }
            if (!z3) {
                return null;
            }
            if (!mediaCodecBridge.h()) {
                mediaCodecBridge.release();
                return null;
            }
            return mediaCodecBridge;
        } catch (Exception e5) {
            Log.e("cr_MediaCodecBridge", "Failed to create MediaCodec audio decoder: " + str, e5);
            return null;
        }
    }

    public static MediaCodecBridge createVideoDecoder(String str, int i, MediaCrypto mediaCrypto, int i2, int i3, Surface surface, byte[] bArr, byte[] bArr2, HdrMetadata hdrMetadata, boolean z, boolean z2, boolean z3, String str2, int i4) {
        PB b;
        boolean z4;
        String str3;
        int i5;
        int i6;
        HdrMetadata hdrMetadata2;
        int i7;
        byte[][] bArr3;
        try {
            Log.i("cr_MediaCodecBridge", "create MediaCodec video decoder, mime " + str + ", decoder name " + str2 + ", block_model=" + z3);
            if (!str2.isEmpty()) {
                b = new PB();
                try {
                    MediaCodec createByCodecName = MediaCodec.createByCodecName(str2);
                    b.a = createByCodecName;
                    b.b = MediaCodecUtil.a(createByCodecName, str);
                } catch (Exception e) {
                    Log.e("cr_MediaCodecUtil", "Failed to create MediaCodec by decoder name ".concat(str2), e);
                    b.a = null;
                }
            } else {
                b = MediaCodecUtil.b(str, i, mediaCrypto);
            }
            MediaCodec mediaCodec = b.a;
            if (mediaCodec != null) {
                MediaCodecBridge mediaCodecBridge = new MediaCodecBridge(mediaCodec, b.c, z2);
                byte[][] bArr4 = {bArr, bArr2};
                int i8 = 0;
                if (b.b && z) {
                    z4 = true;
                    str3 = str;
                    i6 = i3;
                    hdrMetadata2 = hdrMetadata;
                    i7 = i4;
                    bArr3 = bArr4;
                    i5 = i2;
                } else {
                    z4 = false;
                    str3 = str;
                    i5 = i2;
                    i6 = i3;
                    hdrMetadata2 = hdrMetadata;
                    i7 = i4;
                    bArr3 = bArr4;
                }
                MediaFormat b2 = AbstractC1463mC.b(str3, i5, i6, bArr3, hdrMetadata2, z4, i7);
                if (z3) {
                    i8 = 2;
                }
                if (mediaCodecBridge.a(b2, surface, mediaCrypto, i8)) {
                    if (!mediaCodecBridge.h()) {
                        mediaCodecBridge.release();
                    } else {
                        return mediaCodecBridge;
                    }
                }
            }
        } catch (Exception e2) {
            Log.e("cr_MediaCodecBridge", "Failed to create MediaCodec video decoder: " + str + ", codecType: " + i, e2);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [WV.OB, org.chromium.media.MediaCodecBridge] */
    public static MediaCodecBridge createVideoEncoder(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        MediaCodecBridge mediaCodecBridge;
        PB pb = new PB();
        try {
            Log.i("cr_MediaCodecBridge", "create MediaCodec video encoder, mime " + str);
            pb = MediaCodecUtil.c(str);
        } catch (Exception e) {
            Log.e("cr_MediaCodecBridge", "Failed to create MediaCodec video encoder: " + str, e);
        }
        if (pb.a != null) {
            int i8 = 0;
            if (str.equals("video/avc")) {
                ?? mediaCodecBridge2 = new MediaCodecBridge(pb.a, pb.c, false);
                mediaCodecBridge2.r = new SparseArray();
                mediaCodecBridge = mediaCodecBridge2;
            } else {
                mediaCodecBridge = new MediaCodecBridge(pb.a, pb.c, false);
            }
            int i9 = pb.c;
            if (i9 != 0) {
                if (i9 == 1) {
                    i8 = 30;
                }
            } else {
                i8 = Math.min(i5, 30);
            }
            boolean z = pb.b;
            MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, i, i2);
            createVideoFormat.setInteger("bitrate", i4);
            createVideoFormat.setInteger("frame-rate", i8);
            createVideoFormat.setInteger("i-frame-interval", i6);
            createVideoFormat.setInteger("color-format", i7);
            createVideoFormat.setInteger("bitrate-mode", i3);
            AbstractC1463mC.a(createVideoFormat, z);
            if (mediaCodecBridge.a(createVideoFormat, null, null, 1)) {
                if (!mediaCodecBridge.h()) {
                    mediaCodecBridge.release();
                    return null;
                }
                return mediaCodecBridge;
            }
        }
        return null;
    }
}
