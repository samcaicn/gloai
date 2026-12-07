package com.yunke.module_auxiliary.speech.niu;
public final class NiuParams {
    private static final String APPKEY = "2zxUIUrYCXl0hv1M";
    public static final com.yunke.module_auxiliary.speech.niu.NiuParams INSTANCE = None;
    private static final String TAG = "Params";
    private static String newToken;

    public static NiuParams()
    {
        com.yunke.module_auxiliary.speech.niu.NiuParams.INSTANCE = new com.yunke.module_auxiliary.speech.niu.NiuParams();
        com.yunke.module_auxiliary.speech.niu.NiuParams.newToken = "";
        return;
    }

    private NiuParams()
    {
        return;
    }

    public static final String genDialogParams()
    {
        try {
            String v0_1 = new com.alibaba.fastjson.JSONObject();
            v0_1.put("app_key", "2zxUIUrYCXl0hv1M");
            String v0_2 = v0_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "toString(...)");
        } catch (String v0_3) {
            v0_3.printStackTrace();
            v0_2 = "";
        }
        String v1_1 = new StringBuilder("dialog params: ");
        v1_1.append(v0_2);
        com.yunke.module_auxiliary.util.LogUtil.w("Params", v1_1.toString());
        return v0_2;
    }

    public static final String getParams()
    {
        try {
            String v0_1 = new com.alibaba.fastjson.JSONObject();
            Integer v2_3 = Boolean.TRUE;
            v0_1.put("enable_intermediate_result", v2_3);
            v0_1.put("max_sentence_silence", Integer.valueOf(1000));
            v0_1.put("max_end_silence", Integer.valueOf(1000));
            v0_1.put("sr_format", "pcm");
            v0_1.put("first_channel_only", v2_3);
            v0_1.put("asr_noise_suppression", v2_3);
            v0_1.put("language", "zh");
            v0_1.put("speech_noise_threshold", Double.valueOf(4605380978949069210));
            String v1_8 = new com.alibaba.fastjson.JSONObject();
            v1_8.put("nls_config", v0_1);
            v1_8.put("service_type", Integer.valueOf(4));
            String v0_3 = v1_8.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "toString(...)");
        } catch (String v0_4) {
            v0_4.printStackTrace();
            v0_3 = "";
        }
        return v0_3;
    }

    public static final String initParams(String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "workpath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "debugpath");
        try {
            String v2_6;
            String v4_0 = new StringBuilder("workpath=");
            v4_0.append(p6);
            v4_0.append("      debugpath=");
            v4_0.append(p7);
            com.yunke.module_auxiliary.util.LogUtil.w("Params", v4_0.toString());
            String v4_2 = new StringBuilder("APPKEY=2zxUIUrYCXl0hv1M      token=");
            v4_2.append(p5);
            v4_2.append("  newToken=");
            v4_2.append(com.yunke.module_auxiliary.speech.niu.NiuParams.newToken);
            com.yunke.module_auxiliary.util.LogUtil.w("Params", v4_2.toString());
            com.alibaba.fastjson.JSONObject v1_4 = new com.alibaba.fastjson.JSONObject();
            v1_4.put("app_key", "2zxUIUrYCXl0hv1M");
        } catch (String v5_3) {
            v5_3.printStackTrace();
            String v5_4 = "";
            String v6_5 = new StringBuilder("InsideUserContext:");
            v6_5.append(v5_4);
            com.yunke.module_auxiliary.util.LogUtil.w("Params", v6_5.toString());
            return v5_4;
        }
        if (p5.length() != 0) {
            v2_6 = 0;
        } else {
            v2_6 = 1;
        }
        if (v2_6 != null) {
            p5 = com.yunke.module_auxiliary.speech.niu.NiuParams.newToken;
        }
        v1_4.put("token", p5);
        if (!v1_4.containsKey("token")) {
            com.yunke.module_auxiliary.util.LogUtil.w("Params", "Cannot get token!!!");
        }
        v1_4.put("device_id", java.util.UUID.randomUUID());
        v1_4.put("url", "wss://nls-gateway.cn-shanghai.aliyuncs.com:443/ws/v1");
        v1_4.put("workspace", p6);
        v1_4.put("save_log", "true");
        v1_4.put("debug_path", p7);
        v1_4.put("service_mode", "1");
        v5_4 = v1_4.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "toString(...)");
        v6_5 = new StringBuilder("InsideUserContext:");
        v6_5.append(v5_4);
        com.yunke.module_auxiliary.util.LogUtil.w("Params", v6_5.toString());
        return v5_4;
    }

    public final String initLocalParams(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "debugpath");
        try {
            String v3_0;
            com.alibaba.fastjson.JSONObject v2_2 = new com.alibaba.fastjson.JSONObject();
        } catch (String v5_4) {
            v5_4.printStackTrace();
            String v5_5 = "";
            String v6_5 = new StringBuilder("InsideUserContext:");
            v6_5.append(v5_5);
            com.yunke.module_auxiliary.util.LogUtil.i("Params", v6_5.toString());
            return v5_5;
        }
        if (p5.length() != 0) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
        }
        if (v3_0 != null) {
            p5 = com.yunke.module_auxiliary.speech.niu.NiuParams.newToken;
        }
        v2_2.put("token", p5);
        v2_2.put("app_key", "2zxUIUrYCXl0hv1M");
        if (!v2_2.containsKey("token")) {
            com.yunke.module_auxiliary.util.LogUtil.e("Params", "Cannot get token!!!");
        }
        v2_2.put("url", "https://nls-gateway.cn-shanghai.aliyuncs.com/stream/v1/FlashRecognizer");
        v2_2.put("debug_path", p6);
        v2_2.put("service_mode", "1");
        v2_2.put("device_id", com.yunke.module_auxiliary.speech.niu.Utils.getDeviceId());
        v5_5 = v2_2.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "toString(...)");
        v6_5 = new StringBuilder("InsideUserContext:");
        v6_5.append(v5_5);
        com.yunke.module_auxiliary.util.LogUtil.i("Params", v6_5.toString());
        return v5_5;
    }

    public final String localConfigParams()
    {
        try {
            String v0_1 = new com.alibaba.fastjson.JSONObject();
            String v1_1 = new com.alibaba.fastjson.JSONObject();
            v1_1.put("nls_config", v0_1);
            String v0_3 = v1_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "toString(...)");
        } catch (String v0_2) {
            v0_2.printStackTrace();
            v0_3 = "";
        }
        return v0_3;
    }

    public final String localParams(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "path");
        try {
            String v0_6 = new com.alibaba.fastjson.JSONObject();
            v0_6.put("file_path", p4);
            String v4_4 = new com.alibaba.fastjson.JSONObject();
            v4_4.put("format", "WAV");
            v0_6.put("nls_config", v4_4);
            String v4_1 = v0_6.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "toString(...)");
        } catch (String v4_2) {
            v4_2.printStackTrace();
            v4_1 = "";
        }
        String v0_4 = new StringBuilder("dialog params: ");
        v0_4.append(v4_1);
        com.yunke.module_auxiliary.util.LogUtil.i("Params", v0_4.toString());
        return v4_1;
    }

    public final void setToken(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "token");
        String v0_2 = new StringBuilder("setTokenresult  newToken= ");
        v0_2.append(p3);
        com.yunke.module_auxiliary.util.LogUtil.w("Params", v0_2.toString());
        com.yunke.module_auxiliary.speech.niu.NiuParams.newToken = p3;
        return;
    }
}
