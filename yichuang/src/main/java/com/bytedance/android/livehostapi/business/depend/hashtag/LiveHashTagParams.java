package com.bytedance.android.livehostapi.business.depend.hashtag;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHashTagParams {
    private final LiveHashTag currentHashTag;
    private final String entranceType;
    private final boolean isLiving;
    private final String roomId;

    private LiveHashTagParams(String str, LiveHashTag liveHashTag, boolean z, String str2) {
        this.roomId = str;
        this.currentHashTag = liveHashTag;
        this.isLiving = z;
        this.entranceType = str2;
    }

    public LiveHashTag getCurrentHashTag() {
        return this.currentHashTag;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public boolean isLiving() {
        return this.isLiving;
    }

    public String getEntranceType() {
        return this.entranceType;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class Builder {
        private LiveHashTag currentHashTag;
        private String entranceType;
        private boolean isLiving;
        private String roomId;

        public Builder setRoomId(String str) {
            this.roomId = str;
            return this;
        }

        public Builder setCurrentHashTag(LiveHashTag liveHashTag) {
            this.currentHashTag = liveHashTag;
            return this;
        }

        public Builder setIsLiving(boolean z) {
            this.isLiving = z;
            return this;
        }

        public Builder setEntranceType(String str) {
            this.entranceType = str;
            return this;
        }

        public LiveHashTagParams build() {
            return new LiveHashTagParams(this.roomId, this.currentHashTag, this.isLiving, this.entranceType);
        }
    }
}
