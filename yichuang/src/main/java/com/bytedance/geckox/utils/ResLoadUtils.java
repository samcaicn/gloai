package com.bytedance.geckox.utils;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.policy.meta.MetaDataManager;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ResLoadUtils {
    public static boolean checkExist(File file, String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || file == null || !file.exists() || !file.isDirectory() || getLatestChannelVersion(file, str, str2) == null) ? false : true;
    }

    public static boolean checkChannelFileExist(File file, String str, String str2, String str3) {
        return searchChannelFile(file, str, str2, str3) != null;
    }

    public static String searchChannelFile(File file, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || file == null || !file.exists() || !file.isDirectory() || TextUtils.isEmpty(str3)) {
            return null;
        }
        File file2 = new File(file, str + File.separator + str2);
        if (file2.exists() && file2.listFiles().length > 0) {
            for (File file3 : file2.listFiles()) {
                if (file3.getName().endsWith(str3)) {
                    return file3.getName();
                }
            }
        }
        return null;
    }

    public static String getChannelPath(File file, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && file != null && file.exists() && file.isDirectory()) {
            String tripChannel = tripChannel(str2);
            try {
                File file2 = new File(file, File.separator + str);
                if (!file2.exists()) {
                    return null;
                }
                String absolutePath = file2.getAbsolutePath();
                File file3 = new File(absolutePath, tripChannel);
                if (!file3.exists()) {
                    return null;
                }
                Long latestChannelVersion = ResVersionUtils.getLatestChannelVersion(file3);
                if (latestChannelVersion == null) {
                    MetaDataManager.INSTANCE.resourceAccessUpdateMetaData(str, tripChannel, "null", Room.USER_FROM_PROFILE, "false", System.currentTimeMillis());
                    return null;
                }
                String str3 = absolutePath + File.separator + tripChannel + File.separator + latestChannelVersion + File.separator + "res";
                MetaDataManager.INSTANCE.resourceAccessUpdateMetaData(str, tripChannel, String.valueOf(latestChannelVersion), Room.USER_FROM_PROFILE, "true", System.currentTimeMillis());
                return str3;
            } catch (Throwable th) {
                GeckoLogger.w(GeckoClient.TAG, "getChannelPath:error:", th);
            }
        }
        return null;
    }

    public static String getChannelPath(File file, String str, String str2, long j) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && file != null && j != 0 && file.exists() && file.isDirectory()) {
            String tripChannel = tripChannel(str2);
            try {
                File file2 = new File(file, File.separator + str);
                if (!file2.exists()) {
                    return null;
                }
                String absolutePath = file2.getAbsolutePath();
                if (!new File(absolutePath, tripChannel).exists()) {
                    return null;
                }
                return absolutePath + File.separator + tripChannel + File.separator + j + File.separator + "res";
            } catch (Throwable th) {
                GeckoLogger.w(GeckoClient.TAG, "getChannelPath:error:", th);
            }
        }
        return null;
    }

    public static boolean deleteChannel(File file, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && file != null && file.exists() && file.isDirectory()) {
            String tripChannel = tripChannel(str2);
            try {
                File file2 = new File(file, File.separator + str);
                if (!file2.exists()) {
                    return false;
                }
                File file3 = new File(file2.getAbsolutePath(), tripChannel);
                if (file3.exists()) {
                    return FileUtils.delete(file3);
                }
                return false;
            } catch (Throwable th) {
                GeckoLogger.w(GeckoClient.TAG, "deleteChannel:error:", th);
            }
        }
        return false;
    }

    private static String tripChannel(String str) {
        if (str.indexOf("/") == 0) {
            str = str.substring(1);
        }
        return str.lastIndexOf("/") == str.length() - 1 ? str.substring(0, str.lastIndexOf("/")) : str;
    }

    public static List<Pair<String, Long>> getAllLocalChannels(File file, String str) {
        Long latestChannelVersion;
        if (file == null || TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = new File(file, str);
        String[] list = file2.list();
        ArrayList arrayList = new ArrayList();
        if (list != null && list.length > 0) {
            for (String str2 : list) {
                File file3 = new File(file2, str2);
                if (file3.isDirectory() && (latestChannelVersion = ResVersionUtils.getLatestChannelVersion(file3)) != null) {
                    arrayList.add(new Pair(str2, latestChannelVersion));
                }
            }
        }
        return arrayList;
    }

    public static Long getLatestChannelVersion(File file, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && file != null && file.exists() && file.isDirectory()) {
            try {
                File file2 = new File(file, File.separator + str);
                if (!file2.exists()) {
                    return null;
                }
                File file3 = new File(file2.getAbsolutePath(), str2);
                if (file3.exists()) {
                    return ResVersionUtils.getLatestChannelVersion(file3);
                }
                return null;
            } catch (Throwable th) {
                GeckoLogger.w(GeckoClient.TAG, "getLatestChannelVersion:error:", th);
            }
        }
        return null;
    }
}
