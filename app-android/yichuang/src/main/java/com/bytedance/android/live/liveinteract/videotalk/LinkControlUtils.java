package com.bytedance.android.live.liveinteract.videotalk;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: LinkControlUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/LinkControlUtils;", "", "()V", "isBuindingLink", "", "()Z", "setBuindingLink", "(Z)V", "isInviting", "isJoiningChannel", "setJoiningChannel", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkControlUtils {
    public static final LinkControlUtils INSTANCE = new LinkControlUtils();
    private static boolean isBuindingLink;
    public static boolean isInviting;
    private static boolean isJoiningChannel;

    private LinkControlUtils() {
    }

    public final boolean isBuindingLink() {
        return isBuindingLink;
    }

    public final void setBuindingLink(boolean z) {
        isBuindingLink = z;
    }

    public final boolean isJoiningChannel() {
        return isJoiningChannel;
    }

    public final void setJoiningChannel(boolean z) {
        isJoiningChannel = z;
    }
}
