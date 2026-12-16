package com.motion.core.olive.decoder.mpf;

import com.motion.core.olive.decoder.mpf.MpfInfo;
import com.motion.core.olive.decoder.utils.ArraysExt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JpegMpfParser {
    public static boolean isMpfSection(byte[] data) {
        if (data.length < 4) {
            return false;
        }
        byte[] mpFormatIdentifier = new byte[4];
        System.arraycopy(data, 0, mpFormatIdentifier, 0, 4);
        return Arrays.equals(mpFormatIdentifier, MpfSpec.IDENTIFIER_MPF_BYTE_ARRAY);
    }

    public static MpfInfo parseFromBuffer(byte[] byteArray) {
        int readByteCount;
        byte[] byteArrayFromMpEndian;
        if (!isMpfSection(byteArray)) {
            return null;
        }
        MpfInfo mpfInfo = new MpfInfo();
        byte[] byteArrayFromMpEndian2 = Arrays.copyOfRange(byteArray, 4, byteArray.length);
        ByteBuffer byteBuffer = ByteBuffer.wrap(byteArrayFromMpEndian2);
        byte[] mpEndian = new byte[4];
        int i = 0;
        byteBuffer.get(mpEndian, 0, 4);
        if (Arrays.equals(mpEndian, MpfSpec.LITTLE_ENDIAN_BYTE_ARRAY)) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        } else if (Arrays.equals(mpEndian, MpfSpec.BIG_ENDIAN_BYTE_ARRAY)) {
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }
        byte[] offsetToFirstIFDByteArray = new byte[4];
        byteBuffer.get(offsetToFirstIFDByteArray, 0, offsetToFirstIFDByteArray.length);
        int offsetToFirstIFD = ArraysExt.toInt(offsetToFirstIFDByteArray, byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
        mpfInfo.mpfHeader = new MpfInfo.MPFHeader(byteBuffer.order(), offsetToFirstIFD);
        Objects.requireNonNull(mpfInfo);
        MpfInfo.MPFIndexIFD mpfIndexIFD = new MpfInfo.MPFIndexIFD();
        mpfIndexIFD.count = byteBuffer.getShort();
        int i2 = 2;
        int readByteCount2 = offsetToFirstIFD + 2;
        int entryOffset = 0;
        int numberOfIndividualImages = 0;
        while (true) {
            byte[] tempByteArray = new byte[i2];
            byteBuffer.get(tempByteArray, i, i2);
            readByteCount = readByteCount2 + i2;
            byte[] tagByteArray = byteBuffer.order() == ByteOrder.LITTLE_ENDIAN ? ArraysExt.swapTwoByte(tempByteArray) : tempByteArray;
            if (!Arrays.equals(tagByteArray, MpfSpec.TAG_MP_FORMAT_VERSION_NUMBER)) {
                byteArrayFromMpEndian = byteArrayFromMpEndian2;
                if (Arrays.equals(tagByteArray, MpfSpec.TAG_MP_NUM_OF_IMAGES)) {
                    byte[] mpIndexIFDNumberOfImages = new byte[10];
                    byteBuffer.get(mpIndexIFDNumberOfImages, 0, mpIndexIFDNumberOfImages.length);
                    readByteCount2 = readByteCount + mpIndexIFDNumberOfImages.length;
                    int numberOfIndividualImages2 = ArraysExt.toInt(Arrays.copyOfRange(mpIndexIFDNumberOfImages, mpIndexIFDNumberOfImages.length - 4, mpIndexIFDNumberOfImages.length), byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
                    mpfIndexIFD.numberOfImages = numberOfIndividualImages2;
                    numberOfIndividualImages = numberOfIndividualImages2;
                } else if (Arrays.equals(tagByteArray, MpfSpec.TAG_MP_ENTRY)) {
                    byte[] mpIndexIFDMpEntryInfo = new byte[10];
                    byteBuffer.get(mpIndexIFDMpEntryInfo, 0, mpIndexIFDMpEntryInfo.length);
                    readByteCount2 = readByteCount + mpIndexIFDMpEntryInfo.length;
                    int entryOffset2 = ArraysExt.toInt(Arrays.copyOfRange(mpIndexIFDMpEntryInfo, mpIndexIFDMpEntryInfo.length - 4, mpIndexIFDMpEntryInfo.length), byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
                    mpfIndexIFD.entryOffset = entryOffset2;
                    entryOffset = entryOffset2;
                } else if (Arrays.equals(tagByteArray, MpfSpec.TAG_MP_INDIVIDUAL_IMAGE_UNIQUE_ID_LIST)) {
                    byte[] individualImageUniqueIdList = new byte[10];
                    byteBuffer.get(individualImageUniqueIdList, 0, individualImageUniqueIdList.length);
                    readByteCount2 = readByteCount + individualImageUniqueIdList.length;
                    mpfIndexIFD.individualImageUniqueIdList = individualImageUniqueIdList;
                } else {
                    if (!Arrays.equals(tagByteArray, MpfSpec.TAG_MP_TOTAL_NUMBER_OF_CAPTURED_FRAMES)) {
                        break;
                    }
                    byte[] totalNumberOfCapturedFrames = new byte[10];
                    byteBuffer.get(totalNumberOfCapturedFrames, 0, totalNumberOfCapturedFrames.length);
                    readByteCount2 = readByteCount + totalNumberOfCapturedFrames.length;
                    mpfIndexIFD.totalNumberOfCapturedFrames = totalNumberOfCapturedFrames;
                }
            } else {
                byte[] mpIndexIFDVersion = new byte[10];
                byteBuffer.get(mpIndexIFDVersion, i, mpIndexIFDVersion.length);
                readByteCount2 = readByteCount + mpIndexIFDVersion.length;
                byteArrayFromMpEndian = byteArrayFromMpEndian2;
                mpfIndexIFD.version = new String(mpIndexIFDVersion, mpIndexIFDVersion.length - 4, 4, StandardCharsets.US_ASCII);
            }
            i = 0;
            i2 = 2;
            byteArrayFromMpEndian2 = byteArrayFromMpEndian;
        }
        byteBuffer.position(byteBuffer.position() - 2);
        int readByteCount3 = readByteCount - 2;
        byte[] offsetOfNextIFDByteArray = new byte[4];
        byteBuffer.get(offsetOfNextIFDByteArray, 0, offsetOfNextIFDByteArray.length);
        mpfIndexIFD.offsetOfNextIFD = ArraysExt.toInt(offsetOfNextIFDByteArray, byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
        mpfInfo.mpfIndexIFD = mpfIndexIFD;
        Objects.requireNonNull(mpfInfo);
        MpfInfo.MPFValue mpfValue = new MpfInfo.MPFValue();
        List<MpfInfo.MPEntry> mpEntries = new ArrayList<>();
        byteBuffer.position(byteBuffer.position() + (entryOffset - (readByteCount3 + 4)));
        for (int index = 0; index < numberOfIndividualImages; index++) {
            byte[] entryValueByteArray = new byte[16];
            byteBuffer.get(entryValueByteArray, 0, 16);
            MpfInfo.MPEntry mpfEntry = parseEntryValue(mpfInfo, entryValueByteArray, byteBuffer.order());
            mpEntries.add(mpfEntry);
        }
        mpfValue.mpEntries = mpEntries;
        mpfInfo.mpfValue = mpfValue;
        return mpfInfo;
    }

    private static MpfInfo.MPEntry parseEntryValue(MpfInfo mpfInfo, byte[] entryByteArray, ByteOrder byteOrder) {
        boolean z;
        boolean z2;
        boolean z3;
        Objects.requireNonNull(mpfInfo);
        MpfInfo.MPEntry mpEntry = new MpfInfo.MPEntry();
        ByteBuffer entryBuffer = ByteBuffer.wrap(entryByteArray);
        byte[] individualImageAttrs = new byte[4];
        boolean z4 = false;
        entryBuffer.get(individualImageAttrs, 0, 4);
        mpEntry.typeCode = Arrays.copyOfRange(individualImageAttrs, 1, 4);
        byte[] individualImageSizeByteArray = new byte[4];
        entryBuffer.get(individualImageSizeByteArray, 0, 4);
        if (byteOrder != ByteOrder.LITTLE_ENDIAN) {
            z = false;
        } else {
            z = true;
        }
        mpEntry.imageSize = ArraysExt.toInt(individualImageSizeByteArray, z);
        byte[] individualImageDataOffsetByteArray = new byte[4];
        entryBuffer.get(individualImageDataOffsetByteArray, 0, 4);
        if (byteOrder != ByteOrder.LITTLE_ENDIAN) {
            z2 = false;
        } else {
            z2 = true;
        }
        mpEntry.imageDataOffset = ArraysExt.toInt(individualImageDataOffsetByteArray, z2);
        byte[] dependentImage1EntryNoByteArray = new byte[2];
        entryBuffer.get(dependentImage1EntryNoByteArray, 0, 2);
        if (byteOrder != ByteOrder.LITTLE_ENDIAN) {
            z3 = false;
        } else {
            z3 = true;
        }
        mpEntry.entryNo1 = ArraysExt.toShort(dependentImage1EntryNoByteArray, z3);
        byte[] dependentImage2EntryNoByteArray = new byte[2];
        entryBuffer.get(dependentImage2EntryNoByteArray, 0, 2);
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            z4 = true;
        }
        mpEntry.entryNo2 = ArraysExt.toShort(dependentImage2EntryNoByteArray, z4);
        return mpEntry;
    }
}
