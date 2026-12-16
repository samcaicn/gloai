package com.bytedance.android.livesdk.wgamex.gameinvite;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: WGameXInviteManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameXInviteManager;", "Lcom/bytedance/android/livesdk/chatroom/wgamex/IWGameXInviteManager;", "_anchorViewModel", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;", "(Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;)V", "anchorViewModel", "getAnchorViewModel", "()Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;", "observeProfileInviteState", "Lio/reactivex/Observable;", "Lkotlin/Pair;", "", "", "roomId", "", "userId", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WGameXInviteManager implements com.bytedance.android.livesdk.chatroom.wgamex.b {
    private final AnchorInviteViewModel a;

    public WGameXInviteManager(AnchorInviteViewModel anchorInviteViewModel) {
        kotlin.jvm.internal.l.d(anchorInviteViewModel, "_anchorViewModel");
        this.a = anchorInviteViewModel;
    }

    public /* synthetic */ ViewModel a() {
        return (ViewModel) ZeusTransformUtils.preCheckCast(getA(), ViewModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: b, reason: from getter */
    public AnchorInviteViewModel getA() {
        return this.a;
    }
}
