package com.iflytek.sparkchain.media;

import com.iflytek.sparkchain.media.listener.DecibelListener;
import com.iflytek.sparkchain.media.record.b;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.iflytek.sparkchain.core.media.record.PcmRecorder;
import com.iflytek.sparkchain.media.record.PcmRecorder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class RecorderHelper implements MediaRecorderHelper {
    public PcmRecorder pcmRecorder = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class BaseParams {
        public DecibelListener listener;
        public int source = 1;
        public int rate = 16000;
        public short channel = 1;
        public int format = 2;
        public int size = 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class Holder {
        private static RecorderHelper instance = new RecorderHelper();

        private Holder() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class Params extends BaseParams {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
        public static class Builder extends BaseParams {
            public Params build() {
                return new Params(this);
            }

            public Builder channel(short s) {
                this.channel = s;
                return this;
            }

            public Builder format(int i) {
                this.format = i;
                return this;
            }

            public Builder listener(DecibelListener decibelListener) {
                this.listener = decibelListener;
                return this;
            }

            public Builder rate(int i) {
                this.rate = i;
                return this;
            }

            public Builder size(int i) {
                this.size = i;
                return this;
            }

            public Builder source(int i) {
                this.source = i;
                return this;
            }
        }

        private Params(Builder builder) {
            this.source = builder.source;
            this.rate = builder.rate;
            this.channel = builder.channel;
            this.format = builder.format;
            this.size = builder.size;
            this.listener = builder.listener;
        }

        public static Builder builder() {
            return new Builder();
        }

        public short getChannel() {
            return this.channel;
        }

        public int getFormat() {
            return this.format;
        }

        public DecibelListener getListener() {
            return this.listener;
        }

        public int getRate() {
            return this.rate;
        }

        public int getSize() {
            return this.size;
        }

        public int getSource() {
            return this.source;
        }
    }

    public static Params genFrom(PcmRecorder.Builder builder) {
        return Params.builder().source(builder.getAudioSource()).rate(builder.getRate()).channel(builder.getChannel()).format(builder.getAudioFormat()).size(builder.getBufferSize()).listener(builder.getDecibelListener()).build();
    }

    public static b genFrom(final PcmRecorder.PcmRecordListener pcmRecordListener) {
        return new b() { // from class: com.iflytek.sparkchain.media.RecorderHelper.1
            @Override // com.iflytek.sparkchain.media.record.b
            public void onBuffer(byte[] bArr, int i, int i2) {
                PcmRecorder.PcmRecordListener.this.onRecordBuffer(bArr, i, i2);
            }

            @Override // com.iflytek.sparkchain.media.record.b
            public void onDecibel(int i) {
                PcmRecorder.PcmRecordListener.this.onDecibel(i);
            }

            @Override // com.iflytek.sparkchain.media.record.b
            public void onError(SpeechError speechError) {
                PcmRecorder.PcmRecordListener.this.onError((com.iflytek.sparkchain.core.media.speech.SpeechError) speechError);
            }

            @Override // com.iflytek.sparkchain.media.record.b
            public void onRelease() {
                PcmRecorder.PcmRecordListener.this.onRecordReleased();
            }

            @Override // com.iflytek.sparkchain.media.record.b
            public void onStart(boolean z) {
                PcmRecorder.PcmRecordListener.this.onRecordStarted(z);
            }
        };
    }

    public static RecorderHelper getInst() {
        return Holder.instance;
    }

    private void release() {
        com.iflytek.sparkchain.media.record.PcmRecorder pcmRecorder = this.pcmRecorder;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(true);
            this.pcmRecorder.releaseRecord();
            this.pcmRecorder = null;
        }
    }

    public void init(Params params, b bVar) {
        if (this.pcmRecorder == null) {
            this.pcmRecorder = new com.iflytek.sparkchain.media.record.PcmRecorder(params, bVar);
        }
    }

    public void stop() {
        release();
    }
}
