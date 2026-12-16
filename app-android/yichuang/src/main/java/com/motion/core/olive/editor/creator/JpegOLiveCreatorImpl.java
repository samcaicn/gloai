package com.motion.core.olive.editor.creator;

import android.content.Context;
import android.media.ExifInterface;
import android.util.Log;
import android.util.Pair;
import com.motion.core.olive.decoder.OLivePhoto;
import com.motion.core.olive.decoder.jpeg.JpegSection;
import com.motion.core.olive.decoder.jpeg.JpegXmpParser;
import com.motion.core.olive.decoder.mpf.JpegMpfParser;
import com.motion.core.olive.decoder.mpf.MpfInfo;
import com.motion.core.olive.decoder.mpf.MpfSpec;
import com.motion.core.olive.decoder.xmp.ContainerItem;
import com.motion.core.olive.decoder.xmp.PrimaryXmpInfo;
import com.motion.core.olive.editor.OLiveCreator;
import com.motion.core.olive.editor.utils.EditorFileUtils;
import com.motion.core.olive.editor.writer.JpegOLiveWriter;
import com.motion.core.utils.JpegSectionUtils;
import com.motion.core.xmp.XMPMeta;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JpegOLiveCreatorImpl implements OLiveCreator {
    private static final String TAG = "JpegOLiveCreatorImpl";
    private Context context;
    private JpegOLiveWriter oLiveWriter;
    private String path;

    public JpegOLiveCreatorImpl(Context context, String path) {
        this.context = null;
        this.path = null;
        this.oLiveWriter = null;
        this.context = context;
        this.path = path;
        this.oLiveWriter = new JpegOLiveWriter(this.context, this.path);
    }

    @Override // com.motion.core.olive.editor.OLiveCreator
    public int setVideoData(InputStream videoStream, String videoMimeType, long coverTimeUs, String owner) {
        if (!new File(this.path).exists()) {
            Log.w(TAG, "[setVideoData]: source file not exist");
            return 7;
        }
        checkSectionOrder();
        List<JpegSection> sections = this.oLiveWriter.getJpegSections();
        if (sections == null) {
            Log.e(TAG, "[setVideoData]: parse jpeg section error");
            return 1;
        }
        long oldImageFileLength = new File(this.path).length();
        boolean writeXmpResult = false;
        try {
            PrimaryXmpInfo xmpMetaData = getXmpMetaData(sections, videoStream.available(), videoMimeType, coverTimeUs, owner);
            xmpMetaData.oLiveVideoLength = videoStream.available();
            writeXmpResult = this.oLiveWriter.writeXmpInfo(xmpMetaData);
        } catch (IOException e) {
            Log.e(TAG, "[setVideoData]: write xmp info error");
        }
        if (!writeXmpResult) {
            Log.e(TAG, "[setVideoData]: write xmp data error");
            return 3;
        }
        long imageFileOffset = new File(this.path).length() - oldImageFileLength;
        MpfInfo mpfInfo = getMpfMetaData(sections, imageFileOffset);
        if (mpfInfo != null) {
            boolean writeMpfResult = this.oLiveWriter.writeMpfInfo(mpfInfo);
            if (!writeMpfResult) {
                Log.e(TAG, "[setVideoData]: write mpf data error");
                return 4;
            }
        }
        if (!EditorFileUtils.writeDataToFile(this.oLiveWriter.getOutputStream(true), videoStream)) {
            Log.e(TAG, "[setVideoData]: append video data error");
            return 5;
        }
        return 0;
    }

    private void setOlivePhotoTag() {
        try {
            ExifInterface exifInterface = new ExifInterface(this.path);
            exifInterface.setAttribute("UserComment", "oplus_8388608");
            exifInterface.saveAttributes();
        } catch (IOException e) {
            Log.e(TAG, "[setVideoData] fail: " + e.getMessage());
        }
    }

    private void checkSectionOrder() {
        List<MpfInfo.MPEntry> mpEntries;
        int xmpPosition = -1;
        int mpfPosition = -1;
        List<JpegSection> jpegSections = this.oLiveWriter.getJpegSections();
        if (jpegSections == null) {
            Log.w(TAG, "checkSectionOrder: pic sections is null");
            return;
        }
        for (int index = 0; index < jpegSections.size(); index++) {
            JpegSection jpegSection = jpegSections.get(index);
            if (jpegSection.getMarker() == 226 && JpegMpfParser.isMpfSection(jpegSection.getData())) {
                mpfPosition = index;
            }
            if (jpegSection.getMarker() == 225 && JpegXmpParser.isXmpSection(jpegSection.getData())) {
                xmpPosition = index;
            }
        }
        if (xmpPosition < mpfPosition) {
            Log.d(TAG, "checkSectionOrder: no need to adjust order");
            return;
        }
        if (xmpPosition != -1 && mpfPosition != -1) {
            Log.d(TAG, "checkSectionOrder:  need to adjust order, mpfPosition=" + mpfPosition + " xmpPosition=" + xmpPosition);
            MpfInfo mpfInfo = JpegMpfParser.parseFromBuffer(jpegSections.get(mpfPosition).getData());
            if (mpfInfo != null) {
                int mpfLength = jpegSections.get(mpfPosition).getData().length + 2 + 2;
                int xmpLength = jpegSections.get(xmpPosition).getData().length + 2 + 2;
                MpfInfo.MPFValue mpfValue = mpfInfo.mpfValue;
                if (mpfValue != null && (mpEntries = mpfValue.mpEntries) != null) {
                    for (MpfInfo.MPEntry entry : mpEntries) {
                        if (entry.imageDataOffset != 0) {
                            entry.imageDataOffset -= ((jpegSections.get(xmpPosition).getOffset() - jpegSections.get(mpfPosition).getOffset()) - mpfLength) + xmpLength;
                            Log.d(TAG, "checkSectionOrder imageDataOffset= " + entry.imageDataOffset);
                        }
                    }
                }
                jpegSections.get(mpfPosition).setData(mpfInfo.toByteArray());
                JpegSection jpegSection2 = jpegSections.get(mpfPosition);
                jpegSections.set(mpfPosition, jpegSections.get(xmpPosition));
                jpegSections.set(xmpPosition, jpegSection2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.path);
                    try {
                        this.oLiveWriter.writeJpegFile(fileOutputStream, jpegSections);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    Log.e(TAG, "[checkSectionOrder] fail: " + e.getMessage());
                }
            }
        }
    }

    private PrimaryXmpInfo getXmpMetaData(List<JpegSection> sections, int videoSize, String videoMimeType, long coverTimeUs, String owner) {
        ContainerItem videoItem = new ContainerItem(videoMimeType, OLivePhoto.MICRO_VIDEO_SEMANTIC, videoSize, 0);
        Pair<XMPMeta, PrimaryXmpInfo> pair = JpegSectionUtils.getPrimaryXmpInfo(sections);
        PrimaryXmpInfo primaryXmpInfo = pair != null ? (PrimaryXmpInfo) pair.second : null;
        if (primaryXmpInfo != null) {
            primaryXmpInfo.motionPhoto = 1;
            primaryXmpInfo.motionPhotoVersion = "1";
            primaryXmpInfo.motionPhotoPresentationTimestampUs = coverTimeUs;
            List<ContainerItem> containerItems = primaryXmpInfo.containerItems;
            if (containerItems == null || !containerItems.add(videoItem)) {
                List<ContainerItem> newContainerItems = new ArrayList<>();
                newContainerItems.add(videoItem);
                primaryXmpInfo.containerItems = newContainerItems;
            }
        }
        if (primaryXmpInfo == null) {
            ContainerItem xmpInfo = new ContainerItem("image/jpeg", OLivePhoto.PRIMARY_SEMANTIC, 0, 0);
            List<ContainerItem> items = new ArrayList<>();
            items.add(xmpInfo);
            items.add(videoItem);
            primaryXmpInfo = PrimaryXmpInfo.build(coverTimeUs, items);
            primaryXmpInfo.motionPhotoPrimaryPresentationTimestampUs = coverTimeUs;
        }
        primaryXmpInfo.motionPhotoOwner = owner;
        primaryXmpInfo.oLivePhotoVersion = 2;
        return primaryXmpInfo;
    }

    private MpfInfo getMpfMetaData(List<JpegSection> sections, long xmpFileOffset) {
        MpfInfo.MPEntry mpEntry;
        MpfInfo oldMpfInfo = JpegSectionUtils.getMpfInfo(sections);
        List<MpfInfo.MpfItem> mpfItems = new ArrayList<>();
        if (oldMpfInfo != null && oldMpfInfo.mpfValue != null && oldMpfInfo.mpfValue.mpEntries != null) {
            for (MpfInfo.MPEntry mpEntry2 : oldMpfInfo.mpfValue.mpEntries) {
                mpfItems.add(new MpfInfo.MpfItem(MpfSpec.MP_TYPE_CODE_UNDEFINED, mpEntry2.imageDataOffset, mpEntry2.imageSize));
            }
        }
        if (mpfItems.isEmpty()) {
            MpfInfo.MpfItem baseImageEntry = new MpfInfo.MpfItem(MpfSpec.MP_TYPE_CODE_UNDEFINED, 0, (int) EditorFileUtils.getFileSize(this.path));
            mpfItems.add(0, baseImageEntry);
        }
        MpfInfo newMpfInfo = MpfInfo.build(mpfItems);
        int mpfSizeOffset = 0;
        if (newMpfInfo != null) {
            byte[] byteArray = newMpfInfo.toByteArray();
            if (byteArray.length > 0) {
                mpfSizeOffset = byteArray.length;
            }
        }
        if (oldMpfInfo != null) {
            byte[] byteArray2 = oldMpfInfo.toByteArray();
            if (byteArray2.length > 0) {
                mpfSizeOffset -= byteArray2.length;
            }
        }
        if (mpfItems.size() > 1) {
            if (newMpfInfo != null && newMpfInfo.mpfValue != null && newMpfInfo.mpfValue.mpEntries != null) {
                for (MpfInfo.MPEntry mpEntry3 : newMpfInfo.mpfValue.mpEntries) {
                    if (mpEntry3.imageDataOffset == 0) {
                        mpEntry3.imageSize += (int) (mpfSizeOffset + xmpFileOffset);
                    } else {
                        mpEntry3.imageDataOffset += mpfSizeOffset;
                    }
                }
            }
        } else if (newMpfInfo != null && newMpfInfo.mpfValue != null && newMpfInfo.mpfValue.mpEntries != null && !newMpfInfo.mpfValue.mpEntries.isEmpty() && (mpEntry = newMpfInfo.mpfValue.mpEntries.get(0)) != null) {
            mpEntry.imageSize += mpfSizeOffset + 2 + 2;
        }
        Log.d(TAG, "olive mpf items size=${mpfItems.size}, exclude video");
        return newMpfInfo;
    }
}
