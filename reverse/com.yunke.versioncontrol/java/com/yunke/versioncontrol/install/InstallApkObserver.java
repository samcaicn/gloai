package com.yunke.versioncontrol.install;
public class InstallApkObserver extends android.content.pm.IPackageInstallObserver2$Stub {
    private static final String TAG = "InstallApkObserver";

    public InstallApkObserver()
    {
        return;
    }

    private void startInstalledPackage(String p4)
    {
        if (!"com.yunke.enterprisep".equals(p4)) {
            if (!"com.yunke.helper".equals(p4)) {
                if (!"com.android.mydb".equals(p4)) {
                    if ((!"com.android.dialer".equals(p4)) && (!"com.yunke.dialer".equals(p4))) {
                        if (!"com.yunke.enterprisep.miui".equals(p4)) {
                            if (!"com.yunke.enterprisep.service".equals(p4)) {
                                if (!"com.wxz.service".equals(p4)) {
                                    if (!"com.little.easy.helper".equals(p4)) {
                                        if (!"com.nirenr.talkman".equals(p4)) {
                                            if ("com.yunke.qq".equals(p4)) {
                                                com.yunke.versioncontrol.utils.PhoneUtil.startService(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.qq", "com.android.mydb.QQService", 268435456);
                                            }
                                        } else {
                                            com.yunke.versioncontrol.utils.PhoneUtil.startYunkeHelperServiceNew2(com.yunke.versioncontrol.utils.UIUtils.getContext());
                                            return;
                                        }
                                    } else {
                                        com.yunke.versioncontrol.utils.PhoneUtil.startYunkeHelperServiceNew(com.yunke.versioncontrol.utils.UIUtils.getContext());
                                        return;
                                    }
                                } else {
                                    com.yunke.versioncontrol.utils.PhoneUtil.startYunkeHelperService(com.yunke.versioncontrol.utils.UIUtils.getContext());
                                    return;
                                }
                            } else {
                                com.yunke.versioncontrol.utils.PhoneUtil.startEnterpriseService();
                                return;
                            }
                        } else {
                            com.yunke.versioncontrol.utils.PhoneUtil.startMiuiEnterpriseService();
                            return;
                        }
                    }
                    return;
                } else {
                    com.yunke.versioncontrol.utils.PhoneUtil.startService(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.android.mydb", "com.android.mydb.WeiXinService", 268435456);
                    return;
                }
            } else {
                com.yunke.versioncontrol.utils.PhoneUtil.grantYunkeHelperAccessibility(com.yunke.versioncontrol.utils.UIUtils.getContext());
                com.yunke.versioncontrol.utils.PhoneUtil.startService(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.helper", "com.yunke.helper.ui.BootService", 268435456);
                return;
            }
        } else {
            com.yunke.versioncontrol.utils.PhoneUtil.startService(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep", "com.yunke.enterprisep.module_phone.service.CommitCallResultService", 268435456);
            return;
        }
    }

    public declared_synchronized void onPackageInstalled(String p8, int p9, String p10, android.os.Bundle p11)
    {
        String v5 = com.yunke.versioncontrol.install.InstallApkObserver.TAG;
        StringBuilder v6_1 = new StringBuilder("onPackageInstalled basePackageName: ");
        v6_1.append(p8);
        v6_1.append(" returnCode : ");
        v6_1.append(p9);
        v6_1.append(" msg : ");
        v6_1.append(p10);
        com.elvishew.xlog.XLog$Log.d(v5, v6_1.toString());
        if (p11 != 0) {
            StringBuilder v10_3 = new StringBuilder("onPackageInstalled extras: ");
            v10_3.append(p11.toString());
            com.elvishew.xlog.XLog$Log.d(v5, v10_3.toString());
        }
        if (!android.text.TextUtils.isEmpty(p8)) {
            StringBuilder v10_7 = com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().getDownloadInfo(p8);
            if (v10_7 != null) {
                if (p9 == 1) {
                    this.startInstalledPackage(p8);
                    v10_7.currentState = 103;
                    com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().notifyInstallResult(v10_7);
                    return;
                } else {
                    com.yunke.versioncontrol.download.DownUtil.increaseFailCount(v10_7);
                    v10_7.currentState = 104;
                    com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().notifyInstallResult(v10_7);
                    String v8_7 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccount(com.yunke.versioncontrol.utils.UIUtils.getContext());
                    try {
                        StringBuilder v10_9 = new org.json.JSONObject();
                        StringBuilder v3_2 = new StringBuilder(" onPackageInstalled returnCode:");
                        v3_2.append(p9);
                        v10_9.put("logtype", v3_2.toString());
                        v10_9.put("apiurl", "InstallApkObserver");
                        v10_9.put("method", "onPackageInstalled");
                        v10_9.put("apicode", "830001");
                        StringBuilder v2_6 = new StringBuilder(" 安装错误 returnCode:");
                        v2_6.append(p9);
                        v10_9.put("errMsg", v2_6.toString());
                        v10_9.put("timestamp", com.yunke.versioncontrol.utils.TimeUtil.getDateString(System.currentTimeMillis()));
                        com.yunke.versioncontrol.net.OkHttpHelper.postByOkhttpUtils(com.yunke.versioncontrol.utils.Constants.URL_ERROR, v8_7, v10_9.toString(), 8300, 0);
                    } catch (String v8_8) {
                        StringBuilder v10_12 = new StringBuilder("上传日志失败:");
                        v10_12.append(v8_8.getMessage());
                        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.install.InstallApkObserver.TAG, v10_12.toString());
                    }
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public void onUserActionRequired(android.content.Intent p2)
    {
        com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.install.InstallApkObserver.TAG, "version control UIInstallPkgObserver.onUserActionRequired:");
        return;
    }
}
