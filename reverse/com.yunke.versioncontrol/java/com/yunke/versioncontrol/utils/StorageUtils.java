package com.yunke.versioncontrol.utils;
public class StorageUtils {
    private static final String TAG = "StorageUtils";

    public StorageUtils()
    {
        return;
    }

    public static java.util.ArrayList detectSpace(android.content.Context p11)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1_0 = com.yunke.versioncontrol.utils.StorageUtils.getRootDirectory(p11);
        try {
            if ((v1_0 != null) && (v1_0.size() > 0)) {
                int v2_3 = v1_0.size();
                int v4 = 0;
                while (v4 < v2_3) {
                    String v5_0 = v1_0.get(v4);
                    v4++;
                    String v5_1 = ((String) v5_0);
                    com.yunke.versioncontrol.model.MediaFileModel v7_1 = new StringBuilder();
                    v7_1.append(" detectSpace dir: ");
                    v7_1.append(v5_1);
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.StorageUtils.TAG, v7_1.toString());
                    if (!android.text.TextUtils.isEmpty(v5_1)) {
                        long[] v6_3 = com.yunke.versioncontrol.utils.StorageUtils.getFolderSize(p11, android.os.Environment.getExternalStoragePublicDirectory(v5_1));
                        if (v6_3[0] > 0) {
                            com.yunke.versioncontrol.model.MediaFileModel v7_6 = new com.yunke.versioncontrol.model.MediaFileModel();
                            v7_6.size = v6_3[0];
                            v7_6.fileNumber = v6_3[1];
                            v7_6.fileName = v5_1;
                            v7_6.path = v5_1;
                            v0_1.add(v7_6);
                        } else {
                        }
                    } else {
                    }
                }
            }
        } catch (String v11_1) {
            int v2_1 = new StringBuilder(" detectSpace exception: ");
            v2_1.append(v11_1.getMessage());
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.StorageUtils.TAG, v2_1.toString());
        }
        v0_1.sort(0);
        return v0_1;
    }

    public static long[] getFolderSize(android.content.Context p8, java.io.File p9)
    {
        Throwable v0_1 = new long[2];
        int v9_7 = com.yunke.versioncontrol.utils.StorageUtils.readlink(p9).getAbsolutePath();
        try {
            long v2_1 = p8.getContentResolver();
            android.net.Uri v3 = android.provider.MediaStore$Files.getContentUri("external");
            Throwable v8_3 = new StringBuilder();
            v8_3.append(v9_7);
            v8_3.append("/%/%");
            android.database.Cursor v1 = v2_1.query(v3, new String[] {"_size"}), "_data LIKE ?", new String[] {v8_3.toString()}), 0);
            long v2_0 = 0;
        } catch (Throwable v0_2) {
            Throwable v8_6 = v0_2;
            if (v1 != null) {
                v1.close();
            }
            throw v8_6;
        }
        if ((v1 != null) && (v1.moveToFirst())) {
            do {
                v2_0 += v1.getLong(0);
            } while(v1.moveToNext());
            v0_1[1] = ((long) v1.getCount());
        }
        if (v1 != null) {
            v1.close();
        }
        v0_1[0] = v2_0;
        return v0_1;
    }

    private static int getRootDirID(android.content.Context p0)
    {
        return 0;
    }

    private static java.util.ArrayList getRootDirectory(android.content.Context p10)
    {
        Throwable v0_0 = com.yunke.versioncontrol.utils.StorageUtils.getRootDirID(p10);
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        try {
            android.database.Cursor v2_0 = p10.getContentResolver().query(android.provider.MediaStore$Files.getContentUri("external"), new String[] {"_display_name", "parent"}), "parent = ? ", new String[] {String.valueOf(v0_0)}), 0);
        } catch (Throwable v0_1) {
            boolean v10_4 = v0_1;
            if (v2_0 != null) {
                v2_0.close();
            }
            throw v10_4;
        }
        if ((v2_0 != null) && (v2_0.moveToFirst())) {
            do {
                v1_1.add(v2_0.getString(0));
            } while(v2_0.moveToNext());
        }
        if (v2_0 != null) {
            v2_0.close();
        }
        return v1_1;
    }

    public static java.io.File readlink(java.io.File p2)
    {
        try {
            java.io.File v0 = p2.getCanonicalFile();
            java.io.File v2_1 = v0.getAbsolutePath().equals(p2.getAbsolutePath());
        } catch (java.io.IOException) {
            return v2_1;
        }
        if (v2_1 == null) {
            v2_1 = com.yunke.versioncontrol.utils.StorageUtils.readlink(v0);
            return v2_1;
        } else {
            return v0;
        }
    }
}
