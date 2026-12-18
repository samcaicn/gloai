package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ShowMvpPunishCommand.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/command/ShowMvpPunishCommand;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "currentCount", "", "targetCount", "(II)V", "getCurrentCount", "()I", "getTargetCount", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.a_.k, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class ShowMvpPunishCommand extends a {

    /* renamed from: a, reason: from toString */
    private final int currentCount;

    /* renamed from: b, reason: from toString */
    private final int targetCount;

    /* renamed from: a, reason: from getter */
    public final int getCurrentCount() {
        return this.currentCount;
    }

    /* renamed from: b, reason: from getter */
    public final int getTargetCount() {
        return this.targetCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ShowMvpPunishCommand.class)) {
            return false;
        }
        ShowMvpPunishCommand showMvpPunishCommand = (ShowMvpPunishCommand) ZeusTransformUtils.preCheckCast(other, ShowMvpPunishCommand.class, "com.byted.broadcast.lite");
        return this.currentCount == showMvpPunishCommand.currentCount && this.targetCount == showMvpPunishCommand.targetCount;
    }

    public int hashCode() {
        return (this.currentCount * 31) + this.targetCount;
    }

    public String toString() {
        return "ShowMvpPunishCommand(currentCount=" + this.currentCount + ", targetCount=" + this.targetCount + ")";
    }
}
