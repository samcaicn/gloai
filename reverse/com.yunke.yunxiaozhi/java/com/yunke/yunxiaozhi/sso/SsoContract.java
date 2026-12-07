package com.yunke.yunxiaozhi.sso;
public final class SsoContract {
    public static final String AUTHORITY = "com.yunke.enterprisep.contentprovider";
    public static final String COL_COMPANY = "COMPANY";
    public static final String COL_DOMAIN_HTTP = "HTTP_URL";
    public static final String COL_NAME = "NAME";
    public static final String COL_PHONE = "PHONE";
    public static final String COL_TOKEN = "TOKEN";
    public static final String COL_USERID = "ID";
    public static final String COL_USER_TYPE = "USER_TYPE";
    public static final String PATH_DOMAIN = "HTTPDOMIAN";
    public static final String PATH_LOGIN_MODEL = "LOGIN_MODEL";
    public static final android.net.Uri URI;
    public static final android.net.Uri URI_DOMAIN;

    static SsoContract()
    {
        com.yunke.yunxiaozhi.sso.SsoContract.URI = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL");
        com.yunke.yunxiaozhi.sso.SsoContract.URI_DOMAIN = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/HTTPDOMIAN");
        return;
    }

    private SsoContract()
    {
        return;
    }
}
