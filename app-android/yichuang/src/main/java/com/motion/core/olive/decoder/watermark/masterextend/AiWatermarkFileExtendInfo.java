package com.motion.core.olive.decoder.watermark.masterextend;

import android.graphics.RectF;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class AiWatermarkFileExtendInfo {
    public static final int BOOL_SIZE = 1;
    public static final int CHAR_MAX_VALUE = 65535;
    private static final int DISPLAY_RECT_SIZE = 4;
    public static final int FLOAT_SIZE = 4;
    public static final int INT_SIZE = 4;
    public static final int SHORT_SIZE = 2;
    public static final int STYLE_ID_MAX_LENGTH = 64;
    private AiWatermarkBgExtInfo mBackground;
    private short mBitmapNum;
    private ArrayList<AiWatermarkBitmapExtInfo> mBitmaps;
    private RectF mImageDisplayRect;
    private String mStyleId;
    private float mVersion;
    private RectF mVideoDisplayRect;

    private AiWatermarkFileExtendInfo(Builder builder) {
        this.mStyleId = "";
        this.mVersion = builder.mVersion;
        this.mStyleId = builder.mStyleId;
        this.mBackground = builder.mBackground;
        this.mBitmapNum = builder.mBitmapNum;
        this.mBitmaps = builder.mBitmaps;
        this.mImageDisplayRect = builder.mImageDisplayRect;
        this.mVideoDisplayRect = builder.mVideoDisplayRect;
    }

    public int byteLength() {
        if (this.mBitmaps == null || this.mBitmaps.isEmpty()) {
            return this.mBackground.byteLength() + 68 + 2 + 16 + 16;
        }
        int bitmapsByteCount = 0;
        Iterator<AiWatermarkBitmapExtInfo> it = this.mBitmaps.iterator();
        while (it.hasNext()) {
            AiWatermarkBitmapExtInfo bitmapExtInfo = it.next();
            bitmapsByteCount += bitmapExtInfo.byteLength();
        }
        return this.mBackground.byteLength() + 68 + 2 + bitmapsByteCount + 16 + 16;
    }

    public RectF getImageDisplayRect() {
        return this.mImageDisplayRect;
    }

    public RectF getVideoDisplayRect() {
        return this.mVideoDisplayRect;
    }

    public boolean isOnlyOverlay() {
        ArrayList<Boolean> directionList = new ArrayList<>();
        Iterator<AiWatermarkBitmapExtInfo> it = this.mBitmaps.iterator();
        while (true) {
            boolean isOverlay = false;
            if (!it.hasNext()) {
                break;
            }
            AiWatermarkBitmapExtInfo bitmapExtInfo = it.next();
            if (bitmapExtInfo.getOverlayCaptureBitmap() != null) {
                isOverlay = true;
            }
            directionList.add(Boolean.valueOf(isOverlay));
        }
        return Collections.frequency(directionList, true) == directionList.size();
    }

    public boolean isOnlyFrameWatermark() {
        ArrayList<Boolean> directionList = new ArrayList<>();
        Iterator<AiWatermarkBitmapExtInfo> it = this.mBitmaps.iterator();
        while (true) {
            boolean isOverlay = true;
            if (it.hasNext()) {
                AiWatermarkBitmapExtInfo bitmapExtInfo = it.next();
                if (bitmapExtInfo.getOverlayCaptureBitmap() == null) {
                    isOverlay = false;
                }
                directionList.add(Boolean.valueOf(isOverlay));
            } else {
                return !directionList.contains(true);
            }
        }
    }

    public boolean isFrameAndOverlayWatermark() {
        ArrayList<Boolean> directionList = new ArrayList<>();
        Iterator<AiWatermarkBitmapExtInfo> it = this.mBitmaps.iterator();
        while (true) {
            boolean isOverlay = false;
            if (!it.hasNext()) {
                break;
            }
            AiWatermarkBitmapExtInfo bitmapExtInfo = it.next();
            if (bitmapExtInfo.getOverlayCaptureBitmap() != null) {
                isOverlay = true;
            }
            directionList.add(Boolean.valueOf(isOverlay));
        }
        return directionList.contains(true) && Collections.frequency(directionList, true) != directionList.size();
    }

    public ByteBuffer toByteBuffer() {
        ByteBuffer byteBuffer = ByteBuffer.allocate(byteLength());
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.putFloat(this.mVersion);
        byte[] styleIdByteArray = this.mStyleId.getBytes(StandardCharsets.UTF_8);
        byteBuffer.put(styleIdByteArray);
        byteBuffer.put(this.mBackground.toByteBuffer().array());
        byteBuffer.putShort(this.mBitmapNum);
        if (this.mBitmapNum > 0) {
            Iterator<AiWatermarkBitmapExtInfo> it = this.mBitmaps.iterator();
            while (it.hasNext()) {
                AiWatermarkBitmapExtInfo bitmapExtInfo = it.next();
                byteBuffer.put(bitmapExtInfo.toByteBuffer().array());
            }
        }
        byteBuffer.putFloat(this.mImageDisplayRect.left);
        byteBuffer.putFloat(this.mImageDisplayRect.top);
        byteBuffer.putFloat(this.mImageDisplayRect.right);
        byteBuffer.putFloat(this.mImageDisplayRect.bottom);
        if (this.mVideoDisplayRect != null) {
            byteBuffer.putFloat(this.mVideoDisplayRect.left);
            byteBuffer.putFloat(this.mVideoDisplayRect.top);
            byteBuffer.putFloat(this.mVideoDisplayRect.right);
            byteBuffer.putFloat(this.mVideoDisplayRect.bottom);
        }
        return byteBuffer;
    }

    public String toString() {
        return "AiWatermarkFileExtendInfo(version=" + this.mVersion + ", styleId=" + this.mStyleId + ", background=" + this.mBackground + ", bitmapNum=" + ((int) this.mBitmapNum) + ", bitmaps=" + this.mBitmaps + ", imageDisplayRect=" + this.mImageDisplayRect + ", videoDisplayRect=" + this.mVideoDisplayRect + ")";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private float mVersion = 0.0f;
        private String mStyleId = "";
        private AiWatermarkBgExtInfo mBackground = new AiWatermarkBgExtInfo();
        private short mBitmapNum = 0;
        private ArrayList<AiWatermarkBitmapExtInfo> mBitmaps = null;
        private RectF mImageDisplayRect = new RectF();
        private RectF mVideoDisplayRect = null;

        public Builder setVersion(float version) {
            this.mVersion = version;
            return this;
        }

        public Builder setStyleId(String styleId) {
            this.mStyleId = styleId;
            return this;
        }

        public Builder setBackground(AiWatermarkBgExtInfo background) {
            this.mBackground = background;
            return this;
        }

        public Builder setBitmapNum(short bitmapNum) {
            this.mBitmapNum = bitmapNum;
            return this;
        }

        public Builder setBitmaps(ArrayList<AiWatermarkBitmapExtInfo> bitmaps) {
            this.mBitmaps = bitmaps;
            return this;
        }

        public Builder setImageDisplayRect(RectF imageDisplayRect) {
            this.mImageDisplayRect = imageDisplayRect;
            return this;
        }

        public Builder setVideoDisplayRect(RectF videoDisplayRect) {
            this.mVideoDisplayRect = videoDisplayRect;
            return this;
        }

        public AiWatermarkFileExtendInfo build() {
            return new AiWatermarkFileExtendInfo(this);
        }
    }

    public static AiWatermarkFileExtendInfo buildFromByteBuffer(ByteBuffer byteBuffer) {
        RectF videoDisplayRect;
        Builder builder = new Builder();
        float version = byteBuffer.getFloat();
        builder.setVersion(version);
        byte[] styleIdByteArray = new byte[64];
        byteBuffer.get(styleIdByteArray, 0, 64);
        builder.setStyleId(new String(styleIdByteArray, StandardCharsets.UTF_8));
        AiWatermarkBgExtInfo background = AiWatermarkBgExtInfo.buildFromByteBuffer(byteBuffer);
        builder.setBackground(background);
        short bitmapNum = byteBuffer.getShort();
        builder.setBitmapNum(bitmapNum);
        if (bitmapNum > 0) {
            ArrayList<AiWatermarkBitmapExtInfo> bitmaps = new ArrayList<>();
            for (int i = 0; i < bitmapNum; i++) {
                AiWatermarkBitmapExtInfo bitmapExtInfo = AiWatermarkBitmapExtInfo.buildFromByteBuffer(byteBuffer);
                bitmaps.add(bitmapExtInfo);
            }
            builder.setBitmaps(bitmaps);
        }
        RectF imageDisplayRect = new RectF(byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat());
        builder.setImageDisplayRect(imageDisplayRect);
        try {
            videoDisplayRect = new RectF(byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat());
        } catch (Exception e) {
            videoDisplayRect = null;
        }
        builder.setVideoDisplayRect(videoDisplayRect);
        return builder.build();
    }
}
