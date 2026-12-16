package com.bytedance.android.annie.card.web;

import android.webkit.JavascriptInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InjectDataHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0003H\u0007J\b\u0010\b\u001a\u00020\u0003H\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/card/web/InjectDataHolder;", "", "globalProps", "", "initialProps", "injectInitData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGlobalProps", "getInitialProps", "getInjectInitData", "annie_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InjectDataHolder {

    /* renamed from: a, reason: collision with root package name */
    private final String f1366a;

    /* renamed from: b, reason: collision with root package name */
    private String f1367b;

    /* renamed from: c, reason: collision with root package name */
    private final String f1368c;

    public InjectDataHolder(String str, String str2, String str3) {
        l.d(str, "globalProps");
        l.d(str2, "initialProps");
        l.d(str3, "injectInitData");
        this.f1366a = str;
        this.f1367b = str2;
        this.f1368c = str3;
    }

    @JavascriptInterface
    /* renamed from: getGlobalProps, reason: from getter */
    public final String getF1366a() {
        return this.f1366a;
    }

    @JavascriptInterface
    /* renamed from: getInitialProps, reason: from getter */
    public final String getF1367b() {
        return this.f1367b;
    }

    @JavascriptInterface
    /* renamed from: getInjectInitData, reason: from getter */
    public final String getF1368c() {
        return this.f1368c;
    }
}
