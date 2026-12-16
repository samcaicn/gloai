package com.bytedance.geckox.clean;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.lock.ChannelUpdateLock;
import com.bytedance.geckox.lock.SelectChannelVersionLock;
import com.bytedance.geckox.lock.UsingLock;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.Response;
import com.bytedance.geckox.utils.ChannelState;
import com.bytedance.geckox.utils.ExceptionUtils;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.geckox.utils.IOSerialExecutor;
import com.bytedance.geckox.utils.PiecemealSerialExecutor;
import com.bytedance.geckox.utils.SPManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ChannelCleanHelper {
    public static void clean(final String str, final Long l, final boolean z) {
        PiecemealSerialExecutor.getInstance().execute(new Runnable() { // from class: com.bytedance.geckox.clean.ChannelCleanHelper.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Long l2 = l;
                    ChannelCleanHelper.delete(str, l2 != null ? l2.longValue() : 0L, z);
                } catch (Throwable th) {
                    ExceptionUtils.throwIfDebug(new RuntimeException("delete old channel version failed，path：" + str, th));
                }
            }
        });
    }

    public static int cleanSync(String str, Long l, boolean z) {
        long j = 0;
        if (l != null) {
            try {
                j = l.longValue();
            } catch (Throwable th) {
                ExceptionUtils.throwIfDebug(new RuntimeException("delete old channel version failed，path：" + str, th));
                return 0;
            }
        }
        return delete(str, j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int delete(String str, long j, boolean z) throws Throwable {
        int i = 0;
        if (z) {
            ChannelUpdateLock tryLock = ChannelUpdateLock.tryLock(str + File.separator + ChannelUpdateLock.LOCK_FILE_NAME);
            if (tryLock == null) {
                return 0;
            }
            try {
                SelectChannelVersionLock lock = SelectChannelVersionLock.lock(str + File.separator + SelectChannelVersionLock.LOCK_FILE_NAME);
                try {
                    ArrayList arrayList = new ArrayList();
                    List<File> oldVersionDirs = getOldVersionDirs(str, j, arrayList);
                    if (oldVersionDirs != null && !oldVersionDirs.isEmpty()) {
                        GeckoLogger.d(GeckoClient.TAG, "delete after update", str, Long.valueOf(j), oldVersionDirs);
                        arrayList.size();
                        Iterator<File> it = oldVersionDirs.iterator();
                        while (it.hasNext()) {
                            UsingLock.cleanIfNeeded(((File) ZeusTransformUtils.preCheckCast(it.next(), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAbsolutePath() + File.separator + UsingLock.LOCK_FILE_NAME);
                        }
                        tryLock.unLock();
                        return 0;
                    }
                    arrayList.size();
                    tryLock.unLock();
                    return 0;
                } finally {
                    lock.unLock();
                }
            } catch (Throwable unused) {
                tryLock.unLock();
                return 0;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        List<File> oldVersionDirs2 = getOldVersionDirs(str, j, arrayList2);
        if (oldVersionDirs2 == null || oldVersionDirs2.isEmpty()) {
            return arrayList2.size();
        }
        GeckoLogger.d(GeckoClient.TAG, "delete after update", str, Long.valueOf(j), oldVersionDirs2);
        Iterator<File> it2 = oldVersionDirs2.iterator();
        while (it2.hasNext()) {
            if (UsingLock.cleanIfNeeded(((File) ZeusTransformUtils.preCheckCast(it2.next(), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAbsolutePath() + File.separator + UsingLock.LOCK_FILE_NAME)) {
                i++;
            }
        }
        return i;
    }

    public static boolean cleanAllVersion(String str) {
        try {
            deleteAllVersion(str);
            return true;
        } catch (Throwable th) {
            ExceptionUtils.throwIfDebug(new RuntimeException("delete old channel version failed，path：" + str, th));
            return false;
        }
    }

    private static void deleteAllVersion(String str) throws Throwable {
        ChannelUpdateLock tryLock = ChannelUpdateLock.tryLock(str + File.separator + ChannelUpdateLock.LOCK_FILE_NAME);
        if (tryLock == null) {
            return;
        }
        try {
            SelectChannelVersionLock lock = SelectChannelVersionLock.lock(str + File.separator + SelectChannelVersionLock.LOCK_FILE_NAME);
            try {
                FileUtils.delete(new File(str));
            } finally {
                lock.unLock();
            }
        } finally {
            tryLock.unLock();
        }
    }

    private static File[] getAllVersionDirs(String str) {
        File[] listFiles = new File(str).listFiles(new FileFilter() { // from class: com.bytedance.geckox.clean.ChannelCleanHelper.2
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (listFiles == null || listFiles.length == 0) {
            return null;
        }
        return listFiles;
    }

    private static List<File> getOldVersionDirs(String str, long j, List<File> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File[] listFiles = new File(str).listFiles(new FileFilter() { // from class: com.bytedance.geckox.clean.ChannelCleanHelper.3
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (listFiles == null || listFiles.length == 0 || listFiles.length == 1) {
            return null;
        }
        return getOldVersion(listFiles, j, list2);
    }

    private static List<File> getOldVersion(File[] fileArr, long j, List<File> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        File file = null;
        long j2 = j;
        long j3 = 0;
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (name.endsWith(ChannelState.UPDATING)) {
                arrayList.add(file2);
            } else if (name.endsWith(ChannelState.PENDING_DELETE)) {
                asyncDelete(file2);
                list2.add(file2);
            } else {
                try {
                    long parseLong = Long.parseLong(name);
                    if (j2 == 0) {
                        long lastModified = file2.lastModified();
                        if (j2 != 0) {
                            if (lastModified < j3) {
                                arrayList2.add(file2);
                            } else {
                                arrayList2.add(file);
                            }
                        }
                        file = file2;
                        j2 = parseLong;
                        j3 = lastModified;
                    } else if (parseLong != j) {
                        try {
                            arrayList2.add(file2);
                        } catch (Exception unused) {
                            asyncDelete(file2);
                            list2.add(file2);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file3 = (File) ZeusTransformUtils.preCheckCast(it.next(), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String name2 = file3.getName();
            int indexOf = name2.indexOf(ChannelState.UPDATING);
            if (indexOf == -1) {
                asyncDelete(file3);
                list2.add(file3);
            } else {
                long j4 = -1;
                try {
                    j4 = Long.parseLong(name2.substring(0, indexOf));
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                if (j4 <= j2) {
                    asyncDelete(file3);
                    list2.add(file3);
                }
            }
        }
        return arrayList2;
    }

    public static void asyncDelete(final File file) {
        IOSerialExecutor.getInstance().execute(new Runnable() { // from class: com.bytedance.geckox.clean.ChannelCleanHelper.4
            @Override // java.lang.Runnable
            public void run() {
                FileUtils.delete(file);
            }
        });
    }

    public static void deleteChannelAfterSwitchEnv(Context context, Response response) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (GeckoGlobalManager.inst().getGlobalConfig().getEnv() != GeckoGlobalConfig.ENVType.PROD) {
            String xTTEnvFromResponse = getXTTEnvFromResponse(response);
            String string = SPManager.inst().getString(context2, "gecko_x_tt_env", null);
            if ((string == null && xTTEnvFromResponse != null) || (string != null && !string.equals(xTTEnvFromResponse))) {
                GeckoLogger.d(GeckoClient.TAG, "gecko combine response header[X-Gecko-Tt-Env] has been changed,delete all local resources");
                Iterator<String> it = GeckoGlobalManager.inst().getAccessKeyDirs().values().iterator();
                while (it.hasNext()) {
                    FileUtils.delete(new File((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
            SPManager.inst().putString(context2, "gecko_x_tt_env", xTTEnvFromResponse);
        }
    }

    private static String getXTTEnvFromResponse(Response response) {
        if (response == null) {
            return null;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(response.headers.get("X-Gecko-Tt-Env"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return !TextUtils.isEmpty(str) ? str : (String) ZeusTransformUtils.preCheckCast(response.headers.get("x-gecko-tt-env"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
