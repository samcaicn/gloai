package com.bytedance.geckox.interceptors;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.buffer.Buffer;
import com.bytedance.geckox.buffer.stream.BufferInputStream;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.geckox.utils.UnZipUtils;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.bytedance.pipeline.exception.DataException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UnZipInterceptor extends Interceptor<Pair<Buffer, UpdatePackage>, Pair<Buffer, UpdatePackage>> {
    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Buffer, UpdatePackage> pair) throws Throwable {
        return intercept2((Chain<Pair<Buffer, UpdatePackage>>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Pair<Buffer, UpdatePackage>) ZeusTransformUtils.preCheckCast(pair, Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Buffer, UpdatePackage> pair) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "start unzip, channel:", ((UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChannel());
        Buffer buffer = (Buffer) ZeusTransformUtils.preCheckCast(pair.first, Buffer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File parentFile = buffer.swap().getParentFile();
        try {
            unzipProcess(0, parentFile, updatePackage, buffer, null);
            File file = new File(parentFile, "res");
            FileUtils.delete(file);
            if (!new File(parentFile, updatePackage.getChannel()).renameTo(file)) {
                throw new RuntimeException("rename file failed:" + parentFile.getAbsolutePath());
            }
            if (AppSettingsManager.inst().getUseBytediff()) {
                buffer.swap().delete();
            }
            return chain2.proceed(pair);
        } catch (Exception e) {
            throw new RuntimeException(String.format("unzip failed, channel:%s, pkg id:%d, msg:%s", updatePackage.getChannel(), Long.valueOf(updatePackage.getPackage().getId()), e.getMessage()), e);
        }
    }

    private void unzipProcess(int i, File file, UpdatePackage updatePackage, Buffer buffer, DataException dataException) throws Exception {
        Buffer buffer2 = (Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, Buffer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File file2 = new File(file, updatePackage.getChannel());
        if (file2.exists()) {
            FileUtils.delete(file2);
        }
        if (i >= 2) {
            FileUtils.delete(file);
            throw dataException;
        }
        try {
            buffer2.position(0L);
            UnZipUtils.unzipCheck(new BufferInputStream(buffer2), file.getAbsolutePath(), updatePackage.getChannel(), i);
            buffer2.persistence();
        } catch (DataException e) {
            unzipProcess(i + 1, file, updatePackage, buffer2, e);
        }
    }
}
