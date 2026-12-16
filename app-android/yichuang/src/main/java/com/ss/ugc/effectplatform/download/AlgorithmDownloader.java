package com.ss.ugc.effectplatform.download;

import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.cache.AlgorithmModelCache;
import com.ss.ugc.effectplatform.download.DownloadManager;
import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.FetchModelType;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: AlgorithmDownloader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u0011\u001a\u00020\nH\u0002J\b\u0010\u0012\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/ss/ugc/effectplatform/download/AlgorithmDownloader;", "", "algorithmModelCache", "Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;", "netWorker", "Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;", "(Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;)V", "downloadManager", "Lcom/ss/ugc/effectplatform/download/DownloadManager;", "fetchModelType", "Lcom/ss/ugc/effectplatform/model/algorithm/FetchModelType;", "modelInfo", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "getNetWorker", "()Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;", "download", "", "getFetchModelType", "getModelInfo", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class AlgorithmDownloader {
    public static final a a = new a(null);
    private ModelInfo b;
    private FetchModelType c;

    /* renamed from: d, reason: collision with root package name */
    private DownloadManager f1117d;

    /* renamed from: e, reason: collision with root package name */
    private final AlgorithmModelCache f1118e;

    /* renamed from: f, reason: collision with root package name */
    private final INetworkClient f1119f;

    public AlgorithmDownloader(AlgorithmModelCache algorithmModelCache, INetworkClient iNetworkClient) {
        INetworkClient netWorker = (INetworkClient) ZeusTransformUtils.wrapperContextForParams(iNetworkClient, INetworkClient.class, "com.byted.broadcast.lite");
        l.d(algorithmModelCache, "algorithmModelCache");
        l.d(netWorker, "netWorker");
        this.f1118e = algorithmModelCache;
        this.f1119f = netWorker;
        this.f1117d = new DownloadManager.a().a(netWorker).a((IWriteDisk) ZeusTransformUtils.preCheckCast(new c(), IWriteDisk.class, "com.byted.broadcast.lite")).a(DownloadType.ALGORITHM).a();
    }

    /* compiled from: AlgorithmDownloader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/download/AlgorithmDownloader$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* compiled from: AlgorithmDownloader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/ss/ugc/effectplatform/download/AlgorithmDownloader$downloadManager$1", "Lcom/ss/ugc/effectplatform/download/IWriteDisk;", "execWrite", "", "inputStream", "Lbytekn/foundation/io/file/FileInputStream;", "contentLength", "", "listener", "Lcom/ss/ugc/effectplatform/download/DownloadListener;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.d.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c implements IWriteDisk {
        c() {
        }

        @Override // com.ss.ugc.effectplatform.download.IWriteDisk
        public String a(c.a.d.a.c inputStream, long j, DownloadListener downloadListener) {
            l.d(inputStream, "inputStream");
            return AlgorithmDownloader.this.f1118e.a(AlgorithmDownloader.this.a(), AlgorithmDownloader.this.b(), inputStream);
        }
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.Exception] */
    public final long a(ModelInfo modelInfo, FetchModelType fetchModelType) {
        List<String> zip_url_list;
        List<String> url_list;
        l.d(modelInfo, "modelInfo");
        l.d(fetchModelType, "fetchModelType");
        this.b = modelInfo;
        ExtendedUrlModel file_url = modelInfo.getFile_url();
        this.c = fetchModelType;
        if (file_url != null && (url_list = file_url.getUrl_list()) != null) {
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(url_list, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                this.c = FetchModelType.ZIP;
            }
        }
        if (file_url != null && (zip_url_list = file_url.getZip_url_list()) != null) {
            Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(zip_url_list, Collection.class, "com.byted.broadcast.lite");
            if (collection2 == null || collection2.isEmpty()) {
                this.c = FetchModelType.ORIGIN;
            }
        }
        ExtendedUrlModel file_url2 = modelInfo.getFile_url();
        List<String> url = file_url2 != null ? file_url2.getUrl(fetchModelType) : null;
        Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(url, Collection.class, "com.byted.broadcast.lite");
        if (collection3 == null || collection3.isEmpty()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("model " + modelInfo.getName() + " download url is empty! type: " + fetchModelType), Throwable.class, "com.byted.broadcast.lite"));
        }
        w.d dVar = new w.d();
        dVar.a = (Exception) ZeusTransformUtils.preCheckCast(null, Exception.class, "com.byted.broadcast.lite");
        Iterator<String> it = url.iterator();
        while (it.hasNext()) {
            long a2 = this.f1117d.a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), (DownloadListener) ZeusTransformUtils.preCheckCast(new b(dVar), DownloadListener.class, "com.byted.broadcast.lite"));
            if (a2 > 0) {
                return a2;
            }
        }
        Exception exc = (Exception) ZeusTransformUtils.preCheckCast(dVar.a, Exception.class, "com.byted.broadcast.lite");
        if (exc == null) {
            return -1L;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AlgorithmDownloader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"com/ss/ugc/effectplatform/download/AlgorithmDownloader$download$downloadFileSize$1", "Lcom/ss/ugc/effectplatform/download/DownloadListener;", "onFinish", "", "result", "Lcom/ss/ugc/effectplatform/download/DownloadResult;", "onProgress", "progress", "", "totalSize", "", "onStart", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements DownloadListener {
        final /* synthetic */ w.d a;

        @Override // com.ss.ugc.effectplatform.download.DownloadListener
        public void a() {
        }

        @Override // com.ss.ugc.effectplatform.download.DownloadListener
        public void a(int i, long j) {
        }

        b(w.d dVar) {
            this.a = dVar;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Exception] */
        @Override // com.ss.ugc.effectplatform.download.DownloadListener
        public void a(DownloadResult result) {
            l.d(result, "result");
            if (result.g()) {
                return;
            }
            this.a.a = result.getF1125f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FetchModelType a() {
        if (((AlgorithmDownloader) ZeusTransformUtils.preCheckCast(this, AlgorithmDownloader.class, "com.byted.broadcast.lite")).c == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("fetchModelType is required!"), Throwable.class, "com.byted.broadcast.lite"));
        }
        FetchModelType fetchModelType = this.c;
        if (fetchModelType == null) {
            l.c("fetchModelType");
        }
        return fetchModelType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModelInfo b() {
        if (((AlgorithmDownloader) ZeusTransformUtils.preCheckCast(this, AlgorithmDownloader.class, "com.byted.broadcast.lite")).b == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("modelInfo is required!"), Throwable.class, "com.byted.broadcast.lite"));
        }
        ModelInfo modelInfo = this.b;
        if (modelInfo == null) {
            l.c("modelInfo");
        }
        return modelInfo;
    }
}
