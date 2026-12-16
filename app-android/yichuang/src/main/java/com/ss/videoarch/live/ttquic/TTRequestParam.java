package com.ss.videoarch.live.ttquic;

import com.ss.ttm.player.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TTRequestParam {
    public static final int Crypto_Protocol_QUIC = 1;
    public static final int Crypto_Protocol_TLS_1_3 = 2;
    public static final int HTTP1X_VERSION = 1;
    public static final int HTTP2_VERSION = 2;
    public static final int HTTP3_VERSION = 3;
    public static final int LowProtocol_QUIC = 2;
    public static final int LowProtocol_TCP = 0;
    public static final int LowProtocol_TLS = 1;
    public static final int QUIC_VERSION_39 = 39;
    public static final int QUIC_VERSION_43 = 43;
    public static final int QUIC_VERSION_44 = 44;
    public static final int TT_DISABLE = 0;
    public static final int TT_ENABLE = 1;
    public String url = "";
    public int httpVersion = 2;
    public int lowProtocol = 2;
    public int quicVersion = 43;
    public int cryptoProtocol = 1;
    public int enableCertVerify = 1;
    public int httpCacheMaxAgeSec = MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PREDICT_VIDEO_BITRATE;
    public int openTimeoutMs = 10000;
    public int readTimeoutMs = 5000;
    public int cmafEnableFastOpen = 1;
    public int cmafStartSegOffset = 1;
    public String quicSCFGAddr = "";

    public String toString() {
        return "TTRequestParam{url='" + this.url + "', httpVersion=" + this.httpVersion + ", lowProtocol=" + this.lowProtocol + ", quicVersion=" + this.quicVersion + ", cryptoProtocol=" + this.cryptoProtocol + ", enableCertVerify=" + this.enableCertVerify + ", httpCacheMaxAgeSec=" + this.httpCacheMaxAgeSec + ", openTimeoutMs=" + this.openTimeoutMs + ", readTimeoutMs=" + this.readTimeoutMs + ", cmafEnableFastOpen=" + this.cmafEnableFastOpen + ", cmafStartSegOffset=" + this.cmafStartSegOffset + ", quicSCFGAddr='" + this.quicSCFGAddr + "'}";
    }
}
