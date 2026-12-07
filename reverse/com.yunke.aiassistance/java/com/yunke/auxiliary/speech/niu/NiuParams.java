package com.yunke.auxiliary.speech.niu;
public final class NiuParams {
    private static final String APPKEY = "2zxUIUrYCXl0hv1M";
    public static final com.yunke.auxiliary.speech.niu.NiuParams INSTANCE = None;
    private static final String TAG = "Params";
    private static String newToken;

    static NiuParams()
    {
        com.yunke.auxiliary.speech.niu.NiuParams.INSTANCE = new com.yunke.auxiliary.speech.niu.NiuParams();
        com.yunke.auxiliary.speech.niu.NiuParams.newToken = "";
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
        } catch (String v0_3) {
            v0_3.printStackTrace();
            v0_2 = "";
        }
        com.yunke.auxiliary.util.LogUtil.w("Params", new StringBuilder("dialog params: ").append(v0_2).toString());
        return v0_2;
    }

    public static final String getParams()
    {
        try {
            String v0_1 = new com.alibaba.fastjson.JSONObject();
            ((java.util.Map) v0_1).put("enable_intermediate_result", Boolean.valueOf(1));
            ((java.util.Map) v0_1).put("max_sentence_silence", Integer.valueOf(1000));
            ((java.util.Map) v0_1).put("max_end_silence", Integer.valueOf(1000));
            ((java.util.Map) v0_1).put("sr_format", "pcm");
            ((java.util.Map) v0_1).put("first_channel_only", Boolean.valueOf(1));
            ((java.util.Map) v0_1).put("asr_noise_suppression", Boolean.valueOf(1));
            ((java.util.Map) v0_1).put("language", "zh");
            ((java.util.Map) v0_1).put("speech_noise_threshold", Double.valueOf(4605380978949069210));
            com.alibaba.fastjson.JSONObject v1_16 = new com.alibaba.fastjson.JSONObject();
            ((java.util.Map) v1_16).put("nls_config", v0_1);
            ((java.util.Map) v1_16).put("service_type", Integer.valueOf(4));
            return v1_16.toString();
        } catch (String v0_5) {
            v0_5.printStackTrace();
            return "";
        }
    }

    public static final String initParams(String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "workpath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "debugpath");
        try {
            com.yunke.auxiliary.util.LogUtil.w("Params", new StringBuilder("workpath=").append(p7).append("      debugpath=").append(p8).toString());
            com.yunke.auxiliary.util.LogUtil.w("Params", new StringBuilder("APPKEY=2zxUIUrYCXl0hv1M      token=").append(p6).append("  newToken=").append(com.yunke.auxiliary.speech.niu.NiuParams.newToken).toString());
            com.alibaba.fastjson.JSONObject v1_6 = new com.alibaba.fastjson.JSONObject();
            ((java.util.Map) v1_6).put("app_key", "2zxUIUrYCXl0hv1M");
            String v6_1 = ((CharSequence) p6);
        } catch (String v6_4) {
            v6_4.printStackTrace();
            String v6_5 = "";
            com.yunke.auxiliary.util.LogUtil.w("Params", new StringBuilder("InsideUserContext:").append(v6_5).toString());
            return v6_5;
        }
        if (((CharSequence) p6).length() == 0) {
            v6_1 = com.yunke.auxiliary.speech.niu.NiuParams.newToken;
        }
        ((java.util.Map) v1_6).put("token", v6_1);
        if (!v1_6.containsKey("token")) {
            com.yunke.auxiliary.util.LogUtil.w("Params", "Cannot get token!!!");
        }
        ((java.util.Map) v1_6).put("device_id", java.util.UUID.randomUUID());
        ((java.util.Map) v1_6).put("url", "wss://nls-gateway.cn-shanghai.aliyuncs.com:443/ws/v1");
        ((java.util.Map) v1_6).put("workspace", p7);
        ((java.util.Map) v1_6).put("save_log", "true");
        ((java.util.Map) v1_6).put("debug_path", p8);
        ((java.util.Map) v1_6).put("service_mode", "1");
        v6_5 = v1_6.toString();
        com.yunke.auxiliary.util.LogUtil.w("Params", new StringBuilder("InsideUserContext:").append(v6_5).toString());
        return v6_5;
    }

    public final String initLocalParams(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "debugpath");
        try {
            com.alibaba.fastjson.JSONObject v2_2 = new com.alibaba.fastjson.JSONObject();
            String v5_1 = ((CharSequence) p5);
        } catch (String v5_5) {
            v5_5.printStackTrace();
            String v5_6 = "";
            com.yunke.auxiliary.util.LogUtil.i("Params", new StringBuilder("InsideUserContext:").append(v5_6).toString());
            return v5_6;
        }
        if (((CharSequence) p5).length() == 0) {
            v5_1 = com.yunke.auxiliary.speech.niu.NiuParams.newToken;
        }
        v2_2.put("token", v5_1);
        v2_2.put("app_key", "2zxUIUrYCXl0hv1M");
        if (!v2_2.containsKey("token")) {
            com.yunke.auxiliary.util.LogUtil.e("Params", "Cannot get token!!!");
        }
        ((java.util.Map) v2_2).put("url", "https://nls-gateway.cn-shanghai.aliyuncs.com/stream/v1/FlashRecognizer");
        ((java.util.Map) v2_2).put("debug_path", p6);
        ((java.util.Map) v2_2).put("service_mode", "1");
        ((java.util.Map) v2_2).put("device_id", com.yunke.auxiliary.speech.niu.Utils.getDeviceId());
        v5_6 = v2_2.toString();
        com.yunke.auxiliary.util.LogUtil.i("Params", new StringBuilder("InsideUserContext:").append(v5_6).toString());
        return v5_6;
    }

    public final String localConfigParams()
    {
        try {
            String v0_1 = new com.alibaba.fastjson.JSONObject();
            com.alibaba.fastjson.JSONObject v1_1 = new com.alibaba.fastjson.JSONObject();
            ((java.util.Map) v1_1).put("nls_config", v0_1);
            return v1_1.toString();
        } catch (String v0_2) {
            v0_2.printStackTrace();
            return "";
        }
    }

    public final String localParams(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "path");
        try {
            String v0_5 = new com.alibaba.fastjson.JSONObject();
            ((java.util.Map) v0_5).put("file_path", p5);
            String v5_4 = new com.alibaba.fastjson.JSONObject();
            ((java.util.Map) v5_4).put("format", "WAV");
            ((java.util.Map) v0_5).put("nls_config", v5_4);
            String v5_1 = v0_5.toString();
        } catch (String v5_2) {
            v5_2.printStackTrace();
            v5_1 = "";
        }
        com.yunke.auxiliary.util.LogUtil.i("Params", new StringBuilder("dialog params: ").append(v5_1).toString());
        return v5_1;
    }

    public final void setToken(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "token");
        com.yunke.auxiliary.util.LogUtil.w("Params", new StringBuilder("setTokenresult  newToken= ").append(p3).toString());
        com.yunke.auxiliary.speech.niu.NiuParams.newToken = p3;
        return;
    }
}
