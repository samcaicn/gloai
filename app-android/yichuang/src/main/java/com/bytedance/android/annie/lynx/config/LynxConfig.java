package com.bytedance.android.annie.lynx.config;

import com.bytedance.android.annie.lynx.service.AnnieBehaviorProvider;
import com.bytedance.android.annie.lynx.service.AnnieTemplateFetcherProvider;
import com.bytedance.android.annie.lynx.service.AnnieTemplateProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LynxConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/bytedance/android/annie/lynx/config/LynxConfig;", "", "()V", "annieBehaviorProvider", "Lcom/bytedance/android/annie/lynx/service/AnnieBehaviorProvider;", "getAnnieBehaviorProvider", "()Lcom/bytedance/android/annie/lynx/service/AnnieBehaviorProvider;", "setAnnieBehaviorProvider", "(Lcom/bytedance/android/annie/lynx/service/AnnieBehaviorProvider;)V", "annieTemplateFetcherProvider", "Lcom/bytedance/android/annie/lynx/service/AnnieTemplateFetcherProvider;", "getAnnieTemplateFetcherProvider", "()Lcom/bytedance/android/annie/lynx/service/AnnieTemplateFetcherProvider;", "setAnnieTemplateFetcherProvider", "(Lcom/bytedance/android/annie/lynx/service/AnnieTemplateFetcherProvider;)V", "annieTemplateProvider", "Lcom/bytedance/android/annie/lynx/service/AnnieTemplateProvider;", "getAnnieTemplateProvider", "()Lcom/bytedance/android/annie/lynx/service/AnnieTemplateProvider;", "setAnnieTemplateProvider", "(Lcom/bytedance/android/annie/lynx/service/AnnieTemplateProvider;)V", "groupProvider", "Lcom/bytedance/android/annie/lynx/config/LynxGroupProvider;", "getGroupProvider", "()Lcom/bytedance/android/annie/lynx/config/LynxGroupProvider;", "setGroupProvider", "(Lcom/bytedance/android/annie/lynx/config/LynxGroupProvider;)V", "initialize", "Lcom/bytedance/android/annie/lynx/config/LynxInitialize;", "getInitialize", "()Lcom/bytedance/android/annie/lynx/config/LynxInitialize;", "setInitialize", "(Lcom/bytedance/android/annie/lynx/config/LynxInitialize;)V", "piperDataProvider", "Lcom/bytedance/android/annie/lynx/config/LynxPiperDataProvider;", "getPiperDataProvider", "()Lcom/bytedance/android/annie/lynx/config/LynxPiperDataProvider;", "setPiperDataProvider", "(Lcom/bytedance/android/annie/lynx/config/LynxPiperDataProvider;)V", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxConfig {

    /* renamed from: a, reason: collision with root package name */
    private AnnieBehaviorProvider f1636a;

    /* renamed from: b, reason: collision with root package name */
    private LynxInitialize f1637b;

    /* renamed from: c, reason: collision with root package name */
    private LynxGroupProvider f1638c;
    private AnnieTemplateProvider d;
    private AnnieTemplateFetcherProvider e;
    private LynxPiperDataProvider f;

    /* renamed from: a, reason: from getter */
    public final AnnieBehaviorProvider getF1636a() {
        return this.f1636a;
    }

    public final void a(AnnieBehaviorProvider annieBehaviorProvider) {
        this.f1636a = (AnnieBehaviorProvider) ZeusTransformUtils.wrapperContextForParams(annieBehaviorProvider, AnnieBehaviorProvider.class, "com.byted.broadcast.lite");
    }

    public final void a(LynxInitialize lynxInitialize) {
        this.f1637b = (LynxInitialize) ZeusTransformUtils.wrapperContextForParams(lynxInitialize, LynxInitialize.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public final LynxInitialize getF1637b() {
        return this.f1637b;
    }

    public final void a(LynxGroupProvider lynxGroupProvider) {
        this.f1638c = (LynxGroupProvider) ZeusTransformUtils.wrapperContextForParams(lynxGroupProvider, LynxGroupProvider.class, "com.byted.broadcast.lite");
    }

    /* renamed from: c, reason: from getter */
    public final LynxGroupProvider getF1638c() {
        return this.f1638c;
    }

    public final void a(AnnieTemplateProvider annieTemplateProvider) {
        this.d = (AnnieTemplateProvider) ZeusTransformUtils.wrapperContextForParams(annieTemplateProvider, AnnieTemplateProvider.class, "com.byted.broadcast.lite");
    }

    /* renamed from: d, reason: from getter */
    public final AnnieTemplateProvider getD() {
        return this.d;
    }

    public final void a(AnnieTemplateFetcherProvider annieTemplateFetcherProvider) {
        this.e = (AnnieTemplateFetcherProvider) ZeusTransformUtils.wrapperContextForParams(annieTemplateFetcherProvider, AnnieTemplateFetcherProvider.class, "com.byted.broadcast.lite");
    }

    /* renamed from: e, reason: from getter */
    public final AnnieTemplateFetcherProvider getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final LynxPiperDataProvider getF() {
        return this.f;
    }
}
