package com.motion.core.olive.decoder.mpf;

import com.motion.core.olive.decoder.utils.AppConst;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class MpfSpec {
    public static final byte EMPTY_BYTE = 0;
    public static final int MP_ENTRY_DEPENDENT_IMAGE_ENTRY_NUMBER_SIZE = 2;
    public static final int MP_ENTRY_INDIVIDUAL_IMAGE_ATTRS_SIZE = 4;
    public static final int MP_ENTRY_INDIVIDUAL_IMAGE_DATA_OFFSET = 4;
    public static final int MP_ENTRY_INDIVIDUAL_IMAGE_SIZE = 4;
    public static final int MP_ENTRY_OFFSET_COUNT = 16;
    public static final int MP_FORMAT_IDENTIFIER_SIZE = 4;
    public static final int MP_HEADER_ENDIAN_SIZE = 4;
    public static final int MP_HEADER_OFFSET_TO_FIRST_IFD_SIZE = 4;
    public static final int MP_HEADER_SIZE = 8;
    public static final int MP_INDEX_IFD_COUNT_SIZE = 2;
    public static final int MP_INDEX_IFD_INDIVIDUAL_IMAGE_UNIQUE_ID_LIST_SIZE = 12;
    public static final int MP_INDEX_IFD_MP_ENTRY_INFO_SIZE = 12;
    public static final int MP_INDEX_IFD_NUM_OF_IMAGE_SIZE = 12;
    public static final int MP_INDEX_IFD_OFFSET_OF_NEXT_IFD_SIZE = 4;
    public static final int MP_INDEX_IFD_TAG_ID_SIZE = 2;
    public static final int MP_INDEX_IFD_TOTAL_NUMBER_OF_CAPTURED_FRAMES_SIZE = 12;
    public static final int MP_INDEX_IFD_VERSION_SIZE = 12;
    public static final int MP_VALUE_ENTRY_SIZE = 16;
    public static final int MP_VALUE_INDIVIDUAL_IMAGE_UNIQUE_ID_SIZE = 33;
    public static final byte[] IDENTIFIER_MPF_BYTE_ARRAY = {AppConst.MP_HEX_4D, AppConst.MP_HEX_50, AppConst.MP_HEX_46, 0};
    public static final byte[] LITTLE_ENDIAN_BYTE_ARRAY = {AppConst.MP_HEX_49, AppConst.MP_HEX_49, AppConst.MP_HEX_2A, 0};
    public static final byte[] BIG_ENDIAN_BYTE_ARRAY = {AppConst.MP_HEX_4D, AppConst.MP_HEX_4D, 0, AppConst.MP_HEX_2A};
    public static final byte[] TAG_MP_FORMAT_VERSION_NUMBER = {-80, 0};
    public static final byte[] TAG_MP_NUM_OF_IMAGES = {-80, 1};
    public static final byte[] TAG_MP_ENTRY = {-80, 2};
    public static final byte[] TAG_MP_INDIVIDUAL_IMAGE_UNIQUE_ID_LIST = {-80, 3};
    public static final byte[] TAG_MP_TOTAL_NUMBER_OF_CAPTURED_FRAMES = {-80, 4};
    public static final byte[] MP_TYPE_CODE_BASELINE_IMAGE = {3, 0, 0};
    public static final byte[] MP_TYPE_CODE_UNDEFINED = {0, 0, 0};
}
