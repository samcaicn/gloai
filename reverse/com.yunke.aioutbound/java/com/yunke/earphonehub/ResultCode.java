package com.yunke.earphonehub;
public final class ResultCode {
    public static final int ERROR = 3;
    public static final com.yunke.earphonehub.ResultCode INSTANCE = None;
    public static final int OK = 0;
    public static final int REJECTED = 2;
    public static final int SHARED = 1;

    static ResultCode()
    {
        com.yunke.earphonehub.ResultCode.INSTANCE = new com.yunke.earphonehub.ResultCode();
        return;
    }

    private ResultCode()
    {
        return;
    }

    public final boolean isSuccess(int p1)
    {
        this = 1;
        if ((p1 != 0) && (p1 != 1)) {
            this = 0;
        }
        return this;
    }
}
