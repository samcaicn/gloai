package com.bytedance.geckox.interceptors;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.clean.ChannelCleanHelper;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.listener.PipelineChannelUpdateListenerManager;
import com.bytedance.geckox.lock.ChannelUpdateLock;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PreDownloadInterceptor extends Interceptor<UpdatePackage, UpdatePackage> {
    private GeckoUpdateListener mListener;

    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<UpdatePackage> chain, UpdatePackage updatePackage) throws Throwable {
        return intercept2((Chain<UpdatePackage>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UpdatePackage) ZeusTransformUtils.preCheckCast(updatePackage, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        this.mListener = (GeckoUpdateListener) ZeusTransformUtils.preCheckCast(objArr[0], GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<UpdatePackage> chain, UpdatePackage updatePackage) throws Throwable {
        ChannelUpdateLock channelUpdateLock;
        ChannelUpdateLock channelUpdateLock2;
        String str;
        long j;
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String accessKey = updatePackage.getAccessKey();
        String channel = updatePackage.getChannel();
        String str2 = (String) ZeusTransformUtils.preCheckCast(GeckoGlobalManager.inst().getAccessKeyDirs().get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str2)) {
            GeckoLogger.d(GeckoClient.TAG, "pre download failed:can not find the file path for accessKey:" + accessKey);
            throw new RuntimeException("pre download failed:can not find the file path for accessKey:" + accessKey);
        }
        File file = new File(str2, accessKey);
        File file2 = new File(file, updatePackage.getChannel());
        if (file2.isFile()) {
            FileUtils.delete(file2);
        }
        if (!file2.mkdirs() && !file2.isDirectory()) {
            GeckoLogger.d(GeckoClient.TAG, "can not create channel dir：", file2.getAbsolutePath());
            throw new RuntimeException("can not create channel dir:" + file2.getAbsolutePath());
        }
        try {
            ChannelUpdateLock tryLock = ChannelUpdateLock.tryLock(file2.getAbsolutePath() + File.separator + ChannelUpdateLock.LOCK_FILE_NAME);
            try {
                File file3 = new File(str2);
                channelUpdateLock2 = tryLock;
                try {
                    long localVersion = updatePackage.getLocalVersion();
                    Long latestChannelVersion = ResLoadUtils.getLatestChannelVersion(file3, accessKey, channel);
                    if (latestChannelVersion == null) {
                        str = accessKey;
                        j = 0;
                    } else {
                        long longValue = latestChannelVersion.longValue();
                        str = accessKey;
                        j = longValue;
                    }
                    if (!updatePackage.getZstdFallback() && localVersion != 0 && updatePackage.getPatch() == null) {
                        updatePackage.setNotUsePatchReason(1);
                    }
                    if (channelUpdateLock2 == null) {
                        updatePackage.setLocalVersion(j);
                        GeckoUpdateListener geckoUpdateListener = this.mListener;
                        if (geckoUpdateListener != null) {
                            geckoUpdateListener.onUpdating(channel);
                            PipelineChannelUpdateListenerManager.inst().addChannelListener(str, channel, this.mListener);
                        }
                        GeckoLogger.d(GeckoClient.TAG, "current channel is updating: " + channel);
                        throw new RuntimeException("current channel is updating: " + channel);
                    }
                    String str3 = str;
                    long version = updatePackage.getVersion();
                    StringBuilder sb = new StringBuilder();
                    long j2 = j;
                    sb.append("");
                    sb.append(version);
                    File file4 = new File(file2, sb.toString());
                    if (file4.exists()) {
                        if (file4.isDirectory()) {
                            updatePackage.setLocalVersion(version);
                            ChannelCleanHelper.cleanSync(file2.getAbsolutePath(), Long.valueOf(version), false);
                            if (this.mListener != null) {
                                LocalPackageModel localPackageModel = new LocalPackageModel(str3, channel);
                                localPackageModel.setLatestVersion(version);
                                localPackageModel.setChannelPath(ResLoadUtils.getChannelPath(file3, str3, channel, version));
                                this.mListener.onLocalNewestVersion(localPackageModel);
                            }
                            GeckoLogger.d(GeckoClient.TAG, "current channel is the newest: " + channel);
                            file4.setLastModified(System.currentTimeMillis());
                            throw new RuntimeException("current channel is the newest: " + channel);
                        }
                        file4.delete();
                    }
                    if (localVersion != 0 && updatePackage.getPatch() != null && j2 != localVersion) {
                        GeckoLogger.d(GeckoClient.TAG, "local version change, delete patch: old: " + localVersion + ", new: " + j2);
                        updatePackage.setPatch(null);
                        updatePackage.setLocalVersion(j2);
                        updatePackage.setLocalVersionOld(localVersion);
                        updatePackage.setNotUsePatchReason(2);
                    }
                    if (updatePackage.getContent() != null && updatePackage.getContent().getStrategy() != null && updatePackage.getContent().getStrategy().getDeleteOldPackageBeforeDownload() == 1) {
                        GeckoLogger.d(GeckoClient.TAG, "del_old_pkg_before_download");
                        ChannelCleanHelper.asyncDelete(new File(file, channel));
                    }
                    Object proceed = chain2.proceed(updatePackage);
                    if (channelUpdateLock2 != null) {
                        channelUpdateLock2.unLock();
                    }
                    return proceed;
                } catch (Throwable th) {
                    th = th;
                    channelUpdateLock = channelUpdateLock2;
                    if (channelUpdateLock != null) {
                        channelUpdateLock.unLock();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                channelUpdateLock2 = tryLock;
            }
        } catch (Throwable th3) {
            th = th3;
            channelUpdateLock = null;
        }
    }
}
