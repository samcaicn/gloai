package com.motion.core.olive.decoder.xmp;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class XmpSpec {
    public static final String CAMERA_PREFIX = "GCamera";
    public static final String CONTAINER_DIRECTORY = "Container:Directory";
    public static final String CONTAINER_ITEM = "Container:Item";
    public static final String CONTAINER_PREFIX = "Container";
    public static final String EXIF_HEADER = "Exif";
    public static final int EXIF_HEAD_SIZE = 4;
    public static final String GOOGLE_GCAMERA_NAMESPACE = "http://ns.google.com/photos/1.0/camera/";
    public static final String GOOGLE_HDR_NAMESPACE = "http://ns.adobe.com/hdr-gain-map/1.0/";
    public static final String GOOGLE_OPCAMERA_NAMESPACE = "http://ns.oplus.com/photos/1.0/camera/";
    public static final String GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE = "http://ns.google.com/photos/1.0/container/item/";
    public static final String GOOGLE_PHOTOS_CONTAINER_NAMESPACE = "http://ns.google.com/photos/1.0/container/";
    public static final String HDRGM_PREFIX = "hdrgm";
    public static final String HDR_BASE_RENDITION_IS_HDR = "hdrgm:BaseRenditionIsHDR";
    public static final String HDR_CAPACITY_MAX = "hdrgm:HDRCapacityMax";
    public static final String HDR_CAPACITY_MIN = "hdrgm:HDRCapacityMin";
    public static final String HDR_GAIN_MAP_MAX = "hdrgm:GainMapMax";
    public static final String HDR_GAIN_MAP_MIN = "hdrgm:GainMapMin";
    public static final String HDR_GAMMA = "hdrgm:Gamma";
    public static final String HDR_OFFSET_HDR = "hdrgm:OffsetHDR";
    public static final String HDR_OFFSET_SDR = "hdrgm:OffsetSDR";
    public static final String HDR_VERSION = "hdrgm:Version";
    public static final String ITEM_LENGTH_FIELD_NAME = "Item:Length";
    public static final String ITEM_MIME_TYPE_FIELD_NAME = "Item:Mime";
    public static final String ITEM_PADDING_FIELD_NAME = "Item:Padding";
    public static final String ITEM_PREFIX = "Item";
    public static final String ITEM_SEMANTIC_FIELD_NAME = "Item:Semantic";
    public static final int MAX_XMP_BUFFER_SIZE = 65502;
    public static final String MOTION_PHOTO_PRESET_TIMESTAMP = "GCamera:MotionPhotoPresentationTimestampUs";
    public static final String MOTION_PHOTO_PRESET_TIMESTAMP_V1 = "GCamera:MicroVideoPresentationTimestampUs";
    public static final String MOTION_PHOTO_PROP_NAME = "GCamera:MotionPhoto";
    public static final String MOTION_PHOTO_PROP_NAME_V1 = "GCamera:MicroVideoVersion";
    public static final String MOTION_PHOTO_PROP_VERSION = "GCamera:MotionPhotoVersion";
    public static final String MOTION_PHOTO_PROP_VERSION_V1 = "GCamera:MicroVideo";
    public static final String MOTION_PHOTO_VIDEO_OFFSET_V1 = "GCamera:MicroVideoOffset";
    public static final String OPCAMERA_MOTION_PHOTO_ENABLE = "OpCamera:MotionPhotoEnable";
    public static final String OPCAMERA_MOTION_PHOTO_PRIMARY_PRESET_TIMESTAMP = "OpCamera:MotionPhotoPrimaryPresentationTimestampUs";
    public static final String OPCAMERA_MOTION_PHOTO_VIDEO_END = "OpCamera:MotionPhotoVideoEnd";
    public static final String OPCAMERA_MOTION_PHOTO_VIDEO_START = "OpCamera:MotionPhotoVideoStart";
    public static final String OPCAMERA_OLIVE_PHOTO_VERSION = "OpCamera:OLivePhotoVersion";
    public static final String OPCAMERA_OLIVE_PHOTO_VIDEO_LENGTH = "OpCamera:VideoLength";
    public static final String OPCAMERA_PREFIX = "OpCamera";
    public static final String OPCAMERA_PROP_HDRGM_VERSION = "OpCamera:hdrVersion";
    public static final String OPCAMERA_PROP_OWNER = "OpCamera:MotionPhotoOwner";
    public static final String XMP_HEADER = "http://ns.adobe.com/xap/1.0/\u0000";
    public static final int XMP_HEADER_SIZE = 29;

    private XmpSpec() {
    }

    public static String getStructName(int index) {
        return "Container:Directory[" + (index + 1) + "]/" + CONTAINER_ITEM;
    }
}
