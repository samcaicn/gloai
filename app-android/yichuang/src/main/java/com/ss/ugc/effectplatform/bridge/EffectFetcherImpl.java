package com.ss.ugc.effectplatform.bridge;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.download.DownloadManager;
import com.ss.ugc.effectplatform.download.DownloadType;
import com.ss.ugc.effectplatform.download.EffectUnZipper;
import com.ss.ugc.effectplatform.download.EffectWriteDisk;
import com.ss.ugc.effectplatform.download.IUnZipper;
import com.ss.ugc.effectplatform.download.IWriteDisk;
import com.ss.ugc.effectplatform.task.EffectFetcherTask;
import com.ss.ugc.effectplatform.task.SyncTask;
import com.ss.ugc.effectplatform.task.result.EffectTaskResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EffectFetcherImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/ss/ugc/effectplatform/bridge/EffectFetcherImpl;", "Lcom/ss/ugc/effectplatform/bridge/EffectFetcher;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/EffectConfig;)V", "getEffectConfig", "()Lcom/ss/ugc/effectplatform/EffectConfig;", "fetchEffect", "Lcom/ss/ugc/effectplatform/task/SyncTask;", "Lcom/ss/ugc/effectplatform/task/result/EffectTaskResult;", "arguments", "Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectFetcherImpl implements EffectFetcher {
    private final EffectConfig a;

    public EffectFetcherImpl(EffectConfig effectConfig) {
        l.d(effectConfig, "effectConfig");
        this.a = effectConfig;
    }

    @Override // com.ss.ugc.effectplatform.bridge.EffectFetcher
    public SyncTask<EffectTaskResult> a(EffectFetcherArguments arguments) {
        l.d(arguments, "arguments");
        DownloadManager.a aVar = new DownloadManager.a();
        Object a = this.a.r().a();
        if (a == null) {
            l.a();
        }
        return (SyncTask) ZeusTransformUtils.preCheckCast(new EffectFetcherTask(arguments, aVar.a((INetworkClient) ZeusTransformUtils.preCheckCast(a, INetworkClient.class, "com.byted.broadcast.lite")).a((IUnZipper) ZeusTransformUtils.preCheckCast(new EffectUnZipper(arguments, this.a), IUnZipper.class, "com.byted.broadcast.lite")).a((IWriteDisk) ZeusTransformUtils.preCheckCast(new EffectWriteDisk(arguments.getEffect()), IWriteDisk.class, "com.byted.broadcast.lite")).a(DownloadType.EFFECT).a(), this.a), SyncTask.class, "com.byted.broadcast.lite");
    }
}
