package com.bytedance.android.annie.service.setting;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: AnnieConfigSettingKeys.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface a {

    /* renamed from: a, reason: collision with root package name */
    public static final d<List<String>> f1878a = new d<>("live_jsb_whitelist", "jsb白名单", new ArrayList());

    /* renamed from: b, reason: collision with root package name */
    public static final d<List<String>> f1879b = new d<>("live_offline_patterns", "宿主离线化拦截列表", new ArrayList());

    /* renamed from: c, reason: collision with root package name */
    public static final d<List<String>> f1880c = new d<>("live_gurd_patterns", "中台离线化拦截列表", new ArrayList());
    public static final d<List<String>> d = new d<>("live_theme_light_allow_list", "直播浅色模式url白名单", new ArrayList());
    public static final d<Boolean> e = new d<>("live_landscape_sensor_enable", "直播间横屏状态下是否适配重力感应", false);
    public static final d<List<String>> f = new d<>("live_new_panel_allow_list", "直播新面板h5白名单", new ArrayList());
    public static final d<List<String>> g = new d<>("boe_host_allowlist", "boe白名单", new ArrayList());
    public static final d<List<String>> h = new d<>("live_lynx_gecko_channel_list", "Lynx gecko channel, 重定向图片离线资源", new ArrayList());
    public static final d<Boolean> i = new d<>("live_enable_annie_container_vs_profile", "vsprofile 是否使用annie", true);
    public static final d<Boolean> j = new d<>("live_enable_hybrid_sec_banner", "直播开启风险提示", true);
    public static final d<Boolean> k = new d<>("enable_wk_seclink", "开启seclink开关配置", false);
    public static final d<List<String>> l = new d<>("hybrid_font_scale_page_list", "lynx适老化白名单", new ArrayList());
    public static final d<Boolean> m = new d<>("jsb_enable_permission_check", "启用 JSB 鉴权", true);
    public static final d<Boolean> n = new d<>("enable_pull_up_adapter_status_bar", "允许上拉时修改状态栏颜色", true);
    public static final d<List<String>> o = new d<>("live_hybrid_allow_report_jsb_list", "允许埋点上报jsb是否还在调用", new ArrayList());
    public static final d<Integer> p = new d<>("live_hybrid_send_subscriber_threshold", "Hybrid数据共享方案单位时间内发送订阅阈值", 100);
    public static final d<Boolean> q = new d<>("live_hybrid_use_new_data_share", true);
    public static final d<Boolean> r = new d<>("hybrid_prefetch_enabled", "Prefetch 开关", true);
    public static final d<Boolean> s = new d<>("live_prefetch_support_async_callback", "prefetch支持异步回掉", true);
    public static final d<Boolean> t = new d<>("enable_pb_prefetch", "启用 Protobuf Prefetch", true);
    public static final d<Boolean> u = new d<>("enable_pb_prefetch_shrink", "启用 Protobuf Prefetch", true);
    public static final d<Boolean> v = new d<>("jsb_disable_all_permission_check", "屏蔽JSB 鉴权", false);
    public static final d<Boolean> w = new d<>("live_hybrid_use_monitor_sample_rate", "hybrid容器启用采样率收敛", true);
    public static final d<Boolean> x = new d<>("jsb_use_correct_permission_setting", "JSB 权限配置开关", false);
    public static final d<Boolean> y = new d<>("enable_schema_stock_management", "schema存量治理", false);
    public static final d<Boolean> z = new d<>("enable_optimize_schema_performance", "schema性能优化", false);
    public static final d<Boolean> A = new d<>("hybrid_enable_fix_screen_width", "修复特殊机型获取宽度不对问题", true);
    public static final d<Boolean> B = new d<>("hybrid_enable_fix_screen_height", "修复特殊机型获取高度不对问题", false);
    public static final d<Boolean> C = new d<>("disable_forest_resource_loader", "关闭_forestloader", false);
    public static final d<List<String>> D = new d<>("gecko_loader_whitelist", "forest cdn白名单", new ArrayList());
    public static final d<Boolean> E = new d<>("hybrid_cancel_cdn_pending_request", "容器销毁时取消pending的请求", true);
    public static final d<AnnieHybridMonitorConfig> F = new d<>("webcast_monitor_config", "hybrid monitor上报配置", new AnnieHybridMonitorConfig());
    public static final d<Boolean> G = new d<>("force_use_forest", "强制使用forest加载", false);
    public static final d<Boolean> H = new d<>("offline_switch", "离线化开关", true);
    public static final d<Boolean> I = new d<>("stroke_switch", "描边", false);
    public static final d<Boolean> J = new d<>("hybrid_enable_fix_dialog_transition_anim", "修复dialog入场动画重放问题", false);
    public static final d<Boolean> K = new d<>("hybrid_disable_webview_retry_resource", "禁用webView重试加载资源", true);
    public static final d<Boolean> L = new d<>("live_enable_jsb_init_opt", "开启JSB注册优化", false);
    public static final d<GeckoMemCacheConfig> M = new d<>("gecko_loader_memory", "forest缓存config", new GeckoMemCacheConfig());
    public static final d<Boolean> N = new d<>("fix_lynx_file_stream_close", "关闭lynx资源加载文件流", true);
    public static final d<Boolean> O = new d<>("live_enable_ui_creation_opt", "开启UI创建优化", false);
    public static final d<Boolean> P = new d<>("annie_global_props_param_opt", "Annie容器参数耗时优化", false);
    public static final d<Boolean> Q = new d<>("annie_dont_inject_initial_props", "annie重复InitialProps注入问题优化", false);
    public static final d<List<String>> R = new d<>("live_annie_timing_ab_list", "annie 容器 performance timing ab 实验白名单", new ArrayList());
    public static final d<Boolean> S = new d<>("annie_metrics_adapter", "开启 annie metrics 适配", false);
    public static final d<Boolean> T = new d<>("live_enable_ui_creation_opt", "容器横屏模式下默认全屏", true);
    public static final d<Map<String, String>> U = new d<>("live_container_ab_config", "容器AB实验配置key集合", new HashMap());
    public static final d<Boolean> V = new d<>("fix_annie_input_adapter", "修复annie自定义键盘逻辑", true);
    public static final d<Boolean> W = new d<>("hybrid_fix_hori_screen_height", "修复横屏容器高度", true);
    public static final d<Integer> X = new d<>("enable_latch", "是否使用 Latch", 1);
    public static final d<Boolean> Y = new d<>("hybrid_fix_keyboard_resize_height", "修复键盘弹起重新resize的高度", true);
    public static final d<Boolean> Z = new d<>("annie_try_fix_forbid_right_back", "Annie容器页面禁用返回键fix", false);
    public static final d<Boolean> aa = new d<>("annie_async_jsb_register", "开启异步JSB优化", false);
    public static final d<Boolean> ab = new d<>("enable_jsb_method_callback", "开启jsb方法回调", false);
    public static final d<Boolean> ac = new d<>("annie_send_lynx_perf_event", "允许发送lynx_perf_event", true);
    public static final d<Boolean> ad = new d<>("disable_multi_version_query", "禁止拼接cdn多版本参数", false);
    public static final d<Integer> ae = new d<>("rl_forest_resolution", "forest方案", 0);
    public static final d<Boolean> af = new d<>("annie_card_use_clip_path", "annieCard上面是否执行ClipPath", true);
    public static final d<Boolean> ag = new d<>("enable_annie_dialog_navigation_bar_color_set", true);
    public static final d<Integer> ah = new d<>("live_open_hybrid_gc_inhibition", "打开容器GC抑制时间", 0);
    public static final d<Boolean> ai = new d<>("hybrid_pre_init_forest_client", false);
}
