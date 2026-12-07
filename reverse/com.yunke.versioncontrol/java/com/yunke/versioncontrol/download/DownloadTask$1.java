package com.yunke.versioncontrol.download;
 class DownloadTask$1 implements okhttp3.Callback {
    final synthetic com.yunke.versioncontrol.download.DownloadTask this$0;

    public DownloadTask$1(com.yunke.versioncontrol.download.DownloadTask p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onFailure(okhttp3.Call p4, java.io.IOException p5)
    {
        com.yunke.versioncontrol.model.DownloadInfo v5_1 = p5.toString();
        String v0 = com.yunke.versioncontrol.download.DownloadTask.access$000();
        StringBuilder v1_1 = new StringBuilder("DownloadTask onFailure ");
        v1_1.append(v5_1);
        com.elvishew.xlog.XLog$Log.e(v0, v1_1.toString());
        if ((p4 == null) || (!p4.isCanceled())) {
            com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().cancelTask(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
            if (!com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().scheduleRetry(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0))) {
                com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).currentState = 4;
                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().notifyDownloadStateChanged(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
            }
            return;
        } else {
            com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().pause(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
            return;
        }
    }

    public void onResponse(okhttp3.Call p13, okhttp3.Response p14)
    {
        StringBuilder v1_5 = 0;
        if ((!p14.isSuccessful()) || (p14.code() != 200)) {
            boolean v13_1 = p14.code();
            H1.d v0_2 = com.yunke.versioncontrol.download.DownloadTask.access$000();
            String v2_5 = new StringBuilder("DownloadTask HEAD code:");
            v2_5.append(v13_1);
            com.elvishew.xlog.XLog$Log.e(v0_2, v2_5.toString());
            p14.close();
            com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().cancelTask(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
            if (v13_1 != 404) {
                v1_5 = com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().scheduleRetry(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
            }
            if (v1_5 == null) {
                com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).currentState = 4;
                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().notifyDownloadStateChanged(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
            }
        } else {
            String v14_57 = p14.headers();
            H1.d v0_47 = v14_57.get("Content-Length");
            String v2_14 = v14_57.get("Content-MD5");
            java.io.File v4_1 = 0;
            if (android.text.TextUtils.isEmpty(v2_14)) {
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.download.DownloadTask.access$000(), "setDownloadFile md5 null !!!");
                com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).md5 = 0;
            } else {
                com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).md5 = com.yunke.versioncontrol.utils.Base64Decoder.byteArrayToHexString(android.util.Base64.decode(v2_14, 0));
                boolean v3_8 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                com.yunke.versioncontrol.manager.ApKInstallManager v5_4 = new StringBuilder("setDownloadFile md5:");
                v5_4.append(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).md5);
                v5_4.append(",contentMD5:");
                v5_4.append(v2_14);
                com.elvishew.xlog.XLog$Log.d(v3_8, v5_4.toString());
            }
            com.yunke.versioncontrol.manager.ApKInstallManager v5_0 = 0;
            if (android.text.TextUtils.isEmpty(v0_47)) {
                com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).totalSize = 0;
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.download.DownloadTask.access$000(), "setDownloadFile size null !!!");
            } else {
                try {
                    String v2_0 = Long.parseLong(v0_47);
                    H1.d v0_1 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                    long v7_1 = new StringBuilder("setDownloadFile size:");
                    v7_1.append(v2_0);
                    com.elvishew.xlog.XLog$Log.d(v0_1, v7_1.toString());
                    com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).totalSize = v2_0;
                } catch (boolean v13_6) {
                    H1.d v0_3 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                    String v2_2 = new StringBuilder("parseLong caught > ");
                    v2_2.append(v13_6.toString());
                    com.elvishew.xlog.XLog$Log.e(v0_3, v2_2.toString(), v13_6);
                    com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().cancelTask(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
                }
            }
            boolean v13_16;
            com.yunke.versioncontrol.database.DBUtil.insertOrReplaceDownloadInfo(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
            if ((com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).path == null) || (com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).name == null)) {
                v13_16 = 0;
            } else {
                java.io.File v4_0 = com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).path.concat(java.io.File.separator).concat(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).name);
                v4_1 = new java.io.File(v4_0);
                v13_16 = v4_0;
            }
            if ((v4_1 != null) && (v4_1.exists())) {
                if ((com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).totalSize <= 0) || (v4_1.length() != com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).totalSize)) {
                    if ((com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).totalSize > 0) && (v4_1.length() > com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).totalSize)) {
                        com.yunke.versioncontrol.download.DownUtil.increaseFailCount(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0), 1);
                        boolean v13_53 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                        String v14_22 = new StringBuilder("file delete because file.length() > :");
                        v14_22.append(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).totalSize);
                        com.elvishew.xlog.XLog$Log.d(v13_53, v14_22.toString());
                        return;
                    }
                } else {
                    if (!android.text.TextUtils.isEmpty(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).md5)) {
                        String v14_28 = com.yunke.versioncontrol.utils.FileUtils.getApkMD5(v4_1);
                        if (!android.text.TextUtils.isEmpty(v14_28)) {
                            if (!com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).md5.equals(v14_28.toUpperCase())) {
                                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.download.DownloadTask.access$000(), "getApkMD5 is not equal with md5");
                                com.yunke.versioncontrol.download.DownUtil.increaseFailCount(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
                                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0), 1);
                                String v14_49 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                                StringBuilder v1_17 = new StringBuilder("check apk format fail:");
                                v1_17.append(v13_16);
                                com.elvishew.xlog.XLog$Log.d(v14_49, v1_17.toString());
                                return;
                            }
                        } else {
                            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.download.DownloadTask.access$000(), "getApkMD5 is null");
                            com.yunke.versioncontrol.download.DownUtil.increaseFailCount(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
                            com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0), 0);
                            String v14_55 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                            StringBuilder v1_19 = new StringBuilder("check apk format fail:");
                            v1_19.append(v13_16);
                            com.elvishew.xlog.XLog$Log.d(v14_55, v1_19.toString());
                            return;
                        }
                    }
                    if (com.yunke.versioncontrol.utils.FileUtils.parseUninstallApkInfo(com.yunke.versioncontrol.utils.UIUtils.getContext(), v13_16)) {
                        com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).currentState = 5;
                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().notifyDownloadStateChanged(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().cancelTask(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
                        com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().checkMD5Apk(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
                        return;
                    } else {
                        com.yunke.versioncontrol.download.DownUtil.increaseFailCount(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0));
                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0), 1);
                        String v14_44 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                        StringBuilder v1_12 = new StringBuilder("check apk format fail:");
                        v1_12.append(v13_16);
                        com.elvishew.xlog.XLog$Log.d(v14_44, v1_12.toString());
                        return;
                    }
                }
            }
            boolean v13_36;
            boolean v13_30 = v14_57.get("Accept-Ranges");
            if ((android.text.TextUtils.isEmpty(v13_30)) || (!v13_30.equals("bytes"))) {
                if ((v4_1 != null) && (v4_1.exists())) {
                    v4_1.delete();
                }
                boolean v13_33 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                String v14_5 = new StringBuilder("Accept-Ranges: ");
                v14_5.append(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).url);
                v14_5.append(": doesn\'t support range download and need delete!!!");
                com.elvishew.xlog.XLog$Log.d(v13_33, v14_5.toString());
                v13_36 = 0;
            } else {
                boolean v13_34 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                String v14_8 = new StringBuilder("Accept-Ranges: ");
                v14_8.append(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).url);
                v14_8.append(": support range download!!!");
                com.elvishew.xlog.XLog$Log.d(v13_34, v14_8.toString());
                if ((v4_1 == null) || (!v4_1.exists())) {
                } else {
                    v13_36 = v4_1.length();
                }
            }
            if ((v13_36 <= 0) || (!com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().recordAndCheckStall(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).pkg, v13_36))) {
                v5_0 = v13_36;
            } else {
                H1.d v0_34 = com.yunke.versioncontrol.download.DownloadTask.access$000();
                StringBuilder v1_4 = new StringBuilder("position ");
                v1_4.append(v13_36);
                v1_4.append(" stalled repeatedly, delete and restart from 0, pkg:");
                v1_4.append(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).pkg);
                com.elvishew.xlog.XLog$Log.w(v0_34, v1_4.toString());
                if ((v4_1 != null) && (v4_1.exists())) {
                    v4_1.delete();
                }
            }
            com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).downloadPosition = v5_0;
            boolean v13_45 = com.yunke.versioncontrol.download.DownloadTask.access$000();
            String v14_12 = new StringBuilder("download from position:");
            v14_12.append(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).downloadPosition);
            com.elvishew.xlog.XLog$Log.d(v13_45, v14_12.toString());
            com.yunke.versioncontrol.net.OkHttpHelper.downloadFile(com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).url, v5_0, com.yunke.versioncontrol.download.DownloadTask.access$100(this.this$0).name, com.yunke.versioncontrol.download.DownloadTask.access$200(this.this$0));
        }
        return;
    }
}
