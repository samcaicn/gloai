package com.bytedance.geckox.interceptors.zstd;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.buffer.Buffer;
import com.bytedance.geckox.buffer.impl.BufferPolicy;
import com.bytedance.geckox.buffer.stream.BufferInputStream;
import com.bytedance.geckox.exception.ActiveMD5Exception;
import com.bytedance.geckox.exception.DecompressZstdException;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.geckox.utils.UnZipUtils;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DecompressZstdInterceptor extends Interceptor<Pair<Buffer, UpdatePackage>, Pair<Buffer, UpdatePackage>> {
    private GeckoConfig mGeckoConfig;

    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Buffer, UpdatePackage> pair) throws Throwable {
        return intercept2((Chain<Pair<Buffer, UpdatePackage>>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Pair<Buffer, UpdatePackage>) ZeusTransformUtils.preCheckCast(pair, Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Buffer, UpdatePackage> pair) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "start decompress zstd file, channel:", ((UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChannel());
        Buffer buffer = (Buffer) ZeusTransformUtils.preCheckCast(pair.first, Buffer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        buffer.position(0L);
        UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File file = new File(buffer.swap().getParentFile(), "res.zst.tmp");
        FileUtils.delete(file);
        Buffer create = BufferPolicy.create((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mGeckoConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), file, file.length());
        try {
            try {
                UnZipUtils.decompressZstd(buffer, create);
                buffer.swap().delete();
                create.position(0L);
                try {
                    MD5Utils.check(new BufferInputStream(create), updatePackage.getPackage().getDecompressMd5());
                    try {
                        return chain2.proceed(new Pair(create, updatePackage));
                    } finally {
                        create.release();
                    }
                } catch (Throwable th) {
                    create.swap().delete();
                    throw new ActiveMD5Exception(th.getMessage(), th);
                }
            } catch (Exception e) {
                create.swap().delete();
                throw new DecompressZstdException(e.getMessage(), e);
            }
        } catch (Throwable th2) {
            buffer.swap().delete();
            throw th2;
        }
    }

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        this.mGeckoConfig = (GeckoConfig) ZeusTransformUtils.preCheckCast(objArr[0], GeckoConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
