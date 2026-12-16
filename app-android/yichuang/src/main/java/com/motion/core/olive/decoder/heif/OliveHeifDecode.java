package com.motion.core.olive.decoder.heif;

import android.media.ExifInterface;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.motion.core.olive.decoder.OLivePhoto;
import com.motion.core.olive.decoder.jpeg.JpegXmpParser;
import com.motion.core.olive.decoder.xmp.ContainerItem;
import com.motion.core.olive.decoder.xmp.PrimaryXmpInfo;
import com.motion.core.olive.decoder.xmp.XmpSpec;
import com.motion.core.utils.FileUtils;
import com.motion.core.xmp.XMPException;
import com.motion.core.xmp.XMPMeta;
import com.motion.core.xmp.XMPMetaFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OliveHeifDecode {
    private static final String TAG = "OliveHeifDecode";
    private static final String VIDEO_MP4 = "video/mp4";
    private ExifInterface mExifInterface;
    private long mFileLength;
    private final String mPath;
    private boolean isLivePhoto = false;
    private long mPresentationTimestampUs = 0;
    private long mVideoLength = 0;
    private long mVideoOffset = 0;

    public OliveHeifDecode(String path) {
        this.mExifInterface = null;
        this.mFileLength = 0L;
        this.mPath = path;
        try {
            File file = new File(path);
            this.mFileLength = file.length();
            this.mExifInterface = new ExifInterface(file);
            if (this.mExifInterface.getAttribute("Xmp") != null) {
                byte[] xmpBuffer = this.mExifInterface.getAttributeBytes("Xmp");
                parseXmp(xmpBuffer);
            }
        } catch (Exception e) {
            Log.e(TAG, "OliveHeifDecode: " + e.getMessage());
        }
    }

    private void parseXmp(byte[] xmpBuffer) throws XMPException {
        XMPMeta xmpMeta = XMPMetaFactory.parseFromBuffer(xmpBuffer);
        PrimaryXmpInfo primaryXmpInfo = null;
        if (JpegXmpParser.isGoogleLivePhotoV1(xmpMeta)) {
            Pair<XMPMeta, PrimaryXmpInfo> pair = JpegXmpParser.parseLivePhotoV1XmpData(xmpMeta);
            if (pair != null) {
                primaryXmpInfo = (PrimaryXmpInfo) pair.second;
            }
        } else if (JpegXmpParser.isGoogleLivePhotoV2(xmpMeta)) {
            Pair<XMPMeta, PrimaryXmpInfo> pair2 = JpegXmpParser.parseLivePhotoV2XmpData(xmpMeta);
            if (pair2 != null) {
                primaryXmpInfo = (PrimaryXmpInfo) pair2.second;
            }
        } else {
            primaryXmpInfo = new PrimaryXmpInfo();
            int containerItemCount = 0;
            try {
                containerItemCount = xmpMeta.countArrayItems(XmpSpec.GOOGLE_PHOTOS_CONTAINER_NAMESPACE, XmpSpec.CONTAINER_DIRECTORY);
            } catch (Exception e) {
                Log.e(TAG, "parse xmp other case error " + e.getMessage());
            }
            if (containerItemCount > 0) {
                primaryXmpInfo.containerItems = new ArrayList();
                for (int index = 0; index < containerItemCount; index++) {
                    primaryXmpInfo.containerItems.add(JpegXmpParser.getContainerItem(xmpMeta, index));
                }
            }
        }
        if (primaryXmpInfo != null) {
            this.mPresentationTimestampUs = primaryXmpInfo.motionPhotoPresentationTimestampUs;
            if (primaryXmpInfo.containerItems != null) {
                for (ContainerItem containerItem : primaryXmpInfo.containerItems) {
                    if (TextUtils.equals(containerItem.semantic, OLivePhoto.MICRO_VIDEO_SEMANTIC)) {
                        this.mVideoOffset = this.mFileLength - containerItem.length;
                        if (primaryXmpInfo.oLiveVideoLength > 0) {
                            this.mVideoLength = primaryXmpInfo.oLiveVideoLength;
                        } else {
                            this.mVideoLength = containerItem.length;
                        }
                        this.isLivePhoto = true;
                    }
                }
            }
        }
    }

    public boolean extractVideo(String path) {
        if (this.isLivePhoto) {
            try {
                FileInputStream fis = new FileInputStream(this.mPath);
                try {
                    FileOutputStream fos = new FileOutputStream(path);
                    try {
                        FileUtils.writePartToFile(fis, this.mVideoOffset, this.mVideoLength, fos);
                        fos.close();
                        fis.close();
                        return true;
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e) {
                Log.e(TAG, "exportVideo: fail " + e.getMessage());
                return false;
            }
        }
        return false;
    }

    public boolean isLivePhoto() {
        return this.isLivePhoto;
    }
}
