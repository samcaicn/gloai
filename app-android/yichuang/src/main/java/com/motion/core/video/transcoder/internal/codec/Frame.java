package com.motion.core.video.transcoder.internal.codec;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Frame {
    public final ByteBuffer buffer;
    public final MediaCodec.BufferInfo bufferInfo;
    public final int tag;

    public Frame(int tag, ByteBuffer buffer, MediaCodec.BufferInfo bufferInfo) {
        this.tag = tag;
        this.buffer = buffer;
        if (bufferInfo == null) {
            this.bufferInfo = new MediaCodec.BufferInfo();
        } else {
            this.bufferInfo = bufferInfo;
        }
    }
}
