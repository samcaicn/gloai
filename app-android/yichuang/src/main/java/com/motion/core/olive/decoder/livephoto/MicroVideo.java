package com.motion.core.olive.decoder.livephoto;

import com.motion.core.utils.FileUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MicroVideo {
    public long length;
    public String mime;
    public long offset;
    public long realLength;
    public long videoEndUs;
    public long videoStartUs;

    public MicroVideo() {
        this.mime = null;
        this.offset = 0L;
        this.length = 0L;
        this.realLength = 0L;
        this.videoStartUs = 0L;
        this.videoEndUs = 0L;
    }

    public MicroVideo(String mime, long offset, long length, long realLength, long videoStartUs, long videoEndUs) {
        this.mime = null;
        this.offset = 0L;
        this.length = 0L;
        this.realLength = 0L;
        this.videoStartUs = 0L;
        this.videoEndUs = 0L;
        this.mime = mime;
        this.offset = offset;
        this.length = length;
        this.realLength = realLength;
        this.videoStartUs = videoStartUs;
        this.videoEndUs = videoEndUs;
    }

    public final InputStream getVideoStream(InputStream livePhotoInputStream) {
        byte[] byteArray = FileUtils.sliceInputStream(livePhotoInputStream, this.offset, (int) this.length);
        if (byteArray == null) {
            return null;
        }
        return new ByteArrayInputStream(byteArray);
    }

    public String toString() {
        return "MicroVideo(\n            mime=" + this.mime + ", offset=" + this.offset + ", length=" + this.length + ", realLength=" + this.realLength + ", videoStartUs=" + this.videoStartUs + ", videoEndUs=" + this.videoEndUs + "\n            )";
    }
}
