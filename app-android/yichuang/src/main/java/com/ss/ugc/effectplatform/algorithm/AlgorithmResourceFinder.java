package com.ss.ugc.effectplatform.algorithm;

import com.ss.ugc.effectplatform.cache.AlgorithmModelCache;
import com.ss.ugc.effectplatform.listener.IModelDownloadEventListener;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.LoadedModelList;
import com.ss.ugc.effectplatform.model.LocalModelInfo;
import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.util.ModelNameProcessor;
import com.ss.ugc.effectplatform.util.TextUtils;
import com.ss.ugc.effectplatform.util.UriUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AlgorithmResourceFinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fH\u0014J\u0018\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0014J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001c\u001a\u00020\fJ \u0010\u001d\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/AlgorithmResourceFinder;", "", "algorithmModelCache", "Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;", "buildInAssetsManager", "Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;", "eventListener", "Lcom/ss/ugc/effectplatform/listener/IModelDownloadEventListener;", "(Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;Lcom/ss/ugc/effectplatform/listener/IModelDownloadEventListener;)V", "checkModelMd5", "", "nameStr", "", "businessId", "", "modelUri", "findResourceUri", "getBuiltInResourceUrl", "getEffectHandle", "", "isExactBuiltInResource", "isResourceAvailable", "onModelFound", "", "modelName", "onModelNotFound", "errorMessage", "readAssetFileAsString", "filePath", "realFindResourceUri", "dir", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.algorithm.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AlgorithmResourceFinder {
    public static final String MD5_ERROR = "asset://md5_error";
    public static final String NOT_FOUND = "asset://not_found";
    public static final String RESOURCE_MANAGER_NOT_INITIALIZED = "asset://not_initialized";
    public static final String TAG = "AlgorithmResourceFinder";
    private final AlgorithmModelCache algorithmModelCache;
    private final BuiltInResourceManager buildInAssetsManager;
    private final IModelDownloadEventListener eventListener;

    public long getEffectHandle() {
        return 0L;
    }

    public void onModelFound(String modelName) {
        l.d(modelName, "modelName");
    }

    public AlgorithmResourceFinder(AlgorithmModelCache algorithmModelCache, BuiltInResourceManager buildInAssetsManager, IModelDownloadEventListener iModelDownloadEventListener) {
        IModelDownloadEventListener iModelDownloadEventListener2 = (IModelDownloadEventListener) ZeusTransformUtils.wrapperContextForParams(iModelDownloadEventListener, IModelDownloadEventListener.class, "com.byted.broadcast.lite");
        l.d(algorithmModelCache, "algorithmModelCache");
        l.d(buildInAssetsManager, "buildInAssetsManager");
        this.algorithmModelCache = algorithmModelCache;
        this.buildInAssetsManager = buildInAssetsManager;
        this.eventListener = iModelDownloadEventListener2;
    }

    public String findResourceUri(String nameStr) {
        l.d(nameStr, "nameStr");
        String str = (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite");
        LocalModelInfo a = this.algorithmModelCache.a(ModelNameProcessor.a.a(nameStr));
        if (!(a != null)) {
            return isExactBuiltInResource(nameStr) ? getBuiltInResourceUrl(nameStr) : str;
        }
        UriUtil uriUtil = UriUtil.a;
        StringBuilder sb = new StringBuilder();
        sb.append("file://");
        sb.append(a != null ? a.getF1140g() : null);
        return uriUtil.a(sb.toString());
    }

    public final String realFindResourceUri(int businessId, String dir, String nameStr) {
        l.d(nameStr, "nameStr");
        c.a.e.b.a.a(TAG, "findResourceUri() called with nameStr = [" + nameStr + ']');
        String findResourceUri = findResourceUri(nameStr);
        try {
            if (checkModelMd5(nameStr, businessId, findResourceUri)) {
                return MD5_ERROR;
            }
        } catch (RuntimeException e2) {
            c.a.e.b.a.a(TAG, "findResourceUri called with nameStr = [" + nameStr + "], exception hanppens", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
        if (findResourceUri == null) {
            c.a.e.b.a(c.a.e.b.a, TAG, "findResourceUri called with nameStr = [" + nameStr + "], returned result: [asset://not_found]", (Throwable) null, 4, (Object) null);
            return NOT_FOUND;
        }
        c.a.e.b.a.a(TAG, "findResourceUri called with nameStr = [" + nameStr + "], returned result: [" + findResourceUri + ']');
        onModelFound(nameStr);
        return findResourceUri;
    }

    private final boolean checkModelMd5(String nameStr, int businessId, String modelUri) {
        if (modelUri != null && !isExactBuiltInResource(nameStr)) {
            String a = ModelNameProcessor.a.a(nameStr);
            String d2 = ModelNameProcessor.a.d(modelUri);
            ExtendedUrlModel extendedUrlModel = null;
            LoadedModelList b = ModelConfigArbiter.b(ModelConfigArbiter.a.b(), businessId, false, 2, null);
            if (b != null) {
                try {
                    extendedUrlModel = b.a(a);
                } catch (IllegalArgumentException e2) {
                    c.a.e.b.a.a(TAG, "model info not found in model list", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
                    ModelInfo a2 = ModelConfigArbiter.a(ModelConfigArbiter.a.b(), businessId, a, false, 4, null);
                    if (a2 != null) {
                        extendedUrlModel = a2.getFile_url();
                    }
                }
            }
            if (extendedUrlModel == null) {
                c.a.e.b.a(c.a.e.b.a, TAG, "expected model info not found in model list", (Throwable) null, 4, (Object) null);
                return false;
            }
            String uri = extendedUrlModel.getUri();
            if (!TextUtils.a.a(d2, uri)) {
                String str = nameStr + " md5 = " + d2 + " expectedMd5 = " + uri;
                c.a.e.b.a.a(TAG, "findResourceUri called with nameStr = [" + nameStr + "], asset://md5_error\n" + str);
                onModelNotFound(a, str);
                return true;
            }
        }
        return false;
    }

    public final boolean isResourceAvailable(String nameStr) {
        l.d(nameStr, "nameStr");
        String findResourceUri = findResourceUri(nameStr);
        return findResourceUri != null && (l.a((Object) findResourceUri, (Object) MD5_ERROR) ^ true) && (l.a((Object) findResourceUri, (Object) NOT_FOUND) ^ true);
    }

    public boolean isExactBuiltInResource(String nameStr) {
        l.d(nameStr, "nameStr");
        return this.buildInAssetsManager.a("model/" + nameStr);
    }

    public String getBuiltInResourceUrl(String nameStr) {
        l.d(nameStr, "nameStr");
        return "asset://model/" + nameStr;
    }

    public void onModelNotFound(String modelName, String errorMessage) {
        l.d(modelName, "modelName");
        l.d(errorMessage, "errorMessage");
        RuntimeException runtimeException = new RuntimeException("model not found neither in asset nor disk " + errorMessage);
        IModelDownloadEventListener iModelDownloadEventListener = this.eventListener;
        if (iModelDownloadEventListener != null) {
            iModelDownloadEventListener.a((Effect) null, (Exception) ZeusTransformUtils.preCheckCast(runtimeException, Exception.class, "com.byted.broadcast.lite"));
        }
    }

    public final String readAssetFileAsString(String filePath) {
        l.d(filePath, "filePath");
        return this.buildInAssetsManager.b(filePath);
    }
}
