package com.yunke.lib_http.constant;
public final class ApiConstant {
    public static final com.yunke.lib_http.constant.ApiConstant INSTANCE = None;
    public static final int PAGE_SIZE = 30;

    static ApiConstant()
    {
        com.yunke.lib_http.constant.ApiConstant.INSTANCE = new com.yunke.lib_http.constant.ApiConstant();
        return;
    }

    private ApiConstant()
    {
        return;
    }
}
