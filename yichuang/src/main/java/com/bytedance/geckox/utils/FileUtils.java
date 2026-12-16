package com.bytedance.geckox.utils;

import android.os.Build;
import android.os.Process;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.exception.BytePatchException;
import com.bytedance.geckox.logger.GeckoLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FileUtils {
    public static boolean delete(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        GeckoLogger.d(GeckoClient.TAG, "delete file，pid:", Integer.valueOf(Process.myPid()), ", thread:", Thread.currentThread().toString(), ", file:" + file.getAbsolutePath());
        return deleteTraversals(file);
    }

    private static boolean deleteTraversals(File file) {
        boolean z;
        File[] listFiles;
        if (file == null || !file.exists()) {
            return true;
        }
        if (!file.isDirectory() || (listFiles = file.listFiles()) == null) {
            z = true;
        } else {
            z = true;
            for (File file2 : listFiles) {
                z = z && deleteTraversals(file2);
            }
        }
        return z && file.delete();
    }

    public static void move(File file, File file2) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException(file.getAbsolutePath());
        }
        file2.mkdir();
        if (file.renameTo(new File(file2, file.getName()))) {
            return;
        }
        try {
            copy(file, file2);
        } catch (Exception e) {
            throw new RuntimeException("move file failed：" + e.getMessage(), e);
        }
    }

    public static void copy(File file, File file2) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException(file.getAbsolutePath());
        }
        if (file.getParent().equals(file2.getAbsolutePath())) {
            return;
        }
        if (file2.getAbsolutePath().startsWith(file.getAbsolutePath())) {
            throw new RuntimeException("copy failed，src:" + file.getAbsolutePath() + " dest:" + file2.getAbsolutePath());
        }
        file2.mkdir();
        if (file.isFile()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file2, file.getName()));
            try {
                copyStream(fileInputStream, fileOutputStream);
                return;
            } finally {
                CloseableUtils.close(fileInputStream);
                CloseableUtils.close(fileOutputStream);
            }
        }
        if (file.isDirectory()) {
            File file3 = new File(file2, file.getName());
            file3.mkdirs();
            for (File file4 : file.listFiles()) {
                copy(file4, file3);
            }
        }
    }

    public static long copyStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        byte[] bArr = new byte[BytePatchException.ErrorCode.modifySameFile];
        int i = 0;
        while (true) {
            int read = bufferedInputStream.read(bArr);
            if (read != -1) {
                i += read;
                bufferedOutputStream.write(bArr, 0, read);
            } else {
                bufferedOutputStream.flush();
                return i;
            }
        }
    }

    public static List<File> orderByTime(File file) {
        File[] listFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length == 0) {
            return null;
        }
        List<File> asList = Arrays.asList(listFiles);
        HashMap hashMap = new HashMap();
        Iterator<File> it = asList.iterator();
        while (it.hasNext()) {
            File file2 = (File) ZeusTransformUtils.preCheckCast(it.next(), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            hashMap.put(file2, Long.valueOf(file2.lastModified()));
        }
        Collections.sort(asList, new Comparator<File>(hashMap) { // from class: com.bytedance.geckox.utils.FileUtils.1
            final /* synthetic */ Map val$modifyCache;

            {
                this.val$modifyCache = (Map) ZeusTransformUtils.wrapperContextForParams(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // java.util.Comparator
            public /* synthetic */ int compare(File file3, File file4) {
                return compare2((File) ZeusTransformUtils.preCheckCast(file3, File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (File) ZeusTransformUtils.preCheckCast(file4, File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: compare, reason: avoid collision after fix types in other method */
            public int compare2(File file3, File file4) {
                if (file3 == null && file4 == null) {
                    return 0;
                }
                if (file3 == null) {
                    return 1;
                }
                if (file4 == null) {
                    return -1;
                }
                if (Build.VERSION.SDK_INT >= 19) {
                    return Long.compare(((Long) ZeusTransformUtils.preCheckCast(this.val$modifyCache.get(file3), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue(), ((Long) ZeusTransformUtils.preCheckCast(this.val$modifyCache.get(file4), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
                }
                long longValue = ((Long) ZeusTransformUtils.preCheckCast(this.val$modifyCache.get(file3), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
                long longValue2 = ((Long) ZeusTransformUtils.preCheckCast(this.val$modifyCache.get(file4), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
                if (longValue < longValue2) {
                    return -1;
                }
                return longValue == longValue2 ? 0 : 1;
            }
        });
        return asList;
    }

    public static boolean deleteDir(File file) {
        if (file.isDirectory()) {
            for (String str : file.list()) {
                if (!deleteDir(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static void copyFolder(String str, String str2) {
        File file;
        try {
            new File(str2).mkdirs();
            String[] list = new File(str).list();
            for (int i = 0; i < list.length; i++) {
                if (str.endsWith(File.separator)) {
                    file = new File(str + list[i]);
                } else {
                    file = new File(str + File.separator + list[i]);
                }
                if (file.isFile()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    FileOutputStream fileOutputStream = new FileOutputStream(str2 + "/" + file.getName());
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, read);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    fileInputStream.close();
                }
                if (file.isDirectory()) {
                    copyFolder(str + "/" + list[i], str2 + "/" + list[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            GeckoLogger.e(GeckoClient.TAG, "copy folder error:", e);
        }
    }

    public static void moveFolder(String str, String str2) {
        copyFolder(str, str2);
        deleteDir(new File(str));
    }

    public static String listChannelFile(File file) {
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null && listFiles.length > 0) {
                    return listChannelFile(listFiles[0]);
                }
                return null;
            }
            if (file.length() == 0) {
                return file.getAbsolutePath();
            }
        }
        return null;
    }

    public static long getTotalSizeOfFiles(File file) {
        if (file.isFile()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                j += getTotalSizeOfFiles(file2);
            }
        }
        return j;
    }

    public static void createDir(File file) throws Exception {
        if (file.exists()) {
            if (file.isFile()) {
                throw new RuntimeException("create dir failed: path is a file");
            }
        } else {
            if (file.mkdirs()) {
                return;
            }
            throw new RuntimeException("create dir failed: " + file.getPath());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0187 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean checkFileContentBroken(java.io.File r31) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.utils.FileUtils.checkFileContentBroken(java.io.File):boolean");
    }

    public static Pair<String, Boolean> checkFile(File file, String str) {
        if (file != null && file.exists()) {
            try {
                String md5 = MD5Utils.getMD5(file);
                return new Pair<>(md5, Boolean.valueOf(str.equals(md5)));
            } catch (Exception e) {
                GeckoLogger.d(GeckoClient.TAG, "check file failed:", file.getAbsolutePath(), e);
            }
        }
        return null;
    }

    public static String getStringFromInputStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[BytePatchException.ErrorCode.modifySameFile];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, read);
                byteArrayOutputStream.write(bArr, 0, read);
            }
            bufferedOutputStream.flush();
            byteArrayOutputStream.flush();
            if (Build.VERSION.SDK_INT >= 19) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            return byteArrayOutputStream.toString("UTF-8");
        } finally {
            byteArrayOutputStream.close();
        }
    }

    public static File[] getSubDirectory(File file) {
        return file.listFiles(new FileFilter() { // from class: com.bytedance.geckox.utils.FileUtils.2
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isDirectory();
            }
        });
    }
}
