package com.bytedance.android.live.saas.middleware.store;

import android.content.Context;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.io.FileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: StoreManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0096\u0001J\u0019\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\u0011\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0096\u0001J\u001f\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0096\u0001J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0096\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0007H\u0096\u0001J\u0011\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0017H\u0096\u0001J\u0019\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0096\u0001J\u0011\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001J\u0011\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\fH\u0096\u0001J\u0011\u0010!\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\u0011\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0096\u0001J\u0011\u0010%\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001J\u0019\u0010&\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\u0019\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\t\u0010)\u001a\u00020\u0017H\u0096\u0001J\t\u0010*\u001a\u00020\u0004H\u0096\u0001J\u0013\u0010+\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\u0011\u0010,\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\u0019\u0010-\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\u0015\u0010.\u001a\u0004\u0018\u00010\u00172\b\u0010 \u001a\u0004\u0018\u00010\fH\u0096\u0001J\u0011\u0010/\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\t\u00100\u001a\u00020\u0017H\u0096\u0001J\u0011\u00101\u001a\u00020\"2\u0006\u00102\u001a\u00020\u0017H\u0096\u0001J\u0011\u00103\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\fH\u0096\u0001J\u0011\u00104\u001a\u0002052\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001J\u0011\u00106\u001a\u0002072\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001J\u0011\u00108\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\u0019\u00109\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\u0011\u0010:\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\u0011\u0010;\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0001J\t\u0010<\u001a\u00020\u0007H\u0096\u0001J\t\u0010=\u001a\u00020\u0007H\u0096\u0001J\u0011\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0004H\u0096\u0001J\u0011\u0010A\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H\u0096\u0001J\u0011\u0010B\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0017H\u0096\u0001J\u0011\u0010C\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u0017H\u0096\u0001J\u0011\u0010E\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001J\u0019\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u0004H\u0096\u0001J\u0019\u0010I\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\f2\u0006\u00102\u001a\u00020\u0017H\u0096\u0001J!\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u0002072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u0004H\u0096\u0001J\u0019\u0010M\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u0004H\u0096\u0001J\u0011\u0010P\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001J\u0019\u0010Q\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u0004H\u0096\u0001¨\u0006S"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/store/StoreManager;", "Lcom/bytedance/android/live/saas/middleware/store/IFileUtils;", "()V", "appendFileSeparateForPath", "", "path", "checkFileExists", "", "checkTypeExternalDirIsExist", "type", "checkTypeInternalDirIsExist", "applicationContext", "Landroid/content/Context;", "clearDir", "", "dir", "reserves", "", "copyFile", "sourcePath", "desDir", "destName", "createFile", "Ljava/io/File;", "isFile", "ensureDirExists", "fileChannelCopy", "srcFilePath", "destFilePath", "getByteArray", "", "getCacheDirPath", "context", "getCacheSize", "", "getConfiJsonFilePath", "filePath", "getDirSize", "getEditExternalTypeDir", "getEidtAbsoluteExternalDir", "dirName", "getExternalAppDir", "getExternalAppPath", "getExternalCacheDir", "getExternalCachePath", "getExternalCacheTypeDir", "getExternalFilesDir", "getExternalModelDir", "getExternalPictureDir", "getFileSize", "file", "getFilesDir", "getImageType", "Lcom/bytedance/common/utility/io/FileUtils$ImageType;", "getInputStream", "Ljava/io/InputStream;", "getInternalAppDir", "getInternalAppDirWithType", "getInternalDataDir", "getOutDataDir", "isSdcardAvailable", "isSdcardWritable", "parseJsonFile", "Lorg/json/JSONObject;", "jsonFilePath", "readConfigJsonFile", "readStringFromFile", "removeDir", "fileOrDirectory", "removeFile", "renameFile", "oldPath", "newPath", "saveImageToGallery", "saveInputStream", "input", "name", "unZipFolder", "zipFilePath", "outPath", "updateMediaStore", "writeString2File", "content", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StoreManager implements IFileUtils {
    public static final StoreManager INSTANCE = new StoreManager();
    private final /* synthetic */ FileUtils $$delegate_0 = new FileUtils();

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String appendFileSeparateForPath(String path) {
        l.d(path, "path");
        String appendFileSeparateForPath = this.$$delegate_0.appendFileSeparateForPath(path);
        l.b(appendFileSeparateForPath, "appendFileSeparateForPath(...)");
        return appendFileSeparateForPath;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean checkFileExists(String path) {
        l.d(path, "path");
        return this.$$delegate_0.checkFileExists(path);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean checkTypeExternalDirIsExist(String type) {
        l.d(type, "type");
        return this.$$delegate_0.checkTypeExternalDirIsExist(type);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean checkTypeInternalDirIsExist(String type, Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(type, "type");
        l.d(context, "applicationContext");
        return this.$$delegate_0.checkTypeInternalDirIsExist(type, context);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void clearDir(String dir) throws Exception {
        l.d(dir, "dir");
        this.$$delegate_0.clearDir(dir);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void clearDir(String dir, Set<String> reserves) throws Exception {
        Set<String> set = (Set) ZeusTransformUtils.wrapperContextForParams(reserves, Set.class, "com.byted.broadcast.lite");
        l.d(dir, "dir");
        l.d(set, "reserves");
        this.$$delegate_0.clearDir(dir, set);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean copyFile(String sourcePath, String desDir, String destName) {
        l.d(sourcePath, "sourcePath");
        l.d(desDir, "desDir");
        l.d(destName, "destName");
        return this.$$delegate_0.copyFile(sourcePath, desDir, destName);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File createFile(String path, boolean isFile) {
        l.d(path, "path");
        File createFile = this.$$delegate_0.createFile(path, isFile);
        l.b(createFile, "createFile(...)");
        return createFile;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean ensureDirExists(File dir) {
        l.d(dir, "dir");
        return this.$$delegate_0.ensureDirExists(dir);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean fileChannelCopy(String srcFilePath, String destFilePath) {
        l.d(srcFilePath, "srcFilePath");
        l.d(destFilePath, "destFilePath");
        return this.$$delegate_0.fileChannelCopy(srcFilePath, destFilePath);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public byte[] getByteArray(String path) {
        l.d(path, "path");
        byte[] byteArray = this.$$delegate_0.getByteArray(path);
        l.b(byteArray, "getByteArray(...)");
        return byteArray;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getCacheDirPath(Context context) throws NullPointerException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        String cacheDirPath = this.$$delegate_0.getCacheDirPath(context2);
        l.b(cacheDirPath, "getCacheDirPath(...)");
        return cacheDirPath;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public long getCacheSize(Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(context, "applicationContext");
        return this.$$delegate_0.getCacheSize(context);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getConfiJsonFilePath(String filePath) {
        l.d(filePath, "filePath");
        String confiJsonFilePath = this.$$delegate_0.getConfiJsonFilePath(filePath);
        l.b(confiJsonFilePath, "getConfiJsonFilePath(...)");
        return confiJsonFilePath;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public long getDirSize(String path) {
        l.d(path, "path");
        return this.$$delegate_0.getDirSize(path);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getEditExternalTypeDir(String type, Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(type, "type");
        l.d(context, "applicationContext");
        File editExternalTypeDir = this.$$delegate_0.getEditExternalTypeDir(type, context);
        l.b(editExternalTypeDir, "getEditExternalTypeDir(...)");
        return editExternalTypeDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getEidtAbsoluteExternalDir(String dirName, Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(dirName, "dirName");
        l.d(context, "applicationContext");
        String eidtAbsoluteExternalDir = this.$$delegate_0.getEidtAbsoluteExternalDir(dirName, context);
        l.b(eidtAbsoluteExternalDir, "getEidtAbsoluteExternalDir(...)");
        return eidtAbsoluteExternalDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalAppDir() {
        File externalAppDir = this.$$delegate_0.getExternalAppDir();
        l.b(externalAppDir, "getExternalAppDir(...)");
        return externalAppDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getExternalAppPath() {
        String externalAppPath = this.$$delegate_0.getExternalAppPath();
        l.b(externalAppPath, "getExternalAppPath(...)");
        return externalAppPath;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalCacheDir(Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(context, "applicationContext");
        return this.$$delegate_0.getExternalCacheDir(context);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String getExternalCachePath(Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(context, "applicationContext");
        String externalCachePath = this.$$delegate_0.getExternalCachePath(context);
        l.b(externalCachePath, "getExternalCachePath(...)");
        return externalCachePath;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalCacheTypeDir(String type, Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(type, "type");
        l.d(context, "applicationContext");
        File externalCacheTypeDir = this.$$delegate_0.getExternalCacheTypeDir(type, context);
        l.b(externalCacheTypeDir, "getExternalCacheTypeDir(...)");
        return externalCacheTypeDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalFilesDir(Context context) {
        return this.$$delegate_0.getExternalFilesDir((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalModelDir(Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(context, "applicationContext");
        File externalModelDir = this.$$delegate_0.getExternalModelDir(context);
        l.b(externalModelDir, "getExternalModelDir(...)");
        return externalModelDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getExternalPictureDir() {
        File externalPictureDir = this.$$delegate_0.getExternalPictureDir();
        l.b(externalPictureDir, "getExternalPictureDir(...)");
        return externalPictureDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public long getFileSize(File file) {
        l.d(file, "file");
        return this.$$delegate_0.getFileSize(file);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getFilesDir(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        File filesDir = this.$$delegate_0.getFilesDir(context2);
        l.b(filesDir, "getFilesDir(...)");
        return filesDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public FileUtils.ImageType getImageType(String path) {
        l.d(path, "path");
        FileUtils.ImageType imageType = this.$$delegate_0.getImageType(path);
        l.b(imageType, "getImageType(...)");
        return imageType;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public InputStream getInputStream(String path) {
        l.d(path, "path");
        InputStream inputStream = this.$$delegate_0.getInputStream(path);
        l.b(inputStream, "getInputStream(...)");
        return inputStream;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getInternalAppDir(Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(context, "applicationContext");
        File internalAppDir = this.$$delegate_0.getInternalAppDir(context);
        l.b(internalAppDir, "getInternalAppDir(...)");
        return internalAppDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getInternalAppDirWithType(String type, Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(type, "type");
        l.d(context, "applicationContext");
        File internalAppDirWithType = this.$$delegate_0.getInternalAppDirWithType(type, context);
        l.b(internalAppDirWithType, "getInternalAppDirWithType(...)");
        return internalAppDirWithType;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getInternalDataDir(Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(context, "applicationContext");
        File internalDataDir = this.$$delegate_0.getInternalDataDir(context);
        l.b(internalDataDir, "getInternalDataDir(...)");
        return internalDataDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public File getOutDataDir(Context applicationContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(applicationContext, Context.class, "com.byted.broadcast.lite");
        l.d(context, "applicationContext");
        File outDataDir = this.$$delegate_0.getOutDataDir(context);
        l.b(outDataDir, "getOutDataDir(...)");
        return outDataDir;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean isSdcardAvailable() {
        return this.$$delegate_0.isSdcardAvailable();
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean isSdcardWritable() {
        return this.$$delegate_0.isSdcardWritable();
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public JSONObject parseJsonFile(String jsonFilePath) {
        l.d(jsonFilePath, "jsonFilePath");
        JSONObject parseJsonFile = this.$$delegate_0.parseJsonFile(jsonFilePath);
        l.b(parseJsonFile, "parseJsonFile(...)");
        return parseJsonFile;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String readConfigJsonFile(String jsonFilePath) {
        l.d(jsonFilePath, "jsonFilePath");
        String readConfigJsonFile = this.$$delegate_0.readConfigJsonFile(jsonFilePath);
        l.b(readConfigJsonFile, "readConfigJsonFile(...)");
        return readConfigJsonFile;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public String readStringFromFile(File file) {
        l.d(file, "file");
        String readStringFromFile = this.$$delegate_0.readStringFromFile(file);
        l.b(readStringFromFile, "readStringFromFile(...)");
        return readStringFromFile;
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void removeDir(File fileOrDirectory) {
        l.d(fileOrDirectory, "fileOrDirectory");
        this.$$delegate_0.removeDir(fileOrDirectory);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean removeFile(String path) {
        l.d(path, "path");
        return this.$$delegate_0.removeFile(path);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean renameFile(String oldPath, String newPath) {
        l.d(oldPath, "oldPath");
        l.d(newPath, "newPath");
        return this.$$delegate_0.renameFile(oldPath, newPath);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void saveImageToGallery(Context context, File file) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(file, "file");
        this.$$delegate_0.saveImageToGallery(context2, file);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean saveInputStream(InputStream input, String dir, String name) {
        l.d(input, "input");
        l.d(dir, "dir");
        l.d(name, "name");
        return this.$$delegate_0.saveInputStream(input, dir, name);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void unZipFolder(String zipFilePath, String outPath) throws IOException {
        l.d(zipFilePath, "zipFilePath");
        l.d(outPath, "outPath");
        this.$$delegate_0.unZipFolder(zipFilePath, outPath);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public void updateMediaStore(String path) {
        l.d(path, "path");
        this.$$delegate_0.updateMediaStore(path);
    }

    @Override // com.bytedance.android.live.saas.middleware.store.IFileUtils
    public boolean writeString2File(String path, String content) {
        l.d(path, "path");
        l.d(content, "content");
        return this.$$delegate_0.writeString2File(path, content);
    }

    private StoreManager() {
    }
}
