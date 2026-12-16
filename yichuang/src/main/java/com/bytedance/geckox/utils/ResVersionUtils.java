package com.bytedance.geckox.utils;

import android.text.TextUtils;
import com.bytedance.geckox.lock.SelectChannelVersionLock;
import com.bytedance.geckox.lock.UsingLock;
import com.bytedance.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ResVersionUtils {
    private static final String TAG = "gecko-debug-tag";

    private synchronized File getLatestChannelVersionSync(File file, String str, String str2) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", "getLatestChannelVersionSync(rootDir:" + file + ",accessKey:" + str + ",channel:" + str2 + ")");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && file != null) {
            if (file.exists() && file.isDirectory()) {
                SelectChannelVersionLock lock = SelectChannelVersionLock.lock(file + File.separator + str2 + File.separator + SelectChannelVersionLock.LOCK_FILE_NAME);
                try {
                    Long latestChannelVersion = getLatestChannelVersion(new File(str, str2));
                    if (latestChannelVersion == null) {
                        return null;
                    }
                    File file2 = new File(file, str + File.separator + str2 + File.separator + latestChannelVersion + File.separator + UsingLock.LOCK_FILE_NAME);
                    File parentFile = file2.getParentFile();
                    UsingLock.lockIfNeeded(file2.getAbsolutePath());
                    return parentFile;
                } finally {
                    lock.unLock();
                }
            }
            return null;
        }
        return null;
    }

    public static Long getLatestChannelVersion(File file) {
        Long l = null;
        if (file == null) {
            return null;
        }
        File[] listFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.geckox.utils.ResVersionUtils.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isDirectory();
            }
        });
        if (listFiles != null && listFiles.length != 0) {
            long j = 0;
            for (File file2 : listFiles) {
                String name = file2.getName();
                long lastModified = file2.lastModified();
                try {
                    long longValue = Long.valueOf(name).longValue();
                    if (l == null || lastModified > j) {
                        l = Long.valueOf(longValue);
                        j = lastModified;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return l;
    }

    public static List<Long> getAllVersion(File file) {
        ArrayList arrayList = null;
        if (file == null) {
            return null;
        }
        File[] listFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.geckox.utils.ResVersionUtils.2
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isDirectory();
            }
        });
        if (listFiles != null && listFiles.length != 0) {
            arrayList = new ArrayList();
            for (File file2 : listFiles) {
                try {
                    arrayList.add(Long.valueOf(Long.valueOf(file2.getName()).longValue()));
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
    }
}
