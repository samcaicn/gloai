package com.meishe.nveffectkit.render;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NveRenderConfig {

    /* renamed from: b, reason: collision with root package name */
    public int f62798b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f62799c = false;

    /* renamed from: a, reason: collision with root package name */
    public NveRenderMode f62797a = NveRenderMode.BUFFER_TEXTURE;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum NveRenderMode {
        TEXTURE_TEXTURE,
        BUFFER_TEXTURE,
        BUFFER_BUFFER
    }

    public NveRenderConfig a() {
        return this;
    }

    public int b() {
        return this.f62798b;
    }

    public NveRenderMode c() {
        return this.f62797a;
    }

    public boolean d() {
        return this.f62799c;
    }

    public NveRenderConfig e(int i2) {
        this.f62798b = i2;
        return this;
    }

    public NveRenderConfig f(NveRenderMode nveRenderMode) {
        this.f62797a = nveRenderMode;
        return this;
    }
}
