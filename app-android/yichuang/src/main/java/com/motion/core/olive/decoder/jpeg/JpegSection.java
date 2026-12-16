package com.motion.core.olive.decoder.jpeg;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JpegSection {
    public static final String MOV_WIDE_SPEC = "wide";
    public static final String MP4_FTYP_SPEC = "ftyp";
    public static final int ORIGINAL_IMAGE_READ_OFFSET = 200000;
    private static final String TAG = "JpegSection";
    public static final long VIDEO_BOX_LENGTH = 4;
    public int marker = 0;
    public int length = 0;
    public int offset = 0;
    public byte[] data = null;

    public String toString() {
        return "Section(marker = " + Integer.toHexString(this.marker) + ", length = " + this.length + ", offset = " + this.offset + ")";
    }

    public int getMarker() {
        return this.marker;
    }

    public void setMarker(int marker) {
        this.marker = marker;
    }

    public int getLength() {
        return this.length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getOffset() {
        return this.offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

    public long getPrimaryImageSize(long originalSize) {
        boolean videoPositionFound = false;
        long primaryImageSize = originalSize;
        byte[] ftypPattern = MP4_FTYP_SPEC.getBytes();
        byte[] widePattern = MOV_WIDE_SPEC.getBytes();
        byte[][] array = {ftypPattern, widePattern};
        int patternSize = Math.max(ftypPattern.length, widePattern.length);
        int currentPosition = (int) ((originalSize - this.offset) - 200000);
        if (currentPosition < 0) {
            currentPosition = 0;
        }
        Log.d(TAG, "getPrimaryImageSize startPosition = " + currentPosition);
        while (currentPosition < this.data.length - patternSize) {
            int length = array.length;
            char c = 0;
            int i = 0;
            while (i < length) {
                byte[] pattern = array[i];
                if (pattern[c] == this.data[currentPosition]) {
                    videoPositionFound = true;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= pattern.length) {
                            break;
                        }
                        if (this.data[currentPosition + i2] == pattern[i2]) {
                            i2++;
                        } else {
                            videoPositionFound = false;
                            break;
                        }
                    }
                }
                i++;
                c = 0;
            }
            if (videoPositionFound) {
                break;
            }
            currentPosition++;
        }
        if (videoPositionFound) {
            primaryImageSize = ((this.offset + 2) + currentPosition) - 4;
        }
        Log.d(TAG, "primary image size = " + primaryImageSize + ", videoPositionFound = " + videoPositionFound);
        return primaryImageSize;
    }
}
