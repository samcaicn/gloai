package com.bytedance.geckox.interceptors;

import android.net.Uri;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.exception.DownloadException;
import com.bytedance.geckox.exception.DownloadMD5Exception;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.pipeline.RetryInterceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RetryDownloadInterceptor extends RetryInterceptor<UpdatePackage, Pair<Uri, UpdatePackage>> {
    private int mIndex = 0;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.pipeline.RetryInterceptor
    public Pair<Uri, UpdatePackage> getOutput() {
        UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(getInput(), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<String> urlList = updatePackage.getPackage().getUrlList();
        int i = this.mIndex;
        this.mIndex = i + 1;
        return new Pair<>(Uri.parse((String) ZeusTransformUtils.preCheckCast(urlList.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), updatePackage);
    }

    @Override // com.bytedance.pipeline.RetryInterceptor
    public boolean retry(Throwable th) {
        if (!ZeusTransformUtils.instanceOf(th, DownloadException.class) && !ZeusTransformUtils.instanceOf(th, DownloadMD5Exception.class)) {
            return false;
        }
        GeckoLogger.w(GeckoClient.TAG, "download failed", th);
        return this.mIndex < ((UpdatePackage) ZeusTransformUtils.preCheckCast(getInput(), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackage().getUrlList().size();
    }
}
