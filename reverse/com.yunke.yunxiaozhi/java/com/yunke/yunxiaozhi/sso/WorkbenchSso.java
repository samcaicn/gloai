package com.yunke.yunxiaozhi.sso;
public final class WorkbenchSso {
    public static final String WORKBENCH_PKG = "com.yunke.enterprisep";

    private WorkbenchSso()
    {
        return;
    }

    public static boolean fetchAndSave(android.content.Context p12)
    {
        if (com.yunke.yunxiaozhi.sso.WorkbenchSso.isWorkbenchInstalled(p12)) {
            try {
                Throwable v1_1 = p12.getContentResolver().query(com.yunke.yunxiaozhi.sso.SsoContract.URI, 0, 0, 0, 0);
                try {
                    if (v1_1 != null) {
                        if (v1_1.moveToFirst()) {
                            com.yunke.yunxiaozhi.sso.WorkbenchLogin v4_7 = com.yunke.yunxiaozhi.sso.WorkbenchLogin.create(com.yunke.yunxiaozhi.sso.WorkbenchSso.pick(v1_1, "ID"), com.yunke.yunxiaozhi.sso.WorkbenchSso.pick(v1_1, "TOKEN"), com.yunke.yunxiaozhi.sso.WorkbenchSso.pick(v1_1, "COMPANY"), com.yunke.yunxiaozhi.sso.WorkbenchSso.pick(v1_1, "NAME"), com.yunke.yunxiaozhi.sso.WorkbenchSso.pick(v1_1, "PHONE"), com.yunke.yunxiaozhi.sso.WorkbenchSso.pickInt(v1_1, "USER_TYPE"));
                            if (v4_7.isValid()) {
                                StringBuilder v5_2 = com.yunke.yunxiaozhi.data.AuthStore.getPhone(p12);
                                String v6_1 = com.yunke.yunxiaozhi.data.AuthStore.getUserId(p12);
                                if (((!android.text.TextUtils.isEmpty(v5_2)) && (!android.text.TextUtils.equals(v5_2, v4_7.phone))) || ((!android.text.TextUtils.isEmpty(v6_1)) && (!android.text.TextUtils.equals(v6_1, v4_7.userId)))) {
                                    com.yunke.yunxiaozhi.data.AuthStore.clearIdentities(p12);
                                }
                                com.yunke.yunxiaozhi.data.AuthStore.save(p12, v4_7.userId, v4_7.token, v4_7.companyCode, v4_7.admin, v4_7.name, v4_7.phone);
                                com.yunke.yunxiaozhi.data.AuthStore.saveLoginSource(p12, "sso");
                                com.yunke.yunxiaozhi.common.XzLog.i("SSO", new StringBuilder("已读取工作台登录数据，自动进入首页 admin=").append(v4_7.admin).toString());
                                com.yunke.yunxiaozhi.sso.WorkbenchSso.syncDomainOnly(p12);
                                if (v1_1 != null) {
                                    v1_1.close();
                                }
                                return 1;
                            } else {
                                com.yunke.yunxiaozhi.common.XzLog.i("SSO", "工作台登录数据不完整，走登录页");
                                com.yunke.yunxiaozhi.sso.WorkbenchSso.syncDomainOnly(p12);
                                if (v1_1 != null) {
                                    v1_1.close();
                                }
                                return 0;
                            }
                        } else {
                        }
                    }
                } catch (String v0_8) {
                    if (v1_1 != null) {
                        try {
                            v1_1.close();
                        } catch (Throwable v1_3) {
                            v0_8.addSuppressed(v1_3);
                        }
                    }
                    throw v0_8;
                }
                com.yunke.yunxiaozhi.common.XzLog.i("SSO", "工作台已装但无登录数据（未登录或旧版本），走登录页");
                com.yunke.yunxiaozhi.sso.WorkbenchSso.syncDomainOnly(p12);
                if (v1_1 != null) {
                    v1_1.close();
                }
                return 0;
            } catch (String v0_1) {
                com.yunke.yunxiaozhi.common.XzLog.e("SSO", "读取工作台登录数据异常，走登录页", v0_1);
                com.yunke.yunxiaozhi.sso.WorkbenchSso.syncDomainOnly(p12);
                return 0;
            }
        } else {
            com.yunke.yunxiaozhi.common.XzLog.i("SSO", "未安装工作台，走自建登录");
            com.yunke.yunxiaozhi.sso.WorkbenchSso.syncDomainOnly(p12);
            return 0;
        }
    }

    private static String fetchDomain(android.content.Context p7)
    {
        try {
            Throwable v7_3 = p7.getContentResolver().query(com.yunke.yunxiaozhi.sso.SsoContract.URI_DOMAIN, 0, 0, 0, 0);
        } catch (Throwable v7_2) {
            com.yunke.yunxiaozhi.common.XzLog.e("SSO", "读取工作台环境域名失败，用默认地址", v7_2);
            return "";
        }
        if (v7_3 != null) {
            try {
                if (v7_3.moveToFirst()) {
                    String v1_2 = com.yunke.yunxiaozhi.sso.WorkbenchSso.pick(v7_3, "HTTP_URL");
                    if (v7_3 != null) {
                        v7_3.close();
                    }
                    return v1_2;
                } else {
                }
            } catch (String v1_4) {
                if (v7_3 != null) {
                    try {
                        v7_3.close();
                    } catch (Throwable v7_1) {
                        v1_4.addSuppressed(v7_1);
                    }
                }
                throw v1_4;
            }
        }
        if (v7_3 != null) {
            v7_3.close();
        }
        return "";
    }

    public static boolean isWorkbenchInstalled(android.content.Context p3)
    {
        int v0 = 0;
        try {
            if (p3.getPackageManager().resolveContentProvider("com.yunke.enterprisep.contentprovider", 0) != null) {
                v0 = 1;
            }
        } catch (Exception v3_3) {
            com.yunke.yunxiaozhi.common.XzLog.e("SSO", "探测工作台失败，按未安装处理", v3_3);
            return 0;
        }
        return v0;
    }

    private static String pick(android.database.Cursor p1, String p2)
    {
        int v2_1 = p1.getColumnIndex(p2);
        if ((v2_1 >= 0) && (!p1.isNull(v2_1))) {
            return p1.getString(v2_1);
        } else {
            return "";
        }
    }

    private static int pickInt(android.database.Cursor p1, String p2)
    {
        int v2_1 = p1.getColumnIndex(p2);
        if ((v2_1 >= 0) && (!p1.isNull(v2_1))) {
            return p1.getInt(v2_1);
        } else {
            return 0;
        }
    }

    public static boolean syncDomainOnly(android.content.Context p5)
    {
        if (com.yunke.yunxiaozhi.sso.WorkbenchSso.isWorkbenchInstalled(p5)) {
            String v0_8 = com.yunke.yunxiaozhi.sso.WorkbenchSso.fetchDomain(p5);
            String v4 = com.yunke.yunxiaozhi.data.AppEnvironment.resolveLaunchHttpUrl(1, v0_8, 0);
            com.yunke.yunxiaozhi.data.AuthStore.saveHttpUrl(p5, v4);
            if (!android.text.TextUtils.isEmpty(com.yunke.yunxiaozhi.data.HttpUrlNormalizer.normalize(v0_8))) {
                com.yunke.yunxiaozhi.common.XzLog.i("环境", new StringBuilder("已同步工作台 HTTP_URL ").append(v4).toString());
                return 1;
            } else {
                com.yunke.yunxiaozhi.common.XzLog.i("环境", new StringBuilder("工作台未返回有效 HTTP_URL，兜底使用=").append(v4).toString());
                return 0;
            }
        } else {
            if (com.yunke.yunxiaozhi.data.AuthStore.isLoggedIn(p5)) {
                com.yunke.yunxiaozhi.common.XzLog.i("环境", new StringBuilder("非工作机已登录（Release），沿用当前域名=").append(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(p5)).toString());
            } else {
                String v0_7 = com.yunke.yunxiaozhi.data.AppEnvironment.resolveLaunchHttpUrl(0, "", 0);
                com.yunke.yunxiaozhi.data.AuthStore.saveHttpUrl(p5, v0_7);
                com.yunke.yunxiaozhi.common.XzLog.i("环境", new StringBuilder("非工作机，按构建环境使用 HTTP_URL=").append(v0_7).toString());
            }
            return 0;
        }
    }
}
