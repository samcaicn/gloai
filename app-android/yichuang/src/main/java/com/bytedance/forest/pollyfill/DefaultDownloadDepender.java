package com.bytedance.forest.pollyfill;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.DefaultConfig;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadHttpException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: DownloadDepender.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\tH\u0016J0\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0019H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/forest/pollyfill/DefaultDownloadDepender;", "Lcom/bytedance/forest/pollyfill/IDownloadDepender;", "()V", "application", "Landroid/app/Application;", "downloadSetting", "Lorg/json/JSONObject;", "url2IDMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "addCDNMultiVersionCommonParams", "sourceUrl", "callbackSucceed", "", "downloadListener", "Lcom/bytedance/forest/pollyfill/DownloadListener;", "entity", "Lcom/ss/android/socialbase/downloader/model/DownloadInfo;", "cancel", "url", "downloadFile", "context", "Landroid/content/Context;", "destination", "Ljava/io/File;", "response", "Lcom/bytedance/forest/model/Response;", "init", "provideDownloadInfo", "Lcom/bytedance/forest/pollyfill/DownloadInfo;", "file", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultDownloadDepender implements IDownloadDepender {
    private Application a;
    private ConcurrentHashMap<String, Integer> b = new ConcurrentHashMap<>();
    private final JSONObject c;

    public DefaultDownloadDepender() {
        JSONObject jSONObject = new JSONObject();
        this.c = jSONObject;
        jSONObject.put("net_lib_strategy", 5);
    }

    public static final /* synthetic */ void a(DefaultDownloadDepender defaultDownloadDepender, DownloadListener downloadListener, DownloadInfo downloadInfo) {
        defaultDownloadDepender.a((DownloadListener) ZeusTransformUtils.wrapperContextForParams(downloadListener, DownloadListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), downloadInfo);
    }

    @Override // com.bytedance.forest.pollyfill.IDownloadDepender
    public void a(Application application) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(application2, "application");
        this.a = application2;
    }

    @Override // com.bytedance.forest.pollyfill.IDownloadDepender
    public void a(Context context, String str, File file, Response response, DownloadListener downloadListener) {
        DownloadInfo downloadInfo;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DownloadListener downloadListener2 = (DownloadListener) ZeusTransformUtils.wrapperContextForParams(downloadListener, DownloadListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(str, "sourceUrl");
        l.d(file, "destination");
        l.d(response, "response");
        l.d(downloadListener2, "downloadListener");
        if (this.b.containsKey(str)) {
            return;
        }
        Request request = response.getRequest();
        if (!request.getK() && request.getQ() && (downloadInfo = Downloader.getInstance((Context) ZeusTransformUtils.preCheckCast(this.a, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDownloadInfo(str, file.getParent())) != null && !downloadInfo.cacheExpierd()) {
            downloadInfo.setSuccessByCache(true);
            a(downloadListener2, downloadInfo);
            return;
        }
        a aVar = new a(this, response, str, downloadListener2);
        boolean a2 = GeckoXAdapter.a.a(str);
        Response.a(response, "cdn_download_start", null, 2, null);
        ((Map) ZeusTransformUtils.preCheckCast(this.b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, Integer.valueOf(Downloader.with((Context) ZeusTransformUtils.preCheckCast(this.a, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).url(a2 ? b(str) : str).name(file.getName()).savePath(file.getParent()).addListenerToSameTask(true).deleteCacheIfCheckFailed(true).retryCount(request.getL()).autoSetHashCodeForSameTask(true).accessHttpHeaderKeys(a2 ? DownloadDepender.a.a() : null).ttnetProtectTimeout(DefaultConfig.a.d()).expiredRedownload(request.getO()).expiredHttpCheck(request.getK()).downloadSetting(this.c).force(!request.getQ()).subThreadListener((IDownloadListener) ZeusTransformUtils.preCheckCast(aVar, IDownloadListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).download()));
    }

    /* compiled from: DownloadDepender.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\f"}, d2 = {"com/bytedance/forest/pollyfill/DefaultDownloadDepender$downloadFile$absDownloadListener$1", "Lcom/ss/android/socialbase/downloader/depend/AbsDownloadListener;", "onCanceled", "", "entity", "Lcom/ss/android/socialbase/downloader/model/DownloadInfo;", "onFailed", "e", "Lcom/ss/android/socialbase/downloader/exception/BaseException;", LynxVideoManagerLite.EVENT_ON_PAUSE, "onStart", "onSuccessed", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends AbsDownloadListener {
        final /* synthetic */ DefaultDownloadDepender a;
        final /* synthetic */ Response b;
        final /* synthetic */ String c;
        final /* synthetic */ DownloadListener d;

        a(DefaultDownloadDepender defaultDownloadDepender, Response response, String str, DownloadListener downloadListener) {
            DownloadListener downloadListener2 = (DownloadListener) ZeusTransformUtils.wrapperContextForParams(downloadListener, DownloadListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = defaultDownloadDepender;
            this.b = response;
            this.c = str;
            this.d = downloadListener2;
        }

        public void onSuccessed(DownloadInfo entity) {
            super.onSuccessed(entity);
            Response.a(this.b, "cdn_download_finish", null, 2, null);
            this.a.b.remove(this.c);
            DefaultDownloadDepender.a(this.a, this.d, entity);
        }

        public void onStart(DownloadInfo entity) {
            super.onStart(entity);
            Response.a(this.b, "cdn_download_internal_start", null, 2, null);
        }

        public void onFailed(DownloadInfo entity, BaseException e) {
            super.onFailed(entity, e);
            this.a.b.remove(this.c);
            if (e != null) {
                this.b.getErrorInfo().a(e.getErrorCode());
                if (ZeusTransformUtils.instanceOf(e, DownloadHttpException.class)) {
                    this.b.getErrorInfo().b(((DownloadHttpException) ZeusTransformUtils.preCheckCast(e, DownloadHttpException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHttpStatusCode());
                }
                ErrorInfo errorInfo = this.b.getErrorInfo();
                String errorMessage = e.getErrorMessage();
                l.b(errorMessage, LynxMonitorModule.ERROR_MESSAGE);
                errorInfo.a(errorMessage);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("download failed, httpHeaders:");
            sb.append(entity != null ? entity.getHttpHeaders() : null);
            GeckoLogger.e("res-DownloaderDepend", sb.toString(), (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            DownloadListener downloadListener = this.d;
            if (e == null) {
                e = new Exception();
            }
            downloadListener.a((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void onCanceled(DownloadInfo entity) {
            super.onCanceled(entity);
            this.a.b.remove(this.c);
            this.d.a();
        }

        public void onPause(DownloadInfo entity) {
            super.onPause(entity);
            this.a.b.remove(this.c);
            this.d.a((Throwable) ZeusTransformUtils.preCheckCast(new Exception("invalid operation, paused"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final String b(String str) {
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        Iterator<Map.Entry<String, String>> it = GeckoXAdapter.a.a().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        String uri = buildUpon.build().toString();
        l.b(uri, "builder.build().toString()");
        return uri;
    }

    private final void a(DownloadListener downloadListener, DownloadInfo downloadInfo) {
        DownloadListener downloadListener2 = (DownloadListener) ZeusTransformUtils.wrapperContextForParams(downloadListener, DownloadListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        if (downloadInfo != null) {
            hashMap.put("is_cache", Boolean.valueOf(downloadInfo.isSuccessByCache()));
            hashMap.put("type", downloadInfo.getMimeType());
            hashMap.put("http_response_headers", downloadInfo.getHttpHeaders());
        }
        downloadListener2.a((Map<String, ? extends Object>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: DownloadDepender.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/forest/pollyfill/DefaultDownloadDepender$provideDownloadInfo$1", "Lcom/bytedance/forest/pollyfill/DownloadInfo;", "checkExpired", "", "file", "Ljava/io/File;", "getMimeType", "", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements DownloadInfo {
        final /* synthetic */ DownloadInfo a;

        b(DownloadInfo downloadInfo) {
            this.a = downloadInfo;
        }

        @Override // com.bytedance.forest.pollyfill.DownloadInfo
        public String a() {
            String mimeType = this.a.getMimeType();
            l.b(mimeType, "info.mimeType");
            return mimeType;
        }

        @Override // com.bytedance.forest.pollyfill.DownloadInfo
        public boolean a(File file) {
            l.d(file, "file");
            return this.a.cacheExpierd();
        }
    }

    @Override // com.bytedance.forest.pollyfill.IDownloadDepender
    public DownloadInfo a(String str, File file) {
        l.d(str, "url");
        l.d(file, "file");
        DownloadInfo downloadInfo = Downloader.getInstance((Context) ZeusTransformUtils.preCheckCast(this.a, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDownloadInfo(str, file.getParent());
        if (downloadInfo != null) {
            return (DownloadInfo) ZeusTransformUtils.preCheckCast(new b(downloadInfo), DownloadInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    @Override // com.bytedance.forest.pollyfill.IDownloadDepender
    public void a(String str) {
        l.d(str, "url");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.b.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num != null) {
            Downloader downloader = Downloader.getInstance((Context) ZeusTransformUtils.preCheckCast(this.a, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            l.b(num, "it");
            downloader.cancel(num.intValue());
        }
    }
}
