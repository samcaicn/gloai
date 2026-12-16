package com.lynx.tasm;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxPerfMetric {
    private static final int ACTUAL_FMP_INDEX = 20211216;
    private static final String TAG = "lynx_LynxPerfMetric";
    private double actual_first_screen_end_timestamp;
    private Double actual_fmp_duration;
    private double corejs_size;
    private double diff_root_create;
    private double diff_same_root;
    private double first_page_layout;
    private double js_and_tasm_all_ready;
    private double js_finish_load_app;
    private double js_finish_load_core;
    private double js_runtime_type;
    private double layout;
    private h mConfig;
    private boolean mIsColdBoot;
    private final HashMap<String, Double> mMetricMap;
    private final HashMap<String, Object> mMetricTimingMap;
    private double render_page;
    private double rk_build_frame;
    private double rk_layout;
    private double rk_paint;
    private double rk_raster;
    private double source_js_size;
    private double tasm_binary_decode;
    private double tasm_end_decode_finish_load_template;
    private double tasm_finish_load_template;
    private double tti;
    private String url;
    private static String[] PERF_POINTS = {"tasm_binary_decode", "tasm_end_decode_finish_load_template", "tasm_finish_load_template", "diff_root_create", "js_finish_load_core", "js_finish_load_app", "js_and_tasm_all_ready", "tti", "js_runtime_type", "corejs_size", "source_js_size", "first_page_layout", "FIRST_SEP", "layout", "BOTH_SEP", "render_page", "diff_same_root", "UPDATE_SEP"};
    private static final String UPDATE_PAGE_END = "update_page_end";
    private static String[] PERF_STAMP_POINTS = {"init_start", "init_end", "load_template_start", "load_template_end", "decode_binary_start", "decode_binary_end", "render_template_start", "render_template_end", "diff_root_start", "diff_root_end", "layout_start", "layout_end", "load_corejs_start", "load_corejs_end", "load_appjs_start", "load_appjs_end", "start_diff", "end_diff", "update_page_start", UPDATE_PAGE_END};

    public LynxPerfMetric(ReadableMap readableMap, ReadableMap readableMap2, String str, h hVar) {
        ReadableMap readableMap3 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableMap readableMap4 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap2, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.url = str;
        this.mConfig = hVar;
        this.mMetricMap = new HashMap<>(readableMap3.size());
        this.mMetricTimingMap = new HashMap<>(readableMap4.size());
        if (com.lynx.a.d.booleanValue() && PERF_POINTS.length == 18 && PERF_STAMP_POINTS.length == 20) {
            PERF_POINTS = new String[]{"tasm_binary_decode", "tasm_end_decode_finish_load_template", "tasm_finish_load_template", "diff_root_create", "js_finish_load_core", "js_finish_load_app", "js_and_tasm_all_ready", "tti", "js_runtime_type", "corejs_size", "source_js_size", "first_page_layout", "FIRST_SEP", "layout", "BOTH_SEP", "render_page", "diff_same_root", "UPDATE_SEP", "RK_SEP", "rk_layout", "rk_paint", "rk_build_frame", "rk_raster"};
            PERF_STAMP_POINTS = new String[]{"init_start", "init_end", "load_template_start", "load_template_end", "decode_binary_start", "decode_binary_end", "render_template_start", "render_template_end", "diff_root_start", "diff_root_end", "layout_start", "layout_end", "load_corejs_start", "load_corejs_end", "load_appjs_start", "load_appjs_end", "start_diff", "end_diff", "update_page_start", UPDATE_PAGE_END, "rk_layout_start", "rk_layout_end", "rk_paint_start", "rk_paint_end", "rk_build_frame_start", "rk_build_frame_end", "rk_raster_start", "rk_raster_end"};
        }
        convert(readableMap3);
        convertTiming(readableMap4);
    }

    public JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject(this.mMetricMap);
        try {
            String str = this.url;
            if (str != null) {
                jSONObject.put("url", str);
                jSONObject.put("cold_boot", this.mIsColdBoot);
            }
            h hVar = this.mConfig;
            if (hVar != null) {
                jSONObject.put("page_type", hVar.a());
                jSONObject.put("react_version", this.mConfig.b());
            }
            if (this.mMetricTimingMap.size() > 0) {
                jSONObject.put("timing", new JSONObject(this.mMetricTimingMap));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private void convert(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableMapKeySetIterator keySetIterator = readableMap2.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            int parseInt = Integer.parseInt(nextKey);
            if (parseInt == ACTUAL_FMP_INDEX) {
                this.actual_fmp_duration = Double.valueOf(readableMap2.getDouble(nextKey));
            } else {
                fillIn(parseInt, readableMap2.getDouble(nextKey));
            }
        }
    }

    private void convertTiming(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableMapKeySetIterator keySetIterator = readableMap2.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            int parseInt = Integer.parseInt(nextKey);
            if (parseInt == ACTUAL_FMP_INDEX) {
                try {
                    this.actual_first_screen_end_timestamp = Double.parseDouble(readableMap2.getString(nextKey));
                } catch (Exception e) {
                    LLog.e(TAG, "get actual_first_screen_end_timestamp failed:" + e.getMessage());
                }
            } else {
                this.mMetricTimingMap.put(PERF_STAMP_POINTS[parseInt], readableMap2.getString(nextKey));
            }
        }
    }

    private void fillIn(int i, double d) {
        switch (i) {
            case 0:
                this.tasm_binary_decode = d;
                break;
            case 1:
                this.tasm_end_decode_finish_load_template = d;
                break;
            case 2:
                this.tasm_finish_load_template = d;
                break;
            case 3:
                this.diff_root_create = d;
                break;
            case 4:
                this.js_finish_load_core = d;
                break;
            case 5:
                this.js_finish_load_app = d;
                break;
            case 6:
                this.js_and_tasm_all_ready = d;
                break;
            case 7:
                this.tti = d;
                break;
            case 8:
                this.js_runtime_type = d;
                break;
            case 9:
                this.corejs_size = d;
                break;
            case 10:
                this.source_js_size = d;
                break;
            case 11:
                this.first_page_layout = d;
                break;
            case 12:
            case 14:
            default:
                if (com.lynx.a.d.booleanValue()) {
                    switch (i) {
                        case 19:
                            this.rk_layout = d;
                            break;
                        case 20:
                            this.rk_paint = d;
                            break;
                        case 21:
                            this.rk_build_frame = d;
                            break;
                        case 22:
                            this.rk_raster = d;
                            break;
                        default:
                            LLog.e(TAG, "no such perf key=" + i);
                            return;
                    }
                } else {
                    LLog.e(TAG, "no such perf key=" + i);
                    return;
                }
            case 13:
                this.layout = d;
                break;
            case 15:
                this.render_page = d;
                break;
            case 16:
                this.diff_same_root = d;
                break;
        }
        this.mMetricMap.put(PERF_POINTS[i], Double.valueOf(d));
    }

    public double getTasmEndDecodeFinishLoadTemplate() {
        return this.tasm_end_decode_finish_load_template;
    }

    public double getCoreJSSize() {
        return this.corejs_size;
    }

    public double getRenderPage() {
        return this.render_page;
    }

    public double getTasmBinaryDecode() {
        return this.tasm_binary_decode;
    }

    public double getDiffSameRoot() {
        return this.diff_same_root;
    }

    public double getJsAndTasmAllReady() {
        return this.js_and_tasm_all_ready;
    }

    public double getJsFinishLoadCore() {
        return this.js_finish_load_core;
    }

    public double getJsRuntimeType() {
        return this.js_runtime_type;
    }

    public double getDiffRootCreate() {
        return this.diff_root_create;
    }

    public double getLayout() {
        return this.layout;
    }

    public double getTasmFinishLoadTemplate() {
        return this.tasm_finish_load_template;
    }

    public double getJsFinishLoadApp() {
        return this.js_finish_load_app;
    }

    public double getTti() {
        return this.tti;
    }

    public double getFirsPageLayout() {
        return this.first_page_layout;
    }

    public h getConfigInfo() {
        return this.mConfig;
    }

    public boolean isHasActualFMP() {
        return this.actual_fmp_duration != null;
    }

    public double getActualFMPDuration() {
        Double d = this.actual_fmp_duration;
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    public double getActualFirstScreenEndTimeStamp() {
        return this.actual_first_screen_end_timestamp;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIsColdBoot(boolean z) {
        this.mIsColdBoot = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void correctFirstPageLayout(long j) {
        Object obj = this.mMetricTimingMap.get("load_template_start");
        if (!ZeusTransformUtils.instanceOf(obj, String.class) || j == 0) {
            return;
        }
        try {
            long longValue = j - Long.valueOf((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            if (longValue > 0) {
                double d = longValue;
                if (d < this.first_page_layout) {
                    this.first_page_layout = d;
                    this.mMetricMap.put("first_page_layout", Double.valueOf(d));
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setInitTiming(long j, long j2) {
        this.mMetricTimingMap.put("init_start", Long.valueOf(j));
        this.mMetricTimingMap.put("init_end", Long.valueOf(j2));
    }

    public String toString() {
        return "LynxPerfMetric" + this.mMetricMap + this.mMetricTimingMap + "\nurl=" + this.url + "\npage_type=" + this.mConfig.a() + "\nreact_version=" + this.mConfig.b();
    }
}
