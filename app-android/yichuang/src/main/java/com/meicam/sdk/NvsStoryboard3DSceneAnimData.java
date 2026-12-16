package com.meicam.sdk;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsStoryboard3DSceneAnimData extends NvsArbitraryData {
    public static final int ANIM_UNFOUND_BEHAVIOR_DEFAULT = 0;
    public static final int ANIM_UNFOUND_BEHAVIOR_DONT_RENDER = 1;
    private int animUnfoundBehavior;
    private List<AnimStateInfo> mAnimStateInfos;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class AnimStateInfo {
        private String animName;
        private long animOffsetTime;
        private long animStartTime;
        private String lastAnimName;
        private long lastAnimOffsetTime;
        private long lastAnimStartTime;
        private long lastAnimStopTime;
        private String layerId;

        public AnimStateInfo() {
            this.animStartTime = 0L;
            this.animOffsetTime = 0L;
            this.lastAnimStartTime = 0L;
            this.lastAnimStopTime = 0L;
            this.lastAnimOffsetTime = 0L;
        }

        public AnimStateInfo(String str, String str2, int i) {
            this.animStartTime = 0L;
            this.animOffsetTime = 0L;
            this.lastAnimStartTime = 0L;
            this.lastAnimStopTime = 0L;
            this.lastAnimOffsetTime = 0L;
            this.layerId = str;
            this.animName = str2;
            this.animStartTime = i;
        }

        public AnimStateInfo(String str, String str2, long j, long j2, long j3, String str3) {
            this.animStartTime = 0L;
            this.animOffsetTime = 0L;
            this.lastAnimStartTime = 0L;
            this.lastAnimStopTime = 0L;
            this.lastAnimOffsetTime = 0L;
            this.layerId = str;
            this.animName = str2;
            this.animStartTime = j;
            this.lastAnimStartTime = j2;
            this.lastAnimStopTime = j3;
            this.lastAnimName = str3;
        }

        public String getAnimName() {
            return this.animName;
        }

        public long getAnimOffsetTime() {
            return this.animOffsetTime;
        }

        public long getAnimStartTime() {
            return this.animStartTime;
        }

        public String getLastAnimName() {
            return this.lastAnimName;
        }

        public long getLastAnimOffsetTime() {
            return this.lastAnimOffsetTime;
        }

        public long getLastAnimStartTime() {
            return this.lastAnimStartTime;
        }

        public long getLastAnimStopTime() {
            return this.lastAnimStopTime;
        }

        public String getLayerId() {
            return this.layerId;
        }

        public void setAnimName(String str) {
            this.animName = str;
        }

        public void setAnimOffsetTime(long j) {
            this.animOffsetTime = j;
        }

        public void setAnimStartTime(long j) {
            this.animStartTime = j;
        }

        public void setLastAnimName(String str) {
            this.lastAnimName = str;
        }

        public void setLastAnimOffsetTime(long j) {
            this.lastAnimOffsetTime = j;
        }

        public void setLastAnimStartTime(long j) {
            this.lastAnimStartTime = j;
        }

        public void setLastAnimStopTime(long j) {
            this.lastAnimStopTime = j;
        }

        public void setLayerId(String str) {
            this.layerId = str;
        }
    }

    public NvsStoryboard3DSceneAnimData() {
        this.mAnimStateInfos = new ArrayList();
        this.animUnfoundBehavior = 0;
    }

    public NvsStoryboard3DSceneAnimData(List<AnimStateInfo> list) {
        this.mAnimStateInfos = new ArrayList();
        this.animUnfoundBehavior = 0;
        this.mAnimStateInfos = list;
    }

    public List<AnimStateInfo> getAnimStateInfos() {
        return this.mAnimStateInfos;
    }

    public int getAnimUnfoundBehavior() {
        return this.animUnfoundBehavior;
    }

    public void setAnimStateInfos(List<AnimStateInfo> list) {
        this.mAnimStateInfos = list;
    }

    public void setAnimUnfoundBehavior(int i) {
        this.animUnfoundBehavior = i;
    }
}
