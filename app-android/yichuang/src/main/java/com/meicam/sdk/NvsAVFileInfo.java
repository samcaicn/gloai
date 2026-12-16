package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsAVFileInfo {
    public static final int AUDIO_MAX_STREAM_COUNT = 4;
    public static final int AV_FILE_INFO_FLAGS_HAS_VIDEO_PART_IN_IMAGE = 1;
    public static final int AV_FILE_TYPE_AUDIO = 1;
    public static final int AV_FILE_TYPE_AUDIOVIDEO = 0;
    public static final int AV_FILE_TYPE_IMAGE = 2;
    public static final int AV_FILE_TYPE_UNKNOWN = -1;
    public static final int VIDEO_CODE_TYPE_AV1 = 11;
    public static final int VIDEO_CODE_TYPE_H264 = 1;
    public static final int VIDEO_CODE_TYPE_H265 = 2;
    public static final int VIDEO_CODE_TYPE_MJPEG = 9;
    public static final int VIDEO_CODE_TYPE_MPEG1 = 7;
    public static final int VIDEO_CODE_TYPE_MPEG2 = 8;
    public static final int VIDEO_CODE_TYPE_MPEG4 = 3;
    public static final int VIDEO_CODE_TYPE_ProRes = 12;
    public static final int VIDEO_CODE_TYPE_Unknown = 0;
    public static final int VIDEO_CODE_TYPE_VP8 = 4;
    public static final int VIDEO_CODE_TYPE_VP9 = 5;
    public static final int VIDEO_CODE_TYPE_WMV = 6;
    public NvsAudioStreamInfo[] m_audioStreamInfo = new NvsAudioStreamInfo[4];
    public long m_dataRate;
    public long m_duration;
    public ExtendsDataInfo m_extDataInfo;
    public int m_flags;
    public int m_numAudioStreams;
    public int m_numVideoStreams;
    public int m_type;
    public NvsVideoStreamInfo m_videoStreamInfo;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ExtendsDataInfo {
        public long length;
        public long offset;
    }

    public int getAVFileType() {
        return this.m_type;
    }

    public int getAudioStreamChannelCount(int i2) {
        if (i2 < this.m_numAudioStreams) {
            return this.m_audioStreamInfo[i2].channelCount;
        }
        return 0;
    }

    public boolean getAudioStreamCodecSupport(int i2) {
        if (i2 < this.m_numAudioStreams) {
            return this.m_audioStreamInfo[i2].codecSupported;
        }
        return false;
    }

    public int getAudioStreamCount() {
        return this.m_numAudioStreams;
    }

    public long getAudioStreamDuration(int i2) {
        if (i2 < this.m_numAudioStreams) {
            return this.m_audioStreamInfo[i2].duration;
        }
        return 0L;
    }

    public int getAudioStreamSampleRate(int i2) {
        if (i2 < this.m_numAudioStreams) {
            return this.m_audioStreamInfo[i2].sampleRate;
        }
        return 0;
    }

    public long getDataRate() {
        return this.m_dataRate;
    }

    public long getDuration() {
        return this.m_duration;
    }

    public ExtendsDataInfo getExtendsDataInfo() {
        return this.m_extDataInfo;
    }

    public int getFlags() {
        return this.m_flags;
    }

    public int getVideoCodecLevel(int i2) {
        if (i2 < this.m_numVideoStreams) {
            return this.m_videoStreamInfo.level;
        }
        return -1;
    }

    public int getVideoCodecProfile(int i2) {
        if (i2 < this.m_numVideoStreams) {
            return this.m_videoStreamInfo.profile;
        }
        return -1;
    }

    public int getVideoStreamCodecType(int i2) {
        if (i2 < this.m_numVideoStreams) {
            return this.m_videoStreamInfo.videoCodecType;
        }
        return 0;
    }

    public int getVideoStreamColorTranfer(int i2) {
        if (i2 < this.m_numVideoStreams) {
            return this.m_videoStreamInfo.colorTransfer;
        }
        return 0;
    }

    public int getVideoStreamComponentBitCount(int i2) {
        if (i2 < this.m_numVideoStreams) {
            return this.m_videoStreamInfo.componentBitCount;
        }
        return 8;
    }

    public int getVideoStreamCount() {
        return this.m_numVideoStreams;
    }

    public NvsSize getVideoStreamDimension(int i2) {
        NvsSize nvsSize = new NvsSize(0, 0);
        if (i2 < this.m_numVideoStreams) {
            NvsVideoStreamInfo nvsVideoStreamInfo = this.m_videoStreamInfo;
            nvsSize.width = nvsVideoStreamInfo.imageWidth;
            nvsSize.height = nvsVideoStreamInfo.imageHeight;
        }
        return nvsSize;
    }

    public long getVideoStreamDuration(int i2) {
        if (i2 < this.m_numVideoStreams) {
            return this.m_videoStreamInfo.duration;
        }
        return 0L;
    }

    public NvsRational getVideoStreamFrameRate(int i2) {
        NvsRational nvsRational = new NvsRational(1, 1);
        if (i2 < this.m_numVideoStreams) {
            NvsRational nvsRational2 = this.m_videoStreamInfo.frameRate;
            nvsRational.num = nvsRational2.num;
            nvsRational.den = nvsRational2.den;
        }
        return nvsRational;
    }

    public int getVideoStreamHDRType(int i2) {
        if (i2 < this.m_numVideoStreams) {
            return this.m_videoStreamInfo.hdrType;
        }
        return 0;
    }

    public NvsRational getVideoStreamPixelAspectRatio(int i2) {
        NvsRational nvsRational = new NvsRational(1, 1);
        if (i2 < this.m_numVideoStreams) {
            NvsRational nvsRational2 = this.m_videoStreamInfo.pixelAspectRatio;
            nvsRational.num = nvsRational2.num;
            nvsRational.den = nvsRational2.den;
        }
        return nvsRational;
    }

    public int getVideoStreamRotation(int i2) {
        if (i2 < this.m_numVideoStreams) {
            return this.m_videoStreamInfo.displayRotation;
        }
        return 0;
    }

    public void setAudioStreamInfo(int i2, NvsAudioStreamInfo nvsAudioStreamInfo) {
        if (i2 < this.m_numAudioStreams) {
            this.m_audioStreamInfo[i2] = nvsAudioStreamInfo;
        }
    }
}
