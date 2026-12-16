package com.k2fsa.sherpa.onnx;

import l.m.b.f;

/* compiled from: AudioTagging.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class AudioEvent {
    private final int index;
    private final String name;
    private final float prob;

    public AudioEvent(String str, int i, float f2) {
        f.e(str, "name");
        this.name = str;
        this.index = i;
        this.prob = f2;
    }

    public static /* synthetic */ AudioEvent copy$default(AudioEvent audioEvent, String str, int i, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = audioEvent.name;
        }
        if ((i2 & 2) != 0) {
            i = audioEvent.index;
        }
        if ((i2 & 4) != 0) {
            f2 = audioEvent.prob;
        }
        return audioEvent.copy(str, i, f2);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.index;
    }

    public final float component3() {
        return this.prob;
    }

    public final AudioEvent copy(String str, int i, float f2) {
        f.e(str, "name");
        return new AudioEvent(str, i, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioEvent)) {
            return false;
        }
        AudioEvent audioEvent = (AudioEvent) obj;
        return f.a(this.name, audioEvent.name) && this.index == audioEvent.index && Float.compare(this.prob, audioEvent.prob) == 0;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getName() {
        return this.name;
    }

    public final float getProb() {
        return this.prob;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.index) * 31) + Float.floatToIntBits(this.prob);
    }

    public String toString() {
        return "AudioEvent(name=" + this.name + ", index=" + this.index + ", prob=" + this.prob + ')';
    }
}
