package com.yunke.lib_speech.bean;
public final class CodeEnum$Companion {

    private CodeEnum$Companion()
    {
        return;
    }

    public synthetic CodeEnum$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.lib_speech.bean.CodeEnum fromNuiAsrError(int p1)
    {
        switch (p1) {
            case 144003:
            case 170806:
            case 170807:
            case 240063:
            case 240068:
            case 240070:
            case 10000100:
            case 10000110:
            case 10000111:
                return com.yunke.lib_speech.bean.CodeEnum.ASR_TOKEN_ERROR;
            default:
                return com.yunke.lib_speech.bean.CodeEnum.ASR_ERROR;
        }
    }
}
