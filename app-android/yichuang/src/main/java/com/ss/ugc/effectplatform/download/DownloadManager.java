package com.ss.ugc.effectplatform.download;

import c.a.d.a.c;
import c.a.d.a.j;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.exception.CurrentEditingException;
import com.ss.ugc.effectplatform.exception.MD5Exception;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.exception.UnzipException;
import com.ss.ugc.effectplatform.exception.UrlNotExistException;
import com.ss.ugc.effectplatform.util.FileUtils;
import com.ss.ugc.effectplatform.util.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;

/* compiled from: DownloadManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B+\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0010H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/ss/ugc/effectplatform/download/DownloadManager;", "", "networkClient", "Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;", "writeDisk", "Lcom/ss/ugc/effectplatform/download/IWriteDisk;", "unZipper", "Lcom/ss/ugc/effectplatform/download/IUnZipper;", "downloadType", "Lcom/ss/ugc/effectplatform/download/DownloadType;", "(Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;Lcom/ss/ugc/effectplatform/download/IWriteDisk;Lcom/ss/ugc/effectplatform/download/IUnZipper;Lcom/ss/ugc/effectplatform/download/DownloadType;)V", "checkDownloadUrlValid", "", "downloadUrl", "", "download", "", "listener", "Lcom/ss/ugc/effectplatform/download/DownloadListener;", "printLog", "", "stepStr", "costMills", "Builder", "Companion", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DownloadManager {
    public static final b a = new b(null);
    private INetworkClient b;
    private IWriteDisk c;

    /* renamed from: d, reason: collision with root package name */
    private IUnZipper f1120d;

    /* renamed from: e, reason: collision with root package name */
    private DownloadType f1121e;

    private DownloadManager(INetworkClient iNetworkClient, IWriteDisk iWriteDisk, IUnZipper iUnZipper, DownloadType downloadType) {
        INetworkClient iNetworkClient2 = (INetworkClient) ZeusTransformUtils.wrapperContextForParams(iNetworkClient, INetworkClient.class, "com.byted.broadcast.lite");
        IWriteDisk iWriteDisk2 = (IWriteDisk) ZeusTransformUtils.wrapperContextForParams(iWriteDisk, IWriteDisk.class, "com.byted.broadcast.lite");
        IUnZipper iUnZipper2 = (IUnZipper) ZeusTransformUtils.wrapperContextForParams(iUnZipper, IUnZipper.class, "com.byted.broadcast.lite");
        this.b = iNetworkClient2;
        this.c = iWriteDisk2;
        this.f1120d = iUnZipper2;
        this.f1121e = downloadType;
    }

    public /* synthetic */ DownloadManager(INetworkClient iNetworkClient, IWriteDisk iWriteDisk, IUnZipper iUnZipper, DownloadType downloadType, g gVar) {
        this((INetworkClient) ZeusTransformUtils.wrapperContextForParams(iNetworkClient, INetworkClient.class, "com.byted.broadcast.lite"), (IWriteDisk) ZeusTransformUtils.wrapperContextForParams(iWriteDisk, IWriteDisk.class, "com.byted.broadcast.lite"), (IUnZipper) ZeusTransformUtils.wrapperContextForParams(iUnZipper, IUnZipper.class, "com.byted.broadcast.lite"), downloadType);
    }

    /* compiled from: DownloadManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/download/DownloadManager$Companion;", "", "()V", "TAG", "", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.d.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    public final long a(String downloadUrl, DownloadListener downloadListener) {
        DownloadListener downloadListener2 = (DownloadListener) ZeusTransformUtils.wrapperContextForParams(downloadListener, DownloadListener.class, "com.byted.broadcast.lite");
        l.d(downloadUrl, "downloadUrl");
        c.a.e.b.a.a("DownloadManager", "downloadUrl=" + downloadUrl + " start");
        DownloadResult downloadResult = new DownloadResult();
        long a2 = c.a.b.a.a.a.a();
        if (a(downloadUrl)) {
            if (downloadListener2 != null) {
                downloadListener2.a();
            }
            NetRequest netRequest = new NetRequest(downloadUrl, HTTPMethod.GET, null, null, null, false, 28, null);
            NetResponse netResponse = (NetResponse) ZeusTransformUtils.preCheckCast(null, NetResponse.class, "com.byted.broadcast.lite");
            try {
                netResponse = this.b.a(netRequest);
            } catch (Exception e2) {
                downloadResult.a((Exception) ZeusTransformUtils.preCheckCast(new NetException(400, x.b(e2.getClass()).c() + ':' + e2.getMessage()), Exception.class, "com.byted.broadcast.lite"));
            }
            if (netResponse == null || netResponse.getA() != 200) {
                downloadResult.a(c.a.b.a.a.a.a() - a2);
                if (netResponse != null) {
                    int a3 = netResponse.getA();
                    String f1081d = netResponse.getF1081d();
                    if (f1081d == null) {
                        f1081d = "status code is " + netResponse.getA();
                    }
                    downloadResult.a((Exception) ZeusTransformUtils.preCheckCast(new NetException(a3, f1081d), Exception.class, "com.byted.broadcast.lite"));
                }
                a("fetchFromNetwork failed! url: " + downloadUrl, downloadResult.getA());
                if (downloadListener2 != null) {
                    downloadListener2.a(downloadResult);
                }
                return -1L;
            }
            downloadResult.b(c.a.b.a.a.a.a() - a2);
            a("fetchInputStream success! url: " + downloadUrl, downloadResult.getB());
            long a4 = c.a.b.a.a.a.a();
            try {
                String a5 = this.c.a((c) ZeusTransformUtils.preCheckCast(new ByteReadFileInputStream(netResponse.getB()), c.class, "com.byted.broadcast.lite"), netResponse.getC(), downloadListener2);
                if (a5 == null) {
                    return -1L;
                }
                long a6 = FileUtils.a.a(a5);
                downloadResult.e(a6);
                downloadResult.c(c.a.b.a.a.a.a() - a4);
                if (a6 > 0) {
                    a("writeToDisk success! url: " + downloadUrl, downloadResult.getC());
                    IUnZipper iUnZipper = this.f1120d;
                    if (iUnZipper == null) {
                        downloadResult.a(c.a.b.a.a.a.a() - a2);
                        a("unnecessary to unzip, download success", downloadResult.getA());
                        if (downloadListener2 != null) {
                            downloadListener2.a(downloadResult);
                        }
                        return a6;
                    }
                    long a7 = c.a.b.a.a.a.a();
                    try {
                        boolean a8 = iUnZipper.a(a5);
                        downloadResult.d(c.a.b.a.a.a.a() - a7);
                        downloadResult.a(c.a.b.a.a.a.a() - a2);
                        if (a8) {
                            a("unzip success! url: " + downloadUrl, downloadResult.getF1123d());
                            a("download success! url: " + downloadUrl, downloadResult.getA());
                            if (downloadListener2 != null) {
                                downloadListener2.a(downloadResult);
                            }
                            return a6;
                        }
                        downloadResult.a((Exception) ZeusTransformUtils.preCheckCast(new UnzipException("unzip file failed!"), Exception.class, "com.byted.broadcast.lite"));
                        a("unzip failed! url: " + downloadUrl, downloadResult.getF1123d());
                        a("download failed! url: " + downloadUrl, downloadResult.getA());
                        if (downloadListener2 == null) {
                            return -1L;
                        }
                        downloadListener2.a(downloadResult);
                        return -1L;
                    } catch (Exception e3) {
                        if (!ZeusTransformUtils.instanceOf(e3, MD5Exception.class) && !ZeusTransformUtils.instanceOf(e3, CurrentEditingException.class) && !ZeusTransformUtils.instanceOf(e3, j.class) && !ZeusTransformUtils.instanceOf(e3, UnzipException.class)) {
                            throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnzipException(x.b(e3.getClass()).c() + ':' + e3.getMessage()), Throwable.class, "com.byted.broadcast.lite"));
                        }
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(e3, Throwable.class, "com.byted.broadcast.lite"));
                    }
                }
                a("writeToDisk failed! url: " + downloadUrl, downloadResult.getC());
                downloadResult.a(c.a.b.a.a.a.a() - a2);
                downloadResult.a((Exception) ZeusTransformUtils.preCheckCast(new j("write file to disk failed!"), Exception.class, "com.byted.broadcast.lite"));
                if (downloadListener2 != null) {
                    downloadListener2.a(downloadResult);
                }
                return a6;
            } catch (Exception e4) {
                if (!ZeusTransformUtils.instanceOf(e4, MD5Exception.class) && !ZeusTransformUtils.instanceOf(e4, CurrentEditingException.class) && !ZeusTransformUtils.instanceOf(e4, j.class)) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new j(x.b(e4.getClass()).c() + ':' + e4.getMessage()), Throwable.class, "com.byted.broadcast.lite"));
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(e4, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        downloadResult.a(c.a.b.a.a.a.a() - a2);
        downloadResult.a((Exception) ZeusTransformUtils.preCheckCast(new UrlNotExistException("invalid url"), Exception.class, "com.byted.broadcast.lite"));
        a("download failed! url: " + downloadUrl, downloadResult.getA());
        if (downloadListener2 != null) {
            downloadListener2.a(downloadResult);
        }
        return -1L;
    }

    private final void a(String str, long j) {
        c.a.e.b bVar = c.a.e.b.a;
        StringBuilder sb = new StringBuilder();
        DownloadType downloadType = this.f1121e;
        sb.append(downloadType != null ? downloadType.name() : null);
        sb.append("-->");
        sb.append(str);
        sb.append(" , cost ");
        sb.append(j);
        sb.append(" mills.");
        bVar.a("DownloadManager", sb.toString());
    }

    private final boolean a(String str) {
        return !TextUtils.a.a(str);
    }

    /* compiled from: DownloadManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/ss/ugc/effectplatform/download/DownloadManager$Builder;", "", "()V", "downloadType", "Lcom/ss/ugc/effectplatform/download/DownloadType;", "networkClient", "Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;", "unZipper", "Lcom/ss/ugc/effectplatform/download/IUnZipper;", "writeDisk", "Lcom/ss/ugc/effectplatform/download/IWriteDisk;", "build", "Lcom/ss/ugc/effectplatform/download/DownloadManager;", "setDownloadType", "setNetworkClient", "setUnZipper", "setWriteDisk", "cacheStrategy", "effect_base_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.d.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private IWriteDisk a;
        private INetworkClient b;
        private DownloadType c;

        /* renamed from: d, reason: collision with root package name */
        private IUnZipper f1122d;

        public final a a(INetworkClient iNetworkClient) {
            INetworkClient networkClient = (INetworkClient) ZeusTransformUtils.wrapperContextForParams(iNetworkClient, INetworkClient.class, "com.byted.broadcast.lite");
            l.d(networkClient, "networkClient");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b = networkClient;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(IWriteDisk iWriteDisk) {
            IWriteDisk cacheStrategy = (IWriteDisk) ZeusTransformUtils.wrapperContextForParams(iWriteDisk, IWriteDisk.class, "com.byted.broadcast.lite");
            l.d(cacheStrategy, "cacheStrategy");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a = cacheStrategy;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(IUnZipper iUnZipper) {
            IUnZipper unZipper = (IUnZipper) ZeusTransformUtils.wrapperContextForParams(iUnZipper, IUnZipper.class, "com.byted.broadcast.lite");
            l.d(unZipper, "unZipper");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).f1122d = unZipper;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final a a(DownloadType downloadType) {
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).c = downloadType;
            return (a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite");
        }

        public final DownloadManager a() {
            if (((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b == null) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("networkClient is required to setup!"), Throwable.class, "com.byted.broadcast.lite"));
            }
            if (((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a == null) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("cacheStrategy is required to setup!"), Throwable.class, "com.byted.broadcast.lite"));
            }
            INetworkClient iNetworkClient = this.b;
            if (iNetworkClient == null) {
                l.c("networkClient");
            }
            IWriteDisk iWriteDisk = this.a;
            if (iWriteDisk == null) {
                l.c("writeDisk");
            }
            return new DownloadManager(iNetworkClient, iWriteDisk, this.f1122d, this.c, null);
        }
    }
}
