package com.oplus.wrapper.util;

import android.util.StatsEvent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class StatsEvent {
    private final android.util.StatsEvent mStatsEvent;

    public StatsEvent(android.util.StatsEvent statsEvent) {
        this.mStatsEvent = statsEvent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public android.util.StatsEvent getStatsEvent() {
        return this.mStatsEvent;
    }

    public static Builder newBuilder() {
        return new Builder(android.util.StatsEvent.newBuilder());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private final StatsEvent.Builder mBuilder;

        private Builder(StatsEvent.Builder builder) {
            this.mBuilder = builder;
        }

        public Builder setAtomId(int atomId) {
            this.mBuilder.setAtomId(atomId);
            return this;
        }

        public Builder addBooleanAnnotation(byte annotationId, boolean value) {
            this.mBuilder.addBooleanAnnotation(annotationId, value);
            return this;
        }

        public Builder writeInt(int value) {
            this.mBuilder.writeInt(value);
            return this;
        }

        public Builder writeBoolean(boolean value) {
            this.mBuilder.writeBoolean(value);
            return this;
        }

        public Builder writeString(String value) {
            this.mBuilder.writeString(value);
            return this;
        }

        public Builder writeFloat(float value) {
            this.mBuilder.writeFloat(value);
            return this;
        }

        public Builder writeLong(long value) {
            this.mBuilder.writeLong(value);
            return this;
        }

        public Builder writeByteArray(byte[] value) {
            this.mBuilder.writeByteArray(value);
            return this;
        }

        public Builder usePooledBuffer() {
            this.mBuilder.usePooledBuffer();
            return this;
        }

        public StatsEvent build() {
            return new StatsEvent(this.mBuilder.build());
        }
    }
}
