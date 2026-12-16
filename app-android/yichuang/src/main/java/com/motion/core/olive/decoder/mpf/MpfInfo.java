package com.motion.core.olive.decoder.mpf;

import android.text.TextUtils;
import com.motion.core.olive.decoder.utils.ArraysExt;
import com.motion.core.olive.decoder.utils.NumberExt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MpfInfo {
    private static final int DEFAULT_HASHCODE_SIZE = 31;
    private static final int DEFAULT_OFFSET_OF_FIRST_IFD = 8;
    private static final String DEFAULT_VERSION = "0100";
    public MPFHeader mpfHeader;
    public MPFIndexIFD mpfIndexIFD;
    public MPFValue mpfValue;
    private static final String TAG = "MpfInfo";
    private static final Logger LOGGER = Logger.getLogger(TAG);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ByteArrayConverter {
        byte[] toByteArray();
    }

    public byte[] toByteArray() {
        if (this.mpfHeader == null || this.mpfIndexIFD == null || this.mpfValue == null) {
            throw new IllegalArgumentException("mpf data should not has null");
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(MpfSpec.IDENTIFIER_MPF_BYTE_ARRAY);
                byteArrayOutputStream.write(this.mpfHeader.toByteArray());
                byteArrayOutputStream.write(this.mpfIndexIFD.toByteArray());
                byteArrayOutputStream.write(this.mpfValue.toByteArray());
                byte[] result = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return result;
            } finally {
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final boolean hasNextIFD() {
        return (this.mpfIndexIFD == null || this.mpfIndexIFD.offsetOfNextIFD == 0) ? false : true;
    }

    public String toString() {
        return "\n            MPFData(\n            " + this.mpfHeader + ", \n            " + this.mpfIndexIFD + ", \n            " + this.mpfValue + "\n            )";
    }

    public static MpfInfo build(List<MpfItem> imageInfos) {
        if (imageInfos == null || imageInfos.isEmpty()) {
            LOGGER.warning("$TAG, imageInfos list must not empty");
            return null;
        }
        MpfInfo mpfInfo = new MpfInfo();
        mpfInfo.mpfHeader = new MPFHeader(ByteOrder.BIG_ENDIAN, 8);
        Objects.requireNonNull(mpfInfo);
        MPFIndexIFD mpfIfd = new MPFIndexIFD();
        mpfIfd.count = (short) 3;
        mpfIfd.version = DEFAULT_VERSION;
        mpfIfd.numberOfImages = imageInfos.size();
        mpfIfd.individualImageUniqueIdList = null;
        mpfIfd.totalNumberOfCapturedFrames = null;
        mpfIfd.entryOffset = mpfIfd.entryOffset();
        mpfInfo.mpfIndexIFD = mpfIfd;
        Objects.requireNonNull(mpfInfo);
        MPFValue mpValue = new MPFValue();
        mpValue.mpEntries = new ArrayList();
        for (int index = 0; index < imageInfos.size(); index++) {
            MpfItem item = imageInfos.get(index);
            Objects.requireNonNull(mpfInfo);
            MPEntry mpEntry = new MPEntry();
            if (index == 0) {
                mpEntry.typeCode = MpfSpec.MP_TYPE_CODE_BASELINE_IMAGE;
            } else {
                mpEntry.typeCode = item.typeCode;
            }
            mpEntry.imageSize = item.size;
            mpEntry.imageDataOffset = item.offset;
            mpValue.mpEntries.add(mpEntry);
        }
        mpfInfo.mpfValue = mpValue;
        return mpfInfo;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class MPEntry implements ByteArrayConverter {
        public short entryNo1;
        public short entryNo2;
        public int imageDataOffset;
        public int imageSize;
        public byte[] typeCode;

        public MPEntry() {
        }

        @Override // com.motion.core.olive.decoder.mpf.MpfInfo.ByteArrayConverter
        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(16);
            byteBuffer.order(MpfInfo.this.mpfHeader == null ? ByteOrder.LITTLE_ENDIAN : MpfInfo.this.mpfHeader.mpEndian);
            byteBuffer.put((byte) 0);
            if (this.typeCode != null) {
                byteBuffer.put(this.typeCode);
            } else {
                byteBuffer.put(MpfSpec.MP_TYPE_CODE_UNDEFINED);
            }
            byteBuffer.putInt(this.imageSize);
            byteBuffer.putInt(this.imageDataOffset);
            byteBuffer.putShort(this.entryNo1);
            byteBuffer.putShort(this.entryNo2);
            return byteBuffer.array();
        }

        public String toString() {
            return "\n                    MPEntry(\n                    typeCode=" + Arrays.toString(this.typeCode) + ", \n                    imageSize=" + this.imageSize + ", \n                    imageDataOffset=" + this.imageDataOffset + ",\n                    entryNo1=" + ((int) this.entryNo1) + ", \n                    entryNo2=" + ((int) this.entryNo2) + "\n                    )";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class MPFHeader implements ByteArrayConverter {
        public ByteOrder mpEndian;
        public int offsetOfFirstIFD;

        public MPFHeader(ByteOrder mpEndian, int offsetOfFirstIFD) {
            this.mpEndian = mpEndian;
            this.offsetOfFirstIFD = offsetOfFirstIFD;
        }

        public String toString() {
            return "MPFHeader(\n                mpEndian=" + this.mpEndian + ", \n                offsetOfFirstIFD=" + this.offsetOfFirstIFD + "\n                )";
        }

        public final int size() {
            return 8;
        }

        @Override // com.motion.core.olive.decoder.mpf.MpfInfo.ByteArrayConverter
        public byte[] toByteArray() {
            ByteBuffer byteBuffer = ByteBuffer.allocate(8);
            byteBuffer.order(this.mpEndian);
            if (ByteOrder.BIG_ENDIAN.equals(this.mpEndian)) {
                byteBuffer.put(MpfSpec.BIG_ENDIAN_BYTE_ARRAY);
            } else {
                byteBuffer.put(MpfSpec.LITTLE_ENDIAN_BYTE_ARRAY);
            }
            byteBuffer.putInt(this.offsetOfFirstIFD);
            return byteBuffer.array();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteOrder getMPEndian() {
        return this.mpfHeader == null ? ByteOrder.LITTLE_ENDIAN : this.mpfHeader.mpEndian;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBigEndian() {
        return this.mpfHeader != null && this.mpfHeader.mpEndian == ByteOrder.BIG_ENDIAN;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class MPFIndexIFD implements ByteArrayConverter {
        public short count;
        public int entryOffset;
        public byte[] individualImageUniqueIdList;
        public int numberOfImages = -1;
        public int offsetOfNextIFD;
        public byte[] totalNumberOfCapturedFrames;
        public String version;

        public MPFIndexIFD() {
        }

        public final int entryOffset() {
            int offset = 50;
            if (this.individualImageUniqueIdList != null) {
                offset = 50 + 12;
            }
            if (this.totalNumberOfCapturedFrames != null) {
                return offset + 12;
            }
            return offset;
        }

        public final int size() {
            int size = 38;
            if (this.individualImageUniqueIdList != null) {
                size = 38 + 12;
            }
            if (this.totalNumberOfCapturedFrames != null) {
                size += 12;
            }
            if (this.offsetOfNextIFD != 0) {
                return size + 4;
            }
            return size;
        }

        @Override // com.motion.core.olive.decoder.mpf.MpfInfo.ByteArrayConverter
        public byte[] toByteArray() {
            ByteOrder byteOrder;
            byte[] bArr = new byte[0];
            try {
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                try {
                    outputStream.write(NumberExt.toByteArray(this.count, MpfInfo.this.getMPEndian()));
                    if (!TextUtils.isEmpty(this.version)) {
                        outputStream.write(MpfInfo.this.isBigEndian() ? MpfSpec.TAG_MP_FORMAT_VERSION_NUMBER : ArraysExt.swapTwoByte(MpfSpec.TAG_MP_FORMAT_VERSION_NUMBER));
                        outputStream.write(new byte[]{0, 7, 0, 0, 0, 4});
                        outputStream.write(this.version.getBytes(StandardCharsets.US_ASCII));
                    }
                    if (this.numberOfImages >= 0) {
                        outputStream.write(MpfInfo.this.isBigEndian() ? MpfSpec.TAG_MP_NUM_OF_IMAGES : ArraysExt.swapTwoByte(MpfSpec.TAG_MP_NUM_OF_IMAGES));
                        outputStream.write(new byte[]{0, 4, 0, 0, 0, 1});
                        int i = this.numberOfImages;
                        if (MpfInfo.this.mpfHeader == null) {
                            byteOrder = ByteOrder.LITTLE_ENDIAN;
                        } else {
                            byteOrder = MpfInfo.this.mpfHeader.mpEndian;
                        }
                        outputStream.write(NumberExt.toByteArray(i, byteOrder));
                    }
                    if (this.entryOffset > 0) {
                        outputStream.write(MpfInfo.this.isBigEndian() ? MpfSpec.TAG_MP_ENTRY : ArraysExt.swapTwoByte(MpfSpec.TAG_MP_ENTRY));
                        outputStream.write(new byte[]{0, 7});
                        outputStream.write(NumberExt.toByteArray(this.numberOfImages * 16, MpfInfo.this.getMPEndian()));
                        outputStream.write(NumberExt.toByteArray(this.entryOffset, MpfInfo.this.getMPEndian()));
                    }
                    if (this.individualImageUniqueIdList != null) {
                        outputStream.write(this.individualImageUniqueIdList);
                    }
                    if (this.totalNumberOfCapturedFrames != null) {
                        outputStream.write(this.totalNumberOfCapturedFrames);
                    }
                    outputStream.write(NumberExt.toByteArray(this.offsetOfNextIFD, MpfInfo.this.getMPEndian()));
                    byte[] result = outputStream.toByteArray();
                    outputStream.close();
                    return result;
                } finally {
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        public String toString() {
            return "MPFIndexIFD(\n                count=" + ((int) this.count) + ", \n                version=" + this.version + ", \n                numberOfImages=" + this.numberOfImages + ", \n                entryOffset=" + this.entryOffset + ",\n                individualImageUniqueIdList=" + Arrays.toString(this.individualImageUniqueIdList) + ", \n                totalNumberOfCapturedFrames=" + Arrays.toString(this.totalNumberOfCapturedFrames) + ", \n                offsetOfNextIFD=" + this.offsetOfNextIFD + "\n                )";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class MPFValue implements ByteArrayConverter {
        public List<MPEntry> mpEntries;

        public MPFValue() {
        }

        @Override // com.motion.core.olive.decoder.mpf.MpfInfo.ByteArrayConverter
        public byte[] toByteArray() {
            byte[] result = new byte[0];
            if (this.mpEntries != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        for (MPEntry mpEntry : this.mpEntries) {
                            byteArrayOutputStream.write(mpEntry.toByteArray());
                        }
                        result = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return result;
        }

        public String toString() {
            return "MPFValue(mpEntries=" + this.mpEntries + ')';
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class MpfItem {
        public int offset;
        public int size;
        public byte[] typeCode;

        public MpfItem(byte[] typeCode, int offset, int size) {
            this.typeCode = typeCode;
            this.offset = offset;
            this.size = size;
        }

        public boolean equals(Object other) {
            return (other instanceof MpfItem) && Arrays.equals(((MpfItem) other).typeCode, this.typeCode) && ((MpfItem) other).offset == this.offset && ((MpfItem) other).size == this.size;
        }

        public int hashCode() {
            int result = Arrays.hashCode(this.typeCode);
            return (((result * 31) + this.offset) * 31) + this.size;
        }

        public final MpfItem copy(byte[] typeCode, int offset, int size) {
            return new MpfItem(typeCode, offset, size);
        }

        public String toString() {
            return "MpfItem(typeCode=" + Arrays.toString(this.typeCode) + ", offset=" + this.offset + ", size=" + this.size + ')';
        }
    }
}
