package com.yunke.helper.ui.voice;
public final class VoiceUiModel$Companion {

    private VoiceUiModel$Companion()
    {
        return;
    }

    public synthetic VoiceUiModel$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.helper.ui.voice.VoiceUiModel a(com.yunke.common.net.entity.VoiceEntity p15, boolean p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "e");
        String v0_1 = p15.getId();
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v3 = p15.getVoiceType();
        if (v3 == null) {
            v3 = "1";
        }
        String v4 = p15.getVoiceTime();
        if (v4 == null) {
            v4 = "";
        }
        boolean v5_2;
        boolean v5_0 = p15.getVoiceLength();
        if (!v5_0) {
            v5_2 = 0;
        } else {
            boolean v5_1 = kotlin.text.StringsKt.toIntOrNull(v5_0);
            if (!v5_1) {
            } else {
                v5_2 = v5_1.intValue();
            }
        }
        String v7;
        int v6 = v5_2;
        boolean v5_3 = p15.getRemark();
        if (v5_3) {
            v7 = v5_3;
        } else {
            v7 = "";
        }
        String v8;
        boolean v5_4 = p15.getVoicePath();
        if (v5_4) {
            v8 = v5_4;
        } else {
            v8 = "";
        }
        String v10;
        boolean v9_1 = kotlin.jvm.internal.Intrinsics.areEqual(p15.getIsCollect(), "2");
        String v15_1 = p15.getVoiceText();
        if (v15_1 != null) {
            v10 = v15_1;
        } else {
            v10 = "";
        }
        return new com.yunke.helper.ui.voice.VoiceUiModel(v0_1, v3, v4, p16, v6, v7, v8, v9_1, v10, 0, 512, 0);
    }
}
