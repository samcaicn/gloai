package com.motion.core.olive.decoder;

import android.hardware.fingerprint.FingerprintManagerExtImpl;
import android.media.ExifInterface;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.util.Log;
import com.motion.core.olive.decoder.xmp.XmpSpec;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OLiveMotionPhotoDemux {
    private static final int BMFF_BOX_TYPE_SIZE = 4;
    private static final int BUFFER_SIZE = 1024;
    public static final String IMAGE_HEIC = "image/heic";
    public static final String IMAGE_JPEG = "image/jpeg";
    private static final int IMAGE_TYPE_HEIF = 2;
    private static final int IMAGE_TYPE_JPEG = 1;
    private static final int IMAGE_TYPE_UNKNOWN = 0;
    private static final long JSQZ = 1785950586;
    private static final long JXRS = 1786278515;
    private static final int SIGNATURE_CHECK_SIZE = 5000;
    private static final String TAG = "OLiveMotionPhotoDemux";
    private static final int US_TO_MS = 1000;
    public static final String VIDEO_MP4 = "video/mp4";
    private static final long WTMK = 2004118891;
    private static final byte[] JPEG_SIGNATURE = {-1, -40, -1};
    private static final byte[] HEIF_TYPE_FTYP = {102, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_REDUNDANT_AIDL, 121, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_SLOW_AIDL};
    private static final byte[] HEIF_BRAND_MIF1 = {109, 105, 102, 49};
    private static final byte[] HEIF_BRAND_HEIC = {104, 101, 105, 99};
    private static final byte[] HEIF_BRAND_AVIF = {97, 118, 105, 102};
    private static final byte[] HEIF_BRAND_AVIS = {97, 118, 105, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_PARTIAL_AIDL};
    private static final String[] MOTION_PHOTO_ATTRIBUTE_NAMES = {"Camera:MotionPhoto", XmpSpec.MOTION_PHOTO_PROP_NAME, "Camera:MicroVideo", XmpSpec.MOTION_PHOTO_PROP_VERSION_V1};
    private static final String[] DESCRIPTION_MOTION_PHOTO_PRESENTATION_TIMESTAMP_ATTRIBUTE_NAMES = {"Camera:MotionPhotoPresentationTimestampUs", XmpSpec.MOTION_PHOTO_PRESET_TIMESTAMP, "Camera:MicroVideoPresentationTimestampUs", XmpSpec.MOTION_PHOTO_PRESET_TIMESTAMP_V1};
    private static final String[] DESCRIPTION_MICRO_VIDEO_OFFSET_ATTRIBUTE_NAMES = {"Camera:MicroVideoOffset", XmpSpec.MOTION_PHOTO_VIDEO_OFFSET_V1};
    private static final String[] OLIVEPHOTO_VERSION = {XmpSpec.OPCAMERA_OLIVE_PHOTO_VERSION};
    private static List<ContainerItem> sContainerItems = new ArrayList();
    private static String sImageMime = "image/jpeg";
    private static boolean sIsLivePhoto = false;
    private static long sVideoLength = 0;
    private static long sVideoOffset = 0;
    private static long sFileExtenderLength = 0;
    private static long sFileLength = 0;
    private static long sMotionPhotoPresentationTimestampUs = 0;
    private static int sOLivePhotoVersion = 2;
    private int mVideoWidth = 0;
    private int mVideoHeight = 0;
    private int mVideoRotation = 0;
    private long mVideoDuration = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class ContainerItem {
        public final long length;
        public final String mime;
        public final long padding;
        public final String semantic;

        public ContainerItem(String mime, String semantic, long length, long padding) {
            this.mime = mime;
            this.semantic = semantic;
            this.length = length;
            this.padding = padding;
        }
    }

    public List<ContainerItem> getContainerItem() {
        return sContainerItems;
    }

    public long getMotionVideoLength() {
        return sVideoLength;
    }

    public static long getMotionVideoOffset(File sourceFile) throws IOException {
        if (sIsLivePhoto) {
            if (sOLivePhotoVersion == 1) {
                getFileExtenderLength(sourceFile);
                sVideoOffset = (sFileLength - sVideoLength) - sFileExtenderLength;
            } else {
                sVideoOffset = sFileLength - sVideoLength;
            }
        }
        return sVideoOffset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class FileExtender {
        private int mLength;
        private String mName;
        private int mOffset;
        private int mVersion;

        private FileExtender() {
        }
    }

    private static boolean getFileExtenderLength(File sourceFile) throws IOException {
        int len;
        RandomAccessFile file = new RandomAccessFile(sourceFile, "r");
        long fileLength = sFileLength;
        long position = fileLength - 8;
        long jsonTotalLength = 0;
        file.seek(position);
        byte[] buffer = new byte[8];
        if (file.read(buffer) == -1) {
            file.close();
            return false;
        }
        long type = byteArrayToIntMM(buffer, 0);
        long len1 = byteArrayToIntII(buffer, 4);
        if (type == JSQZ || type == WTMK || type == JXRS) {
            long position2 = fileLength - len1;
            file.seek(position2);
            int jsonLength = ((int) len1) - 9;
            byte[] typebuffer = new byte[jsonLength];
            int len2 = file.read(typebuffer);
            if (len2 == -1) {
                file.close();
                return false;
            }
            try {
                String jsonText = new String(typebuffer);
                JSONArray fxArray = new JSONArray(jsonText);
                int i = 0;
                while (true) {
                    len = len2;
                    try {
                        if (i >= fxArray.length()) {
                            break;
                        }
                        JSONObject fxObject = fxArray.getJSONObject(i);
                        JSONArray fxArray2 = fxArray;
                        new FileExtender();
                        int length = fxObject.getInt("mLength");
                        jsonTotalLength += length;
                        i++;
                        len2 = len;
                        fxArray = fxArray2;
                    } catch (JSONException e) {
                        Log.e(TAG, "invalid json bytes!");
                        sFileExtenderLength = jsonTotalLength + len1;
                        file.close();
                        return false;
                    }
                }
            } catch (JSONException e2) {
                len = len2;
            }
            sFileExtenderLength = jsonTotalLength + len1;
        }
        file.close();
        return false;
    }

    private static long byteArrayToIntII(byte[] b, int offset) {
        long lowValue = (b[offset] & 255) | ((b[offset + 1] & 255) << 8);
        long hightValue = ((b[offset + 2] & 255) << 16) | ((b[offset + 3] & 255) << 24);
        return lowValue | hightValue;
    }

    private static long byteArrayToIntMM(byte[] b, int offset) {
        long lowValue = (b[offset + 3] & 255) | ((b[offset + 2] & 255) << 8);
        long hightValue = ((b[offset + 1] & 255) << 16) | ((b[offset] & 255) << 24);
        return lowValue | hightValue;
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public int getVideoRotation() {
        return this.mVideoRotation;
    }

    public long getsVideoDuration() {
        return this.mVideoDuration;
    }

    public void getVideoInfo(File sourceFile) throws IOException {
        FileInputStream fis;
        Throwable th;
        MediaExtractor extractor = new MediaExtractor();
        try {
            fis = new FileInputStream(sourceFile);
            try {
                extractor.setDataSource(fis.getFD(), sVideoOffset, sVideoLength);
                int trackCount = extractor.getTrackCount();
                for (int i = 0; i < trackCount; i++) {
                    MediaFormat format = extractor.getTrackFormat(i);
                    String mime = format.getString("mime");
                    if (mime.startsWith("video/")) {
                        extractor.selectTrack(i);
                        long durationUs = format.getLong("durationUs");
                        int width = format.getInteger("width");
                        int height = format.getInteger("height");
                        int rotate = format.getInteger("rotation-degrees");
                        this.mVideoWidth = width;
                        this.mVideoHeight = height;
                        this.mVideoDuration = durationUs / 1000;
                        this.mVideoRotation = rotate;
                    }
                }
                fis.close();
                extractor.release();
            } catch (Throwable th2) {
                th = th2;
                if (fis != null) {
                    fis.close();
                }
                extractor.release();
                throw th;
            }
        } catch (Throwable th3) {
            fis = null;
            th = th3;
        }
    }

    public long getMotionPhotoPresentationTimestampUs() {
        return sMotionPhotoPresentationTimestampUs;
    }

    public void fileSplitter(File sourceFile, File picFile, File videoFile) throws IOException {
        byte[] buffer = new byte[1024];
        FileInputStream fis = null;
        FileOutputStream fos1 = null;
        FileOutputStream fos2 = null;
        try {
            try {
                fis = new FileInputStream(sourceFile);
                fos1 = new FileOutputStream(picFile);
                fos2 = new FileOutputStream(videoFile);
                int totalBytesRead = 0;
                boolean filechangeflag = false;
                int splitsize = (int) sVideoOffset;
                while (true) {
                    int bytesRead = fis.read(buffer);
                    if (bytesRead == -1 || totalBytesRead >= splitsize) {
                        break;
                    }
                    if (totalBytesRead + bytesRead > splitsize) {
                        fos1.write(buffer, 0, splitsize - totalBytesRead);
                        filechangeflag = true;
                        fos2.write(buffer, splitsize - totalBytesRead, (totalBytesRead + bytesRead) - splitsize);
                        totalBytesRead = 0;
                        splitsize = (int) sVideoLength;
                    } else {
                        if (!filechangeflag) {
                            fos1.write(buffer, 0, bytesRead);
                        } else {
                            fos2.write(buffer, 0, bytesRead);
                        }
                        totalBytesRead += bytesRead;
                    }
                }
                fis.close();
                fos1.close();
            } catch (Exception e) {
                Log.w(TAG, "open file failed");
                if (fis != null) {
                    fis.close();
                }
                if (fos1 != null) {
                    fos1.close();
                }
                if (fos2 == null) {
                    return;
                }
            }
            fos2.close();
        } catch (Throwable th) {
            if (fis != null) {
                fis.close();
            }
            if (fos1 != null) {
                fos1.close();
            }
            if (fos2 != null) {
                fos2.close();
            }
            throw th;
        }
    }

    public static boolean isLivePhoto(File sourceFile) throws IOException {
        ExifInterface exifInterface = new ExifInterface(sourceFile);
        if (exifInterface.getAttribute("Xmp") != null && exifInterface.getAttributeBytes("Xmp") != null) {
            String xmp = new String(exifInterface.getAttributeBytes("Xmp"), StandardCharsets.UTF_8);
            try {
                parseXMP(xmp);
            } catch (NumberFormatException | XmlPullParserException e) {
                Log.w(TAG, "Ignoring unexpected XMP metadata");
            }
        }
        sIsLivePhoto = sVideoLength > 0;
        if (sIsLivePhoto) {
            sFileLength = sourceFile.length();
        }
        return sIsLivePhoto;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0030. Please report as an issue. */
    private static boolean parseXMP(String xmpString) throws XmlPullParserException, IOException {
        int eventType;
        XmlPullParserFactory xmlPullParserFactory = XmlPullParserFactory.newInstance();
        XmlPullParser xpp = xmlPullParserFactory.newPullParser();
        xpp.setInput(new StringReader(xmpString));
        xpp.next();
        if (xpp.getEventType() == 2 && !xpp.getName().equals("x:xmpmeta")) {
            return false;
        }
        do {
            eventType = xpp.next();
            switch (eventType) {
                case 2:
                    if (xpp.getName().equals("rdf:Description")) {
                        if (!parseMotionPhotoFlagFromDescription(xpp)) {
                            return false;
                        }
                        parseOLivePhotoVersion(xpp);
                        parseMotionPhotoPresentationTimestampUsFromDescription(xpp);
                        sContainerItems = parseMicroVideoOffsetFromDescription(xpp);
                    } else if (!xpp.getName().equals(XmpSpec.CONTAINER_DIRECTORY)) {
                        if (xpp.getName().equals("GContainer:Directory")) {
                            sContainerItems = parseMotionPhotoV1Directory(xpp, "GContainer", "GContainerItem");
                        } else if (xpp.getName().equals(XmpSpec.CONTAINER_ITEM)) {
                            sContainerItems = parseContainerItem(eventType, xpp, XmpSpec.CONTAINER_PREFIX, XmpSpec.ITEM_PREFIX);
                        }
                    }
            }
        } while (eventType != 1);
        if (!sContainerItems.isEmpty()) {
            return true;
        }
        Log.d(TAG, "No motion photo information was parsed.");
        return false;
    }

    private static boolean isJpegFormat(byte[] signatureCheckBytes) throws IOException {
        for (int i = 0; i < JPEG_SIGNATURE.length; i++) {
            if (signatureCheckBytes[i] != JPEG_SIGNATURE[i]) {
                return false;
            }
        }
        return true;
    }

    private static String getAttributeValue(XmlPullParser xpp, String attributeName) {
        int attributeCount = xpp.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xpp.getAttributeName(i).equals(attributeName)) {
                return xpp.getAttributeValue(i);
            }
        }
        return null;
    }

    private static boolean parseMotionPhotoFlagFromDescription(XmlPullParser xpp) {
        for (String attributeName : MOTION_PHOTO_ATTRIBUTE_NAMES) {
            String attributeValue = getAttributeValue(xpp, attributeName);
            if (attributeValue != null) {
                int motionPhotoFlag = Integer.parseInt(attributeValue);
                return motionPhotoFlag == 1;
            }
        }
        return false;
    }

    private static void parseOLivePhotoVersion(XmlPullParser xpp) {
        for (String attributeName : OLIVEPHOTO_VERSION) {
            String attributeValue = getAttributeValue(xpp, attributeName);
            if (attributeValue != null) {
                sOLivePhotoVersion = Integer.parseInt(attributeValue);
            } else {
                sOLivePhotoVersion = 1;
            }
        }
    }

    private static long parseMotionPhotoPresentationTimestampUsFromDescription(XmlPullParser xpp) {
        for (String attributeName : DESCRIPTION_MOTION_PHOTO_PRESENTATION_TIMESTAMP_ATTRIBUTE_NAMES) {
            String attributeValue = getAttributeValue(xpp, attributeName);
            if (attributeValue != null) {
                long presentationTimestampUs = Long.parseLong(attributeValue);
                sMotionPhotoPresentationTimestampUs = presentationTimestampUs;
                if (presentationTimestampUs == -1) {
                    return 0L;
                }
                return presentationTimestampUs;
            }
        }
        return 0L;
    }

    private static List<ContainerItem> parseMicroVideoOffsetFromDescription(XmlPullParser xpp) {
        String[] strArr;
        String[] strArr2 = DESCRIPTION_MICRO_VIDEO_OFFSET_ATTRIBUTE_NAMES;
        int length = strArr2.length;
        int i = 0;
        while (i < length) {
            String attributeName = strArr2[i];
            String attributeValue = getAttributeValue(xpp, attributeName);
            if (attributeValue == null) {
                strArr = strArr2;
            } else {
                long microVideoOffset = Long.parseLong(attributeValue);
                sContainerItems.add(new ContainerItem(sImageMime, OLivePhoto.PRIMARY_SEMANTIC, 0L, 0L));
                strArr = strArr2;
                sContainerItems.add(new ContainerItem("video/mp4", OLivePhoto.MICRO_VIDEO_SEMANTIC, microVideoOffset, 0L));
            }
            i++;
            strArr2 = strArr;
        }
        return sContainerItems;
    }

    private static List<ContainerItem> parseMotionPhotoV1Directory(XmlPullParser xpp, String containerNamespacePrefix, String itemNamespacePrefix) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParser = xpp;
        String itemTagName = containerNamespacePrefix + ":Item";
        String str = containerNamespacePrefix + ":Directory";
        while (true) {
            int eventType = xpp.next();
            if (eventType == 2 && xpp.getName().equals(itemTagName)) {
                String mimeAttributeName = itemNamespacePrefix + ":Mime";
                String semanticAttributeName = itemNamespacePrefix + ":Semantic";
                String lengthAttributeName = itemNamespacePrefix + ":Length";
                String paddinghAttributeName = itemNamespacePrefix + ":Padding";
                String mime = getAttributeValue(xmlPullParser, mimeAttributeName);
                String semantic = getAttributeValue(xmlPullParser, semanticAttributeName);
                String length = getAttributeValue(xmlPullParser, lengthAttributeName);
                String padding = getAttributeValue(xmlPullParser, paddinghAttributeName);
                if (mime == null || semantic == null) {
                    return null;
                }
                sContainerItems.add(new ContainerItem(mime, semantic, length != null ? Long.parseLong(length) : 0L, padding != null ? Long.parseLong(padding) : 0L));
            }
            if (eventType != 3 || !xpp.getName().equals(itemTagName)) {
                xmlPullParser = xpp;
            } else {
                return sContainerItems;
            }
        }
    }

    private static List<ContainerItem> parseContainerItem(int eventType, XmlPullParser xpp, String containerNamespacePrefix, String itemNamespacePrefix) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParser = xpp;
        String str = itemNamespacePrefix;
        int eTyp = eventType;
        while (true) {
            if (eTyp == 2 && xpp.getName().equals(XmpSpec.CONTAINER_ITEM)) {
                String mimeAttributeName = str + ":Mime";
                String semanticAttributeName = str + ":Semantic";
                String lengthAttributeName = str + ":Length";
                String paddinghAttributeName = str + ":Padding";
                String mime = getAttributeValue(xmlPullParser, mimeAttributeName);
                String semantic = getAttributeValue(xmlPullParser, semanticAttributeName);
                String length = getAttributeValue(xmlPullParser, lengthAttributeName);
                String padding = getAttributeValue(xmlPullParser, paddinghAttributeName);
                if (mime == null || semantic == null) {
                    return null;
                }
                if (mime.equals("video/mp4") && length != null) {
                    sVideoLength = Long.parseLong(length);
                }
                sContainerItems.add(new ContainerItem(mime, semantic, length != null ? Long.parseLong(length) : 0L, padding != null ? Long.parseLong(padding) : 0L));
            }
            eTyp = xpp.next();
            if (eTyp != 3 || !xpp.getName().equals(XmpSpec.CONTAINER_ITEM)) {
                xmlPullParser = xpp;
                str = itemNamespacePrefix;
            } else {
                return sContainerItems;
            }
        }
    }
}
