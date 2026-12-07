package com.yunke.lib_http.bean;
public final class ApiException extends java.lang.Exception {
    private String errCode;
    private String errorLog;
    private String errorMsg;
    private Throwable throwable;

    public ApiException(com.yunke.lib_http.bean.Error p2, Throwable p3)
    {
        int v2_1;
        p2.getClass();
        this.errCode = "";
        this.errCode = p2.getKey();
        this.errorMsg = p2.getValue();
        if (p3 == null) {
            v2_1 = 0;
        } else {
            v2_1 = p3.getMessage();
        }
        this.errorLog = v2_1;
        this.throwable = p3;
        return;
    }

    public ApiException(String p2, String p3, String p4, Throwable p5)
    {
        p2.getClass();
        super(p3);
        super.errCode = "";
        if (p3 == null) {
            p3 = "请求失败，请稍后再试";
        }
        super.errorMsg = p3;
        super.errCode = p2;
        if (p4 == null) {
            p4 = p3;
        }
        super.errorLog = p4;
        super.throwable = p5;
        return;
    }

    public synthetic ApiException(String p1, String p2, String p3, Throwable p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 4) != 0) {
            p3 = "";
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public final String getErrCode()
    {
        return this.errCode;
    }

    public final String getErrorLog()
    {
        return this.errorLog;
    }

    public final String getErrorMsg()
    {
        return this.errorMsg;
    }

    public final Throwable getThrowable()
    {
        return this.throwable;
    }

    public final void setErrCode(String p1)
    {
        p1.getClass();
        this.errCode = p1;
        return;
    }

    public final void setErrorLog(String p1)
    {
        this.errorLog = p1;
        return;
    }

    public final void setErrorMsg(String p1)
    {
        p1.getClass();
        this.errorMsg = p1;
        return;
    }

    public final void setThrowable(Throwable p1)
    {
        this.throwable = p1;
        return;
    }
}
