package com.bytedance.android.annie.service.setting;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AnnieHybridMonitorConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0016\u0010\u000f\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0016\u0010\u0011\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u001e\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\fR\u001e\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\fR\u001e\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\fR\u001e\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\fR\u001e\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\fR\u001e\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\fR\u001e\u0010%\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\f¨\u0006("}, d2 = {"Lcom/bytedance/android/annie/service/setting/AnnieHybridMonitorConfig;", "", "()V", "enableCustomError", "", "getEnableCustomError", "()Z", "enableFalcon", "getEnableFalcon", "enableLynxBlack", "getEnableLynxBlack", "setEnableLynxBlack", "(Z)V", "enableLynxFetch", "getEnableLynxFetch", "enableLynxJsb", "getEnableLynxJsb", "enableLynxJsbPerf", "getEnableLynxJsbPerf", "enableLynxMonitor", "getEnableLynxMonitor", "setEnableLynxMonitor", "enableWebViewBlack", "getEnableWebViewBlack", "setEnableWebViewBlack", "enableWebViewFetch", "getEnableWebViewFetch", "setEnableWebViewFetch", "enableWebViewInjectBrowser", "getEnableWebViewInjectBrowser", "setEnableWebViewInjectBrowser", "enableWebViewJsb", "getEnableWebViewJsb", "setEnableWebViewJsb", "enableWebViewJsbPref", "getEnableWebViewJsbPref", "setEnableWebViewJsbPref", "enableWebViewMonitor", "getEnableWebViewMonitor", "setEnableWebViewMonitor", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.r.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieHybridMonitorConfig {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("webview_monitor_enable")
    private boolean f1881a = true;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("webview_jsb")
    private boolean f1882b = true;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("webview_jsb_pref")
    private boolean f1883c = true;

    @SerializedName("webview_blank")
    private boolean d = true;

    @SerializedName("webview_fetch")
    private boolean e = true;

    @SerializedName("webview_inject_browser")
    private boolean f = true;

    @SerializedName("lynx_monitor_enable")
    private boolean g = true;

    @SerializedName("lynx_blank")
    private boolean h = true;

    @SerializedName("lynx_fetch")
    private final boolean i = true;

    @SerializedName("lynx_jsb")
    private final boolean j = true;

    @SerializedName("lynx_jsb_perf")
    private final boolean k = true;

    @SerializedName("custom_error")
    private final boolean l = true;

    @SerializedName("falcon")
    private final boolean m = true;
}
