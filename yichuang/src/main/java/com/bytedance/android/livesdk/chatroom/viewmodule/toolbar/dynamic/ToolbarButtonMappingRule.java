package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ToolbarComponentConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarButtonMappingRule;", "", "audienceUnfold", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "audienceFold", "anchorUnfold", "anchorFold", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;)V", "getAnchorFold", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "getAnchorUnfold", "getAudienceFold", "getAudienceUnfold", "getButton", "isAnchor", "", "isFold", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ToolbarButtonMappingRule {
    private final ToolbarButton a;
    private final ToolbarButton b;
    private final ToolbarButton c;
    private final ToolbarButton d;

    public ToolbarButtonMappingRule() {
        this(null, null, null, null, 15, null);
    }

    public ToolbarButtonMappingRule(ToolbarButton toolbarButton, ToolbarButton toolbarButton2, ToolbarButton toolbarButton3, ToolbarButton toolbarButton4) {
        this.a = toolbarButton;
        this.b = toolbarButton2;
        this.c = toolbarButton3;
        this.d = toolbarButton4;
    }

    public /* synthetic */ ToolbarButtonMappingRule(ToolbarButton toolbarButton, ToolbarButton toolbarButton2, ToolbarButton toolbarButton3, ToolbarButton toolbarButton4, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (ToolbarButton) ZeusTransformUtils.preCheckCast((Object) null, ToolbarButton.class, "com.byted.broadcast.lite") : toolbarButton, (i & 2) != 0 ? (ToolbarButton) ZeusTransformUtils.preCheckCast((Object) null, ToolbarButton.class, "com.byted.broadcast.lite") : toolbarButton2, (i & 4) != 0 ? (ToolbarButton) ZeusTransformUtils.preCheckCast((Object) null, ToolbarButton.class, "com.byted.broadcast.lite") : toolbarButton3, (i & 8) != 0 ? (ToolbarButton) ZeusTransformUtils.preCheckCast((Object) null, ToolbarButton.class, "com.byted.broadcast.lite") : toolbarButton4);
    }

    public ToolbarButton a(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                return this.d;
            }
            return this.c;
        }
        if (z2) {
            return this.b;
        }
        return this.a;
    }
}
