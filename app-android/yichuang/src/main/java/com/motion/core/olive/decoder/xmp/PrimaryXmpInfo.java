package com.motion.core.olive.decoder.xmp;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PrimaryXmpInfo {
    public int livePhotoSpecVersion = -1;
    public int motionPhoto = 0;
    public String motionPhotoVersion = "";
    public int oLivePhotoVersion = 1;
    public long oLiveVideoLength = 0;
    public long motionPhotoPresentationTimestampUs = -1;
    public long motionPhotoPrimaryPresentationTimestampUs = -1;
    public long motionPhotoVideoOffset = 0;
    public String motionPhotoOwner = null;
    public List<ContainerItem> containerItems = null;
    public String hdrgmVersion = null;
    public boolean motionEnable = false;
    public Long motionPhotoVideoStart = 0L;
    public Long motionPhotoVideoEnd = 0L;

    public boolean isLivePhoto() {
        return this.motionPhoto == 1;
    }

    public boolean isVersion1() {
        return this.livePhotoSpecVersion == 1;
    }

    public boolean isVersion2() {
        return this.livePhotoSpecVersion == 2;
    }

    public String toString() {
        return "PrimaryXmpInfo(livePhotoSpecVersion=" + this.livePhotoSpecVersion + ",motionPhoto=" + this.motionPhoto + ",motionPhotoVersion=" + this.motionPhotoVersion + ",oLivePhotoVersion=" + this.oLivePhotoVersion + ",motionPhotoPresentationTimestampUs=" + this.motionPhotoPresentationTimestampUs + ",motionPhotoPrimaryPresentationTimestampUs=" + this.motionPhotoPrimaryPresentationTimestampUs + ",motionPhotoVideoOffset=" + this.motionPhotoVideoOffset + ",motionPhotoEnable=" + this.motionEnable + ",motionPhotoVideoStart=" + this.motionPhotoVideoStart + ",motionPhotoVideoEnd=" + this.motionPhotoVideoEnd + ",owner=" + this.motionPhotoOwner + ",containerItems=" + this.containerItems + ")";
    }

    public static PrimaryXmpInfo build(long coverTimeUs, List<ContainerItem> containerItems) {
        PrimaryXmpInfo xmpInfo = new PrimaryXmpInfo();
        xmpInfo.motionPhoto = 1;
        xmpInfo.motionPhotoVersion = "1";
        xmpInfo.motionPhotoPresentationTimestampUs = coverTimeUs;
        if (containerItems != null && !containerItems.isEmpty()) {
            xmpInfo.containerItems = containerItems;
        }
        return xmpInfo;
    }
}
