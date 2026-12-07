package com.yunke.repository.net.model;
public final enum class HttpError extends java.lang.Enum {
    private static final synthetic com.yunke.repository.net.model.HttpError[] $VALUES;
    public static final enum com.yunke.repository.net.model.HttpError PARAMS_ERROR;
    public static final enum com.yunke.repository.net.model.HttpError TOKEN_EXPIRE;
    private int code;
    private String errorMsg;

    private static final synthetic com.yunke.repository.net.model.HttpError[] $values()
    {
        return new com.yunke.repository.net.model.HttpError[] {com.yunke.repository.net.model.HttpError.TOKEN_EXPIRE, com.yunke.repository.net.model.HttpError.PARAMS_ERROR});
    }

    static HttpError()
    {
        com.yunke.repository.net.model.HttpError.TOKEN_EXPIRE = new com.yunke.repository.net.model.HttpError("TOKEN_EXPIRE", 0, 3001, "token is expired");
        com.yunke.repository.net.model.HttpError.PARAMS_ERROR = new com.yunke.repository.net.model.HttpError("PARAMS_ERROR", 1, 4003, "params is error");
        com.yunke.repository.net.model.HttpError.$VALUES = com.yunke.repository.net.model.HttpError.$values();
        return;
    }

    private HttpError(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.code = p3;
        super.errorMsg = p4;
        return;
    }

    public static com.yunke.repository.net.model.HttpError valueOf(String p1)
    {
        return ((com.yunke.repository.net.model.HttpError) Enum.valueOf(com.yunke.repository.net.model.HttpError, p1));
    }

    public static com.yunke.repository.net.model.HttpError[] values()
    {
        return ((com.yunke.repository.net.model.HttpError[]) com.yunke.repository.net.model.HttpError.$VALUES.clone());
    }

    public final int getCode()
    {
        return this.code;
    }

    public final String getErrorMsg()
    {
        return this.errorMsg;
    }

    public final void setCode(int p1)
    {
        this.code = p1;
        return;
    }

    public final void setErrorMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.errorMsg = p2;
        return;
    }
}
