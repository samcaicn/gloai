package com.tencent.liteav.videoproducer.producer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface VideoProducerDef {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum GSensorMode {
        DISABLE(0),
        UI_AUTO_LAYOUT(1),
        UI_FIX_LAYOUT(2);

        private static final GSensorMode[] d = values();
        public int mValue;

        GSensorMode(int i) {
            this.mValue = i;
        }

        public static GSensorMode a(int i) {
            for (GSensorMode gSensorMode : d) {
                if (gSensorMode.mValue == i) {
                    return gSensorMode;
                }
            }
            return UI_FIX_LAYOUT;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum HomeOrientation {
        UNSET(-1),
        UP(0),
        LEFT(1),
        RIGHT(2),
        DOWN(3);

        private static final HomeOrientation[] f = values();
        public int mValue;

        HomeOrientation(int i) {
            this.mValue = i;
        }

        public static HomeOrientation a(int i) {
            for (HomeOrientation homeOrientation : f) {
                if (homeOrientation.mValue == i) {
                    return homeOrientation;
                }
            }
            return DOWN;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum ProducerMode {
        AUTO(0),
        PERFORMANCE(1),
        HIGH_QUALITY(2),
        MANUAL(3);

        private static final ProducerMode[] e = values();
        private int mValue;

        ProducerMode(int i) {
            this.mValue = i;
        }

        public static ProducerMode a(int i) {
            for (ProducerMode producerMode : e) {
                if (producerMode.mValue == i) {
                    return producerMode;
                }
            }
            return AUTO;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum StreamType {
        STREAM_TYPE_BIG_VIDEO(0),
        STREAM_TYPE_SMALL_VIDEO(1),
        STREAM_TYPE_SUB_VIDEO(2);

        private static final StreamType[] d = values();
        public final int mValue;

        StreamType(int i) {
            this.mValue = i;
        }

        public static StreamType a(int i) {
            for (StreamType streamType : d) {
                if (streamType.mValue == i) {
                    return streamType;
                }
            }
            return STREAM_TYPE_BIG_VIDEO;
        }
    }
}
