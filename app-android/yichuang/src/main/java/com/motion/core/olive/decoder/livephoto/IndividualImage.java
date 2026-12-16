package com.motion.core.olive.decoder.livephoto;

import com.motion.core.utils.FileUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class IndividualImage {
    public String mime;
    public long offset;
    public String semantic;
    public long size;

    public IndividualImage() {
        this.mime = null;
        this.semantic = null;
        this.offset = 0L;
        this.size = 0L;
    }

    public IndividualImage(String mime, String semantic, long offset, long size) {
        this.mime = null;
        this.semantic = null;
        this.offset = 0L;
        this.size = 0L;
        this.mime = mime;
        this.semantic = semantic;
        this.offset = offset;
        this.size = size;
    }

    public InputStream getStream(InputStream livePhotoInputStream) {
        byte[] byteArray = FileUtils.sliceInputStream(livePhotoInputStream, this.offset, (int) this.size);
        if (byteArray == null) {
            return null;
        }
        return new ByteArrayInputStream(byteArray);
    }

    public String toString() {
        return "Image(\n            mime=" + this.mime + ", semantic=" + this.semantic + ", offset=" + this.offset + ", size=" + this.size + "\n            )";
    }
}
