package com.meicam.sdk;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsStoryboard3DMorphingData extends NvsArbitraryData {
    public static final int FactorOperationType_None = 0;
    public static final int FactorOperationType_OneMinus = 1;
    public static final int FactorOperationType_Source = 2;
    private List<MorphingInfo> mMorphingInfoList = new ArrayList();
    private List<TargetLevelDesc> mTargetLevelDescList = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class MorphingInfo {
        private String name;
        private float weight;

        public MorphingInfo() {
        }

        public MorphingInfo(String str, float f2) {
            this.name = str;
            this.weight = f2;
        }

        public String getName() {
            return this.name;
        }

        public float getWeight() {
            return this.weight;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setWeight(float f2) {
            this.weight = f2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class TargetLevelDesc {
        private TargetLevelFactorDesc mTargetLevelFactorDesc;
        private String name;
        private float weight;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static class TargetLevelFactorDesc {
            private String morphName;
            private int opType;

            public TargetLevelFactorDesc() {
            }

            public TargetLevelFactorDesc(int i, String str) {
                this.opType = i;
                this.morphName = str;
            }

            public String getMorphName() {
                return this.morphName;
            }

            public int getOpType() {
                return this.opType;
            }

            public void setMorphName(String str) {
                this.morphName = str;
            }

            public void setOpType(int i) {
                this.opType = i;
            }
        }

        public String getName() {
            return this.name;
        }

        public TargetLevelFactorDesc getTargetLevelFactorDesc() {
            return this.mTargetLevelFactorDesc;
        }

        public float getWeight() {
            return this.weight;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setTargetLevelFactorDesc(TargetLevelFactorDesc targetLevelFactorDesc) {
            this.mTargetLevelFactorDesc = targetLevelFactorDesc;
        }

        public void setWeight(float f2) {
            this.weight = f2;
        }
    }

    public List<MorphingInfo> getMorphingInfoList() {
        return this.mMorphingInfoList;
    }

    public List<TargetLevelDesc> getTargetLevelDescList() {
        return this.mTargetLevelDescList;
    }

    public void setMorphingInfoList(List<MorphingInfo> list) {
        this.mMorphingInfoList = list;
    }

    public void setTargetLevelDescList(List<TargetLevelDesc> list) {
        this.mTargetLevelDescList = list;
    }
}
