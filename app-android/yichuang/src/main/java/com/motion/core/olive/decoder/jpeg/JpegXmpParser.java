package com.motion.core.olive.decoder.jpeg;

import android.util.Pair;
import com.motion.core.olive.decoder.xmp.ContainerItem;
import com.motion.core.olive.decoder.xmp.PrimaryXmpInfo;
import com.motion.core.olive.decoder.xmp.XmpSpec;
import com.motion.core.xmp.XMPException;
import com.motion.core.xmp.XMPMeta;
import com.motion.core.xmp.XMPMetaFactory;
import com.motion.core.xmp.properties.XMPProperty;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.logging.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JpegXmpParser {
    private static final boolean LIVEPHOTO_V1_SPEC_SUPPORT = false;
    private static final String TAG = "JpegXmpParser";
    private static final Logger logger = Logger.getLogger(TAG);

    static {
        try {
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.CAMERA_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.CONTAINER_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_HDR_NAMESPACE, XmpSpec.HDRGM_PREFIX);
        } catch (XMPException e) {
            logger.warning(TAG + e.getMessage());
        }
    }

    public static Pair<XMPMeta, PrimaryXmpInfo> parseFromBuffer(JpegSection jpegSection) {
        XMPMeta xmpMeta = getXmpMeta(jpegSection);
        if (xmpMeta == null) {
            return null;
        }
        if (isGoogleLivePhotoV1(xmpMeta)) {
            return parseLivePhotoV1XmpData(xmpMeta);
        }
        if (isGoogleLivePhotoV2(xmpMeta)) {
            return parseLivePhotoV2XmpData(xmpMeta);
        }
        PrimaryXmpInfo primaryXmpInfo = new PrimaryXmpInfo();
        int containerItemCount = 0;
        try {
            containerItemCount = xmpMeta.countArrayItems(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.CONTAINER_DIRECTORY);
        } catch (XMPException e) {
            logger.warning(TAG + e.getMessage());
        }
        if (containerItemCount > 0) {
            primaryXmpInfo.containerItems = new ArrayList();
            for (int index = 0; index < containerItemCount; index++) {
                primaryXmpInfo.containerItems.add(getContainerItem(xmpMeta, index));
            }
        }
        return new Pair<>(xmpMeta, primaryXmpInfo);
    }

    public static Pair<XMPMeta, PrimaryXmpInfo> parseLivePhotoV2XmpData(XMPMeta xmpMeta) {
        PrimaryXmpInfo primaryXmpInfo = new PrimaryXmpInfo();
        primaryXmpInfo.livePhotoSpecVersion = 2;
        int containerItemCount = 0;
        try {
            primaryXmpInfo.motionPhoto = parseIntSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PROP_NAME));
            primaryXmpInfo.motionPhotoVersion = parseStringSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PROP_VERSION));
            primaryXmpInfo.motionPhotoPresentationTimestampUs = parseLongSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PRESET_TIMESTAMP));
            primaryXmpInfo.motionPhotoPrimaryPresentationTimestampUs = parseLongSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_MOTION_PHOTO_PRIMARY_PRESET_TIMESTAMP), -1L);
            primaryXmpInfo.hdrgmVersion = parseStringSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_HDR_NAMESPACE, XmpSpec.HDR_VERSION));
            primaryXmpInfo.motionPhotoOwner = parseStringSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_PROP_OWNER));
            primaryXmpInfo.oLivePhotoVersion = parseIntSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_OLIVE_PHOTO_VERSION));
            primaryXmpInfo.oLiveVideoLength = parseLongSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_OLIVE_PHOTO_VIDEO_LENGTH));
            primaryXmpInfo.motionEnable = parseBooleanSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_MOTION_PHOTO_ENABLE));
            primaryXmpInfo.motionPhotoVideoStart = Long.valueOf(parseLongSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_MOTION_PHOTO_VIDEO_START), -1L));
            primaryXmpInfo.motionPhotoVideoEnd = Long.valueOf(parseLongSafe(xmpMeta.getProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_MOTION_PHOTO_VIDEO_END), -1L));
            containerItemCount = xmpMeta.countArrayItems(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.CONTAINER_DIRECTORY);
        } catch (XMPException e) {
            logger.warning(TAG + e.getMessage());
        }
        if (containerItemCount > 0) {
            primaryXmpInfo.containerItems = new ArrayList();
            for (int index = 0; index < containerItemCount; index++) {
                primaryXmpInfo.containerItems.add(getContainerItem(xmpMeta, index));
            }
        }
        return new Pair<>(xmpMeta, primaryXmpInfo);
    }

    public static Pair<XMPMeta, PrimaryXmpInfo> parseLivePhotoV1XmpData(XMPMeta xmpMeta) {
        return null;
    }

    public static boolean isGoogleLivePhotoV1(XMPMeta xmpMeta) {
        try {
            XMPProperty xmpProperty = xmpMeta.getProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PROP_NAME_V1);
            boolean isGoogleLivePhotoV1 = xmpProperty != null;
            return isGoogleLivePhotoV1;
        } catch (XMPException e) {
            logger.warning(TAG + e.getMessage());
            return false;
        }
    }

    public static boolean isGoogleLivePhotoV2(XMPMeta xmpMeta) {
        try {
            XMPProperty xmpProperty = xmpMeta.getProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PROP_NAME);
            boolean isGoogleLivePhotoV2 = xmpProperty != null;
            return isGoogleLivePhotoV2;
        } catch (XMPException e) {
            logger.warning(TAG + e.getMessage());
            return false;
        }
    }

    public static ContainerItem getContainerItem(XMPMeta xmpMeta, int structIndex) {
        String mimeType = "";
        String semantic = "";
        int length = -1;
        int padding = -1;
        try {
            mimeType = parseStringSafe(xmpMeta.getStructField(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, getStructName(structIndex), XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_MIME_TYPE_FIELD_NAME));
            semantic = parseStringSafe(xmpMeta.getStructField(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, getStructName(structIndex), XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_SEMANTIC_FIELD_NAME));
            length = parseIntegerSafe(xmpMeta.getStructField(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, getStructName(structIndex), XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_LENGTH_FIELD_NAME)).intValue();
            padding = parseIntegerSafe(xmpMeta.getStructField(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, getStructName(structIndex), XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_PADDING_FIELD_NAME)).intValue();
        } catch (XMPException e) {
            logger.warning(TAG + e.getMessage());
        }
        return new ContainerItem(mimeType, semantic, length, padding);
    }

    private static XMPMeta getXmpMeta(JpegSection jpegSection) {
        if (isXmpSection(jpegSection.getData())) {
            try {
                int end = getXMPContentEnd(jpegSection.getData());
                byte[] byteBuffer = new byte[end - 29];
                System.arraycopy(jpegSection.getData(), 29, byteBuffer, 0, byteBuffer.length);
                return XMPMetaFactory.parseFromBuffer(byteBuffer);
            } catch (XMPException e) {
                logger.warning(TAG + e.getMessage());
                return null;
            }
        }
        return null;
    }

    public static boolean isXmpSection(byte[] data) {
        if (data.length < 29) {
            return false;
        }
        byte[] header = new byte[29];
        System.arraycopy(data, 0, header, 0, 29);
        return new String(header, StandardCharsets.UTF_8).equals(XmpSpec.XMP_HEADER);
    }

    private static int getXMPContentEnd(byte[] data) {
        for (int i = data.length - 1; i > 0; i--) {
            if (data[i] == 62 && data[i - 1] != 63) {
                return i + 1;
            }
        }
        int i2 = data.length;
        return i2;
    }

    private static int parseIntSafe(Object property) {
        if (property != null) {
            return Integer.parseInt(property.toString());
        }
        return 0;
    }

    private int parseIntSafe(Object property, int defaultValue) {
        return property != null ? Integer.parseInt(property.toString()) : defaultValue;
    }

    private static long parseLongSafe(Object property) {
        if (property != null) {
            return Long.parseLong(property.toString());
        }
        return 0L;
    }

    private static long parseLongSafe(Object property, long defaultValue) {
        return property != null ? Long.parseLong(property.toString()) : defaultValue;
    }

    private static String parseStringSafe(Object property) {
        return property != null ? property.toString() : "";
    }

    private static boolean parseBooleanSafe(Object property) {
        return property != null && Boolean.parseBoolean(property.toString());
    }

    private static Integer parseIntegerSafe(Object property) {
        return Integer.valueOf(property != null ? Integer.parseInt(property.toString()) : 0);
    }

    private static String getStructName(int index) {
        return "Container:Directory[" + (index + 1) + "]/" + XmpSpec.CONTAINER_ITEM;
    }
}
