package com.motion.core.olive.decoder.watermark.masterextend;

import android.graphics.RectF;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AiWatermarkBitmapExtInfo {
    private static final int DISPLAY_RECT_SIZE = 4;
    private final AiWatermarkCompositeExtInfo mAiWatermarkCompositeExtInfo;
    private final ArrayList<AiWatermarkElementExtInfo> mElementInfos;
    private final int mElementNum;
    private final byte[] mOverlayBitmap;
    private final int mOverlayBitmapLength;
    private final byte[] mOverlayCaptureBitmap;
    private final int mOverlayCaptureBitmapLength;
    private final RectF mOverlayDisplayRectF;

    private AiWatermarkBitmapExtInfo(Builder builder) {
        this.mElementNum = builder.mElementNum;
        this.mElementInfos = builder.mElementInfos;
        this.mOverlayDisplayRectF = builder.mOverlayDisplayRectF;
        this.mOverlayBitmapLength = builder.mOverlayBitmapLength;
        this.mOverlayBitmap = builder.mOverlayBitmap;
        this.mOverlayCaptureBitmapLength = builder.mOverlayCaptureBitmapLength;
        this.mOverlayCaptureBitmap = builder.mOverlayCaptureBitmap;
        this.mAiWatermarkCompositeExtInfo = builder.mAiWatermarkCompositeExtInfo;
    }

    public int byteLength() {
        if (this.mElementInfos == null || this.mElementInfos.isEmpty()) {
            return this.mAiWatermarkCompositeExtInfo.byteLength() + 12 + (this.mOverlayBitmap != null ? this.mOverlayBitmap.length : 0) + (this.mOverlayCaptureBitmap != null ? this.mOverlayCaptureBitmap.length : 0) + 16;
        }
        int elementInfoByteCount = 0;
        Iterator<AiWatermarkElementExtInfo> it = this.mElementInfos.iterator();
        while (it.hasNext()) {
            AiWatermarkElementExtInfo elementInfo = it.next();
            elementInfoByteCount += elementInfo.byteCount();
        }
        return elementInfoByteCount + 12 + this.mAiWatermarkCompositeExtInfo.byteLength() + (this.mOverlayBitmap != null ? this.mOverlayBitmap.length : 0) + (this.mOverlayCaptureBitmap != null ? this.mOverlayCaptureBitmap.length : 0) + 16;
    }

    public byte[] getOverlayCaptureBitmap() {
        return this.mOverlayCaptureBitmap;
    }

    public ByteBuffer toByteBuffer() {
        ByteBuffer byteBuffer = ByteBuffer.allocate(byteLength());
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.putInt(this.mElementNum);
        if (this.mElementNum > 0) {
            Iterator<AiWatermarkElementExtInfo> it = this.mElementInfos.iterator();
            while (it.hasNext()) {
                AiWatermarkElementExtInfo elementInfo = it.next();
                byteBuffer.put(elementInfo.toByteBuffer().array());
            }
        }
        byteBuffer.putFloat(this.mOverlayDisplayRectF.left);
        byteBuffer.putFloat(this.mOverlayDisplayRectF.top);
        byteBuffer.putFloat(this.mOverlayDisplayRectF.right);
        byteBuffer.putFloat(this.mOverlayDisplayRectF.bottom);
        if (this.mOverlayBitmap == null) {
            byteBuffer.putInt(0);
        } else {
            byteBuffer.putInt(this.mOverlayBitmapLength);
            byteBuffer.put(ByteBuffer.wrap(this.mOverlayBitmap).order(ByteOrder.LITTLE_ENDIAN).array());
        }
        if (this.mOverlayCaptureBitmap == null) {
            byteBuffer.putInt(0);
        } else {
            byteBuffer.putInt(this.mOverlayCaptureBitmapLength);
            byteBuffer.put(ByteBuffer.wrap(this.mOverlayCaptureBitmap).order(ByteOrder.LITTLE_ENDIAN).array());
        }
        byteBuffer.put(this.mAiWatermarkCompositeExtInfo.toByteBuffer().array());
        return byteBuffer;
    }

    public String toString() {
        return "AiWatermarkBitmapExtInfo(elementNum=" + this.mElementNum + ", elementInfos=" + this.mElementInfos + ", overlayDisplayRectF=" + this.mOverlayDisplayRectF + ", overlayBitmapLength=" + this.mOverlayBitmapLength + ", overlayBitmap=" + Arrays.toString(this.mOverlayBitmap) + ", overlayCaptureBitmapLength=" + this.mOverlayCaptureBitmapLength + ", overlayCaptureBitmap=" + Arrays.toString(this.mOverlayCaptureBitmap) + ", aiWatermarkCompositeExtInfo=" + this.mAiWatermarkCompositeExtInfo + ")";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private int mElementNum = 0;
        private ArrayList<AiWatermarkElementExtInfo> mElementInfos = null;
        private RectF mOverlayDisplayRectF = new RectF();
        private int mOverlayBitmapLength = 0;
        private byte[] mOverlayBitmap = null;
        private int mOverlayCaptureBitmapLength = 0;
        private byte[] mOverlayCaptureBitmap = null;
        private AiWatermarkCompositeExtInfo mAiWatermarkCompositeExtInfo = new AiWatermarkCompositeExtInfo();

        public Builder setElementNum(int elementNum) {
            this.mElementNum = elementNum;
            return this;
        }

        public Builder setElementInfos(ArrayList<AiWatermarkElementExtInfo> elementInfos) {
            this.mElementInfos = elementInfos;
            return this;
        }

        public Builder setOverlayDisplayRectF(RectF overlayDisplayRectF) {
            this.mOverlayDisplayRectF = overlayDisplayRectF;
            return this;
        }

        public Builder setOverlayBitmapLength(int overlayBitmapLength) {
            this.mOverlayBitmapLength = overlayBitmapLength;
            return this;
        }

        public Builder setOverlayBitmap(byte[] overlayBitmap) {
            this.mOverlayBitmap = overlayBitmap;
            return this;
        }

        public Builder setOverlayCaptureBitmapLength(int overlayCaptureBitmapLength) {
            this.mOverlayCaptureBitmapLength = overlayCaptureBitmapLength;
            return this;
        }

        public Builder setOverlayCaptureBitmap(byte[] overlayCaptureBitmap) {
            this.mOverlayCaptureBitmap = overlayCaptureBitmap;
            return this;
        }

        public Builder setAiWatermarkCompositeExtInfo(AiWatermarkCompositeExtInfo aiWatermarkCompositeExtInfo) {
            this.mAiWatermarkCompositeExtInfo = aiWatermarkCompositeExtInfo;
            return this;
        }

        public AiWatermarkBitmapExtInfo build() {
            return new AiWatermarkBitmapExtInfo(this);
        }
    }

    public static AiWatermarkBitmapExtInfo buildFromByteBuffer(ByteBuffer byteBuffer) {
        Builder builder = new Builder();
        int elementNum = byteBuffer.getInt();
        builder.setElementNum(elementNum);
        if (elementNum > 0) {
            ArrayList<AiWatermarkElementExtInfo> elementInfos = new ArrayList<>();
            for (int i = 0; i < elementNum; i++) {
                elementInfos.add(AiWatermarkElementExtInfo.buildFromByteBuffer(byteBuffer));
            }
            builder.setElementInfos(elementInfos);
        }
        RectF overlayDisplayRectF = new RectF(byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat());
        builder.setOverlayDisplayRectF(overlayDisplayRectF);
        int overlayBitmapLength = byteBuffer.getInt();
        builder.setOverlayBitmapLength(overlayBitmapLength);
        if (overlayBitmapLength > 0) {
            byte[] overlayBitmapArray = new byte[overlayBitmapLength];
            byteBuffer.get(overlayBitmapArray, 0, overlayBitmapLength);
            builder.setOverlayBitmap(overlayBitmapArray);
        }
        int overlayCaptureBitmapLength = byteBuffer.getInt();
        builder.setOverlayCaptureBitmapLength(overlayCaptureBitmapLength);
        if (overlayCaptureBitmapLength > 0) {
            byte[] overlayCaptureBitmapArray = new byte[overlayCaptureBitmapLength];
            byteBuffer.get(overlayCaptureBitmapArray, 0, overlayCaptureBitmapLength);
            builder.setOverlayCaptureBitmap(overlayCaptureBitmapArray);
        }
        AiWatermarkCompositeExtInfo compositeExtInfo = AiWatermarkCompositeExtInfo.buildFromByteBuffer(byteBuffer);
        builder.setAiWatermarkCompositeExtInfo(compositeExtInfo);
        return builder.build();
    }
}
