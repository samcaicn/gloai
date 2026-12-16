package com.bytedance.geckox.interceptors;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.buffer.Buffer;
import com.bytedance.geckox.buffer.impl.BufferPolicy;
import com.bytedance.geckox.buffer.stream.BufferInputStream;
import com.bytedance.geckox.exception.ActiveMD5Exception;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.BsPatch;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MergePatchInterceptor extends Interceptor<Pair<Buffer, UpdatePackage>, Pair<Buffer, UpdatePackage>> {
    private GeckoConfig mConfig;

    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Buffer, UpdatePackage> pair) throws Throwable {
        return intercept2((Chain<Pair<Buffer, UpdatePackage>>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Pair<Buffer, UpdatePackage>) ZeusTransformUtils.preCheckCast(pair, Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static File getOldFile(UpdatePackage updatePackage) {
        int packageType = updatePackage.getPackageType();
        String accessKey = updatePackage.getAccessKey();
        String str = (String) ZeusTransformUtils.preCheckCast(GeckoGlobalManager.inst().getAccessKeyDirs().get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            GeckoLogger.d(GeckoClient.TAG, "can not find the accessKey path");
            return null;
        }
        File file = new File(str, accessKey + File.separator + updatePackage.getChannel());
        if (packageType == 0) {
            return new File(file, updatePackage.getLocalVersion() + File.separator + "res.zip");
        }
        if (packageType == 1) {
            File file2 = new File(file, updatePackage.getLocalVersion() + File.separator + "res");
            File[] listFiles = file2.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                GeckoLogger.d(GeckoClient.TAG, "can not found old full single file,:" + file2.getAbsolutePath());
                return null;
            }
            return listFiles[0];
        }
        GeckoLogger.d(GeckoClient.TAG, "unknown file type: " + packageType);
        return null;
    }

    private File getDestFile(UpdatePackage updatePackage, File file) {
        int packageType = updatePackage.getPackageType();
        if (packageType == 0) {
            return new File(file.getParentFile(), "res.zip");
        }
        if (packageType == 1) {
            return new File(file.getParentFile(), DownloadInterceptor.getFileNameForSingle(updatePackage, (String) ZeusTransformUtils.preCheckCast(updatePackage.getFullPackage().getUrlList().get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        throw new RuntimeException("unknown file type: " + packageType);
    }

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        this.mConfig = (GeckoConfig) ZeusTransformUtils.preCheckCast(objArr[0], GeckoConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Buffer, UpdatePackage> pair) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "start merge patch, channel:", ((UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChannel());
        Buffer buffer = (Buffer) ZeusTransformUtils.preCheckCast(pair.first, Buffer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File swap = buffer.swap();
        buffer.persistence();
        buffer.release();
        UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File oldFile = getOldFile(updatePackage);
        if (oldFile == null) {
            throw new RuntimeException("get old file is null");
        }
        File destFile = getDestFile(updatePackage, swap);
        FileUtils.delete(destFile);
        try {
            try {
                BsPatch.patch(oldFile, swap, destFile.getParentFile(), destFile.getName());
                FileUtils.delete(swap);
                Buffer create = BufferPolicy.create((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), destFile, destFile.length());
                create.position(0L);
                try {
                    MD5Utils.check(new BufferInputStream(create), updatePackage.getFullPackage().getMd5());
                    try {
                        return chain2.proceed(new Pair(create, updatePackage));
                    } finally {
                        create.release();
                    }
                } catch (Throwable th) {
                    throw new ActiveMD5Exception("check md5 failed, channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
                }
            } catch (Exception e) {
                throw new RuntimeException("merge patch failed, channel：" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getPatch().getId() + ", caused by:" + e.getMessage(), e);
            }
        } catch (Throwable th2) {
            FileUtils.delete(swap);
            throw th2;
        }
    }
}
