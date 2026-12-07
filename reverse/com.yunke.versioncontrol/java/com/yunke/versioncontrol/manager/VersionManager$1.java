package com.yunke.versioncontrol.manager;
 class VersionManager$1 implements java.lang.Runnable {
    final synthetic java.util.List val$infos;

    public VersionManager$1(java.util.List p1)
    {
        this.val$infos = p1;
        return;
    }

    public void run()
    {
        int v3 = 0;
        java.util.HashSet v5_1 = new java.util.HashSet();
        com.yunke.versioncontrol.manager.ApKInstallManager v6_6 = this.val$infos.iterator();
        while (v6_6.hasNext()) {
            String v7_7 = ((com.yunke.versioncontrol.model.DownloadInfo) v6_6.next());
            if (!android.text.TextUtils.isEmpty(v7_7.pkg)) {
                if ((!android.text.TextUtils.isEmpty(v7_7.pkg)) && (v7_7.pkg.equals("com.dianming.phoneapp"))) {
                    com.yunke.versioncontrol.manager.ApKInstallManager v8_54 = com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap;
                    if ((v8_54 != null) && ((v8_54.get(v7_7.pkg) != null) && (!((com.yunke.versioncontrol.model.InstalledApkInfo) com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap.get(v7_7.pkg)).appName.equals(v7_7.title)))) {
                        com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage(v7_7.pkg);
                    }
                }
                if (!android.text.TextUtils.isEmpty(v7_7.pkgOld)) {
                    try {
                        com.yunke.versioncontrol.manager.ApKInstallManager v8_65 = v7_7.pkgOld.split(",");
                        String v9_11 = v8_65.length;
                        int v10_1 = 0;
                    } catch (com.yunke.versioncontrol.manager.ApKInstallManager v8_66) {
                        com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.VersionManager.access$000(), v8_66.toString());
                    }
                    while (v10_1 < v9_11) {
                        String v11_1 = v8_65[v10_1];
                        if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), v11_1)) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage(v11_1);
                        }
                        v10_1++;
                    }
                }
                com.yunke.versioncontrol.manager.ApKInstallManager v8_68 = v7_7.pkg;
                v8_68.getClass();
                long v12_0 = -1;
                switch (v8_68.hashCode()) {
                    case -2022312257:
                        if (v8_68.equals("com.nirenr.talkman")) {
                            v12_0 = 0;
                        } else {
                        }
                        break;
                    case -1540702707:
                        if (v8_68.equals("com.dianming.phoneapp")) {
                            v12_0 = 1;
                        } else {
                        }
                        break;
                    case 21830063:
                        if (v8_68.equals("com.little.easy.helper")) {
                            v12_0 = 2;
                        } else {
                        }
                        break;
                    case 1000844171:
                        if (v8_68.equals("com.ky.awt")) {
                            v12_0 = 3;
                        } else {
                        }
                        break;
                    case 1388747052:
                        if (v8_68.equals("com.yk.zxy")) {
                            v12_0 = 4;
                        } else {
                        }
                        break;
                    case 1926405437:
                        if (v8_68.equals("com.little.easy.assistant")) {
                            v12_0 = 5;
                        } else {
                        }
                        break;
                    default:
                }
                switch (v12_0) {
                    case 0:
                        if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.wxz.service")) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.wxz.service");
                        }
                        if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.little.easy.helper")) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.little.easy.helper");
                        }
                        if (v7_7.versionCode < 3100) {
                        } else {
                            if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.wxz.sw")) {
                                com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.wxz.sw");
                            }
                            if (!com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.little.easy.assistant")) {
                            } else {
                                com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.little.easy.assistant");
                            }
                        }
                        break;
                    case 1:
                        if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.wxz.yxz")) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.wxz.yxz");
                        }
                        if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.ai.estate.assistant")) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.ai.estate.assistant");
                        }
                        if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.ett.ass.ky")) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.ett.ass.ky");
                        }
                        if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.voyah.helper")) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.voyah.helper");
                        }
                        if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.wxz.wgj")) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.wxz.wgj");
                        }
                        if (!com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yipai.yxz")) {
                        } else {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.yipai.yxz");
                        }
                        break;
                    case 2:
                        if (!com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.wxz.service")) {
                        } else {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.wxz.service");
                        }
                        break;
                    case 3:
                    case 4:
                        if (!com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.wxz.yxz")) {
                        } else {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.wxz.yxz");
                        }
                        break;
                    case 5:
                        if (!com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.wxz.sw")) {
                        } else {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackage("com.wxz.sw");
                        }
                        break;
                    default:
                }
                v5_1.add(v7_7.pkg);
            }
        }
        String[] v0_1 = com.yunke.versioncontrol.utils.Const.PKGS_UNINSTALL_IF_NOT_RETURNED;
        int v1_1 = v0_1.length;
        while (v3 < v1_1) {
            String v2_0 = v0_1[v3];
            if ((!v5_1.contains(v2_0)) && (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), v2_0))) {
                com.yunke.versioncontrol.manager.ApKInstallManager v6_3 = com.yunke.versioncontrol.manager.VersionManager.access$000();
                String v7_3 = new StringBuilder("server did not return this app, uninstalling: ");
                v7_3.append(v2_0);
                com.elvishew.xlog.XLog$Log.i(v6_3, v7_3.toString());
                com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().unInstallPackageSync(v2_0, 15000);
            }
            v3++;
        }
        return;
    }
}
