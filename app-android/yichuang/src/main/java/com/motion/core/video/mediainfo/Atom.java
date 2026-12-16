package com.motion.core.video.mediainfo;

import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class Atom {
    public static final int DEFINES_LARGE_SIZE = 1;
    public static final int FULL_HEADER_SIZE = 12;
    public static final int HEADER_SIZE = 8;
    public static final int LONG_HEADER_SIZE = 16;
    public static final int MAX_BOX_SIZE = 134217728;
    public static final int SIZE_FOUR = 4;
    public static final String TYPE_LPEX = "lpex";
    public static final String TYPE_MOOV = "moov";
    public static final String TYPE_MVHD = "mvhd";
    public static final String TYPE_TITL = "titl";
    private final Header mHeader;
    private final long mOffset;

    public Atom(Header header, long offset) {
        this.mHeader = header;
        this.mOffset = offset;
    }

    public long getOffset() {
        return this.mOffset;
    }

    public Header getHeader() {
        return this.mHeader;
    }

    public static Header readAtomHeader(ByteBuffer input) {
        long size = 0;
        while (input.remaining() >= 4) {
            long unsignedInt = NioUtil.unsignedInt(input.getInt());
            size = unsignedInt;
            if (unsignedInt != 0) {
                break;
            }
        }
        if (input.remaining() < 4 || (size < 8 && size != 1)) {
            return null;
        }
        String fourcc = NioUtil.readString(input, 4);
        boolean lng = false;
        if (size == 1) {
            if (input.remaining() < 8) {
                return null;
            }
            lng = true;
            size = input.getLong();
        }
        return Header.newHeader(fourcc, size, lng);
    }

    public static int parseFullAtomVersion(int fullAtomInt) {
        return (fullAtomInt >> 24) & 255;
    }

    public static int parseFullAtomFlags(int fullAtomInt) {
        return 16777215 & fullAtomInt;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Header {
        private static final long MAX_UNSIGNED_INT = 4294967296L;
        private final String mFourcc;
        private boolean mLng;
        private long mSize;

        public Header(String fourcc) {
            this.mFourcc = fourcc;
        }

        public static Header newHeader(String fourcc, long size, boolean lng) {
            Header header = new Header(fourcc);
            header.mSize = size;
            header.mLng = lng;
            return header;
        }

        public int headerSize() {
            return (this.mLng || this.mSize > MAX_UNSIGNED_INT) ? 16 : 8;
        }

        public String getFourcc() {
            return this.mFourcc;
        }

        public long getBodySize() {
            return this.mSize - headerSize();
        }

        public void setBodySize(int length) {
            this.mSize = headerSize() + length;
        }

        public long getSize() {
            return this.mSize;
        }
    }
}
