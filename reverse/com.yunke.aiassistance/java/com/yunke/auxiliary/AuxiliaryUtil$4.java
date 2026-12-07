package com.yunke.auxiliary;
 class AuxiliaryUtil$4 implements retrofit2.Callback {
    final synthetic com.yunke.auxiliary.AuxiliaryUtil$AiRealtimeAssistCallback val$callback;

    AuxiliaryUtil$4(com.yunke.auxiliary.AuxiliaryUtil$AiRealtimeAssistCallback p1)
    {
        this.val$callback = p1;
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        String v1_1;
        int v3_0 = com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG();
        String v0_3 = new StringBuilder("checkAiRealtimeAssist onFailure: ");
        if (p4 == null) {
            v1_1 = "null";
        } else {
            v1_1 = p4.getMessage();
        }
        com.yunke.auxiliary.util.LogUtil.e(v3_0, v0_3.append(v1_1).toString());
        int v3_1 = this.val$callback;
        if (v3_1 != 0) {
            v3_1.onError(p4);
        }
        com.yunke.auxiliary.AuxiliaryUtil.setOpenAI(0);
        return;
    }

    public void onResponse(retrofit2.Call p8, retrofit2.Response p9)
    {
        try {
            if (p9.isSuccessful()) {
                int v1_0;
                String v9_5 = ((com.yunke.auxiliary.http.bean.ResultBean) p9.body());
                String v0_2 = 0;
                if (v9_5 == null) {
                    v1_0 = 0;
                } else {
                    v1_0 = v9_5.getMessage();
                }
                int v2_0;
                if (v9_5 == null) {
                    v2_0 = 0;
                } else {
                    v2_0 = v9_5.getCode();
                }
                if (v9_5 != null) {
                    v0_2 = ((String) v9_5.getData());
                }
                int v3_2;
                int v3_1 = android.text.TextUtils.equals("success", v1_0);
                boolean v4 = android.text.TextUtils.isEmpty(v0_2);
                if ((v3_1 == 0) || (v4)) {
                    v3_2 = 0;
                } else {
                    v3_2 = 1;
                }
                com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), new StringBuilder("checkAiRealtimeAssist enabled= ").append(v3_2).append(" body=").append(v9_5).toString());
                if (!v4) {
                    com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$smsaveAiAgentId(v0_2.trim());
                }
                com.yunke.auxiliary.AuxiliaryUtil.setOpenAI(v3_2);
                com.yunke.auxiliary.AuxiliaryUtil$AiRealtimeAssistCallback v8_6 = this.val$callback;
                if (v8_6 != null) {
                    v8_6.onResult(v3_2, v1_0, v2_0);
                    return;
                }
            } else {
                com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), new StringBuilder("checkAiRealtimeAssist server error: ").append(p9.code()).toString());
                com.yunke.auxiliary.AuxiliaryUtil$AiRealtimeAssistCallback v8_8 = this.val$callback;
                if (v8_8 != null) {
                    v8_8.onError(new Exception(new StringBuilder("Server error: ").append(p9.code()).toString()));
                    return;
                }
            }
        } catch (com.yunke.auxiliary.AuxiliaryUtil$AiRealtimeAssistCallback v8_9) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), new StringBuilder("checkAiRealtimeAssist onResponse err: ").append(v8_9.getMessage()).toString());
            String v9_7 = this.val$callback;
            if (v9_7 != null) {
                v9_7.onError(v8_9);
            }
        }
        return;
    }
}
