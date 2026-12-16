package com.ss.ugc.effectplatform.cache;

import c.a.d.a.c;
import c.a.d.a.h;
import c.a.e.b;
import com.ss.ugc.effectplatform.algorithm.AlgorithmModelInfoMemoryCache;
import com.ss.ugc.effectplatform.algorithm.BuiltInResourceManager;
import com.ss.ugc.effectplatform.cache.disklrucache.DiskLruCache;
import com.ss.ugc.effectplatform.model.LocalModelInfo;
import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.FetchModelType;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.util.ModelNameProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.l;

/* compiled from: AlgorithmModelCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0003J\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011J\b\u0010\u0012\u001a\u00020\nH\u0014J \u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;", "Lcom/ss/ugc/effectplatform/cache/DiskLruCacheImpl;", "cacheDir", "", "appVersion", "", "builtInResourceManager", "Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;", "(Ljava/lang/String;ILcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;)V", "clearHistoryModel", "", "modelInfo", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "getLocalModelInfoByName", "Lcom/ss/ugc/effectplatform/model/LocalModelInfo;", "name", "getLocalModelInfoList", "", "onLruCacheCreate", "writeModel", "modelType", "Lcom/ss/ugc/effectplatform/model/algorithm/FetchModelType;", "modelStream", "Lbytekn/foundation/io/file/FileInputStream;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class AlgorithmModelCache extends DiskLruCacheImpl {
    private final BuiltInResourceManager b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlgorithmModelCache(String cacheDir, int i, BuiltInResourceManager builtInResourceManager) {
        super(cacheDir, i, 0, Long.MAX_VALUE, null, 20, null);
        l.d(cacheDir, "cacheDir");
        l.d(builtInResourceManager, "builtInResourceManager");
        this.b = builtInResourceManager;
    }

    @Override // com.ss.ugc.effectplatform.cache.DiskLruCacheImpl
    public void a() {
        super.a();
        AlgorithmModelInfoMemoryCache.b();
    }

    public final LocalModelInfo a(String name) {
        String str;
        String a;
        Set<String> a2;
        Object obj;
        l.d(name, "name");
        String a3 = DiskLruCache.a.a(name);
        DiskLruCache c = c();
        LocalModelInfo localModelInfo = null;
        if (c == null || (a2 = c.a()) == null) {
            str = null;
        } else {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (l.a((Object) ModelNameProcessor.a.a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")), (Object) a3)) {
                    break;
                }
            }
            str = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        }
        if (str == null) {
            return null;
        }
        DiskLruCache.d dVar = (DiskLruCache.d) ZeusTransformUtils.preCheckCast(null, DiskLruCache.d.class, "com.byted.broadcast.lite");
        try {
            try {
                DiskLruCache c2 = c();
                dVar = c2 != null ? c2.d(str) : null;
                if (dVar == null) {
                    return null;
                }
                h b = dVar.b(0);
                if (b != null && (a = b.a()) != null) {
                    localModelInfo = LocalModelInfo.a.a(a);
                }
                dVar.b();
                return localModelInfo;
            } catch (Exception e2) {
                b bVar = b.a;
                String message = e2.getMessage();
                if (message == null) {
                    message = "";
                }
                b.a(bVar, "DiskLruCache", message, (Throwable) null, 4, (Object) null);
                if (dVar != null) {
                    dVar.b();
                }
                return null;
            }
        } catch (Throwable th) {
            if (dVar != null) {
                dVar.b();
            }
            throw th;
        }
    }

    public final String a(FetchModelType modelType, ModelInfo modelInfo, c modelStream) {
        l.d(modelType, "modelType");
        l.d(modelInfo, "modelInfo");
        l.d(modelStream, "modelStream");
        a(modelInfo);
        String a = DiskLruCache.a.a(ModelNameProcessor.a.a(modelInfo));
        int i = b.a[modelType.ordinal()];
        if (i == 1) {
            ExtendedUrlModel file_url = modelInfo.getFile_url();
            return (String) ZeusTransformUtils.preCheckCast(DiskLruCacheImpl.a(this, a, modelStream, file_url != null ? file_url.getUri() : null, 0L, null, 24, null).a(), String.class, "com.byted.broadcast.lite");
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ExtendedUrlModel file_url2 = modelInfo.getFile_url();
        return (String) ZeusTransformUtils.preCheckCast(DiskLruCacheImpl.b(this, a, modelStream, file_url2 != null ? file_url2.getUri() : null, 0L, null, 24, null).a(), String.class, "com.byted.broadcast.lite");
    }

    public final Map<String, LocalModelInfo> b() {
        h b;
        String a;
        String str;
        Map<String, LocalModelInfo> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        try {
            List<String> c = this.b.c("model");
            if (c != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    List<String> c2 = this.b.c("model/" + str2);
                    if (c2 != null) {
                        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(c2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it2.hasNext()) {
                            String str3 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                            try {
                                str = ModelNameProcessor.a.a(str3);
                            } catch (Exception unused) {
                                str = "";
                            }
                            if (!l.a((Object) str, (Object) "")) {
                                String b2 = ModelNameProcessor.a.b(str3);
                                LocalModelInfo a2 = LocalModelInfo.a.a("");
                                a2.a(str);
                                a2.b(b2);
                                a2.a(true);
                                map.put(str, a2);
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            b.a.a("DiskLruCacheImpl", "getLocalModelInfoList built in error", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
        try {
            DiskLruCache c3 = c();
            Set<String> a3 = c3 != null ? c3.a() : null;
            if (a3 != null) {
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(a3, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it3.hasNext()) {
                    String str4 = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, "com.byted.broadcast.lite");
                    String a4 = ModelNameProcessor.a.a(str4);
                    DiskLruCache c4 = c();
                    DiskLruCache.d d2 = c4 != null ? c4.d(str4) : null;
                    if (d2 != null && (b = d2.b(0)) != null && (a = b.a()) != null) {
                        LocalModelInfo a5 = LocalModelInfo.a.a(a);
                        a5.a(false);
                        map.put(a4, a5);
                    }
                }
            }
            return map;
        } catch (Exception e3) {
            b.a.a("DiskLruCacheImpl", "error while getLocalModelInfoList", (Throwable) ZeusTransformUtils.preCheckCast(e3, Throwable.class, "com.byted.broadcast.lite"));
            return map;
        }
    }

    private final void a(ModelInfo modelInfo) {
        Set<String> a;
        String name = modelInfo.getName();
        if (name != null) {
            String a2 = DiskLruCache.a.a(name);
            DiskLruCache c = c();
            if (c == null || (a = c.a()) == null) {
                return;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (l.a((Object) ModelNameProcessor.a.a(str), (Object) a2)) {
                    d(str);
                }
            }
        }
    }
}
