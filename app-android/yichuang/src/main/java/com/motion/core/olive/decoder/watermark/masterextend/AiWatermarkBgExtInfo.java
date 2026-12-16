package com.motion.core.olive.decoder.watermark.masterextend;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class AiWatermarkBgExtInfo {
    public static final int BACKGROUND_PATH_MAX_LENGTH = 128;
    public static final int BG_COLOR_MAX_LENGTH = 16;
    private short mBackgroundType = -1;
    private String mBgColor = "";
    private String mBackgroundPath = "";

    public int byteLength() {
        return 146;
    }

    public ByteBuffer toByteBuffer() {
        ByteBuffer byteBuffer = ByteBuffer.allocate(byteLength());
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.putShort(this.mBackgroundType);
        byte[] bgByteArray = this.mBgColor.getBytes(StandardCharsets.UTF_8);
        byteBuffer.put(bgByteArray);
        byte[] bgPathByteArray = this.mBackgroundPath.getBytes(StandardCharsets.UTF_8);
        byteBuffer.put(bgPathByteArray);
        return byteBuffer;
    }

    public String toString() {
        return "AiWatermarkBackgroundInfo(backgroundType=" + ((int) this.mBackgroundType) + ", bgColor=" + this.mBgColor + ", backgroundPath=" + this.mBackgroundPath + ")";
    }

    public static AiWatermarkBgExtInfo buildFromByteBuffer(ByteBuffer byteBuffer) {
        AiWatermarkBgExtInfo aiWatermarkBgExtInfo = new AiWatermarkBgExtInfo();
        aiWatermarkBgExtInfo.mBackgroundType = byteBuffer.getShort();
        byte[] bgColorArray = new byte[16];
        byteBuffer.get(bgColorArray, 0, 16);
        aiWatermarkBgExtInfo.mBgColor = new String(bgColorArray, StandardCharsets.UTF_8);
        byte[] backgroundPathBuffer = new byte[128];
        byteBuffer.get(backgroundPathBuffer, 0, 128);
        aiWatermarkBgExtInfo.mBackgroundPath = new String(backgroundPathBuffer, StandardCharsets.UTF_8);
        return aiWatermarkBgExtInfo;
    }
}
