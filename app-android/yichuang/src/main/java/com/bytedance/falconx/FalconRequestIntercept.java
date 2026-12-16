package com.bytedance.falconx;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.debug.WebOfflineAnalyze;
import com.bytedance.falconx.loader.AssetResLoader;
import com.bytedance.falconx.loader.GeckoResLoader;
import com.bytedance.falconx.loader.ILoader;
import com.bytedance.falconx.statistic.InputStreamProxy;
import com.bytedance.falconx.statistic.InterceptorModel;
import com.bytedance.falconx.statistic.StatisticData;
import com.bytedance.falconx.statistic.StatisticThread;
import com.bytedance.falconx.utils.MimeUtils;
import com.bytedance.falconx.utils.WebResourceUtils;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.NetUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FalconRequestIntercept implements IRequestIntercept {
    private WebOfflineConfig mConfig;
    private List<ILoader> mResLoaders = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public FalconRequestIntercept(WebOfflineConfig webOfflineConfig) {
        this.mConfig = webOfflineConfig;
        Iterator<Uri> it = webOfflineConfig.getCacheDir().iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) ZeusTransformUtils.preCheckCast(it.next(), Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String scheme = uri.getScheme();
            String lowerCase = scheme == null ? "" : scheme.toLowerCase();
            if ("".equals(lowerCase) || "file".equals(lowerCase)) {
                this.mResLoaders.add(new GeckoResLoader((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webOfflineConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), webOfflineConfig.getAccessKey(), new File(uri.getPath())));
            } else if ("asset".equals(lowerCase)) {
                String path = uri.getPath();
                this.mResLoaders.add(new AssetResLoader((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webOfflineConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new File(path.startsWith("/") ? path.substring(1) : path)));
            } else {
                GeckoLogger.w(WebOffline.TAG, "unknow scheme:" + uri);
            }
        }
    }

    @Override // com.bytedance.falconx.IRequestIntercept
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            List<Pattern> cachePrefix = this.mConfig.getCachePrefix();
            if (cachePrefix != null && !cachePrefix.isEmpty() && !TextUtils.isEmpty(str)) {
                InterceptorModel interceptorModel = new InterceptorModel();
                interceptorModel.url = str;
                WebResourceResponse tryLoadLocalResource = tryLoadLocalResource(webView, str, interceptorModel);
                if (tryLoadLocalResource == null && interceptorModel.offlineRule != null) {
                    tryGetOnLineLoadDuration(interceptorModel, webView, str, 5);
                }
                WebOfflineGlobalMonitor.onInterceptRequest(webView, interceptorModel, true);
                return tryLoadLocalResource;
            }
            return null;
        } catch (Exception e) {
            GeckoLogger.w(WebOffline.TAG, "shouldInterceptRequest:", e);
            return null;
        }
    }

    private WebResourceResponse tryLoadLocalResource(final WebView webView, String str, final InterceptorModel interceptorModel) throws Exception {
        interceptorModel.ac = NetUtils.getNetworkState((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        interceptorModel.accessKey = this.mConfig.getAccessKey();
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.bytedance.falconx.FalconRequestIntercept.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        interceptorModel.pageUrl = webView.getUrl();
                    } catch (Exception e) {
                        GeckoLogger.w(WebOffline.TAG, "getUrl:", e);
                    }
                }
            });
        }
        Iterator<Pattern> it = this.mConfig.getCachePrefix().iterator();
        while (it.hasNext()) {
            Pattern pattern = (Pattern) ZeusTransformUtils.preCheckCast(it.next(), Pattern.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (pattern != null) {
                WebResourceResponse handleCombo = handleCombo(pattern, str, interceptorModel);
                if (handleCombo != null) {
                    proxyInputStream(interceptorModel, handleCombo);
                    return handleCombo;
                }
                Matcher matcher = pattern.matcher(str);
                if (matcher.find()) {
                    interceptorModel.offlineRule = pattern.pattern();
                    String path = getPath(str, matcher);
                    Iterator<ILoader> it2 = this.mResLoaders.iterator();
                    while (it2.hasNext()) {
                        ILoader iLoader = (ILoader) ZeusTransformUtils.preCheckCast(it2.next(), ILoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String mimeType = MimeUtils.getMimeType(path);
                        try {
                            interceptorModel.resRootDir = iLoader.getResRootDir();
                            Map<String, Long> channelVersion = iLoader.getChannelVersion();
                            String substring = path.substring(0, path.indexOf("/"));
                            interceptorModel.channel = substring;
                            interceptorModel.pkgVersion = (Long) ZeusTransformUtils.preCheckCast(channelVersion.get(substring), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            interceptorModel.mimeType = mimeType;
                            WebResourceResponse response = WebResourceUtils.getResponse(mimeType, "", iLoader.getInputStream(path));
                            if (response != null) {
                                WebOfflineAnalyze.matchSuccess(str, "path:" + path, getPkgVersion(interceptorModel));
                                proxyInputStream(interceptorModel, response);
                            } else {
                                WebOfflineAnalyze.matchFailed(str, "not found local resource", getPkgVersion(interceptorModel));
                            }
                            return response;
                        } catch (FileNotFoundException e) {
                            WebOfflineAnalyze.matchFailed(str, "not found local resource", getPkgVersion(interceptorModel));
                            GeckoLogger.w(WebOffline.TAG, "tryLoadLocalResource:not found local resource: path:" + path, e);
                        } catch (Throwable th) {
                            WebOfflineAnalyze.matchFailed(str, "not found local resource" + th, getPkgVersion(interceptorModel));
                            GeckoLogger.w(WebOffline.TAG, "tryLoadLocalResource:", th);
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        interceptorModel.setErrorCode(StatisticData.ERROR_CODE_NOT_FOUND);
        interceptorModel.setErrorMsg("not found");
        interceptorModel.loadFinish(false);
        return null;
    }

    private long getPkgVersion(InterceptorModel interceptorModel) {
        if (interceptorModel != null) {
            return interceptorModel.getVersion();
        }
        return -1L;
    }

    private WebResourceResponse handleCombo(Pattern pattern, String str, InterceptorModel interceptorModel) {
        InputStream inputStream;
        Matcher matcher = Pattern.compile(pattern.pattern() + "??").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        interceptorModel.offlineRule = pattern.pattern();
        int indexOf = str.indexOf("??");
        if (indexOf <= 0) {
            return null;
        }
        String substring = str.substring(matcher.end() + 1, indexOf);
        String[] split = str.substring(indexOf + 2).split(",");
        if (split.length <= 1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(substring);
        sb.append(split[0]);
        split[0] = sb.toString();
        String mimeType = MimeUtils.getMimeType(split[0]);
        for (int i = 1; i < split.length; i++) {
            split[i] = substring + split[i];
            if (!TextUtils.equals(MimeUtils.getMimeType(split[i]), mimeType)) {
                return null;
            }
        }
        ArrayList arrayList = new ArrayList();
        int length = split.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = split[i2];
            Iterator<ILoader> it = this.mResLoaders.iterator();
            while (true) {
                if (!it.hasNext()) {
                    inputStream = null;
                    break;
                }
                ILoader iLoader = (ILoader) ZeusTransformUtils.preCheckCast(it.next(), ILoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                try {
                    interceptorModel.resRootDir = iLoader.getResRootDir();
                    Map<String, Long> channelVersion = iLoader.getChannelVersion();
                    interceptorModel.channel = substring;
                    interceptorModel.mimeType = mimeType;
                    interceptorModel.pkgVersion = (Long) ZeusTransformUtils.preCheckCast(channelVersion.get(substring), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    inputStream = iLoader.getInputStream(str2);
                    break;
                } catch (Throwable th) {
                    GeckoLogger.w(WebOffline.TAG, "handleCombo:", th);
                }
            }
            if (inputStream == null) {
                return null;
            }
            arrayList.add(inputStream);
        }
        return WebResourceUtils.getResponse(mimeType, "", new SequenceInputStream(Collections.enumeration(arrayList)));
    }

    private String getPath(String str, Matcher matcher) {
        String substring;
        int indexOf = str.indexOf("?");
        int indexOf2 = str.indexOf("#");
        int min = Math.min(indexOf, indexOf2);
        if (min == -1) {
            min = Math.max(indexOf, indexOf2);
        }
        if (min != -1) {
            substring = str.substring(matcher.end(), min);
        } else {
            substring = str.substring(matcher.end());
        }
        if (substring.endsWith("/")) {
            substring = substring.substring(0, substring.length() - 1);
        }
        return substring.startsWith("/") ? substring.substring(1) : substring;
    }

    private void proxyInputStream(final InterceptorModel interceptorModel, WebResourceResponse webResourceResponse) {
        InputStream data = webResourceResponse.getData();
        if (data == null) {
            return;
        }
        webResourceResponse.setData(new InputStreamProxy(data) { // from class: com.bytedance.falconx.FalconRequestIntercept.2
            @Override // com.bytedance.falconx.statistic.InputStreamProxy
            public void onReadException(IOException iOException) {
                super.onReadException(iOException);
                interceptorModel.setErrorCode(StatisticData.ERROR_CODE_IO_ERROR);
                interceptorModel.setErrorMsg(iOException.getMessage());
                interceptorModel.loadFinish(false);
                FalconRequestIntercept.this.insertStatisticData(interceptorModel);
            }

            @Override // com.bytedance.falconx.statistic.InputStreamProxy, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                super.close();
                interceptorModel.loadFinish(true);
                FalconRequestIntercept.this.insertStatisticData(interceptorModel);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void insertStatisticData(InterceptorModel interceptorModel) {
        StatisticThread.getInstance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).save(interceptorModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryGetOnLineLoadDuration(final InterceptorModel interceptorModel, final WebView webView, final String str, final int i) {
        if (Build.VERSION.SDK_INT < 19 || webView == null || i < 0) {
            insertStatisticData(interceptorModel);
        } else {
            webView.postDelayed(new Runnable() { // from class: com.bytedance.falconx.FalconRequestIntercept.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        webView.evaluateJavascript("JSON.stringify(window.performance.getEntriesByName('" + str + "'))", new ValueCallback<String>() { // from class: com.bytedance.falconx.FalconRequestIntercept.3.1
                            @Override // android.webkit.ValueCallback
                            public /* synthetic */ void onReceiveValue(String str2) {
                                onReceiveValue2((String) ZeusTransformUtils.preCheckCast(str2, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            }

                            /* renamed from: onReceiveValue, reason: avoid collision after fix types in other method */
                            public void onReceiveValue2(String str2) {
                                FalconRequestIntercept.this.getOnLineDuration(interceptorModel, webView, str, str2, i);
                            }
                        });
                    } catch (Exception e) {
                        GeckoLogger.w(WebOffline.TAG, "evaluateJavascript:", e);
                    }
                }
            }, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getOnLineDuration(final InterceptorModel interceptorModel, final WebView webView, final String str, final String str2, final int i) {
        StatisticThread.getInstance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).post(new Runnable() { // from class: com.bytedance.falconx.FalconRequestIntercept.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String replaceAll = str2.replaceAll("\\\\\"", "\"");
                    JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(new JSONArray(replaceAll.substring(1, replaceAll.length() - 1)).get(0), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    long j = jSONObject.getLong("startTime");
                    long j2 = jSONObject.getLong("responseEnd");
                    interceptorModel.onlineDuration = Long.valueOf(j2 - j);
                    FalconRequestIntercept.this.insertStatisticData(interceptorModel);
                } catch (JSONException e) {
                    GeckoLogger.w(WebOffline.TAG, "getOnLineDuration:", e);
                    FalconRequestIntercept.this.tryGetOnLineLoadDuration(interceptorModel, webView, str, i - 1);
                }
            }
        });
    }

    public void release() throws Throwable {
        Iterator<ILoader> it = this.mResLoaders.iterator();
        while (it.hasNext()) {
            ((ILoader) ZeusTransformUtils.preCheckCast(it.next(), ILoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).release();
        }
    }
}
