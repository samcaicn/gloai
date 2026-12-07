package com.yunke.tingwuasr.sdk;
public final class TingwuErrorCode {
    public static final String BRK_INVALID_PARAMETER = "BRK.InvalidPhrasesParameter";
    public static final String BRK_INVALID_PARAMETER_LENGTH = "BRK.InvalidPhrasesParameterLength";
    public static final String BRK_INVALID_WEIGHT = "BRK.InvalidPhrasesWeight";
    public static final String BRK_INVALID_WORD_LENGTH = "BRK.InvalidPhrasesWordLength";
    public static final String BRK_INVALID_WORD_NUM = "BRK.InvalidPhrasesWordNum";
    public static final com.yunke.tingwuasr.sdk.TingwuErrorCode INSTANCE = None;
    public static final String MIC_ERROR = "-2";
    public static final String NETWORK_ERROR = "NetworkError";
    public static final String NOT_INITIALIZED = "-1";
    public static final String PHS_EXCEED = "PHS.Exceed";
    public static final String PHS_INVALID_ID = "PHS.InvalidId";
    public static final String SERVER_ERROR = "ServerError";
    public static final String TASK_CREATE_FAILED = "-3";
    public static final String UNKNOWN_ERROR = "UnknownError";
    public static final String WARN_MIC_RESTARTING = "Warn.MicRestarting";
    public static final String WARN_NETWORK_RECONNECTING = "Warn.NetworkReconnecting";
    public static final String WARN_UNKNOWN = "Warn.Unknown";

    public static TingwuErrorCode()
    {
        com.yunke.tingwuasr.sdk.TingwuErrorCode.INSTANCE = new com.yunke.tingwuasr.sdk.TingwuErrorCode();
        return;
    }

    private TingwuErrorCode()
    {
        return;
    }
}
