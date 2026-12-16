package com.bytedance.geckox.listener;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.UIHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UIThreadGeckoUpdateListener extends GeckoUpdateListener {
    private GeckoUpdateListener mListener;

    public UIThreadGeckoUpdateListener(GeckoUpdateListener geckoUpdateListener) {
        Objects.requireNonNull(geckoUpdateListener, "listener == null");
        this.mListener = geckoUpdateListener;
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
        Map<String, List<Pair<String, Long>>> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, List<UpdatePackage>> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onCheckServerVersionSuccess(map3, map4);
        UIHandler.runOnUIThread(new Runnable(this, map3, map4) { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.1
            final /* synthetic */ UIThreadGeckoUpdateListener this$0;
            final /* synthetic */ Map val$requestMap;
            final /* synthetic */ Map val$responseMap;

            {
                Map map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Map map6 = (Map) ZeusTransformUtils.wrapperContextForParams(map4, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$requestMap = map5;
                this.val$responseMap = map6;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.this$0.mListener.onCheckServerVersionSuccess(this.val$requestMap, this.val$responseMap);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
        Map<String, List<Pair<String, Long>>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onCheckServerVersionFail(map2, th);
        UIHandler.runOnUIThread(new Runnable(this, map2, th) { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.2
            final /* synthetic */ UIThreadGeckoUpdateListener this$0;
            final /* synthetic */ Throwable val$e;
            final /* synthetic */ Map val$requestMap;

            {
                Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$requestMap = map3;
                this.val$e = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.this$0.mListener.onCheckServerVersionFail(this.val$requestMap, this.val$e);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onActivateSuccess(final UpdatePackage updatePackage) {
        super.onActivateSuccess(updatePackage);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.3
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onActivateSuccess(updatePackage);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onActivateFail(final UpdatePackage updatePackage, final Throwable th) {
        super.onActivateFail(updatePackage, th);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.4
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onActivateFail(updatePackage, th);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onDownloadSuccess(final UpdatePackage updatePackage) {
        super.onDownloadSuccess(updatePackage);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.5
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onDownloadSuccess(updatePackage);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onDownloadFail(final UpdatePackage updatePackage, final Throwable th) {
        super.onDownloadFail(updatePackage, th);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.6
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onDownloadFail(updatePackage, th);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateStart(final UpdatePackage updatePackage) {
        super.onUpdateStart(updatePackage);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.7
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onUpdateStart(updatePackage);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdating(final String str) {
        super.onUpdating(str);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.8
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onUpdating(str);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateSuccess(final String str, final long j) {
        super.onUpdateSuccess(str, j);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.9
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onUpdateSuccess(str, j);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateSuccess(final UpdatePackage updatePackage, final long j) {
        super.onUpdateSuccess(updatePackage, j);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.10
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onUpdateSuccess(updatePackage, j);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateFailed(final String str, final Throwable th) {
        super.onUpdateFailed(str, th);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.11
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onUpdateFailed(str, th);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateFailed(final UpdatePackage updatePackage, final Throwable th) {
        super.onUpdateFailed(updatePackage, th);
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.12
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onUpdateFailed(updatePackage, th);
            }
        });
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateFinish() {
        super.onUpdateFinish();
        UIHandler.runOnUIThread(new Runnable() { // from class: com.bytedance.geckox.listener.UIThreadGeckoUpdateListener.13
            @Override // java.lang.Runnable
            public void run() {
                UIThreadGeckoUpdateListener.this.mListener.onUpdateFinish();
            }
        });
    }
}
