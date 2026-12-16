package com.bytedance.android.live.room;

import kotlin.Metadata;

/* compiled from: IDnsOptimizer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/room/IDnsOptimizer;", "", "iDns", "Lcom/ss/optimizer/live/sdk/dns/IDns;", "getIDns", "()Lcom/ss/optimizer/live/sdk/dns/IDns;", "setIDns", "(Lcom/ss/optimizer/live/sdk/dns/IDns;)V", "setupLiveIO", "", "sync", "force", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IDnsOptimizer {
    com.ss.optimizer.live.sdk.dns.e getIDns();

    void setIDns(com.ss.optimizer.live.sdk.dns.e eVar);

    void setupLiveIO();

    void sync(boolean force);
}
