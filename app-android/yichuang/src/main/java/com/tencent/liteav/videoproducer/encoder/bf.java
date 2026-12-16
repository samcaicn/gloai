package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videobase.base.TakeSnapshotListener;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef;
import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface bf {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface a extends VideoEncoderDef.VideoEncoderDataListener {
        void onEncodeError(String str);

        void onRequestRestart();

        void onRpsFrameRateChanged(boolean z, int i);
    }

    void ackRPSRecvFrameIndex(int i, int i2);

    void encodeFrame(PixelFrame pixelFrame);

    VideoEncodeParams getEncodeParams();

    VideoEncoderDef.a getEncoderType();

    void initialize();

    void restartIDRFrame();

    void setBitrate(int i);

    void setFps(int i);

    void setRPSIFrameFPS(int i);

    void setRPSNearestREFSize(int i);

    void setServerConfig(ServerVideoProducerConfig serverVideoProducerConfig);

    void signalEndOfStream();

    boolean start(VideoEncodeParams videoEncodeParams, a aVar);

    void stop();

    void takeSnapshot(TakeSnapshotListener takeSnapshotListener);

    void uninitialize();
}
