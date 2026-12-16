package com.motion.core.olive.decoder;

import android.text.TextUtils;
import android.util.Log;
import com.motion.core.olive.decoder.jpeg.JpegSection;
import com.motion.core.olive.decoder.livephoto.IndividualImage;
import com.motion.core.olive.decoder.livephoto.MicroVideo;
import com.motion.core.olive.decoder.mpf.MpfInfo;
import com.motion.core.olive.decoder.reader.JpegOLiveReader;
import com.motion.core.olive.decoder.reader.OLiveReader;
import com.motion.core.olive.decoder.source.DecodeSource;
import com.motion.core.olive.decoder.utils.NumberExt;
import com.motion.core.olive.decoder.xmp.ContainerItem;
import com.motion.core.olive.decoder.xmp.PrimaryXmpInfo;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OLiveDecodeImpl implements OLiveDecode {
    private static final String TAG = "OLIVE.OLiveDecodeImpl";
    private DecodeSource mDecodeSource;
    private OLiveReader mOliveReader;
    private PrimaryXmpInfo mPrimaryXmpInfo = null;
    private MpfInfo mMpfInfo = null;
    private OLivePhoto mOlivePhoto = null;
    private Logger mLOGGER = Logger.getLogger(TAG);

    public OLiveDecodeImpl(DecodeSource mDecodeSource) {
        this.mDecodeSource = mDecodeSource;
        this.mOliveReader = new JpegOLiveReader(mDecodeSource);
    }

    @Override // com.motion.core.olive.decoder.OLiveDecode
    public boolean isLivePhoto() {
        return this.mOliveReader.isLivePhoto();
    }

    @Override // com.motion.core.olive.decoder.OLiveDecode
    public boolean isCoverChanged() {
        return (this.mOlivePhoto == null || this.mOlivePhoto.getOriginalImage() == null) ? false : true;
    }

    public long getFileLength() {
        return this.mDecodeSource.getSourceSize();
    }

    @Override // com.motion.core.olive.decoder.OLiveDecode
    public OLivePhoto decode() {
        if (this.mOlivePhoto != null) {
            return this.mOlivePhoto;
        }
        if (!isLivePhoto()) {
            return null;
        }
        if (this.mPrimaryXmpInfo == null) {
            this.mPrimaryXmpInfo = this.mOliveReader.getPrimaryXmpInfo();
        }
        if (this.mPrimaryXmpInfo != null) {
            if (this.mPrimaryXmpInfo.isVersion1()) {
                decodeV1Spec();
            } else if (this.mPrimaryXmpInfo.isVersion2()) {
                decodeV2Spec();
            }
            this.mLOGGER.info("$TAG, [decode] costTime:${System.currentTimeMillis() - startTime}");
            return this.mOlivePhoto;
        }
        this.mLOGGER.info("$TAG, [decode] this live photo has no xmp info.");
        return null;
    }

    @Override // com.motion.core.olive.decoder.OLiveDecode
    public InputStream getCoverStream() {
        try {
            InputStream inputStream = this.mDecodeSource.getInputStream();
            if (inputStream != null) {
                try {
                    if (this.mOlivePhoto != null && this.mOlivePhoto.getCoverImage() != null) {
                        InputStream stream = this.mOlivePhoto.getCoverImage().getStream(inputStream);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return stream;
                    }
                } finally {
                }
            }
            if (inputStream != null) {
                inputStream.close();
                return null;
            }
            return null;
        } catch (Exception e) {
            Log.e(TAG, "[getOriginalStream] fail: " + e.getMessage());
            return null;
        }
    }

    @Override // com.motion.core.olive.decoder.OLiveDecode
    public InputStream getOriginalStream() {
        try {
            InputStream inputStream = this.mDecodeSource.getInputStream();
            if (inputStream != null) {
                try {
                    if (this.mOlivePhoto != null && this.mOlivePhoto.getCoverImage() != null && this.mOlivePhoto.getOriginalImage() != null) {
                        InputStream stream = this.mOlivePhoto.getOriginalImage().getStream(inputStream);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return stream;
                    }
                } finally {
                }
            }
            if (inputStream != null) {
                inputStream.close();
                return null;
            }
            return null;
        } catch (Exception e) {
            Log.e(TAG, "[getOriginalStream] fail: " + e.getMessage());
            return null;
        }
    }

    @Override // com.motion.core.olive.decoder.OLiveDecode
    public InputStream getVideoStream() {
        try {
            InputStream inputStream = this.mDecodeSource.getInputStream();
            if (inputStream != null) {
                try {
                    if (this.mOlivePhoto != null && this.mOlivePhoto.getMicroVideo() != null) {
                        InputStream videoStream = this.mOlivePhoto.getMicroVideo().getVideoStream(inputStream);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return videoStream;
                    }
                } finally {
                }
            }
            if (inputStream != null) {
                inputStream.close();
                return null;
            }
            return null;
        } catch (Exception e) {
            Log.e(TAG, "[getVideoStream] fail: " + e.getMessage());
            return null;
        }
    }

    private void decodeV1Spec() {
        this.mOlivePhoto = new OLivePhoto();
        this.mOlivePhoto.images = new ArrayList();
        this.mOlivePhoto.coverTimeInUs = this.mPrimaryXmpInfo != null ? this.mPrimaryXmpInfo.motionPhotoPresentationTimestampUs : 0L;
        IndividualImage image = new IndividualImage();
        MicroVideo video = new MicroVideo();
        image.mime = "image/jpeg";
        image.offset = 0L;
        image.size = getFileLength();
        image.semantic = OLivePhoto.PRIMARY_SEMANTIC;
        if (this.mOlivePhoto != null && this.mOlivePhoto.images != null) {
            this.mOlivePhoto.images.add(image);
        }
        video.mime = "video/mp4";
        video.offset = getFileLength() - (this.mPrimaryXmpInfo != null ? this.mPrimaryXmpInfo.motionPhotoVideoOffset : 0L);
        video.length = this.mPrimaryXmpInfo != null ? this.mPrimaryXmpInfo.motionPhotoVideoOffset : 0L;
        this.mOlivePhoto.microVideo = video;
    }

    private void decodeV2Spec() {
        if (this.mPrimaryXmpInfo == null || this.mPrimaryXmpInfo.containerItems == null || this.mPrimaryXmpInfo.containerItems.isEmpty()) {
            this.mLOGGER.info("$TAG, [decodeV2Spec] xmp containerItems is null or empty.It's not valid, livePhoto v2 at least have primary image and video in XMP.");
            return;
        }
        if (this.mMpfInfo == null) {
            this.mMpfInfo = this.mOliveReader.getMpfInfo();
        }
        decodeV2(this.mMpfInfo, this.mPrimaryXmpInfo);
    }

    private void decodeV2(MpfInfo mpfInfo, PrimaryXmpInfo mPrimaryXmpInfo) {
        int mpEndianOffset = ((JpegOLiveReader) this.mOliveReader).getMpEndianOffset();
        if (mpEndianOffset == 0) {
            this.mLOGGER.info("$TAG, [decodeV2Spec] mpEndianOffset is 0, not valid MPF format");
            return;
        }
        this.mOlivePhoto = new OLivePhoto();
        this.mOlivePhoto.oLivePhotoVersion = mPrimaryXmpInfo != null ? mPrimaryXmpInfo.oLivePhotoVersion : 1;
        this.mOlivePhoto.oliveEnable = mPrimaryXmpInfo != null && mPrimaryXmpInfo.motionEnable;
        this.mOlivePhoto.oLivePhotoOwner = mPrimaryXmpInfo != null ? mPrimaryXmpInfo.motionPhotoOwner : "";
        this.mOlivePhoto.images = new ArrayList();
        this.mOlivePhoto.coverTimeInUs = mPrimaryXmpInfo != null ? mPrimaryXmpInfo.motionPhotoPresentationTimestampUs : 0L;
        this.mOlivePhoto.primaryPhotoTimeInUs = mPrimaryXmpInfo != null ? mPrimaryXmpInfo.motionPhotoPrimaryPresentationTimestampUs : -1L;
        MicroVideo video = new MicroVideo();
        if (mPrimaryXmpInfo != null && mPrimaryXmpInfo.containerItems != null) {
            for (int index = 0; index < mPrimaryXmpInfo.containerItems.size(); index++) {
                ContainerItem xmp = mPrimaryXmpInfo.containerItems.get(index);
                if (TextUtils.equals(xmp.semantic, OLivePhoto.MICRO_VIDEO_SEMANTIC)) {
                    video.mime = xmp.mimeType;
                    video.length = xmp.length;
                    video.videoStartUs = mPrimaryXmpInfo.motionPhotoVideoStart.longValue();
                    video.videoEndUs = mPrimaryXmpInfo.motionPhotoVideoEnd.longValue();
                    video.realLength = mPrimaryXmpInfo.oLiveVideoLength == 0 ? video.length : mPrimaryXmpInfo.oLiveVideoLength;
                } else {
                    IndividualImage image = new IndividualImage();
                    MpfInfo.MPEntry entry = null;
                    if (mpfInfo != null && mpfInfo.mpfValue != null && mpfInfo.mpfValue.mpEntries != null) {
                        entry = mpfInfo.mpfValue.mpEntries.get(index);
                    }
                    image.mime = xmp.mimeType;
                    image.size = entry != null ? entry.imageSize : 0L;
                    image.semantic = xmp.semantic;
                    if (!TextUtils.equals(image.semantic, OLivePhoto.PRIMARY_SEMANTIC)) {
                        image.offset = (entry != null ? entry.imageDataOffset : 0) + mpEndianOffset;
                    }
                    if (this.mOlivePhoto.images != null) {
                        this.mOlivePhoto.images.add(image);
                    }
                }
            }
            if (this.mOlivePhoto.images != null) {
                if (this.mOlivePhoto.images.isEmpty()) {
                    this.mLOGGER.warning("olive have no image");
                    return;
                }
                if (this.mOlivePhoto.images.size() == 1 && mpfInfo != null && mpfInfo.mpfValue != null && mpfInfo.mpfValue.mpEntries != null && mpfInfo.mpfValue.mpEntries.isEmpty()) {
                    video.offset = getFileLength() - video.length;
                } else {
                    if (mpfInfo != null && mpfInfo.mpfValue != null && mpfInfo.mpfValue.mpEntries != null && mpfInfo.mpfValue.mpEntries.size() == 1) {
                        this.mOlivePhoto.images.get(0).size = getPrimaryImageSize(this.mOlivePhoto.images.get(0).size);
                    } else if (mpfInfo != null && mpfInfo.mpfValue != null && mpfInfo.mpfValue.mpEntries != null && mpfInfo.mpfValue.mpEntries.size() > 1 && this.mOlivePhoto.images.size() > 1) {
                        this.mOlivePhoto.images.get(0).size = this.mOlivePhoto.images.get(1).offset;
                    }
                    IndividualImage lastIndividualImage = this.mOlivePhoto.images.get(this.mOlivePhoto.images.size() - 1);
                    video.offset = lastIndividualImage.offset + lastIndividualImage.size;
                    if (mPrimaryXmpInfo != null && mPrimaryXmpInfo.oLivePhotoVersion >= 2 && mpfInfo != null && mpfInfo.mpfValue != null && mpfInfo.mpfValue.mpEntries != null && mpfInfo.mpfValue.mpEntries.size() == 1) {
                        video.offset = getFileLength() - video.length;
                        this.mLOGGER.info("video.offset:calculate by fileLength minus video size");
                    }
                    this.mLOGGER.info("video.offset:" + NumberExt.toHexString(video.offset) + ",size:" + this.mOlivePhoto.images.size() + ",videoLength:" + video.length);
                }
                this.mOlivePhoto.microVideo = video;
            }
        }
    }

    private long getPrimaryImageSize(long originalSize) {
        JpegSection sosSection = null;
        if (this.mOliveReader != null && ((JpegOLiveReader) this.mOliveReader).getSections() != null) {
            Iterator<JpegSection> it = ((JpegOLiveReader) this.mOliveReader).getSections().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JpegSection section = it.next();
                if (section.marker == 218) {
                    sosSection = section;
                    break;
                }
            }
        }
        boolean videoPositionFound = false;
        long primaryImageSize = originalSize;
        if (sosSection != null) {
            byte[] pattern = JpegSection.MP4_FTYP_SPEC.getBytes(StandardCharsets.UTF_8);
            int currentPosition = (int) ((originalSize - sosSection.offset) - 200000);
            if (currentPosition < 0) {
                currentPosition = 0;
            }
            this.mLOGGER.info("getPrimaryImageSize startPosition=$currentPosition");
            while (currentPosition < sosSection.data.length - pattern.length) {
                if (sosSection.data[currentPosition] == pattern[0]) {
                    videoPositionFound = true;
                    for (int i = 0; i < pattern.length; i++) {
                        if (sosSection.data[currentPosition + i] != pattern[i]) {
                            videoPositionFound = false;
                        }
                    }
                }
                if (videoPositionFound) {
                    break;
                }
                currentPosition++;
            }
            if (videoPositionFound) {
                primaryImageSize = ((sosSection.offset + 2) + currentPosition) - 4;
            }
        }
        this.mLOGGER.info("primary image size=$primaryImageSize, videoPositionFound=$videoPositionFound");
        return primaryImageSize;
    }

    @Override // com.motion.core.olive.decoder.OLiveDecode
    public boolean exportVideo(OutputStream targetOutputStream) {
        try {
            InputStream inputStream = this.mDecodeSource.getInputStream();
            if (inputStream != null) {
                try {
                    if (this.mOlivePhoto != null) {
                        boolean exportVideo = this.mOlivePhoto.exportVideo(inputStream, targetOutputStream);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return exportVideo;
                    }
                } finally {
                }
            }
            if (inputStream != null) {
                inputStream.close();
                return false;
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "[exportVideo] fail: " + e.getMessage());
            return false;
        }
    }
}
