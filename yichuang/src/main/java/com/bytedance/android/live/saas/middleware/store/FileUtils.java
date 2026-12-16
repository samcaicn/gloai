package com.bytedance.android.live.saas.middleware.store;

import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class FileUtils implements IFileUtils {
    public static final String BEAUTY = "beauty";
    private static final int BYTE_PER_KB = 1024;
    public static final String CACHE_DIR = "huoshan/cache";
    public static final String DIR_VIDEO_EDIT = "VideoEdit";
    private static final String EDIT_MUSIC = "edit_music";
    public static final String FEED_CACHE = "feed";
    public static final String FILTER = "filter";
    public static final String MODEL = "models";
    public static final String PICTURE = "picture";
    public static final String PICTURE_THEME = "theme";
    public static final String QRCODE = "qrcode";
    private static final int RADIX = 16;
    public static final String RESHARP = "resharp";
    public static final String SDKLOG = "sdklog";
    public static final String SDKLOG_UPLOAD = "sdklog_upload";
    public static final String SEGMENT_ROOT = "segment_draft";
    public static final String STICKER = "sticker";
    public static final String TAG = "file_path";
    public static final String TMP = "/tmp/";
    private static final String UNIT_B = "unit_b";
    public static final String UNIT_KB = "unit_kb";
    public static final String UNIT_MB = "unit_mb";
    public static final String VIDEO = "video";
    public static final String VIDEO_TMP = "video_tmp";

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getEidtAbsoluteExternalDir(String str, Context context) {
        return getEditExternalTypeDir(str, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getAbsolutePath() + "/";
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalCacheDir(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!isSdcardAvailable() || !isSdcardWritable()) {
            return null;
        }
        File file = new File(Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context2.getPackageName() + "/cache");
        ensureDirExists(file);
        StringBuilder sb = new StringBuilder();
        sb.append("cache path:");
        sb.append(file.getAbsolutePath());
        Logger.d(TAG, sb.toString());
        return file;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getExternalCachePath(Context context) {
        return Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getPackageName() + "/cache";
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getOutDataDir(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!isSdcardAvailable() || !isSdcardWritable()) {
            return null;
        }
        File file = new File(Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context2.getPackageName() + "/" + DIR_VIDEO_EDIT);
        ensureDirExists(file);
        return file;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getInternalDataDir(Context context) {
        File file;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Environment.isExternalStorageEmulated()) {
            file = context2.getDir(DIR_VIDEO_EDIT, 0);
        } else {
            if (!isSdcardAvailable() || !isSdcardWritable()) {
                return null;
            }
            file = new File(Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context2.getPackageName() + File.separator + DIR_VIDEO_EDIT);
        }
        ensureDirExists(file);
        return file;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalCacheTypeDir(String str, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!isSdcardAvailable() || !isSdcardWritable()) {
            return null;
        }
        File file = new File(getExternalCacheDir(context2), str);
        ensureDirExists(file);
        Logger.d(TAG, str + " cache path:" + file.getAbsolutePath());
        return file;
    }

    public File getExternalPictureCacheDir(Context context) {
        return getExternalCacheTypeDir(PICTURE, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public File getExternalFeedCacheDir(Context context) {
        return getExternalCacheTypeDir(FEED_CACHE, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public File getExternalVideoCacheDir(Context context) {
        return getExternalCacheTypeDir(VIDEO, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalAppDir() {
        if (!isSdcardAvailable() || !isSdcardWritable()) {
            return null;
        }
        File file = new File(Environment.getExternalStorageDirectory().getPath() + "/livestream");
        ensureDirExists(file);
        Logger.d(TAG, "app path:" + file.getAbsolutePath());
        return file;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getExternalAppPath() {
        return Environment.getExternalStorageDirectory().getPath() + "/livestream";
    }

    private File getAppExternalTypeDir(String str) {
        if (!isSdcardAvailable() || !isSdcardWritable()) {
            return null;
        }
        File file = new File(getExternalAppDir(), str);
        ensureDirExists(file);
        Logger.d(TAG, str + " path:" + file.getAbsolutePath());
        return file;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getEditExternalTypeDir(String str, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!isSdcardAvailable() || !isSdcardWritable()) {
            return null;
        }
        File file = new File(TextUtils.equals("InnerSDKCore.getChannel();", "local_test") ? getOutDataDir(context2) : getInternalDataDir(context2), str);
        ensureDirExists(file);
        Logger.d(TAG, str + " path:" + file.getAbsolutePath());
        return file;
    }

    public File getExternalVideoDir() {
        return getAppExternalTypeDir(VIDEO);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalPictureDir() {
        return getAppExternalTypeDir(PICTURE);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getInternalAppDir(Context context) {
        File file = new File(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getFilesDir().getPath());
        if (!ensureDirExists(file)) {
            return null;
        }
        Logger.d(TAG, "internal storage path:" + file.getAbsolutePath());
        return file;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getInternalAppDirWithType(String str, Context context) {
        File file = new File(getInternalAppDir((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), str);
        if (!ensureDirExists(file)) {
            return null;
        }
        Logger.d(TAG, str + " path:" + file.getAbsolutePath());
        return file;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean checkTypeInternalDirIsExist(String str, Context context) {
        return new File(getInternalAppDir((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), str).exists();
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean checkTypeExternalDirIsExist(String str) {
        return new File(getExternalAppDir(), str).exists();
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean ensureDirExists(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.exists();
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean isSdcardAvailable() {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        return "mounted".equals(str) || "mounted_ro".equals(str);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean isSdcardWritable() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean renameFile(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.renameTo(new File(str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f A[Catch: IOException -> 0x009b, TryCatch #15 {IOException -> 0x009b, blocks: (B:46:0x0097, B:35:0x009f, B:37:0x00a4, B:39:0x00a9), top: B:45:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4 A[Catch: IOException -> 0x009b, TryCatch #15 {IOException -> 0x009b, blocks: (B:46:0x0097, B:35:0x009f, B:37:0x00a4, B:39:0x00a9), top: B:45:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9 A[Catch: IOException -> 0x009b, TRY_LEAVE, TryCatch #15 {IOException -> 0x009b, blocks: (B:46:0x0097, B:35:0x009f, B:37:0x00a4, B:39:0x00a9), top: B:45:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x007c A[Catch: IOException -> 0x0078, TryCatch #2 {IOException -> 0x0078, blocks: (B:63:0x0074, B:52:0x007c, B:54:0x0081, B:56:0x0086), top: B:62:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0081 A[Catch: IOException -> 0x0078, TryCatch #2 {IOException -> 0x0078, blocks: (B:63:0x0074, B:52:0x007c, B:54:0x0081, B:56:0x0086), top: B:62:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0086 A[Catch: IOException -> 0x0078, TRY_LEAVE, TryCatch #2 {IOException -> 0x0078, blocks: (B:63:0x0074, B:52:0x007c, B:54:0x0081, B:56:0x0086), top: B:62:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc A[Catch: IOException -> 0x00b8, TryCatch #3 {IOException -> 0x00b8, blocks: (B:79:0x00b4, B:68:0x00bc, B:70:0x00c1, B:72:0x00c6), top: B:78:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1 A[Catch: IOException -> 0x00b8, TryCatch #3 {IOException -> 0x00b8, blocks: (B:79:0x00b4, B:68:0x00bc, B:70:0x00c1, B:72:0x00c6), top: B:78:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6 A[Catch: IOException -> 0x00b8, TRY_LEAVE, TryCatch #3 {IOException -> 0x00b8, blocks: (B:79:0x00b4, B:68:0x00bc, B:70:0x00c1, B:72:0x00c6), top: B:78:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.nio.channels.FileChannel] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.nio.channels.FileChannel] */
    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean fileChannelCopy(java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.saas.middleware.store.FileUtils.fileChannelCopy(java.lang.String, java.lang.String):boolean");
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean removeFile(String str) {
        if (!isSdcardWritable() || TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.canWrite() && file.delete();
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public long getDirSize(String str) {
        long dirSize;
        long j = 0;
        if (isSdcardWritable() && !TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles == null) {
                    return 0L;
                }
                for (File file2 : listFiles) {
                    if (file2.isFile()) {
                        dirSize = file2.length();
                    } else if (file2.isDirectory()) {
                        dirSize = getDirSize(file2.getAbsolutePath());
                    }
                    j += dirSize;
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void removeDir(File file) {
        File[] listFiles;
        if (!file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length == 0) {
            return;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                removeDir(file2);
            } else {
                file2.delete();
            }
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public long getCacheSize(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        File externalCacheDir = getExternalCacheDir(context2);
        if (externalCacheDir == null) {
            return 0L;
        }
        return getDirSize(externalCacheDir.getAbsolutePath()) + getDirSize(getEidtAbsoluteExternalDir(CACHE_DIR, context2));
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean writeString2File(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            FileWriter fileWriter = new FileWriter(str, false);
            fileWriter.write(str2);
            fileWriter.flush();
            fileWriter.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean checkFileExists(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File createFile(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            if (!z) {
                file.mkdirs();
            } else {
                try {
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    file.createNewFile();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return file;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void unZipFolder(String str, String str2) throws IOException {
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry != null) {
                String name = nextEntry.getName();
                if (!name.contains("..")) {
                    if (nextEntry.isDirectory()) {
                        new File(str2 + File.separator + name).mkdirs();
                    } else {
                        File file = new File(str2 + File.separator + name);
                        if (file.exists()) {
                            file.delete();
                        } else {
                            file.getParentFile().mkdirs();
                        }
                        file.createNewFile();
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int read = zipInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            } else {
                                bufferedOutputStream.write(bArr, 0, read);
                            }
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                    }
                }
            } else {
                zipInputStream.close();
                return;
            }
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void saveImageToGallery(Context context, File file) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String absolutePath = file.getAbsolutePath();
        try {
            MediaStore.Images.Media.insertImage(context2.getContentResolver(), file.getAbsolutePath(), file.getName(), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        context2.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + absolutePath)));
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public long getFileSize(File file) {
        if (file == null || !file.exists()) {
            return 0L;
        }
        try {
            return new FileInputStream(file).available();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return 0L;
        } catch (IOException e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x003a -> B:15:0x0065). Please report as a decompilation issue!!! */
    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String readStringFromFile(java.io.File r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getPath()
            boolean r0 = r5.checkFileExists(r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L7c
            r0 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4f
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4f
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L45
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L45
        L17:
            java.lang.String r0 = r6.readLine()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            if (r0 == 0) goto L2d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            r3.<init>()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            r3.append(r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            r3.append(r0)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            goto L17
        L2d:
            r2.close()     // Catch: java.io.IOException -> L31
            goto L35
        L31:
            r0 = move-exception
            r0.printStackTrace()
        L35:
            r6.close()     // Catch: java.io.IOException -> L39
            goto L65
        L39:
            r6 = move-exception
            r6.printStackTrace()
            goto L65
        L3e:
            r0 = move-exception
            goto L53
        L40:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
            goto L67
        L45:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
            goto L53
        L4a:
            r6 = move-exception
            r2 = r0
            r0 = r6
            r6 = r2
            goto L67
        L4f:
            r6 = move-exception
            r2 = r0
            r0 = r6
            r6 = r2
        L53:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L60
            r2.close()     // Catch: java.io.IOException -> L5c
            goto L60
        L5c:
            r0 = move-exception
            r0.printStackTrace()
        L60:
            if (r6 == 0) goto L65
            r6.close()     // Catch: java.io.IOException -> L39
        L65:
            return r1
        L66:
            r0 = move-exception
        L67:
            if (r2 == 0) goto L71
            r2.close()     // Catch: java.io.IOException -> L6d
            goto L71
        L6d:
            r1 = move-exception
            r1.printStackTrace()
        L71:
            if (r6 == 0) goto L7b
            r6.close()     // Catch: java.io.IOException -> L77
            goto L7b
        L77:
            r6 = move-exception
            r6.printStackTrace()
        L7b:
            throw r0
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.saas.middleware.store.FileUtils.readStringFromFile(java.io.File):java.lang.String");
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalModelDir(Context context) {
        return getEditExternalTypeDir(MODEL, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void updateMediaStore(String str) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 19) {
            MediaScannerConnection.scanFile(context, new String[]{str}, null, new MediaScannerConnection.OnScanCompletedListener(this, context) { // from class: com.bytedance.android.live.saas.middleware.store.FileUtils.1
                final /* synthetic */ FileUtils this$0;
                final /* synthetic */ Context val$context;

                {
                    Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$context = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
                }

                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public void onScanCompleted(String str2, Uri uri) {
                    Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    intent.setData(uri);
                    this.val$context.sendBroadcast(intent);
                }
            });
        } else {
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_MOUNTED", Uri.fromFile(new File(new File(str).getParent()).getAbsoluteFile())));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean copyFile(String str, String str2, String str3) {
        return com.bytedance.common.utility.io.FileUtils.copyFile(str, str2, str3);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public byte[] getByteArray(String str) {
        return com.bytedance.common.utility.io.FileUtils.getByteArray(str);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public InputStream getInputStream(String str) {
        return com.bytedance.common.utility.io.FileUtils.getInputStream(str);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean saveInputStream(InputStream inputStream, String str, String str2) {
        return com.bytedance.common.utility.io.FileUtils.saveInputStream(inputStream, str, str2);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void clearDir(String str) throws Exception {
        com.bytedance.common.utility.io.FileUtils.clearDir(str);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void clearDir(String str, Set<String> set) throws Exception {
        com.bytedance.common.utility.io.FileUtils.clearDir(str, (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public FileUtils.ImageType getImageType(String str) {
        return com.bytedance.common.utility.io.FileUtils.getImageType(str);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getCacheDirPath(Context context) throws NullPointerException {
        return com.bytedance.common.utility.io.FileUtils.getCacheDirPath((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getFilesDir(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        if (Environment.isExternalStorageEmulated()) {
            return context2.getFilesDir();
        }
        File externalFilesDir = context2.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            ensureDirExists(externalFilesDir);
            return externalFilesDir;
        }
        return context2.getFilesDir();
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String appendFileSeparateForPath(String str) {
        if (StringUtils.isEmpty(str) || str.endsWith(File.separator)) {
            return str;
        }
        return str + File.separator;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074 A[Catch: IOException -> 0x0070, TRY_LEAVE, TryCatch #7 {IOException -> 0x0070, blocks: (B:45:0x006c, B:38:0x0074), top: B:44:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject parseJsonFile(java.lang.String r6) {
        /*
            r5 = this;
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            boolean r0 = r0.exists()
            r1 = 0
            if (r0 == 0) goto L7c
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            java.lang.String r2 = "UTF-8"
            r6.<init>(r0, r2)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            int r2 = r0.available()     // Catch: java.io.IOException -> L35 java.lang.Throwable -> L69
            char[] r2 = new char[r2]     // Catch: java.io.IOException -> L35 java.lang.Throwable -> L69
            r6.read(r2)     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L69
            r6.close()     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L69
            r0.close()     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L69
            r6.close()     // Catch: java.io.IOException -> L2e
            r0.close()     // Catch: java.io.IOException -> L2e
            goto L57
        L2e:
            r6 = move-exception
            r6.printStackTrace()
            goto L57
        L33:
            r3 = move-exception
            goto L4a
        L35:
            r3 = move-exception
            r2 = r1
            goto L4a
        L38:
            r6 = move-exception
            r4 = r1
            r1 = r6
            r6 = r4
            goto L6a
        L3d:
            r3 = move-exception
            r6 = r1
            r2 = r6
            goto L4a
        L41:
            r6 = move-exception
            r0 = r1
            r1 = r6
            r6 = r0
            goto L6a
        L46:
            r3 = move-exception
            r6 = r1
            r0 = r6
            r2 = r0
        L4a:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L69
            if (r6 == 0) goto L52
            r6.close()     // Catch: java.io.IOException -> L2e
        L52:
            if (r0 == 0) goto L57
            r0.close()     // Catch: java.io.IOException -> L2e
        L57:
            if (r2 == 0) goto L7c
            java.lang.String r6 = new java.lang.String
            r6.<init>(r2)
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L64
            r0.<init>(r6)     // Catch: org.json.JSONException -> L64
            return r0
        L64:
            r6 = move-exception
            r6.printStackTrace()
            goto L7c
        L69:
            r1 = move-exception
        L6a:
            if (r6 == 0) goto L72
            r6.close()     // Catch: java.io.IOException -> L70
            goto L72
        L70:
            r6 = move-exception
            goto L78
        L72:
            if (r0 == 0) goto L7b
            r0.close()     // Catch: java.io.IOException -> L70
            goto L7b
        L78:
            r6.printStackTrace()
        L7b:
            throw r1
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.saas.middleware.store.FileUtils.parseJsonFile(java.lang.String):org.json.JSONObject");
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getConfiJsonFilePath(String str) {
        StringBuilder sb;
        if (str.endsWith(File.separator)) {
            sb = new StringBuilder();
        } else {
            sb = new StringBuilder();
            sb.append(str);
            str = File.separator;
        }
        sb.append(str);
        sb.append("config.json");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a A[Catch: IOException -> 0x0066, TRY_LEAVE, TryCatch #2 {IOException -> 0x0066, blocks: (B:40:0x0062, B:33:0x006a), top: B:39:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String readConfigJsonFile(java.lang.String r6) {
        /*
            r5 = this;
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            boolean r0 = r0.exists()
            r1 = 0
            if (r0 == 0) goto L72
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            java.lang.String r2 = "UTF-8"
            r6.<init>(r0, r2)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            int r2 = r0.available()     // Catch: java.io.IOException -> L35 java.lang.Throwable -> L5f
            char[] r2 = new char[r2]     // Catch: java.io.IOException -> L35 java.lang.Throwable -> L5f
            r6.read(r2)     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L5f
            r6.close()     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L5f
            r0.close()     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L5f
            r6.close()     // Catch: java.io.IOException -> L2e
            r0.close()     // Catch: java.io.IOException -> L2e
            goto L57
        L2e:
            r6 = move-exception
            r6.printStackTrace()
            goto L57
        L33:
            r3 = move-exception
            goto L4a
        L35:
            r3 = move-exception
            r2 = r1
            goto L4a
        L38:
            r6 = move-exception
            r4 = r1
            r1 = r6
            r6 = r4
            goto L60
        L3d:
            r3 = move-exception
            r6 = r1
            r2 = r6
            goto L4a
        L41:
            r6 = move-exception
            r0 = r1
            r1 = r6
            r6 = r0
            goto L60
        L46:
            r3 = move-exception
            r6 = r1
            r0 = r6
            r2 = r0
        L4a:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L5f
            if (r6 == 0) goto L52
            r6.close()     // Catch: java.io.IOException -> L2e
        L52:
            if (r0 == 0) goto L57
            r0.close()     // Catch: java.io.IOException -> L2e
        L57:
            if (r2 == 0) goto L72
            java.lang.String r6 = new java.lang.String
            r6.<init>(r2)
            return r6
        L5f:
            r1 = move-exception
        L60:
            if (r6 == 0) goto L68
            r6.close()     // Catch: java.io.IOException -> L66
            goto L68
        L66:
            r6 = move-exception
            goto L6e
        L68:
            if (r0 == 0) goto L71
            r0.close()     // Catch: java.io.IOException -> L66
            goto L71
        L6e:
            r6.printStackTrace()
        L71:
            throw r1
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.saas.middleware.store.FileUtils.readConfigJsonFile(java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalFilesDir(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!isSdcardAvailable() || !isSdcardWritable()) {
            return null;
        }
        File file = new File(Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context2.getPackageName() + "/files");
        ensureDirExists(file);
        return file;
    }
}
