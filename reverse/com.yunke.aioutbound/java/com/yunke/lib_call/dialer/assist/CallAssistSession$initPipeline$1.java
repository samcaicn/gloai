package com.yunke.lib_call.dialer.assist;
public final class CallAssistSession$initPipeline$1 {
    public final synthetic String a;
    public final synthetic String b;
    public final synthetic String c;
    public final synthetic String d;

    public CallAssistSession$initPipeline$1(String p1, String p2, String p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public static void a(String p3, boolean p4)
    {
        s12.w("ASR error fatal=", " reason=", p3, "CallAssistSession", p4);
        if (p4) {
            v20.b();
        }
        return;
    }

    public final void b(String p10)
    {
        p10.getClass();
        int v0_1 = this.a;
        okhttp3.MediaType v1_0 = this.b;
        String v2 = this.c;
        String v9_5 = this.d;
        v20.c.setValue(new x20(p10, "", w20.c));
        com.yunke.lib_call.dialer.assist.ai.AgentSseAiEngine v3_0 = v20.g;
        if (v3_0 != null) {
            String v4_1 = g75.o;
            String v5_0 = v20.h;
            v0_1.getClass();
            v1_0.getClass();
            v2.getClass();
            v9_5.getClass();
            com.yunke.lib_call.dialer.assist.CallAssistSession$onCustomerFinal$1 v6_1 = new com.yunke.lib_call.dialer.assist.CallAssistSession$onCustomerFinal$1(p10);
            try {
                int v8_0 = v3_0.a;
            } catch (Exception) {
                v3_0.a = 0;
                if (!kotlin.text.StringsKt.isBlank(v0_1)) {
                    if (!kotlin.text.StringsKt.isBlank(v4_1)) {
                        org.json.JSONObject v7_4 = new org.json.JSONObject();
                        v7_4.put("message", p10);
                        v7_4.put("stream", 1);
                        v7_4.put("user_id", v1_0);
                        v7_4.put("user_phone", v2);
                        v7_4.put("user_name", v9_5);
                        v7_4.put("comment", "实时沟通辅助");
                        String v9_7 = new org.json.JSONObject;
                        v9_7();
                        v9_7.put("reply_style", "standard");
                        v7_4.put("metadata", v9_7);
                        if (v5_0 != null) {
                            if (v5_0.length() != 0) {
                                v7_4.put("conversation_id", v5_0);
                            }
                        }
                        String v9_15 = new okhttp3.Request$Builder().url(ee.i("https://middleware.yunke.ai/api/v1/agents/", v4_1, "/chat?type=3")).addHeader("Accept", "application/json").addHeader("Cache-Control", "no-cache").addHeader("Authorization", "Bearer ".concat(v0_1));
                        int v0_3 = v7_4.toString();
                        v0_3.getClass();
                        String v9_1 = ((okhttp3.OkHttpClient) com.yunke.lib_call.dialer.assist.ai.AgentSseAiEngine.b.getValue()).newCall(v9_15.post(okhttp3.RequestBody.Companion.create(v0_3, com.yunke.lib_call.dialer.assist.ai.AgentSseAiEngine.c)).build());
                        v3_0.a = v9_1;
                        v9_1.enqueue(new sb3(4, v3_0, v6_1));
                        return;
                    } else {
                        v6_1.c("agent id empty", 0);
                        return;
                    }
                } else {
                    v6_1.c("api key empty", 0);
                    return;
                }
            } catch (String v9_4) {
                v3_0.a = 0;
                throw v9_4;
            }
            if (v8_0 == 0) {
            } else {
                v8_0.cancel();
            }
        } else {
            return;
        }
    }
}
