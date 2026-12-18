package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LandscapeVisibilityCommand.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/command/LandscapeVisibilityCommand;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "visibility", "", "(I)V", "getVisibility", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.a_.g, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LandscapeVisibilityCommand extends a {

    /* renamed from: a, reason: from toString */
    private final int visibility;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, LandscapeVisibilityCommand.class)) {
            return this.visibility == ((LandscapeVisibilityCommand) ZeusTransformUtils.preCheckCast(other, LandscapeVisibilityCommand.class, "com.byted.broadcast.lite")).visibility;
        }
        return false;
    }

    public int hashCode() {
        return this.visibility;
    }

    public String toString() {
        return "LandscapeVisibilityCommand(visibility=" + this.visibility + ")";
    }

    public LandscapeVisibilityCommand(int i) {
        this.visibility = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getVisibility() {
        return this.visibility;
    }
}
