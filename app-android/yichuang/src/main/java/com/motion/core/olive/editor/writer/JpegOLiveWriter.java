package com.motion.core.olive.editor.writer;

import android.content.Context;
import android.util.Log;
import android.util.Pair;
import com.motion.core.olive.decoder.jpeg.JpegSection;
import com.motion.core.olive.decoder.jpeg.JpegSectionParser;
import com.motion.core.olive.decoder.jpeg.JpegXmpParser;
import com.motion.core.olive.decoder.mpf.JpegMpfParser;
import com.motion.core.olive.decoder.mpf.MpfInfo;
import com.motion.core.olive.decoder.reader.JpegOLiveReader;
import com.motion.core.olive.decoder.source.FilePathSourceImpl;
import com.motion.core.olive.decoder.xmp.ContainerItem;
import com.motion.core.olive.decoder.xmp.PrimaryXmpInfo;
import com.motion.core.olive.decoder.xmp.XmpSpec;
import com.motion.core.utils.JpegSectionUtils;
import com.motion.core.xmp.XMPException;
import com.motion.core.xmp.XMPMeta;
import com.motion.core.xmp.XMPMetaFactory;
import com.motion.core.xmp.options.PropertyOptions;
import com.motion.core.xmp.options.SerializeOptions;
import com.motion.core.xmp.properties.XMPProperty;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JpegOLiveWriter implements OLiveWriter {
    private static final String TAG = "OLIVE.JpegOLiveWriter";
    private Context context;
    private JpegOLiveReader jpegOLiveReader;
    private List<JpegSection> jpegSections;
    private String path;

    public JpegOLiveWriter(Context context, String path) {
        this.context = null;
        this.path = null;
        this.jpegOLiveReader = null;
        this.jpegSections = null;
        this.context = context;
        this.path = path;
        this.jpegOLiveReader = new JpegOLiveReader(new FilePathSourceImpl(this.path));
        this.jpegSections = this.jpegOLiveReader.getSections();
        try {
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.CAMERA_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.CONTAINER_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_PREFIX);
            XMPMetaFactory.getSchemaRegistry().registerNamespace(XmpSpec.GOOGLE_HDR_NAMESPACE, XmpSpec.HDRGM_PREFIX);
        } catch (XMPException e) {
            Log.e(TAG, "[JpegOLiveWriter] construct fail: " + e.getMessage());
        }
    }

    @Override // com.motion.core.olive.editor.writer.OLiveWriter
    public boolean writeXmpInfo(PrimaryXmpInfo xmpInfo) {
        Pair<XMPMeta, PrimaryXmpInfo> pairXmpInfo = JpegSectionUtils.getPrimaryXmpInfo(this.jpegSections);
        if (this.jpegSections == null || this.jpegSections.isEmpty()) {
            Log.e(TAG, "jpeg sections is empty, not valid jpeg data");
            return false;
        }
        XMPMeta xmpMeta = XMPMetaFactory.create();
        if (pairXmpInfo != null && pairXmpInfo.first != null) {
            xmpMeta = (XMPMeta) pairXmpInfo.first;
        }
        PrimaryXmpInfo primaryXmpInfo = null;
        if (pairXmpInfo != null) {
            primaryXmpInfo = (PrimaryXmpInfo) pairXmpInfo.second;
        }
        if (primaryXmpInfo != null && primaryXmpInfo.isVersion1()) {
            updateXmpMetaByGoogleV1(xmpMeta, xmpInfo);
        } else {
            updateXmpMetaByGoogleV2(xmpMeta, xmpInfo);
        }
        return writeXMPMeta(xmpMeta);
    }

    private void updateXmpMetaByGoogleV2(XMPMeta xmpMeta, PrimaryXmpInfo xmpInfo) {
        try {
            xmpMeta.setProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PROP_NAME, Integer.valueOf(xmpInfo.motionPhoto));
            xmpMeta.setProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PROP_VERSION, xmpInfo.motionPhotoVersion);
            xmpMeta.setProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PRESET_TIMESTAMP, Long.valueOf(xmpInfo.motionPhotoPresentationTimestampUs));
            if (xmpInfo.motionPhotoPrimaryPresentationTimestampUs != -1) {
                xmpMeta.setProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_MOTION_PHOTO_PRIMARY_PRESET_TIMESTAMP, Long.valueOf(xmpInfo.motionPhotoPrimaryPresentationTimestampUs));
            }
            if (xmpInfo.motionPhotoVideoStart != null) {
                xmpMeta.setProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_MOTION_PHOTO_VIDEO_START, xmpInfo.motionPhotoVideoStart);
            }
            if (xmpInfo.motionPhotoVideoEnd != null) {
                xmpMeta.setProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_MOTION_PHOTO_VIDEO_END, xmpInfo.motionPhotoVideoEnd);
            }
            if (xmpInfo.motionEnable) {
                xmpMeta.setProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_MOTION_PHOTO_ENABLE, Boolean.valueOf(xmpInfo.motionEnable));
            }
            xmpMeta.setProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_PROP_OWNER, xmpInfo.motionPhotoOwner);
            xmpMeta.setProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_OLIVE_PHOTO_VERSION, Integer.valueOf(xmpInfo.oLivePhotoVersion));
            xmpMeta.setProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_OLIVE_PHOTO_VIDEO_LENGTH, Long.valueOf(xmpInfo.oLiveVideoLength));
            if (xmpInfo.hdrgmVersion != null && xmpInfo.hdrgmVersion.equals("") && xmpMeta.doesPropertyExist(XmpSpec.GOOGLE_HDR_NAMESPACE, XmpSpec.HDR_VERSION)) {
                XMPProperty xmpProperty = xmpMeta.getProperty(XmpSpec.GOOGLE_HDR_NAMESPACE, XmpSpec.HDR_VERSION);
                xmpMeta.setProperty(XmpSpec.GOOGLE_OPCAMERA_NAMESPACE, XmpSpec.OPCAMERA_PROP_HDRGM_VERSION, xmpProperty != null ? xmpProperty.getValue() : null);
                xmpMeta.deleteProperty(XmpSpec.GOOGLE_HDR_NAMESPACE, XmpSpec.HDR_VERSION);
            }
            xmpMeta.deleteProperty(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.CONTAINER_DIRECTORY);
            xmpMeta.setProperty(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.CONTAINER_DIRECTORY, null, new PropertyOptions().setArrayOrdered(true));
            List<ContainerItem> containerItems = xmpInfo.containerItems;
            if (containerItems != null) {
                for (int index = 0; index < containerItems.toArray().length; index++) {
                    ContainerItem containerItem = containerItems.get(index);
                    xmpMeta.appendArrayItem(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.CONTAINER_DIRECTORY, null, null, new PropertyOptions().setStruct(true));
                    xmpMeta.setStructField(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.getStructName(index), XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_MIME_TYPE_FIELD_NAME, containerItem.mimeType);
                    xmpMeta.setStructField(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.getStructName(index), XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_SEMANTIC_FIELD_NAME, containerItem.semantic);
                    if (containerItem.length != -1) {
                        xmpMeta.setStructField(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.getStructName(index), XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_LENGTH_FIELD_NAME, String.valueOf(containerItem.length));
                    }
                    if (containerItem.padding != -1) {
                        xmpMeta.setStructField(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.getStructName(index), XmpSpec.GOOGLE_PHOTOS_CONTAINER_ITEM_NAMESPACE, XmpSpec.ITEM_PADDING_FIELD_NAME, String.valueOf(containerItem.padding));
                    }
                }
            }
        } catch (XMPException e) {
            Log.e(TAG, "[updateXmpMetaByGoogleV2] fail: " + e.getMessage());
        }
    }

    private void updateXmpMetaByGoogleV1(XMPMeta xmpMeta, PrimaryXmpInfo xmpInfo) {
        try {
            xmpMeta.setProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PROP_NAME_V1, Integer.valueOf(xmpInfo.motionPhoto));
            xmpMeta.setProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PROP_VERSION_V1, xmpInfo.motionPhotoVersion);
            xmpMeta.setProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_PRESET_TIMESTAMP_V1, Long.valueOf(xmpInfo.motionPhotoPresentationTimestampUs));
            xmpMeta.setProperty(XmpSpec.GOOGLE_GCAMERA_NAMESPACE, XmpSpec.MOTION_PHOTO_VIDEO_OFFSET_V1, Long.valueOf(xmpInfo.motionPhotoVideoOffset));
        } catch (XMPException e) {
            Log.e(TAG, "[updateXmpMetaByGoogleV1] fail: " + e.getMessage());
        }
    }

    private boolean writeXMPMeta(XMPMeta xmpMeta) {
        if (this.jpegSections == null || this.jpegSections.isEmpty()) {
            return false;
        }
        try {
            this.jpegSections = insertXMPSection(this.jpegSections, xmpMeta);
            if (this.jpegSections != null && !this.jpegSections.isEmpty()) {
                OutputStream outputStream = getOutputStream();
                try {
                    writeJpegFile(outputStream, this.jpegSections);
                    if (outputStream != null) {
                        outputStream.close();
                        return true;
                    }
                    return true;
                } finally {
                }
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "[writeXMPMeta] failed:", e);
            return false;
        }
    }

    public OutputStream getOutputStream(boolean append) {
        try {
            return new FileOutputStream(this.path, append);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public OutputStream getOutputStream() {
        try {
            return new FileOutputStream(this.path, false);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public InputStream getInputStream() {
        try {
            return new FileInputStream(this.path);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void setJpegSections(List<JpegSection> sections) {
        this.jpegSections = sections;
    }

    public List<JpegSection> getJpegSections() {
        return this.jpegSections;
    }

    public JpegOLiveReader getOLiveReader() {
        return this.jpegOLiveReader;
    }

    private List<JpegSection> insertXMPSection(List<JpegSection> sections, XMPMeta xmpMeta) {
        if (sections.size() <= 1) {
            return null;
        }
        try {
            SerializeOptions options = new SerializeOptions();
            options.setUseCompactFormat(true);
            options.setOmitPacketWrapper(true);
            byte[] buffer = XMPMetaFactory.serializeToBuffer(xmpMeta, options);
            if (buffer.length > 65502) {
                return null;
            }
            byte[] xmpData = new byte[buffer.length + 29];
            System.arraycopy(XmpSpec.XMP_HEADER.getBytes(StandardCharsets.UTF_8), 0, xmpData, 0, 29);
            System.arraycopy(buffer, 0, xmpData, 29, buffer.length);
            JpegSection xmpSection = new JpegSection();
            xmpSection.marker = 225;
            xmpSection.length = xmpData.length + 2;
            xmpSection.data = xmpData;
            for (int i = 0; i < sections.size(); i++) {
                if (sections.get(i).marker == 225 && JpegXmpParser.isXmpSection(sections.get(i).data)) {
                    sections.set(i, xmpSection);
                    return sections;
                }
            }
            List<JpegSection> newSections = new ArrayList<>();
            int position = findBestPosForXmp(sections);
            newSections.addAll(sections.subList(0, position));
            newSections.add(xmpSection);
            newSections.addAll(sections.subList(position, sections.size()));
            return newSections;
        } catch (XMPException e) {
            return null;
        }
    }

    private List<JpegSection> insertMPFSection(List<JpegSection> sections, MpfInfo mpfInfo) {
        if (sections.size() <= 1) {
            return null;
        }
        byte[] mpfDataByteArray = mpfInfo.toByteArray();
        JpegSection mpfSection = new JpegSection();
        mpfSection.marker = 226;
        mpfSection.length = mpfDataByteArray.length + 2;
        mpfSection.data = mpfDataByteArray;
        for (int i = 0; i < sections.size(); i++) {
            if (sections.get(i).marker == 226 && JpegMpfParser.isMpfSection(sections.get(i).data)) {
                sections.set(i, mpfSection);
                return sections;
            }
        }
        List<JpegSection> newSections = new ArrayList<>();
        int position = findBestPosForMpf(sections);
        newSections.addAll(sections.subList(0, position));
        newSections.add(mpfSection);
        newSections.addAll(sections.subList(position, sections.size()));
        return newSections;
    }

    private int findBestPosForXmp(List<JpegSection> jpegSections) {
        int lastPosition = findLastSpecifyMarkerSectionPosition(jpegSections, 225);
        if (lastPosition == -1) {
            lastPosition = findLastSpecifyMarkerSectionPosition(jpegSections, 224);
        }
        if (lastPosition == -1) {
            return 0;
        }
        return lastPosition;
    }

    private int findBestPosForMpf(List<JpegSection> jpegSections) {
        int lastPosition = findLastSpecifyMarkerSectionPosition(jpegSections, 226);
        if (lastPosition == -1) {
            lastPosition = findLastSpecifyMarkerSectionPosition(jpegSections, 225);
        }
        if (lastPosition == -1) {
            lastPosition = findLastSpecifyMarkerSectionPosition(jpegSections, 224);
        }
        if (lastPosition == -1) {
            return 0;
        }
        return lastPosition;
    }

    private int findLastSpecifyMarkerSectionPosition(List<JpegSection> jpegSections, int marker) {
        int lastPosition = -1;
        for (int i = 0; i < jpegSections.size(); i++) {
            if (jpegSections.get(i).marker == marker) {
                lastPosition = i;
            }
        }
        return lastPosition;
    }

    @Override // com.motion.core.olive.editor.writer.OLiveWriter
    public boolean writeMpfInfo(MpfInfo mpfInfo) {
        if (this.jpegSections == null || this.jpegSections.isEmpty()) {
            Log.e(TAG, "[writeMpfInfo] jpeg file sections is empty");
            return false;
        }
        try {
            this.jpegSections = insertMPFSection(this.jpegSections, mpfInfo);
            if (this.jpegSections != null && !this.jpegSections.isEmpty()) {
                OutputStream outputStream = getOutputStream();
                try {
                    writeJpegFile(outputStream, this.jpegSections);
                    if (outputStream != null) {
                        outputStream.close();
                        return true;
                    }
                    return true;
                } finally {
                }
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "[writeXMPMeta] failed:" + e.getMessage());
            return false;
        }
    }

    public void writeJpegFile(OutputStream os, List<JpegSection> sections) {
        try {
            os.write(255);
            os.write(216);
            for (JpegSection section : sections) {
                os.write(255);
                os.write(section.getMarker());
                if (section.getLength() > 0) {
                    int lh = section.getLength() >> 8;
                    int ll = section.getLength() & 255;
                    os.write(lh);
                    os.write(ll);
                }
                os.write(section.getData());
            }
            InputStream is = getInputStream();
            try {
                this.jpegSections = JpegSectionParser.parseStream(is);
                if (is != null) {
                    is.close();
                }
            } finally {
            }
        } catch (IOException e) {
            Log.e(TAG, "[writeJpegFile] fail: " + e.getMessage());
        }
    }
}
