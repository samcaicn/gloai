package com.oplus.wrapper.os;

import android.os.Debug;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class Debug {
    private Debug() {
    }

    public static String getCallers(int depth) {
        return android.os.Debug.getCallers(depth);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class MemoryInfo {
        private final Debug.MemoryInfo mMemoryInfo;
        public static final int OTHER_GRAPHICS = getOtherGraphics();
        public static final int OTHER_GL = getOtherGl();
        public static final int OTHER_GL_DEV = getOtherGlDev();

        public MemoryInfo(Debug.MemoryInfo memoryInfo) {
            this.mMemoryInfo = memoryInfo;
        }

        public int getTotalUss() {
            return this.mMemoryInfo.getTotalUss();
        }

        public int getNativeSwappedOutPss() {
            return this.mMemoryInfo.nativeSwappedOutPss;
        }

        public void setNativeSwappedOutPss(int pss) {
            this.mMemoryInfo.nativeSwappedOutPss = pss;
        }

        private static int getOtherGraphics() {
            return 14;
        }

        private static int getOtherGl() {
            return 15;
        }

        private static int getOtherGlDev() {
            return 4;
        }

        public int getOtherPss(int which) {
            return this.mMemoryInfo.getOtherPss(which);
        }

        public int getOtherSwappedOutPss(int which) {
            return this.mMemoryInfo.getOtherSwappedOutPss(which);
        }

        public int getDalvikSwappedOutPss() {
            return this.mMemoryInfo.dalvikSwappedOutPss;
        }

        public void setDalvikSwappedOutPss(int pss) {
            this.mMemoryInfo.dalvikSwappedOutPss = pss;
        }

        public int getSummaryGraphics() {
            return this.mMemoryInfo.getSummaryGraphics();
        }
    }
}
