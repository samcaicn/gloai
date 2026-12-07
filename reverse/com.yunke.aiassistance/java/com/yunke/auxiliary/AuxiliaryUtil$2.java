package com.yunke.auxiliary;
 class AuxiliaryUtil$2 implements com.yunke.auxiliary.AuxiliaryUtil$AiRealtimeAssistCallback {

    AuxiliaryUtil$2()
    {
        return;
    }

    public void onError(Throwable p4)
    {
        String v4_3;
        String v0 = com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG();
        StringBuilder v1_1 = new StringBuilder("refreshAIAuxiliaryFromServer error: ");
        if (p4 == null) {
            v4_3 = "null";
        } else {
            v4_3 = p4.getMessage();
        }
        com.yunke.auxiliary.util.LogUtil.e(v0, v1_1.append(v4_3).toString());
        return;
    }

    public void onResult(boolean p5, String p6, String p7)
    {
        com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), new StringBuilder("refreshAIAuxiliaryFromServer result enabled=").append(p5).append(" code=").append(p7).append(" message=").append(p6).append(" agentId=").append(com.yunke.auxiliary.AuxiliaryUtil.getAiAgentId()).toString());
        return;
    }
}
