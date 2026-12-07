package com.yunke.module_api.bean;
public final class XiaoouVoiceCloneMode$Companion {

    private XiaoouVoiceCloneMode$Companion()
    {
        return;
    }

    public synthetic XiaoouVoiceCloneMode$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.module_api.bean.XiaoouVoiceCloneMode fromApiValue(String p4)
    {
        String v4_1;
        com.yunke.module_api.bean.XiaoouVoiceCloneMode v3_0 = 0;
        if (p4 == null) {
            v4_1 = 0;
        } else {
            v4_1 = kotlin.text.StringsKt.trim(p4).toString();
        }
        if (v4_1 == null) {
            v4_1 = "";
        }
        java.util.Iterator v0_1 = com.yunke.module_api.bean.XiaoouVoiceCloneMode.getEntries().iterator();
        while (v0_1.hasNext()) {
            Object v1_1 = v0_1.next();
            if (kotlin.text.StringsKt.v(((com.yunke.module_api.bean.XiaoouVoiceCloneMode) v1_1).getApiValue(), v4_1)) {
                v3_0 = v1_1;
                break;
            }
        }
        com.yunke.module_api.bean.XiaoouVoiceCloneMode v3_1 = ((com.yunke.module_api.bean.XiaoouVoiceCloneMode) v3_0);
        if (v3_1 == null) {
            v3_1 = com.yunke.module_api.bean.XiaoouVoiceCloneMode.NORMAL;
        }
        return v3_1;
    }
}
