package com.motion.core.olive.decoder;

import android.text.TextUtils;
import com.motion.core.olive.decoder.livephoto.IndividualImage;
import com.motion.core.olive.decoder.livephoto.MicroVideo;
import com.motion.core.utils.FileUtils;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OLivePhoto {
    public static final String GAIN_MAP_SEMANTIC = "GainMap";
    public static final String MICRO_VIDEO_SEMANTIC = "MotionPhoto";
    public static final String ORIGINAL_SEMANTIC = "Original";
    public static final String PRIMARY_SEMANTIC = "Primary";
    private static final String TAG = "OLivePhoto";
    public long coverTimeInUs;
    public List<IndividualImage> images;
    private Logger logger;
    public MicroVideo microVideo;
    public String oLivePhotoOwner;
    public int oLivePhotoVersion;
    public boolean oliveEnable;
    public long primaryPhotoTimeInUs;

    public OLivePhoto() {
        this.oLivePhotoVersion = 1;
        this.oLivePhotoOwner = null;
        this.oliveEnable = false;
        this.images = null;
        this.microVideo = null;
        this.coverTimeInUs = 0L;
        this.primaryPhotoTimeInUs = -1L;
        this.logger = Logger.getLogger(TAG);
    }

    public OLivePhoto(int oLivePhotoVersion, String oLivePhotoOwner, boolean oliveEnable, List<IndividualImage> images, MicroVideo microVideo, long coverTimeInUs, long primaryPhotoTimeInUs) {
        this.oLivePhotoVersion = 1;
        this.oLivePhotoOwner = null;
        this.oliveEnable = false;
        this.images = null;
        this.microVideo = null;
        this.coverTimeInUs = 0L;
        this.primaryPhotoTimeInUs = -1L;
        this.logger = Logger.getLogger(TAG);
        this.oLivePhotoVersion = oLivePhotoVersion;
        this.oLivePhotoOwner = oLivePhotoOwner;
        this.oliveEnable = oliveEnable;
        this.images = images;
        this.microVideo = microVideo;
        this.coverTimeInUs = coverTimeInUs;
        this.primaryPhotoTimeInUs = primaryPhotoTimeInUs;
        this.logger = Logger.getLogger(TAG);
    }

    public IndividualImage getCoverImage() {
        if (this.images != null) {
            for (IndividualImage image : this.images) {
                if (TextUtils.equals(image.semantic, PRIMARY_SEMANTIC)) {
                    return image;
                }
            }
            return null;
        }
        return null;
    }

    public IndividualImage getOriginalImage() {
        if (this.images != null) {
            for (IndividualImage image : this.images) {
                if (TextUtils.equals(image.semantic, ORIGINAL_SEMANTIC)) {
                    return image;
                }
            }
            return null;
        }
        return null;
    }

    public MicroVideo getMicroVideo() {
        return this.microVideo;
    }

    public boolean exportVideo(InputStream livePhotoInputStream, OutputStream targetOutputStream) {
        if (this.microVideo != null) {
            FileUtils.writePartToFile(livePhotoInputStream, this.microVideo.offset, this.microVideo.realLength, targetOutputStream);
            return true;
        }
        return false;
    }

    public String toString() {
        return "OLivePhoto(\n            version=" + this.oLivePhotoVersion + "\n            olivePhotoEnable=" + this.oliveEnable + "\n            owner=" + this.oLivePhotoOwner + ",\n            images=" + this.images + ", \n            microVideo=" + this.microVideo + ", \n            coverTimeInUs=" + this.coverTimeInUs + ",\n            primaryImageTimeInUs=" + this.primaryPhotoTimeInUs + "\n            )";
    }
}
