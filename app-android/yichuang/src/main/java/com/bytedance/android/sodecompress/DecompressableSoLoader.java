package com.bytedance.android.sodecompress;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.callback.LibraryDecompressCallback;
import com.bytedance.android.sodecompress.callback.MetadataDecompressCallback;
import com.bytedance.android.sodecompress.error.MetadataError;
import com.bytedance.android.sodecompress.exception.CompressedDataBrokenException;
import com.bytedance.android.sodecompress.exception.InvalidMetadataFileFormatException;
import com.bytedance.android.sodecompress.hack.HackReflectUtils;
import com.bytedance.android.sodecompress.log.ILogger;
import com.bytedance.android.sodecompress.log.Log;
import com.bytedance.android.sodecompress.model.Metadata;
import com.bytedance.android.sodecompress.model.Trouple;
import com.bytedance.android.sodecompress.multi.InputStreamProvider;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.android.sodecompress.utils.AbiHelper;
import com.bytedance.android.sodecompress.utils.ApkUtils;
import com.bytedance.android.sodecompress.utils.FileUtils;
import com.bytedance.android.sodecompress.utils.Md5Utils;
import com.bytedance.android.sodecompress.utils.StreamUtils;
import com.bytedance.android.sodecompress.utils.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DecompressableSoLoader {
    private static final String ABI_ARM_V7A = "armeabi-v7a";
    private static final String ABI_ARM_V8A = "arm64-v8a";
    private static final String TAG = "DecompressableSoLoader";
    private static volatile DecompressableSoLoader instance;
    private static ThreadLocal<Boolean> sPrepareByAuto = new ThreadLocal<>();
    private Map<String, Metadata> libraryLoadMapping;
    private Context mAppContext;
    private File mDecompressOutDir;
    private Map<String, Metadata> metadataNameMapping;
    private String supportAbi;
    private String version;

    private DecompressableSoLoader(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.libraryLoadMapping = new HashMap();
        this.metadataNameMapping = new HashMap();
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mAppContext = wrapperContext;
        init(wrapperContext);
    }

    private void init(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.supportAbi = AbiHelper.getHostAbi(context2);
        this.mDecompressOutDir = context2.getDir("lib", 0);
        initMapping(getMetadataList(context2, new HashSet()));
    }

    public void installDynamic(String str) {
        HashSet hashSet = new HashSet();
        hashSet.add(str);
        initMapping(getMetadataList(this.mAppContext, hashSet));
    }

    private void initPathInject(Context context) {
        Field declaredField;
        Field declaredField2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT > 22) {
            return;
        }
        try {
            ClassLoader classLoader = getClass().getClassLoader();
            if (Build.VERSION.SDK_INT > 27) {
                declaredField = HackReflectUtils.getField(BaseDexClassLoader.class, "pathList");
                if (declaredField == null) {
                    return;
                }
            } else {
                declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            }
            declaredField.setAccessible(true);
            Object obj = declaredField.get(classLoader);
            if (Build.VERSION.SDK_INT > 27) {
                declaredField2 = HackReflectUtils.getField(obj.getClass(), "nativeLibraryDirectories");
                if (declaredField2 == null) {
                    return;
                }
            } else {
                declaredField2 = obj.getClass().getDeclaredField("nativeLibraryDirectories");
            }
            declaredField2.setAccessible(true);
            if (Build.VERSION.SDK_INT <= 22) {
                pathInjectLollipop(context2, declaredField2, obj);
            } else {
                pathInjectOreo(context2, declaredField2, obj);
            }
        } catch (IllegalAccessException e) {
            MetadataError.addInitError(e);
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            MetadataError.addInitError(e2);
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            MetadataError.addInitError(e3);
            e3.printStackTrace();
        }
    }

    private void pathInjectLollipop(Context context, Field field, Object obj) throws IllegalAccessException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File[] fileArr = (File[]) field.get(obj);
        File[] fileArr2 = new File[1];
        if (fileArr != null) {
            fileArr2 = new File[fileArr.length + 1];
            System.arraycopy(fileArr, 0, fileArr2, 1, fileArr.length);
        }
        fileArr2[0] = new File(new File(context2.getDir("lib", 0), this.version), this.supportAbi);
        field.set(obj, fileArr2);
    }

    private void pathInjectOreo(Context context, Field field, Object obj) throws IllegalAccessException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list = (List) ZeusTransformUtils.preCheckCast(field.get(obj), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list != null) {
            list.add(0, new File(new File(context2.getDir("lib", 0), this.version), this.supportAbi));
        }
    }

    public void setVersion(String str) {
        this.version = str;
        if (str == null || "".equals(str)) {
            throw new RuntimeException("You must set version for overlay installation！");
        }
        initPathInject(this.mAppContext);
    }

    private List<Metadata> getMetadataList(Context context, Set<String> set) {
        InputStream metadataStream;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            metadataStream = getMetadataStream(context2, (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (metadataStream != null) {
                try {
                    try {
                        arrayList.addAll(MetadataParser.parse(metadataStream));
                    } catch (IOException e) {
                        MetadataError.addInitError(e);
                        e.printStackTrace();
                    }
                    StreamUtils.safelyCloseStream(metadataStream);
                } finally {
                }
            }
        }
        metadataStream = getMetadataStream(context2, null);
        if (metadataStream != null) {
            try {
                try {
                    arrayList.addAll(MetadataParser.parse(metadataStream));
                } catch (IOException e2) {
                    MetadataError.addInitError(e2);
                    e2.printStackTrace();
                }
            } finally {
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Metadata) ZeusTransformUtils.preCheckCast(it2.next(), Metadata.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).decompressOutDir = this.mDecompressOutDir;
        }
        return arrayList;
    }

    private void initMapping(List<Metadata> list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            Metadata metadata = (Metadata) ZeusTransformUtils.preCheckCast(it.next(), Metadata.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator<String> it2 = metadata.binaryPoint.keySet().iterator();
            while (it2.hasNext()) {
                String filterLibName = filterLibName((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (filterLibName != null) {
                    this.libraryLoadMapping.put(filterLibName, metadata);
                }
            }
            if (this.metadataNameMapping.get(metadata.getNameWithoutSuffix()) == null) {
                this.metadataNameMapping.put(metadata.getNameWithoutSuffix(), metadata);
            }
        }
    }

    private InputStream getMetadataStream(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String format = str == null ? "lib/metadata.txt" : String.format("lib/metadata_%s.txt", str);
        InputStream inputStream = null;
        try {
            inputStream = ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getAssets().open(format);
        } catch (IOException e) {
            MetadataError.addInitError(e);
            e.printStackTrace();
        }
        if (inputStream != null) {
            return inputStream;
        }
        try {
            return ApkUtils.getInputStreamFromApk(context2, "assets/" + format);
        } catch (IOException e2) {
            MetadataError.addInitError(e2);
            e2.printStackTrace();
            return inputStream;
        }
    }

    public static DecompressableSoLoader getInstance(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (instance == null) {
            synchronized (DecompressableSoLoader.class) {
                if (instance == null) {
                    instance = new DecompressableSoLoader(context2);
                }
            }
        }
        return instance;
    }

    public void loadLibrary(String str, LibraryDecompressCallback libraryDecompressCallback) {
        LibraryDecompressCallback libraryDecompressCallback2 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str2 = "lib" + str + ".so";
        String str3 = "lib/" + this.supportAbi + "/lib" + str + ".so";
        Metadata metadata = (Metadata) ZeusTransformUtils.preCheckCast(this.libraryLoadMapping.get(str2), Metadata.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (metadata == null) {
            if (libraryDecompressCallback2 != null) {
                libraryDecompressCallback2.onLibraryDecompressComplete(null, null);
            }
            System.loadLibrary(str);
            return;
        }
        loadLibrary(this.mAppContext, str, metadata, str2, str3, libraryDecompressCallback2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x01b7, code lost:
    
        if (r14 == 1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01b9, code lost:
    
        if (r14 == 2) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01bb, code lost:
    
        r5.onMetadataDecompressError(new com.bytedance.android.sodecompress.error.MetadataError(8, "Unknown file format!", new com.bytedance.android.sodecompress.exception.UnknownFileFormatException("Unknown file format for magic number " + com.bytedance.android.sodecompress.utils.StringUtils.convertToString(r6.getBytes()))));
        quitLoopIfNeeded(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01e9, code lost:
    
        if (r10 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01eb, code lost:
    
        java.lang.System.loadLibrary(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01ee, code lost:
    
        quitLoopIfNeeded(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01f7, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadLibrary(android.content.Context r9, java.lang.String r10, com.bytedance.android.sodecompress.model.Metadata r11, java.lang.String r12, java.lang.String r13, com.bytedance.android.sodecompress.callback.LibraryDecompressCallback r14) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sodecompress.DecompressableSoLoader.loadLibrary(android.content.Context, java.lang.String, com.bytedance.android.sodecompress.model.Metadata, java.lang.String, java.lang.String, com.bytedance.android.sodecompress.callback.LibraryDecompressCallback):void");
    }

    public void decompressMetadata(String str, MetadataDecompressCallback metadataDecompressCallback) {
        MetadataDecompressCallback metadataDecompressCallback2 = (MetadataDecompressCallback) ZeusTransformUtils.wrapperContextForParams(metadataDecompressCallback, MetadataDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Metadata metadataFromMap = getMetadataFromMap(str);
        if (metadataFromMap == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Metadata " + this.supportAbi + " with " + str + " not find!");
            sb.append("Map Entry:[");
            Iterator<Map.Entry<String, Metadata>> it = this.metadataNameMapping.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                sb.append("\"");
                sb.append((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                sb.append(":");
                sb.append(((Metadata) ZeusTransformUtils.preCheckCast(entry.getValue(), Metadata.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).name);
                sb.append("\",");
            }
            sb.append("].");
            MetadataError metadataError = new MetadataError(1, sb.toString());
            Log.e(TAG, "Get metadata error! error detail: " + metadataError.toString());
            if (metadataDecompressCallback2 != null) {
                metadataDecompressCallback2.onMetadataDecompressError(metadataError);
                return;
            }
            return;
        }
        loadLibrary(this.mAppContext, null, metadataFromMap, null, null, getDecompressWrapperCallback(metadataDecompressCallback2));
    }

    public void setLogger(ILogger iLogger) {
        Log.setLogger((ILogger) ZeusTransformUtils.wrapperContextForParams(iLogger, ILogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private boolean checkFlush(String str) {
        Metadata metadataFromMap = getMetadataFromMap(str);
        if (metadataFromMap == null) {
            return true;
        }
        synchronized (metadataFromMap) {
            if (metadataFromMap.decompressedThisSession) {
                return false;
            }
            File file = metadataFromMap.decompressOutDir;
            return !new File(file, this.version + "/flush.txt").exists();
        }
    }

    public boolean isMetadataDecompressing(String str) {
        Metadata metadataFromMap = getMetadataFromMap(str);
        if (metadataFromMap == null) {
            return true;
        }
        return metadataFromMap.decompressing;
    }

    private Metadata getMetadataFromMap(String str) {
        Metadata metadata = (Metadata) ZeusTransformUtils.preCheckCast(this.metadataNameMapping.get("assets/lib/" + str), Metadata.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (metadata != null) {
            return metadata;
        }
        return (Metadata) ZeusTransformUtils.preCheckCast(this.metadataNameMapping.get("lib/" + this.supportAbi + "/lib" + str), Metadata.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private InputStreamProvider getInputStreamProvider(Context context, Metadata metadata, LibraryDecompressCallback libraryDecompressCallback) {
        return new InputStreamProvider(this, metadata, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.sodecompress.DecompressableSoLoader.1
            final /* synthetic */ DecompressableSoLoader this$0;
            final /* synthetic */ LibraryDecompressCallback val$callback;
            final /* synthetic */ Context val$context;
            final /* synthetic */ Metadata val$metadata;

            {
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(r5, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                LibraryDecompressCallback libraryDecompressCallback2 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(r6, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$context = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.val$callback = libraryDecompressCallback2;
            }

            @Override // com.bytedance.android.sodecompress.multi.InputStreamProvider
            public InputStream getNewStream() {
                InputStream inputStreamFromApk;
                String str = this.val$metadata.name;
                InputStream inputStream = null;
                try {
                    if (str.startsWith("lib/")) {
                        Log.d(DecompressableSoLoader.TAG, "get compressed data from lib.");
                        String findLibrary = ((PathClassLoader) ZeusTransformUtils.preCheckCast(this.val$context.getClassLoader(), PathClassLoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).findLibrary(this.val$metadata.getLibraryName());
                        if (findLibrary != null) {
                            File file = new File(findLibrary);
                            if (file.exists()) {
                                inputStreamFromApk = new FileInputStream(file);
                            } else {
                                File file2 = new File(findLibrary.split("\\.apk!")[0] + ".apk");
                                if (file2.exists()) {
                                    inputStreamFromApk = ApkUtils.getInputStreamFromApk(file2, str);
                                }
                            }
                            inputStream = inputStreamFromApk;
                        }
                    } else if (str.startsWith("assets/")) {
                        Log.d(DecompressableSoLoader.TAG, "get compressed data from assets.");
                        str = str.replace("assets/", "");
                        inputStream = ZeusTransformUtils.getResources(this.val$context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getAssets().open(str);
                    }
                } catch (IOException e) {
                    onCompressedDataError("Compressed data is broken by some unknown reason!", e);
                }
                if (inputStream != null) {
                    return inputStream;
                }
                Log.w(DecompressableSoLoader.TAG, "get input stream fail, fall back to apk!");
                return getLibraryInputStreamFromApk(this.val$context, str);
            }

            private InputStream getLibraryInputStreamFromApk(Context context2, String str) {
                String packageResourcePath = ((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageResourcePath();
                if (packageResourcePath == null) {
                    onCompressedDataError("Apk compressed data is not find.", null);
                    return null;
                }
                try {
                    return ApkUtils.getInputStreamFromApk(new File(packageResourcePath), str);
                } catch (IOException e) {
                    e.printStackTrace();
                    onCompressedDataError("Can not find valid compressed data file path!", e);
                    return null;
                }
            }

            private void onCompressedDataError(String str, Exception exc) {
                this.val$callback.onMetadataDecompressError(new MetadataError(4, "Can not find valid compressed data file path!", new CompressedDataBrokenException(str, exc)));
            }
        };
    }

    private LibraryDecompressCallback getDefaultCallback(LibraryDecompressCallback libraryDecompressCallback, String str, Metadata metadata, File[] fileArr) {
        return new LibraryDecompressCallback(this, (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, fileArr) { // from class: com.bytedance.android.sodecompress.DecompressableSoLoader.2
            final /* synthetic */ DecompressableSoLoader this$0;
            final /* synthetic */ LibraryDecompressCallback val$callback;
            final /* synthetic */ String val$completeLibName;
            final /* synthetic */ File[] val$shouldClean;

            {
                LibraryDecompressCallback libraryDecompressCallback2 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(r4, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$callback = libraryDecompressCallback2;
                this.val$completeLibName = str;
                this.val$shouldClean = fileArr;
            }

            @Override // com.bytedance.android.sodecompress.callback.LibraryDecompressCallback
            public void onLibraryDecompressComplete(String str2, String str3) {
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onLibraryDecompressComplete(str2, str3);
                }
                if (str2 == null || !str2.equals(this.val$completeLibName)) {
                    return;
                }
                System.load(str3);
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressComplete(String str2) {
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onMetadataDecompressComplete(str2);
                    Log.d(DecompressableSoLoader.TAG, "Metadata decompress complete.Put to dir: " + str2);
                }
                File[] fileArr2 = this.val$shouldClean;
                if (fileArr2 == null || fileArr2.length <= 0) {
                    return;
                }
                FileUtils.cleanUpDirAsync(fileArr2);
                Log.d(DecompressableSoLoader.TAG, "clean directories used for history: " + StringUtils.convertToString(this.val$shouldClean));
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressError(MetadataError metadataError) {
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onMetadataDecompressError(metadataError);
                }
                Log.e(DecompressableSoLoader.TAG, metadataError.toString());
            }
        };
    }

    private LibraryDecompressCallback getDecompressWrapperCallback(MetadataDecompressCallback metadataDecompressCallback) {
        return new LibraryDecompressCallback(this, (MetadataDecompressCallback) ZeusTransformUtils.wrapperContextForParams(metadataDecompressCallback, MetadataDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.sodecompress.DecompressableSoLoader.3
            final /* synthetic */ DecompressableSoLoader this$0;
            final /* synthetic */ MetadataDecompressCallback val$callback;

            @Override // com.bytedance.android.sodecompress.callback.LibraryDecompressCallback
            public void onLibraryDecompressComplete(String str, String str2) {
            }

            {
                MetadataDecompressCallback metadataDecompressCallback2 = (MetadataDecompressCallback) ZeusTransformUtils.wrapperContextForParams(r4, MetadataDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$callback = metadataDecompressCallback2;
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressComplete(String str) {
                MetadataDecompressCallback metadataDecompressCallback2 = this.val$callback;
                if (metadataDecompressCallback2 != null) {
                    metadataDecompressCallback2.onMetadataDecompressComplete(str);
                }
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressError(MetadataError metadataError) {
                MetadataDecompressCallback metadataDecompressCallback2 = this.val$callback;
                if (metadataDecompressCallback2 != null) {
                    metadataDecompressCallback2.onMetadataDecompressError(metadataError);
                }
            }
        };
    }

    private LibraryDecompressCallback getBaseCallback(LibraryDecompressCallback libraryDecompressCallback, Metadata metadata) {
        return new LibraryDecompressCallback(this, (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), metadata) { // from class: com.bytedance.android.sodecompress.DecompressableSoLoader.4
            final /* synthetic */ DecompressableSoLoader this$0;
            final /* synthetic */ LibraryDecompressCallback val$callback;
            final /* synthetic */ Metadata val$metadata;

            {
                LibraryDecompressCallback libraryDecompressCallback2 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(r4, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$callback = libraryDecompressCallback2;
                this.val$metadata = metadata;
            }

            @Override // com.bytedance.android.sodecompress.callback.LibraryDecompressCallback
            public void onLibraryDecompressComplete(String str, String str2) {
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onLibraryDecompressComplete(str, str2);
                }
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressComplete(String str) {
                synchronized (this.val$metadata) {
                    this.val$metadata.decompressedThisSession = true;
                }
                Log.d(DecompressableSoLoader.TAG, "Set decompressed flag at this session.");
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onMetadataDecompressComplete(str);
                }
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressError(MetadataError metadataError) {
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onMetadataDecompressError(metadataError);
                }
            }
        };
    }

    private LibraryDecompressCallback getSyncCallback(LibraryDecompressCallback libraryDecompressCallback, Metadata metadata) {
        return new LibraryDecompressCallback(this, (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), metadata) { // from class: com.bytedance.android.sodecompress.DecompressableSoLoader.5
            final /* synthetic */ DecompressableSoLoader this$0;
            final /* synthetic */ LibraryDecompressCallback val$callback;
            final /* synthetic */ Metadata val$metadata;

            {
                LibraryDecompressCallback libraryDecompressCallback2 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(r4, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$callback = libraryDecompressCallback2;
                this.val$metadata = metadata;
            }

            @Override // com.bytedance.android.sodecompress.callback.LibraryDecompressCallback
            public void onLibraryDecompressComplete(String str, String str2) {
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onLibraryDecompressComplete(str, str2);
                }
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressComplete(String str) {
                int i;
                ArrayList arrayList = new ArrayList();
                synchronized (this.this$0) {
                    this.val$metadata.decompressing = false;
                    if (!this.val$metadata.pendingLoad.isEmpty()) {
                        arrayList.addAll(this.val$metadata.pendingLoad);
                    }
                    this.val$metadata.pendingLoad.clear();
                }
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onMetadataDecompressComplete(str);
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Log.w(DecompressableSoLoader.TAG, "Have multi thread decompress! thread size: " + arrayList.size());
                for (i = 0; i < arrayList.size(); i++) {
                    Trouple trouple = (Trouple) ZeusTransformUtils.preCheckCast(arrayList.get(i), Trouple.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str2 = (String) ZeusTransformUtils.preCheckCast(trouple.getSecond(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    LibraryDecompressCallback libraryDecompressCallback3 = (LibraryDecompressCallback) ZeusTransformUtils.preCheckCast(trouple.getThird(), LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!StringUtils.isEmpty(str2)) {
                        this.this$0.loadLibrary(str2, libraryDecompressCallback3);
                    } else if (libraryDecompressCallback3 != null) {
                        libraryDecompressCallback3.onMetadataDecompressComplete(str);
                    }
                }
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressError(MetadataError metadataError) {
                int i;
                ArrayList arrayList = new ArrayList();
                synchronized (this.val$metadata) {
                    this.val$metadata.decompressing = false;
                    if (!this.val$metadata.pendingLoad.isEmpty()) {
                        arrayList.addAll(this.val$metadata.pendingLoad);
                    }
                    this.val$metadata.pendingLoad.clear();
                }
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onMetadataDecompressError(metadataError);
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                for (i = 0; i < arrayList.size(); i++) {
                    ((LibraryDecompressCallback) ZeusTransformUtils.preCheckCast(((Trouple) ZeusTransformUtils.preCheckCast(arrayList.get(i), Trouple.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getThird(), LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onMetadataDecompressError(metadataError);
                }
            }
        };
    }

    private LibraryDecompressCallback getLooperQuitCallback(LibraryDecompressCallback libraryDecompressCallback, HandlerThread handlerThread) {
        return new LibraryDecompressCallback(this, (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), handlerThread) { // from class: com.bytedance.android.sodecompress.DecompressableSoLoader.6
            final /* synthetic */ DecompressableSoLoader this$0;
            final /* synthetic */ LibraryDecompressCallback val$callback;
            final /* synthetic */ HandlerThread val$handlerThread;

            {
                LibraryDecompressCallback libraryDecompressCallback2 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(r4, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$callback = libraryDecompressCallback2;
                this.val$handlerThread = handlerThread;
            }

            @Override // com.bytedance.android.sodecompress.callback.LibraryDecompressCallback
            public void onLibraryDecompressComplete(String str, String str2) {
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onLibraryDecompressComplete(str, str2);
                }
                this.this$0.quitLoopIfNeeded(this.val$handlerThread);
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressComplete(String str) {
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onMetadataDecompressComplete(str);
                }
                this.this$0.quitLoopIfNeeded(this.val$handlerThread);
            }

            @Override // com.bytedance.android.sodecompress.callback.MetadataDecompressCallback
            public void onMetadataDecompressError(MetadataError metadataError) {
                LibraryDecompressCallback libraryDecompressCallback2 = this.val$callback;
                if (libraryDecompressCallback2 != null) {
                    libraryDecompressCallback2.onMetadataDecompressError(metadataError);
                }
                this.this$0.quitLoopIfNeeded(this.val$handlerThread);
            }
        };
    }

    private HandlerThread prepareLooperIfNeeded() {
        return new HandlerThread("so-decompress-handler");
    }

    private void startLoopIfNeeded(HandlerThread handlerThread) {
        if (handlerThread == null || handlerThread.isAlive() || handlerThread.isInterrupted()) {
            return;
        }
        handlerThread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void quitLoopIfNeeded(HandlerThread handlerThread) {
        if (handlerThread == null || !handlerThread.isAlive() || handlerThread.getLooper() == null) {
            return;
        }
        handlerThread.quit();
    }

    private boolean verifyDecompressedData(File file, String str) {
        return str.equals(Md5Utils.getMd5(file));
    }

    private String filterLibName(String str) {
        String[] split = str.split("/");
        if (split.length != 3) {
            throw new InvalidMetadataFileFormatException("Invalid file format while parse origin so name: " + str);
        }
        if (split[1].equals(this.supportAbi)) {
            return split[2];
        }
        return split[2];
    }
}
