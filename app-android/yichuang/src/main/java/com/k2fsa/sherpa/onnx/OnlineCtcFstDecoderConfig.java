package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineCtcFstDecoderConfig {
    private String graph;
    private int maxActive;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCtcFstDecoderConfig() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public OnlineCtcFstDecoderConfig(String str, int i2) {
        glide.e(str, "graph");
        this.graph = str;
        this.maxActive = i2;
    }

    public /* synthetic */ OnlineCtcFstDecoderConfig(String str, int i2, int i3, d dVar) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 3000 : i2);
    }

    public static /* synthetic */ OnlineCtcFstDecoderConfig copy$default(OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = onlineCtcFstDecoderConfig.graph;
        }
        if ((i3 & 2) != 0) {
            i2 = onlineCtcFstDecoderConfig.maxActive;
        }
        return onlineCtcFstDecoderConfig.copy(str, i2);
    }

    public final String component1() {
        return this.graph;
    }

    public final int component2() {
        return this.maxActive;
    }

    public final OnlineCtcFstDecoderConfig copy(String str, int i2) {
        glide.e(str, "graph");
        return new OnlineCtcFstDecoderConfig(str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineCtcFstDecoderConfig)) {
            return false;
        }
        OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig = (OnlineCtcFstDecoderConfig) obj;
        return glide.a(this.graph, onlineCtcFstDecoderConfig.graph) && this.maxActive == onlineCtcFstDecoderConfig.maxActive;
    }

    public final String getGraph() {
        return this.graph;
    }

    public final int getMaxActive() {
        return this.maxActive;
    }

    public int hashCode() {
        return (this.graph.hashCode() * 31) + this.maxActive;
    }

    public final void setGraph(String str) {
        glide.e(str, "<set-?>");
        this.graph = str;
    }

    public final void setMaxActive(int i2) {
        this.maxActive = i2;
    }

    public String toString() {
        return "OnlineCtcFstDecoderConfig(graph=" + this.graph + ", maxActive=" + this.maxActive + ')';
    }
}
