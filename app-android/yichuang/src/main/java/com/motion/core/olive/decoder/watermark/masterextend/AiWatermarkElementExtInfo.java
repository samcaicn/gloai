package com.motion.core.olive.decoder.watermark.masterextend;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AiWatermarkElementExtInfo {
    public static final int AI_CONTENT_MAX_LENGTH = 512;
    public static final int BITMAP_NAME_MAX_LENGTH = 256;
    public static final int CONTENT_MAX_LENGTH = 512;
    private String mAiContent;
    private String mBitmap;
    private short mBitmapType;
    private String mContent;
    private int mElementId;
    private String mLogoResName;
    private short mTextSource;
    private boolean mVisible;

    private AiWatermarkElementExtInfo(Builder builder) {
        this.mVisible = true;
        this.mElementId = builder.mElementId;
        this.mTextSource = builder.mTextSource;
        this.mContent = builder.mContent;
        this.mAiContent = builder.mAiContent;
        this.mLogoResName = builder.mLogoResName;
        this.mBitmapType = builder.mBitmapType;
        this.mBitmap = builder.mBitmap;
        this.mVisible = builder.mVisible;
    }

    public int byteCount() {
        return 1545;
    }

    public ByteBuffer toByteBuffer() {
        ByteBuffer allocate = ByteBuffer.allocate(byteCount());
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(this.mElementId);
        allocate.putShort(this.mTextSource);
        allocate.put(this.mContent.getBytes(StandardCharsets.UTF_8));
        allocate.put(this.mAiContent.getBytes(StandardCharsets.UTF_8));
        allocate.put(this.mLogoResName.getBytes(StandardCharsets.UTF_8));
        allocate.putShort(this.mBitmapType);
        allocate.put(this.mBitmap.getBytes(StandardCharsets.UTF_8));
        allocate.put(this.mVisible ? (byte) 1 : (byte) 0);
        return allocate;
    }

    public String toString() {
        return "AiWatermarkElementExtInfo(elementId=" + this.mElementId + ", textSource=" + ((int) this.mTextSource) + ", content=" + this.mContent + ", aiContent=" + this.mAiContent + ", logoResName=" + this.mLogoResName + ", bitmapType=" + ((int) this.mBitmapType) + ", bitmap=" + this.mBitmap + ", visible=" + this.mVisible + ")";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private int mElementId = 0;
        private short mTextSource = 0;
        private String mContent = "";
        private String mAiContent = "";
        private String mLogoResName = "";
        private short mBitmapType = 0;
        private String mBitmap = "";
        private boolean mVisible = true;

        public Builder setElementId(int elementId) {
            this.mElementId = elementId;
            return this;
        }

        public Builder setTextSource(short textSource) {
            this.mTextSource = textSource;
            return this;
        }

        public Builder setContent(String content) {
            this.mContent = content;
            return this;
        }

        public Builder setAiContent(String aiContent) {
            this.mAiContent = aiContent;
            return this;
        }

        public Builder setLogoResName(String logoResName) {
            this.mLogoResName = logoResName;
            return this;
        }

        public Builder setBitmapType(short bitmapType) {
            this.mBitmapType = bitmapType;
            return this;
        }

        public Builder setBitmap(String bitmap) {
            this.mBitmap = bitmap;
            return this;
        }

        public Builder setVisible(boolean visible) {
            this.mVisible = visible;
            return this;
        }

        public AiWatermarkElementExtInfo build() {
            return new AiWatermarkElementExtInfo(this);
        }
    }

    public static AiWatermarkElementExtInfo buildFromByteBuffer(ByteBuffer byteBuffer) {
        Builder builder = new Builder();
        builder.setElementId(byteBuffer.getInt());
        builder.setTextSource(byteBuffer.getShort());
        byte[] contentArray = new byte[512];
        byteBuffer.get(contentArray, 0, 512);
        builder.setContent(new String(contentArray, StandardCharsets.UTF_8));
        byte[] aiContentArray = new byte[512];
        byteBuffer.get(aiContentArray, 0, 512);
        builder.setAiContent(new String(aiContentArray, StandardCharsets.UTF_8));
        byte[] logoResNameArray = new byte[256];
        byteBuffer.get(logoResNameArray, 0, 256);
        builder.setLogoResName(new String(logoResNameArray, StandardCharsets.UTF_8));
        builder.setBitmapType(byteBuffer.getShort());
        byte[] bitmapArray = new byte[256];
        byteBuffer.get(bitmapArray, 0, 256);
        builder.setBitmap(new String(bitmapArray, StandardCharsets.UTF_8));
        builder.setVisible(byteBuffer.get() == 1);
        return builder.build();
    }
}
