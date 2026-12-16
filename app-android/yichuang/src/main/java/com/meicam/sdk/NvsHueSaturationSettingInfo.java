package com.meicam.sdk;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsHueSaturationSettingInfo extends NvsArbitraryData {
    private List<Setting> settings = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Setting {
        private float hue = 0.0f;
        private float saturation = 0.0f;
        private float lightness = 0.0f;
        private boolean enableRange = false;
        private Range range = new Range();

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static class Range {
            private float hardLeft;
            private float hardRight;
            private float softLeft;
            private float softRight;

            public Range() {
                this.softLeft = 0.0f;
                this.hardLeft = 0.0f;
                this.hardRight = 360.0f;
                this.softRight = 360.0f;
            }

            public Range(float f2, float f3, float f4, float f5) {
                this.softLeft = 0.0f;
                this.hardLeft = 0.0f;
                this.hardRight = 360.0f;
                this.softRight = 360.0f;
                this.softLeft = f2;
                this.hardLeft = f3;
                this.hardRight = f4;
                this.softRight = f5;
            }

            public float getHardLeft() {
                return this.hardLeft;
            }

            public float getHardRight() {
                return this.hardRight;
            }

            public float getSoftLeft() {
                return this.softLeft;
            }

            public float getSoftRight() {
                return this.softRight;
            }

            public void setHardLeft(float f2) {
                this.hardLeft = f2;
            }

            public void setHardRight(float f2) {
                this.hardRight = f2;
            }

            public void setSoftLeft(float f2) {
                this.softLeft = f2;
            }

            public void setSoftRight(float f2) {
                this.softRight = f2;
            }
        }

        public boolean getEnableRange() {
            return this.enableRange;
        }

        public float getHue() {
            return this.hue;
        }

        public float getLightness() {
            return this.lightness;
        }

        public Range getRange() {
            return this.range;
        }

        public float getSaturation() {
            return this.saturation;
        }

        public void setEnableRange(boolean z) {
            this.enableRange = z;
        }

        public void setHue(float f2) {
            this.hue = f2;
        }

        public void setLightness(float f2) {
            this.lightness = f2;
        }

        public void setRange(Range range) {
            this.range = range;
        }

        public void setSaturation(float f2) {
            this.saturation = f2;
        }
    }

    public List<Setting> getSettings() {
        return this.settings;
    }

    public void setSettings(List<Setting> list) {
        this.settings = list;
    }
}
