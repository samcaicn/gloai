package com.tencent.liteav.videoconsumer.decoder;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.tencent.liteav.base.storage.PersistStorage;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoconsumer.consumer.ServerVideoConsumerConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class c implements Runnable {
    private final b a;

    private c(b bVar) {
        this.a = bVar;
    }

    public static Runnable a(b bVar) {
        return new c(bVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        b bVar = this.a;
        int i = 0;
        if (ServerVideoConsumerConfig.isHWHevcDecodeAllowed() && LiteavSystemInfo.getSystemOSVersionInt() >= 21) {
            MediaCodecList mediaCodecList = new MediaCodecList(0);
            boolean z = false;
            for (MediaCodecInfo mediaCodecInfo : mediaCodecList.getCodecInfos()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                if (!mediaCodecInfo.isEncoder()) {
                    int length = supportedTypes.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            String str = supportedTypes[i2];
                            if (str.contains("video/hevc")) {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                if (capabilitiesForType != null && (videoCapabilities = capabilitiesForType.getVideoCapabilities()) != null) {
                                    boolean areSizeAndRateSupported = videoCapabilities.areSizeAndRateSupported(DownloadErrorCode.ERROR_TTNET_NOT_MODIFIED, 1920, 30.0d);
                                    boolean areSizeAndRateSupported2 = videoCapabilities.areSizeAndRateSupported(1920, DownloadErrorCode.ERROR_TTNET_NOT_MODIFIED, 30.0d);
                                    LiteavLog.i("DecodeAbilityProvider", "got hevc decoder:%s, type:%s, supportPort= %b,supportLand=%b", mediaCodecInfo.getName(), str, Boolean.valueOf(areSizeAndRateSupported), Boolean.valueOf(areSizeAndRateSupported2));
                                    if (!areSizeAndRateSupported2 || !areSizeAndRateSupported) {
                                        MediaFormat mediaFormat = null;
                                        if (areSizeAndRateSupported2 || areSizeAndRateSupported) {
                                            if (!areSizeAndRateSupported2) {
                                                mediaFormat = MediaFormat.createVideoFormat("video/hevc", 1920, DownloadErrorCode.ERROR_TTNET_NOT_MODIFIED);
                                            } else if (!areSizeAndRateSupported) {
                                                mediaFormat = MediaFormat.createVideoFormat("video/hevc", DownloadErrorCode.ERROR_TTNET_NOT_MODIFIED, 1920);
                                            }
                                        }
                                        if (mediaFormat != null) {
                                            String findDecoderForFormat = mediaCodecList.findDecoderForFormat(mediaFormat);
                                            LiteavLog.i("DecodeAbilityProvider", "findDecoderForFormat hevc decodername:%s", findDecoderForFormat);
                                            if (findDecoderForFormat == null) {
                                            }
                                        }
                                    }
                                    z = true;
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                }
            }
            LiteavLog.i("DecodeAbilityProvider", "support hevc decoder:".concat(String.valueOf(z)));
            i = z ? 1 : 0;
        }
        PersistStorage persistStorage = new PersistStorage(PersistStorage.GLOBAL_DOMAIN);
        persistStorage.put("Liteav.Video.android.local.decoder.enable.hw.hevc", i);
        persistStorage.commit();
        synchronized (bVar) {
            bVar.a.c = b.a();
        }
    }
}
