package com.bytedance.geckox.interceptors;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.buffer.Buffer;
import com.bytedance.geckox.buffer.impl.BufferPolicy;
import com.bytedance.geckox.buffer.stream.BufferInputStream;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.exception.DownloadException;
import com.bytedance.geckox.exception.DownloadMD5Exception;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.AppUtils;
import com.bytedance.geckox.utils.ChannelState;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DownloadInterceptor extends Interceptor<Pair<Uri, UpdatePackage>, Pair<Buffer, UpdatePackage>> {
    private GeckoConfig mConfig;
    private GeckoUpdateListener mListener;

    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Uri, UpdatePackage> pair) throws Throwable {
        return intercept2((Chain<Pair<Buffer, UpdatePackage>>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Pair<Uri, UpdatePackage>) ZeusTransformUtils.preCheckCast(pair, Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static File getTempVersionDir(UpdatePackage updatePackage) {
        String accessKey = updatePackage.getAccessKey();
        String str = (String) ZeusTransformUtils.preCheckCast(GeckoGlobalManager.inst().getAccessKeyDirs().get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            throw new DownloadException("can not find the accessKey path", null);
        }
        return new File(str, accessKey + File.separator + updatePackage.getChannel() + File.separator + updatePackage.getVersion() + ChannelState.UPDATING);
    }

    public static String getFileNameForSingle(UpdatePackage updatePackage, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("url empty, channel:" + updatePackage.getChannel());
        }
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf == -1) {
            throw new RuntimeException("url path illegal, url:" + str);
        }
        String substring = str.substring(lastIndexOf + 1);
        if (TextUtils.isEmpty(substring)) {
            throw new RuntimeException("url path illegal, url:" + str);
        }
        return "res" + File.separator + substring;
    }

    private String getDestName(UpdatePackage updatePackage, String str) {
        if (updatePackage.getUpdateWithPatch()) {
            return "patch.tmp";
        }
        if (updatePackage.getIsZstd()) {
            return "res.zst";
        }
        int packageType = updatePackage.getPackageType();
        if (packageType == 0) {
            return "res.zip";
        }
        if (packageType == 1) {
            return getFileNameForSingle(updatePackage, str);
        }
        throw new RuntimeException("unknown file type: " + packageType);
    }

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        this.mConfig = (GeckoConfig) ZeusTransformUtils.preCheckCast(objArr[0], GeckoConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mListener = (GeckoUpdateListener) ZeusTransformUtils.preCheckCast(objArr[1], GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Uri, UpdatePackage> pair) throws Throwable {
        int availableStorageFull;
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String uri = ((Uri) ZeusTransformUtils.preCheckCast(pair.first, Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString();
        if (updatePackage.getUpdateWithPatch()) {
            availableStorageFull = AppSettingsManager.inst().getAvailableStoragePatch();
        } else {
            availableStorageFull = AppSettingsManager.inst().getAvailableStorageFull();
        }
        BufferOutputStream bufferOutputStream = null;
        if (availableStorageFull > 0 && availableStorageFull > AppUtils.getAvailableInternalStorageSize()) {
            throw new DownloadException("cancel download, not available storage:", null);
        }
        GeckoLogger.d(GeckoClient.TAG, "start download channel:", updatePackage.getChannel(), "pid:" + AppUtils.getCurrentProcessId() + ",thread id:" + AppUtils.getCurrentThreadId());
        UpdatePackage.Package r14 = updatePackage.getPackage();
        long length = r14.getLength();
        File tempVersionDir = getTempVersionDir(updatePackage);
        tempVersionDir.mkdirs();
        Buffer create = BufferPolicy.create((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new File(tempVersionDir, getDestName(updatePackage, uri)), length);
        try {
            BufferOutputStream bufferOutputStream2 = new BufferOutputStream(create, this.mListener, updatePackage, length);
            try {
                this.mConfig.getNetWork().downloadFile(uri, length, bufferOutputStream2);
                create.position(0L);
                try {
                    MD5Utils.check(new BufferInputStream(create), r14.getMd5());
                    try {
                        Object proceed = chain2.proceed(new Pair(create, updatePackage));
                        try {
                            create.release();
                        } catch (Exception e) {
                            GeckoLogger.w(GeckoClient.TAG, "Download-release:", e);
                        }
                        return proceed;
                    } finally {
                    }
                } catch (Throwable th) {
                    create.swap().delete();
                    throw new DownloadMD5Exception(th.getMessage(), th);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferOutputStream = bufferOutputStream2;
                if (bufferOutputStream != null) {
                    bufferOutputStream.checkIfInterrupt();
                }
                create.release();
                create.swap().delete();
                throw new DownloadException(th.getMessage(), th);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
