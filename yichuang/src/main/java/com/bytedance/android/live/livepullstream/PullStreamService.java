package com.bytedance.android.live.livepullstream;

import android.content.Context;
import com.bytedance.android.live.livepullstream.api.ILivePlayerOptimizer;
import com.bytedance.android.live.livepullstream.api.ILiveStatusErrorView;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.livepullstream.service.LivePlayerOptimizer;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.room.IDnsOptimizer;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class PullStreamService implements IPullStreamService {
    public PullStreamService() {
        e.a((Class<PullStreamService>) IPullStreamService.class, this);
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public ILivePlayerOptimizer getLivePlayerOptimizer() {
        return LivePlayerOptimizer.a;
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public IDnsOptimizer getDnsOptimizer() {
        return LivePlayer.playerService().dnsOptimizer();
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public ILiveStatusErrorView getLiveStatusErrorView(Context context, boolean z) {
        return LivePlayer.playerService().getLiveStatusErrorView((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), LivePlayerScene.INSTANCE.getPREVIEW());
    }
}
