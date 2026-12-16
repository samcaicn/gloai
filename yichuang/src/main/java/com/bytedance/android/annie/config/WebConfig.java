package com.bytedance.android.annie.config;

import android.view.ViewParent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: WebConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR7\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/annie/config/WebConfig;", "", "()V", "allowVideo", "", "getAllowVideo", "()Z", "setAllowVideo", "(Z)V", "downloadListener", "Lcom/bytedance/android/annie/config/IWebViewDownloadProvider;", "getDownloadListener", "()Lcom/bytedance/android/annie/config/IWebViewDownloadProvider;", "setDownloadListener", "(Lcom/bytedance/android/annie/config/IWebViewDownloadProvider;)V", "isEnableFileUri", "setEnableFileUri", "isEnableLongClickSaveImage", "setEnableLongClickSaveImage", "isInterceptTouchEventParent", "Lkotlin/Function1;", "Landroid/view/ViewParent;", "Lkotlin/ParameterName;", "name", "parentView", "()Lkotlin/jvm/functions/Function1;", "setInterceptTouchEventParent", "(Lkotlin/jvm/functions/Function1;)V", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.b.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebConfig {

    /* renamed from: a, reason: collision with root package name */
    private boolean f986a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f987b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f988c = true;
    private IWebViewDownloadProvider d;
    private Function1<? super ViewParent, Boolean> e;

    /* renamed from: a, reason: from getter */
    public final boolean getF986a() {
        return this.f986a;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getF987b() {
        return this.f987b;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getF988c() {
        return this.f988c;
    }

    public final void a(IWebViewDownloadProvider iWebViewDownloadProvider) {
        this.d = (IWebViewDownloadProvider) ZeusTransformUtils.wrapperContextForParams(iWebViewDownloadProvider, IWebViewDownloadProvider.class, "com.byted.broadcast.lite");
    }

    /* renamed from: d, reason: from getter */
    public final IWebViewDownloadProvider getD() {
        return this.d;
    }

    public final Function1<ViewParent, Boolean> e() {
        return this.e;
    }
}
