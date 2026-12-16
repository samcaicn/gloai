package com.airbnb.lottie;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.JsonReader;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.network.NetworkFetcher;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.parser.LottieCompositionParser;
import com.airbnb.lottie.utils.Utils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieCompositionFactory {
    private static final Map<String, LottieTask<LottieComposition>> taskCache = new ConcurrentHashMap();
    private static boolean sComponentCallbackRegistered = false;
    private static ComponentCallbacks2 sComponentCallback = new ComponentCallbacks2() { // from class: com.airbnb.lottie.LottieCompositionFactory.1
        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            LottieCompositionFactory.clearCache();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            if (i == 5 || i == 10 || i == 40) {
                LottieCompositionFactory.clearCache();
            }
        }
    };

    private LottieCompositionFactory() {
    }

    public static void setMaxCacheSize(int i) {
        LottieCompositionCache.getInstance().resize(i);
    }

    public static void clearCache() {
        OptConfig.traceClearCache();
        if (OptConfig.AB.optSwitch) {
            taskCache.clear();
            LottieCompositionCache.getInstance().clear();
        }
    }

    public static void checkAndRegisterLowMemoryListener(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (sComponentCallbackRegistered) {
            return;
        }
        sComponentCallbackRegistered = true;
        if (!OptConfig.AB.optClearCache || context2 == null) {
            return;
        }
        ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).registerComponentCallbacks(sComponentCallback);
    }

    public static LottieTask<LottieComposition> fromUrl(Context context, String str) {
        return NetworkFetcher.fetch((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
    }

    public static LottieResult<LottieComposition> fromUrlSync(Context context, String str) {
        return NetworkFetcher.fetchSync((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
    }

    public static LottieTask<LottieComposition> fromAsset(Context context, String str) {
        return cache(str, new Callable<LottieResult<LottieComposition>>((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str) { // from class: com.airbnb.lottie.LottieCompositionFactory.2
            final /* synthetic */ Context val$appContext;
            final /* synthetic */ String val$fileName;

            {
                this.val$appContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(r3, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
                this.val$fileName = str;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public LottieResult<LottieComposition> call() {
                return LottieCompositionFactory.fromAssetSync(this.val$appContext, this.val$fileName);
            }
        });
    }

    public static LottieResult<LottieComposition> fromAssetSync(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            String str2 = "asset_" + str;
            if (str.endsWith(".zip")) {
                return fromZipStreamSync(new ZipInputStream(context2.getAssets().open(str)), str2);
            }
            return fromJsonInputStreamSync(context2.getAssets().open(str), str2);
        } catch (IOException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    public static LottieTask<LottieComposition> fromRawRes(Context context, int i) {
        return cache(rawResCacheKey(i), new Callable<LottieResult<LottieComposition>>((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i) { // from class: com.airbnb.lottie.LottieCompositionFactory.3
            final /* synthetic */ Context val$appContext;
            final /* synthetic */ int val$rawRes;

            {
                this.val$appContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(r3, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
                this.val$rawRes = i;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public LottieResult<LottieComposition> call() throws Exception {
                return LottieCompositionFactory.fromRawResSync(this.val$appContext, this.val$rawRes);
            }
        });
    }

    public static LottieResult<LottieComposition> fromRawResSync(Context context, int i) {
        try {
            return fromJsonInputStreamSync(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").openRawResource(i), rawResCacheKey(i));
        } catch (Resources.NotFoundException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    private static String rawResCacheKey(int i) {
        return "rawRes_" + i;
    }

    public static LottieTask<LottieComposition> fromJsonInputStream(final InputStream inputStream, final String str) {
        return cache(str, new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public LottieResult<LottieComposition> call() throws Exception {
                return LottieCompositionFactory.fromJsonInputStreamSync(inputStream, str);
            }
        });
    }

    public static LottieResult<LottieComposition> fromJsonInputStreamSync(InputStream inputStream, String str) {
        return fromJsonInputStreamSync(inputStream, str, true);
    }

    private static LottieResult<LottieComposition> fromJsonInputStreamSync(InputStream inputStream, String str, boolean z) {
        try {
            return fromJsonReaderSync(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                Utils.closeQuietly(inputStream);
            }
        }
    }

    @Deprecated
    public static LottieTask<LottieComposition> fromJson(final JSONObject jSONObject, final String str) {
        return cache(str, new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public LottieResult<LottieComposition> call() throws Exception {
                return LottieCompositionFactory.fromJsonSync(jSONObject, str);
            }
        });
    }

    @Deprecated
    public static LottieResult<LottieComposition> fromJsonSync(JSONObject jSONObject, String str) {
        return fromJsonStringSync(jSONObject.toString(), str);
    }

    public static LottieTask<LottieComposition> fromJsonString(final String str, final String str2) {
        return cache(str2, new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public LottieResult<LottieComposition> call() throws Exception {
                return LottieCompositionFactory.fromJsonStringSync(str, str2);
            }
        });
    }

    public static LottieResult<LottieComposition> fromJsonStringSync(String str, String str2) {
        return fromJsonReaderSync(new JsonReader(new StringReader(str)), str2);
    }

    public static LottieTask<LottieComposition> fromJsonReader(final JsonReader jsonReader, final String str) {
        return cache(str, new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public LottieResult<LottieComposition> call() throws Exception {
                return LottieCompositionFactory.fromJsonReaderSync(jsonReader, str);
            }
        });
    }

    public static LottieResult<LottieComposition> fromJsonReaderSync(JsonReader jsonReader, String str) {
        try {
            LottieComposition parse = LottieCompositionParser.parse(jsonReader);
            LottieCompositionCache.getInstance().put(str, parse);
            return new LottieResult<>(parse);
        } catch (Exception e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    public static LottieTask<LottieComposition> fromZipStream(final ZipInputStream zipInputStream, final String str) {
        return cache(str, new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public LottieResult<LottieComposition> call() throws Exception {
                return LottieCompositionFactory.fromZipStreamSync(zipInputStream, str);
            }
        });
    }

    public static LottieResult<LottieComposition> fromZipStreamSync(ZipInputStream zipInputStream, String str) {
        try {
            return fromZipStreamSyncInternal(zipInputStream, str);
        } finally {
            Utils.closeQuietly(zipInputStream);
        }
    }

    private static LottieResult<LottieComposition> fromZipStreamSyncInternal(ZipInputStream zipInputStream, String str) {
        HashMap hashMap = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            LottieComposition lottieComposition = null;
            while (nextEntry != null) {
                if (nextEntry.getName().contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    lottieComposition = (LottieComposition) ZeusTransformUtils.preCheckCast(fromJsonInputStreamSync(zipInputStream, str, false).getValue(), LottieComposition.class, "com.byted.broadcast.lite");
                } else if (nextEntry.getName().contains(".png")) {
                    hashMap.put(nextEntry.getName().split("/")[r1.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (lottieComposition == null) {
                return new LottieResult<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                LottieImageAsset findImageAssetForFileName = findImageAssetForFileName(lottieComposition, (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"));
                if (findImageAssetForFileName != null) {
                    if (OptConfig.AB.optSwitch) {
                        findImageAssetForFileName.setBitmap(Utils.resizeBitmapIfNeeded((Bitmap) ZeusTransformUtils.preCheckCast(entry.getValue(), Bitmap.class, "com.byted.broadcast.lite"), findImageAssetForFileName.getWidth(), findImageAssetForFileName.getHeight(), findImageAssetForFileName));
                    } else {
                        findImageAssetForFileName.setBitmap((Bitmap) ZeusTransformUtils.preCheckCast(entry.getValue(), Bitmap.class, "com.byted.broadcast.lite"));
                    }
                }
            }
            Iterator<Map.Entry<String, LottieImageAsset>> it2 = lottieComposition.getImages().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (((LottieImageAsset) ZeusTransformUtils.preCheckCast(entry2.getValue(), LottieImageAsset.class, "com.byted.broadcast.lite")).getBitmap() == null) {
                    return new LottieResult<>((Throwable) new IllegalStateException("There is no image for " + ((LottieImageAsset) ZeusTransformUtils.preCheckCast(entry2.getValue(), LottieImageAsset.class, "com.byted.broadcast.lite")).getFileName()));
                }
            }
            LottieCompositionCache.getInstance().put(str, lottieComposition);
            return new LottieResult<>(lottieComposition);
        } catch (IOException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    private static LottieImageAsset findImageAssetForFileName(LottieComposition lottieComposition, String str) {
        Iterator<LottieImageAsset> it = lottieComposition.getImages().values().iterator();
        while (it.hasNext()) {
            LottieImageAsset lottieImageAsset = (LottieImageAsset) ZeusTransformUtils.preCheckCast(it.next(), LottieImageAsset.class, "com.byted.broadcast.lite");
            if (lottieImageAsset.getFileName().equals(str)) {
                return lottieImageAsset;
            }
        }
        return null;
    }

    private static LottieTask<LottieComposition> cache(final String str, Callable<LottieResult<LottieComposition>> callable) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        final LottieComposition lottieComposition = str == null ? null : LottieCompositionCache.getInstance().get(str);
        if (lottieComposition != null) {
            return new LottieTask<>(new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.9
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public LottieResult<LottieComposition> call() {
                    return new LottieResult<>(LottieComposition.this);
                }
            });
        }
        if (str != null) {
            Map<String, LottieTask<LottieComposition>> map = taskCache;
            if (map.containsKey(str)) {
                return (LottieTask) ZeusTransformUtils.preCheckCast(map.get(str), LottieTask.class, "com.byted.broadcast.lite");
            }
        }
        LottieTask<LottieComposition> lottieTask = new LottieTask<>(callable2);
        if (str != null) {
            lottieTask.addListener(new LottieListener<LottieComposition>() { // from class: com.airbnb.lottie.LottieCompositionFactory.10
                @Override // com.airbnb.lottie.LottieListener
                public /* synthetic */ void onResult(LottieComposition lottieComposition2) {
                    onResult2((LottieComposition) ZeusTransformUtils.preCheckCast(lottieComposition2, LottieComposition.class, "com.byted.broadcast.lite"));
                }

                /* renamed from: onResult, reason: avoid collision after fix types in other method */
                public void onResult2(LottieComposition lottieComposition2) {
                    LottieCompositionFactory.taskCache.remove(str);
                }
            });
            lottieTask.addFailureListener(new LottieListener<Throwable>() { // from class: com.airbnb.lottie.LottieCompositionFactory.11
                @Override // com.airbnb.lottie.LottieListener
                public /* synthetic */ void onResult(Throwable th) {
                    onResult2((Throwable) ZeusTransformUtils.preCheckCast(th, Throwable.class, "com.byted.broadcast.lite"));
                }

                /* renamed from: onResult, reason: avoid collision after fix types in other method */
                public void onResult2(Throwable th) {
                    LottieCompositionFactory.taskCache.remove(str);
                }
            });
            taskCache.put(str, lottieTask);
        }
        return lottieTask;
    }

    public static String getCurCacheList() {
        StringBuilder sb = new StringBuilder();
        sb.append(LottieCompositionCache.getInstance().getCacheSet());
        Map<String, LottieTask<LottieComposition>> map = taskCache;
        if (map != null) {
            sb.append(" /---/ ");
            sb.append(map.keySet().toString());
        }
        return sb.toString();
    }

    public static void fromJsonFileAsync(String str, String str2, ImageAssetDelegateAsync imageAssetDelegateAsync, CompositionReadyListener compositionReadyListener) {
        ImageAssetDelegateAsync imageAssetDelegateAsync2 = (ImageAssetDelegateAsync) ZeusTransformUtils.wrapperContextForParams(imageAssetDelegateAsync, ImageAssetDelegateAsync.class, "com.byted.broadcast.lite");
        CompositionReadyListener compositionReadyListener2 = (CompositionReadyListener) ZeusTransformUtils.wrapperContextForParams(compositionReadyListener, CompositionReadyListener.class, "com.byted.broadcast.lite");
        LottieComposition lottieComposition = LottieCompositionCache.getInstance().get(str2);
        if (checkComposition(lottieComposition)) {
            compositionReadyListener2.onCompositionReady(lottieComposition);
        } else {
            LottieTask.EXECUTOR.execute(new LottieTaskRunnable(imageAssetDelegateAsync2, compositionReadyListener2, null, str, str2) { // from class: com.airbnb.lottie.LottieCompositionFactory.12
                final /* synthetic */ String val$cacheKey;
                final /* synthetic */ String val$filePath;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    /*
                        r2 = this;
                        java.lang.Class<com.airbnb.lottie.ImageAssetDelegateAsync> r0 = com.airbnb.lottie.ImageAssetDelegateAsync.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                        com.airbnb.lottie.ImageAssetDelegateAsync r3 = (com.airbnb.lottie.ImageAssetDelegateAsync) r3
                        java.lang.Class<com.airbnb.lottie.CompositionReadyListener> r0 = com.airbnb.lottie.CompositionReadyListener.class
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                        com.airbnb.lottie.CompositionReadyListener r4 = (com.airbnb.lottie.CompositionReadyListener) r4
                        java.lang.Class<android.content.Context> r0 = android.content.Context.class
                        java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                        android.content.Context r5 = (android.content.Context) r5
                        r2.val$filePath = r6
                        r2.val$cacheKey = r7
                        r2.<init>(r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieCompositionFactory.AnonymousClass12.<init>(com.airbnb.lottie.ImageAssetDelegateAsync, com.airbnb.lottie.CompositionReadyListener, android.content.Context, java.lang.String, java.lang.String):void");
                }

                @Override // java.lang.Runnable
                public void run() {
                    LottieCompositionFactory.fromJsonFileAsyncInternal(this.val$filePath, this.val$cacheKey, this.weakDelegate, this.weakListener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fromJsonFileAsyncInternal(String str, String str2, WeakReference<ImageAssetDelegateAsync> weakReference, WeakReference<CompositionReadyListener> weakReference2) {
        if (weakReference.get() == null || weakReference2.get() == null) {
            return;
        }
        ImageAssetDelegateAsync imageAssetDelegateAsync = (ImageAssetDelegateAsync) ZeusTransformUtils.preCheckCast(weakReference.get(), ImageAssetDelegateAsync.class, "com.byted.broadcast.lite");
        CompositionReadyListener compositionReadyListener = (CompositionReadyListener) ZeusTransformUtils.preCheckCast(weakReference2.get(), CompositionReadyListener.class, "com.byted.broadcast.lite");
        try {
            LottieComposition lottieComposition = (LottieComposition) ZeusTransformUtils.preCheckCast(fromJsonInputStreamSync(new FileInputStream(new File(str)), str2, true).getValue(), LottieComposition.class, "com.byted.broadcast.lite");
            if (lottieComposition == null) {
                compositionReadyListener.onCompositionFailed("fromJsonFileAsyncInternal Unable to parse composition and composition is null");
            } else {
                prepareBitmapForComposition(lottieComposition, imageAssetDelegateAsync, new CompositionReadyListener(str2, compositionReadyListener) { // from class: com.airbnb.lottie.LottieCompositionFactory.13
                    final /* synthetic */ String val$cacheKey;
                    final /* synthetic */ CompositionReadyListener val$listener;

                    {
                        this.val$listener = (CompositionReadyListener) ZeusTransformUtils.wrapperContextForParams(compositionReadyListener, CompositionReadyListener.class, "com.byted.broadcast.lite");
                    }

                    @Override // com.airbnb.lottie.CompositionReadyListener
                    public void onCompositionReady(LottieComposition lottieComposition2) {
                        LottieCompositionCache.getInstance().put(this.val$cacheKey, lottieComposition2);
                        this.val$listener.onCompositionReady(lottieComposition2);
                    }

                    @Override // com.airbnb.lottie.CompositionReadyListener
                    public void onCompositionFailed(String str3) {
                        this.val$listener.onCompositionFailed(str3);
                    }
                });
            }
        } catch (Exception e) {
            compositionReadyListener.onCompositionFailed("fromJsonFileAsyncInternal Unable to parse composition. Error msg is " + e.toString());
        }
    }

    public static void fromJsonAssetAsync(Context context, String str, String str2, ImageAssetDelegateAsync imageAssetDelegateAsync, CompositionReadyListener compositionReadyListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ImageAssetDelegateAsync imageAssetDelegateAsync2 = (ImageAssetDelegateAsync) ZeusTransformUtils.wrapperContextForParams(imageAssetDelegateAsync, ImageAssetDelegateAsync.class, "com.byted.broadcast.lite");
        CompositionReadyListener compositionReadyListener2 = (CompositionReadyListener) ZeusTransformUtils.wrapperContextForParams(compositionReadyListener, CompositionReadyListener.class, "com.byted.broadcast.lite");
        LottieComposition lottieComposition = LottieCompositionCache.getInstance().get(str2);
        if (checkComposition(lottieComposition)) {
            compositionReadyListener2.onCompositionReady(lottieComposition);
        } else {
            LottieTask.EXECUTOR.execute(new LottieTaskRunnable(imageAssetDelegateAsync2, compositionReadyListener2, context2, str, str2) { // from class: com.airbnb.lottie.LottieCompositionFactory.14
                final /* synthetic */ String val$asset;
                final /* synthetic */ String val$cacheKey;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    /*
                        r2 = this;
                        java.lang.Class<com.airbnb.lottie.ImageAssetDelegateAsync> r0 = com.airbnb.lottie.ImageAssetDelegateAsync.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                        com.airbnb.lottie.ImageAssetDelegateAsync r3 = (com.airbnb.lottie.ImageAssetDelegateAsync) r3
                        java.lang.Class<com.airbnb.lottie.CompositionReadyListener> r0 = com.airbnb.lottie.CompositionReadyListener.class
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                        com.airbnb.lottie.CompositionReadyListener r4 = (com.airbnb.lottie.CompositionReadyListener) r4
                        java.lang.Class<android.content.Context> r0 = android.content.Context.class
                        java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                        android.content.Context r5 = (android.content.Context) r5
                        r2.val$asset = r6
                        r2.val$cacheKey = r7
                        r2.<init>(r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieCompositionFactory.AnonymousClass14.<init>(com.airbnb.lottie.ImageAssetDelegateAsync, com.airbnb.lottie.CompositionReadyListener, android.content.Context, java.lang.String, java.lang.String):void");
                }

                @Override // java.lang.Runnable
                public void run() {
                    LottieCompositionFactory.fromJsonAssetAsyncInternal(this.weakCtx, this.val$asset, this.val$cacheKey, this.weakDelegate, this.weakListener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fromJsonAssetAsyncInternal(WeakReference<Context> weakReference, String str, String str2, WeakReference<ImageAssetDelegateAsync> weakReference2, WeakReference<CompositionReadyListener> weakReference3) {
        if (weakReference.get() == null || weakReference2.get() == null || weakReference3.get() == null) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite");
        CompositionReadyListener compositionReadyListener = (CompositionReadyListener) ZeusTransformUtils.preCheckCast(weakReference3.get(), CompositionReadyListener.class, "com.byted.broadcast.lite");
        ImageAssetDelegateAsync imageAssetDelegateAsync = (ImageAssetDelegateAsync) ZeusTransformUtils.preCheckCast(weakReference2.get(), ImageAssetDelegateAsync.class, "com.byted.broadcast.lite");
        try {
            LottieComposition lottieComposition = (LottieComposition) ZeusTransformUtils.preCheckCast(fromAssetSync(context, str).getValue(), LottieComposition.class, "com.byted.broadcast.lite");
            if (lottieComposition == null) {
                compositionReadyListener.onCompositionFailed("fromJsonAssetSyncInternal Unable to parse composition and composition is null");
            } else {
                prepareBitmapForComposition(lottieComposition, imageAssetDelegateAsync, new CompositionReadyListener(str2, compositionReadyListener) { // from class: com.airbnb.lottie.LottieCompositionFactory.15
                    final /* synthetic */ String val$cacheKey;
                    final /* synthetic */ CompositionReadyListener val$listener;

                    {
                        this.val$listener = (CompositionReadyListener) ZeusTransformUtils.wrapperContextForParams(compositionReadyListener, CompositionReadyListener.class, "com.byted.broadcast.lite");
                    }

                    @Override // com.airbnb.lottie.CompositionReadyListener
                    public void onCompositionReady(LottieComposition lottieComposition2) {
                        LottieCompositionCache.getInstance().put(this.val$cacheKey, lottieComposition2);
                        this.val$listener.onCompositionReady(lottieComposition2);
                    }

                    @Override // com.airbnb.lottie.CompositionReadyListener
                    public void onCompositionFailed(String str3) {
                        this.val$listener.onCompositionFailed(str3);
                    }
                });
            }
        } catch (Exception e) {
            compositionReadyListener.onCompositionFailed("load composition failed from asset. " + e.getMessage());
        }
    }

    public static void fromJsonStringAsync(String str, String str2, ImageAssetDelegateAsync imageAssetDelegateAsync, CompositionReadyListener compositionReadyListener) {
        ImageAssetDelegateAsync imageAssetDelegateAsync2 = (ImageAssetDelegateAsync) ZeusTransformUtils.wrapperContextForParams(imageAssetDelegateAsync, ImageAssetDelegateAsync.class, "com.byted.broadcast.lite");
        CompositionReadyListener compositionReadyListener2 = (CompositionReadyListener) ZeusTransformUtils.wrapperContextForParams(compositionReadyListener, CompositionReadyListener.class, "com.byted.broadcast.lite");
        LottieComposition lottieComposition = LottieCompositionCache.getInstance().get(str2);
        if (checkComposition(lottieComposition)) {
            compositionReadyListener2.onCompositionReady(lottieComposition);
        } else {
            LottieTask.EXECUTOR.execute(new LottieTaskRunnable(imageAssetDelegateAsync2, compositionReadyListener2, null, str, str2) { // from class: com.airbnb.lottie.LottieCompositionFactory.16
                final /* synthetic */ String val$cacheKey;
                final /* synthetic */ String val$json;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    /*
                        r2 = this;
                        java.lang.Class<com.airbnb.lottie.ImageAssetDelegateAsync> r0 = com.airbnb.lottie.ImageAssetDelegateAsync.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                        com.airbnb.lottie.ImageAssetDelegateAsync r3 = (com.airbnb.lottie.ImageAssetDelegateAsync) r3
                        java.lang.Class<com.airbnb.lottie.CompositionReadyListener> r0 = com.airbnb.lottie.CompositionReadyListener.class
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                        com.airbnb.lottie.CompositionReadyListener r4 = (com.airbnb.lottie.CompositionReadyListener) r4
                        java.lang.Class<android.content.Context> r0 = android.content.Context.class
                        java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                        android.content.Context r5 = (android.content.Context) r5
                        r2.val$json = r6
                        r2.val$cacheKey = r7
                        r2.<init>(r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieCompositionFactory.AnonymousClass16.<init>(com.airbnb.lottie.ImageAssetDelegateAsync, com.airbnb.lottie.CompositionReadyListener, android.content.Context, java.lang.String, java.lang.String):void");
                }

                @Override // java.lang.Runnable
                public void run() {
                    LottieCompositionFactory.fromJsonStringAsyncInternal(this.val$json, this.val$cacheKey, this.weakDelegate, this.weakListener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fromJsonStringAsyncInternal(String str, String str2, WeakReference<ImageAssetDelegateAsync> weakReference, WeakReference<CompositionReadyListener> weakReference2) {
        if (weakReference.get() == null || weakReference2.get() == null) {
            return;
        }
        CompositionReadyListener compositionReadyListener = (CompositionReadyListener) ZeusTransformUtils.preCheckCast(weakReference2.get(), CompositionReadyListener.class, "com.byted.broadcast.lite");
        try {
            prepareBitmapForComposition(LottieCompositionParser.parse(new JsonReader(new StringReader(str))), (ImageAssetDelegateAsync) ZeusTransformUtils.preCheckCast(weakReference.get(), ImageAssetDelegateAsync.class, "com.byted.broadcast.lite"), new CompositionReadyListener(str2, compositionReadyListener) { // from class: com.airbnb.lottie.LottieCompositionFactory.17
                final /* synthetic */ String val$cacheKey;
                final /* synthetic */ CompositionReadyListener val$listener;

                {
                    this.val$listener = (CompositionReadyListener) ZeusTransformUtils.wrapperContextForParams(compositionReadyListener, CompositionReadyListener.class, "com.byted.broadcast.lite");
                }

                @Override // com.airbnb.lottie.CompositionReadyListener
                public void onCompositionReady(LottieComposition lottieComposition) {
                    LottieCompositionCache.getInstance().put(this.val$cacheKey, lottieComposition);
                    this.val$listener.onCompositionReady(lottieComposition);
                }

                @Override // com.airbnb.lottie.CompositionReadyListener
                public void onCompositionFailed(String str3) {
                    this.val$listener.onCompositionFailed(str3);
                }
            });
        } finally {
            try {
            } finally {
            }
        }
    }

    private static void prepareBitmapForComposition(LottieComposition lottieComposition, ImageAssetDelegateAsync imageAssetDelegateAsync, CompositionReadyListener compositionReadyListener) {
        ImageAssetDelegateAsync imageAssetDelegateAsync2 = (ImageAssetDelegateAsync) ZeusTransformUtils.wrapperContextForParams(imageAssetDelegateAsync, ImageAssetDelegateAsync.class, "com.byted.broadcast.lite");
        CompositionReadyListener compositionReadyListener2 = (CompositionReadyListener) ZeusTransformUtils.wrapperContextForParams(compositionReadyListener, CompositionReadyListener.class, "com.byted.broadcast.lite");
        if (lottieComposition.getImages() == null || lottieComposition.getImages().size() == 0) {
            lottieComposition.setBitmapReady(true);
            compositionReadyListener2.onCompositionReady(lottieComposition);
            return;
        }
        if (lottieComposition.getImages() != null) {
            AtomicInteger atomicInteger = new AtomicInteger(lottieComposition.getImages().size());
            Iterator<Map.Entry<String, LottieImageAsset>> it = lottieComposition.getImages().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (imageAssetDelegateAsync2 != null) {
                    LottieImageAsset lottieImageAsset = (LottieImageAsset) ZeusTransformUtils.preCheckCast(entry.getValue(), LottieImageAsset.class, "com.byted.broadcast.lite");
                    if ("%s".equals(lottieImageAsset.getFileName())) {
                        lottieComposition.setNeedPolyfill(true);
                        if (atomicInteger.decrementAndGet() == 0) {
                            lottieComposition.setBitmapReady(true);
                            compositionReadyListener2.onCompositionReady(lottieComposition);
                        }
                    } else {
                        imageAssetDelegateAsync2.fetchBitmapAsync(lottieImageAsset, new LottieCallback<Bitmap>(atomicInteger, lottieComposition, compositionReadyListener2) { // from class: com.airbnb.lottie.LottieCompositionFactory.18
                            final /* synthetic */ AtomicInteger val$ai;
                            final /* synthetic */ LottieComposition val$composition;
                            final /* synthetic */ CompositionReadyListener val$listener;

                            {
                                this.val$listener = (CompositionReadyListener) ZeusTransformUtils.wrapperContextForParams(compositionReadyListener2, CompositionReadyListener.class, "com.byted.broadcast.lite");
                            }

                            @Override // com.airbnb.lottie.LottieCallback
                            public /* synthetic */ void onSuccess(Bitmap bitmap) {
                                onSuccess2((Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, "com.byted.broadcast.lite"));
                            }

                            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                            public void onSuccess2(Bitmap bitmap) {
                                LottieImageAsset.this.setBitmap(bitmap);
                                if (this.val$ai.decrementAndGet() == 0) {
                                    this.val$composition.setBitmapReady(true);
                                    this.val$listener.onCompositionReady(this.val$composition);
                                }
                            }

                            @Override // com.airbnb.lottie.LottieCallback
                            public void onFailed() {
                                this.val$composition.setBitmapReady(false);
                                this.val$listener.onCompositionFailed("");
                            }
                        });
                    }
                }
            }
        }
    }

    private static boolean checkComposition(LottieComposition lottieComposition) {
        if (lottieComposition == null) {
            return false;
        }
        Iterator<Map.Entry<String, LottieImageAsset>> it = lottieComposition.getImages().entrySet().iterator();
        while (it.hasNext()) {
            if (((LottieImageAsset) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), LottieImageAsset.class, "com.byted.broadcast.lite")).getBitmap() == null) {
                return false;
            }
        }
        return true;
    }
}
