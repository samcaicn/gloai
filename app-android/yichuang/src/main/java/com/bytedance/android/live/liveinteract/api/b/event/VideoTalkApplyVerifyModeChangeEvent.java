package com.bytedance.android.live.liveinteract.api.b.event;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: VideoTalkApplyVerifyModeChangeEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/api/chatroom/event/VideoTalkApplyVerifyModeChangeEvent;", "", "needVerify", "", "(Z)V", "getNeedVerify", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.api.b.a.e, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class VideoTalkApplyVerifyModeChangeEvent {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final boolean needVerify;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, VideoTalkApplyVerifyModeChangeEvent.class)) {
            return this.needVerify == ((VideoTalkApplyVerifyModeChangeEvent) ZeusTransformUtils.preCheckCast(other, VideoTalkApplyVerifyModeChangeEvent.class, "com.byted.broadcast.lite")).needVerify;
        }
        return false;
    }

    public int hashCode() {
        boolean z = this.needVerify;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public String toString() {
        return "VideoTalkApplyVerifyModeChangeEvent(needVerify=" + this.needVerify + ")";
    }

    public VideoTalkApplyVerifyModeChangeEvent(boolean z) {
        this.needVerify = z;
    }
}
