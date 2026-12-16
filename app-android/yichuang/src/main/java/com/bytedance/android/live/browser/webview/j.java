package com.bytedance.android.live.browser.webview;

import com.bytedance.android.live.core.setting.SettingKey;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WebViewKeys.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface j {

    /* renamed from: a, reason: collision with root package name */
    public static final SettingKey<List<String>> f3246a = new SettingKey<>("hotsoon_safe_host_list", new ArrayList());

    /* renamed from: b, reason: collision with root package name */
    public static final SettingKey<Integer> f3247b = new SettingKey<>("force_js_permission", -1);

    /* renamed from: c, reason: collision with root package name */
    public static final SettingKey<Boolean> f3248c = new SettingKey<>("allow_html_video", true);
    public static final SettingKey<Long> d = new SettingKey<>("wap_load_time_limit_wifi", -1L);
    public static final SettingKey<Long> e = new SettingKey<>("wap_load_time_limit_mobile", -1L);
    public static final SettingKey<Integer> f = new SettingKey<>("webview_destroy_mode", -1);
    public static final SettingKey<Boolean> g = new SettingKey<>("enable_webview_debugging", false, "webview debug");
    public static final SettingKey<String> h = new SettingKey<>("advert_cooperation_url", "https://www.chengzijianzhan.com/tetris/page/1614465171474436/");
    public static final SettingKey<WebViewDownloadConfig> i = new SettingKey<>("live_webview_download_config", new WebViewDownloadConfig());
}
