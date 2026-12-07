package com.yunke.versioncontrol.database;
public class DBUtil {

    public DBUtil()
    {
        return;
    }

    private static declared_synchronized android.content.ContentValues DownloadInfo2ContentValue(com.yunke.versioncontrol.model.DownloadInfo p5)
    {
        android.content.ContentValues v1_1 = new android.content.ContentValues();
        v1_1.put("pkg", p5.pkg);
        v1_1.put("version", p5.version);
        v1_1.put("versionCode", Long.valueOf(p5.versionCode));
        v1_1.put("url", p5.url);
        v1_1.put("desc", p5.desc);
        v1_1.put("\'update\'", Integer.valueOf(p5.update));
        v1_1.put("force", Integer.valueOf(p5.force));
        v1_1.put("empower", Integer.valueOf(p5.empower));
        v1_1.put("title", p5.title);
        v1_1.put("platform", Integer.valueOf(p5.platform));
        v1_1.put("md5", p5.md5);
        v1_1.put("startupClass", p5.startupClass);
        v1_1.put("otherStart", p5.otherStart);
        v1_1.put("accessbility", p5.accessbility);
        v1_1.put("grayscale", Integer.valueOf(p5.grayscale));
        v1_1.put("currentState", Integer.valueOf(p5.currentState));
        v1_1.put("downloadPosition", Long.valueOf(p5.downloadPosition));
        v1_1.put("currentPostion", Long.valueOf(p5.currentPostion));
        v1_1.put("progress", Float.valueOf(p5.progress));
        v1_1.put("size", Long.valueOf(p5.size));
        v1_1.put("totalSize", Long.valueOf(p5.totalSize));
        v1_1.put("path", p5.path);
        v1_1.put("name", p5.name);
        v1_1.put("isDownloadContinue", Integer.valueOf(p5.isDownloadContinue));
        return v1_1;
    }

    public static declared_synchronized int delete(String p3, android.net.Uri p4)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            return com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().delete(p4, "pkg = ?", new String[] {p3}));
        } else {
            return -1;
        }
    }

    public static declared_synchronized void insert(android.content.ContentValues p2, android.net.Uri p3)
    {
        if (p2 != null) {
            try {
                com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().insert(p3, p2);
            } catch (Throwable v2_1) {
                throw v2_1;
            }
        }
        return;
    }

    public static declared_synchronized void insert(com.yunke.versioncontrol.model.DownloadInfo p2, android.net.Uri p3)
    {
        if (p2 != null) {
            try {
                com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().insert(p3, com.yunke.versioncontrol.database.DBUtil.DownloadInfo2ContentValue(p2));
            } catch (Throwable v2_2) {
                throw v2_2;
            }
        }
        return;
    }

    public static declared_synchronized void insertOrReplaceDownloadInfo(com.yunke.versioncontrol.model.DownloadInfo p3)
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getSingleDbThreadPool().execute(new com.yunke.versioncontrol.database.DBUtil$1(p3));
        return;
    }

    public static declared_synchronized int insertOrReplaceValue(android.content.ContentValues p8, android.net.Uri p9, String p10)
    {
        if (p8 == 0) {
            return 0;
        } else {
            android.database.Cursor v9_1 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().query(p9, 0, "pkg = ?", new String[] {p10}), 0);
            if (v9_1 != null) {
                if (v9_1.getCount() != 0) {
                    com.yunke.versioncontrol.database.DBUtil.update(p8, p9, p10);
                    v9_1.close();
                    return 2;
                } else {
                }
            }
            com.yunke.versioncontrol.database.DBUtil.insert(p8, p9);
            if (v9_1 != null) {
                v9_1.close();
            }
            return 1;
        }
    }

    public static int query(com.yunke.versioncontrol.model.DownloadInfo p9, android.net.Uri p10)
    {
        try {
            android.database.Cursor v1 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().query(p10, 0, "pkg = ?", new String[] {p9.pkg}), 0);
        } catch (Exception) {
            if (v1 != null) {
                v1.close();
            }
            return 0;
        } catch (Throwable v0_1) {
            int v9_2 = v0_1;
            if (v1 != null) {
                v1.close();
            }
            throw v9_2;
        }
        if (v1 != null) {
            int v9_1 = v1.getCount();
            v1.close();
            return v9_1;
        } else {
            if (v1 != null) {
                v1.close();
            }
            return 0;
        }
    }

    public static declared_synchronized java.util.Map query(android.net.Uri p10)
    {
        try {
            java.util.HashMap v2_1 = new java.util.HashMap();
            String v3_0 = 0;
            try {
                String v10_1 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().query(p10, 0, 0, 0, 0);
            } catch (boolean v0_0) {
                int v4_35 = new StringBuilder();
                v4_35.append("query err:");
                v4_35.append(v0_0);
                com.elvishew.xlog.XLog$Log.d("somewrong", v4_35.toString());
                if (v3_0 == null) {
                    return v2_1;
                } else {
                    v3_0.close();
                    return v2_1;
                }
                if (v10_1 != null) {
                    v10_1.close();
                }
                return 0;
            } catch (boolean v0_2) {
                if (v3_0 != null) {
                    v3_0.close();
                }
                throw v0_2;
            }
            if (v10_1 != null) {
                if (v10_1.getCount() != 0) {
                    if (!v10_1.moveToFirst()) {
                        v10_1.close();
                        return 0;
                    }
                    do {
                        boolean v0_8 = new com.yunke.versioncontrol.model.DownloadInfo();
                        String v3_3 = v10_1.getString(v10_1.getColumnIndex("pkg"));
                        v0_8.pkg = v3_3;
                        v0_8.version = v10_1.getString(v10_1.getColumnIndex("version"));
                        v0_8.versionCode = v10_1.getLong(v10_1.getColumnIndex("versionCode"));
                        v0_8.url = v10_1.getString(v10_1.getColumnIndex("url"));
                        v0_8.desc = v10_1.getString(v10_1.getColumnIndex("desc"));
                        v0_8.update = v10_1.getInt(v10_1.getColumnIndex("update"));
                        v0_8.force = v10_1.getInt(v10_1.getColumnIndex("force"));
                        v0_8.empower = v10_1.getInt(v10_1.getColumnIndex("empower"));
                        v0_8.title = v10_1.getString(v10_1.getColumnIndex("title"));
                        v0_8.platform = v10_1.getInt(v10_1.getColumnIndex("platform"));
                        v0_8.md5 = v10_1.getString(v10_1.getColumnIndex("md5"));
                        v0_8.startupClass = v10_1.getString(v10_1.getColumnIndex("startupClass"));
                        v0_8.otherStart = v10_1.getString(v10_1.getColumnIndex("otherStart"));
                        v0_8.accessbility = v10_1.getString(v10_1.getColumnIndex("accessbility"));
                        v0_8.grayscale = v10_1.getInt(v10_1.getColumnIndex("grayscale"));
                        v0_8.currentState = v10_1.getInt(v10_1.getColumnIndex("currentState"));
                        v0_8.downloadPosition = v10_1.getLong(v10_1.getColumnIndex("downloadPosition"));
                        v0_8.currentPostion = v10_1.getLong(v10_1.getColumnIndex("currentPostion"));
                        v0_8.progress = v10_1.getFloat(v10_1.getColumnIndex("progress"));
                        v0_8.size = v10_1.getLong(v10_1.getColumnIndex("size"));
                        v0_8.totalSize = v10_1.getLong(v10_1.getColumnIndex("totalSize"));
                        v0_8.path = v10_1.getString(v10_1.getColumnIndex("path"));
                        v0_8.name = v10_1.getString(v10_1.getColumnIndex("name"));
                        v0_8.isDownloadContinue = v10_1.getInt(v10_1.getColumnIndex("isDownloadContinue"));
                        v2_1.put(v3_3, v0_8);
                    } while(v10_1.moveToNext());
                    v10_1.close();
                    return v2_1;
                } else {
                }
            }
        } catch (boolean v0_5) {
            throw v0_5;
        }
    }

    public static declared_synchronized java.util.Set queryDownLimitPkgsByType(android.net.Uri p10, int p11)
    {
        try {
            java.util.HashSet v2_1 = new java.util.HashSet();
        } catch (boolean v0_9) {
            throw v0_9;
        }
        android.database.Cursor v3 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().query(p10, 0, 0, 0, 0);
        if (v3 != null) {
            if (v3.getCount() != 0) {
                if (v3.moveToFirst()) {
                    int v10_4 = v3.getColumnIndex("apkType");
                    do {
                        int v4_1;
                        boolean v0_2 = v3.getString(v3.getColumnIndex("pkg"));
                        if ((v10_4 < 0) || (v3.isNull(v10_4))) {
                            v4_1 = 0;
                        } else {
                            v4_1 = v3.getInt(v10_4);
                        }
                        if ((!android.text.TextUtils.isEmpty(v0_2)) && (v4_1 == p11)) {
                            v2_1.add(v0_2);
                        }
                    } while(v3.moveToNext());
                    v3.close();
                    return v2_1;
                } else {
                    v3.close();
                    return v2_1;
                }
            } else {
            }
        }
        if (v3 != null) {
            v3.close();
        }
        return v2_1;
    }

    public static declared_synchronized com.yunke.versioncontrol.model.AppInfoForDownLimit queryThirdApp(android.net.Uri p10, String p11)
    {
        boolean v0_2 = new com.yunke.versioncontrol.model.AppInfoForDownLimit();
        long v2_0 = 0;
        try {
            com.yunke.versioncontrol.model.AppInfoForDownLimit v6_0 = 0;
            android.database.Cursor v10_1 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().query(p10, 0, "pkg = ?", new String[] {p11}), 0);
        } catch (boolean v0_1) {
            int v11_1 = v0_1;
            if (v2_0 != 0) {
                v2_0.close();
            }
            throw v11_1;
        }
        if (v10_1 != null) {
            if (v10_1.getCount() != 0) {
                if (v10_1.moveToFirst()) {
                    int v11_6 = v10_1.getString(v10_1.getColumnIndex("pkg"));
                    long v2_3 = v10_1.getLong(v10_1.getColumnIndex("versionCode"));
                    String v4_2 = v10_1.getString(v10_1.getColumnIndex("downUrl"));
                    int v5_3 = v10_1.getInt(v10_1.getColumnIndex("failDownCount"));
                    v6_0 = new com.yunke.versioncontrol.model.AppInfoForDownLimit();
                    int v11_9;
                    v6_0.setPkg(v11_6);
                    v6_0.versionCode = v2_3;
                    v6_0.downUrl = v4_2;
                    v6_0.failDownCount = v5_3;
                    int v11_8 = v10_1.getColumnIndex("apkType");
                    if ((v11_8 < 0) || (v10_1.isNull(v11_8))) {
                        v11_9 = 0;
                    } else {
                        v11_9 = v10_1.getInt(v11_8);
                    }
                    v6_0.apkType = v11_9;
                    v10_1.close();
                    return v6_0;
                } else {
                    v10_1.close();
                    return 0;
                }
            } else {
            }
        }
        if (v10_1 != null) {
            v10_1.close();
        }
        return 0;
    }

    public static declared_synchronized void update(android.content.ContentValues p3, android.net.Uri p4, String p5)
    {
        if (p3 != null) {
            try {
                com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().update(p4, p3, "pkg = ?", new String[] {p5}));
            } catch (Throwable v3_1) {
                throw v3_1;
            }
        }
        return;
    }

    public static declared_synchronized void update(com.yunke.versioncontrol.model.DownloadInfo p4, android.net.Uri p5)
    {
        if (p4 != null) {
            try {
                com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().update(p5, com.yunke.versioncontrol.database.DBUtil.DownloadInfo2ContentValue(p4), " pkg = ? ", new String[] {p4.pkg}));
            } catch (Throwable v4_2) {
                throw v4_2;
            }
        }
        return;
    }
}
