package com.motion.core.olive.decoder.xmp;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ContainerItem {
    public int length;
    public String mimeType;
    public int padding;
    public String semantic;

    public ContainerItem(String mimeType, String semantic, int length, int padding) {
        this.mimeType = mimeType;
        this.semantic = semantic;
        this.length = length;
        this.padding = padding;
    }

    public String toString() {
        return "ContainerItem(mimeType=" + this.mimeType + ",semantic=" + this.semantic + ",length=" + this.length + ",padding=" + this.padding;
    }
}
