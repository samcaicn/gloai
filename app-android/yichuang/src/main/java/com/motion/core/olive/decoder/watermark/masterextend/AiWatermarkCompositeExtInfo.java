package com.motion.core.olive.decoder.watermark.masterextend;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AiWatermarkCompositeExtInfo {
    public static final int OVERLAY_POSITION_BOTTOM_CENTER = 3;
    public static final int OVERLAY_TEXT_SIZE_MIDDLE = 1;
    private short mTextSize = -1;
    private short mPosition = -1;

    public int byteLength() {
        return 4;
    }

    public ByteBuffer toByteBuffer() {
        ByteBuffer byteBuffer = ByteBuffer.allocate(byteLength());
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.putShort(this.mTextSize);
        byteBuffer.putShort(this.mPosition);
        return byteBuffer;
    }

    public String toString() {
        return "AiWatermarkCompositeExtInfo(textSize=" + ((int) this.mTextSize) + ", position=" + ((int) this.mPosition) + ")";
    }

    public static AiWatermarkCompositeExtInfo buildFromByteBuffer(ByteBuffer byteBuffer) {
        AiWatermarkCompositeExtInfo compositeExtInfo = new AiWatermarkCompositeExtInfo();
        short textSize = byteBuffer.getShort();
        if (textSize == -1) {
            compositeExtInfo.mTextSize = (short) 1;
        } else {
            compositeExtInfo.mTextSize = textSize;
        }
        short position = byteBuffer.getShort();
        if (position == -1) {
            compositeExtInfo.mPosition = (short) 3;
        } else {
            compositeExtInfo.mPosition = position;
        }
        return compositeExtInfo;
    }
}
