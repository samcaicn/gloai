package com.bytedance.android.live.liveinteract.voicechat.emoji.panel;

import android.view.View;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ChatRoomPanelItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/ChatRoomPanelItem;", "", "action", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/PanelActionProvider;", "(Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/PanelActionProvider;)V", "getAction", "()Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/PanelActionProvider;", "customIcon", "", "icon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getIcon", "", "getText", "", "onClick", v.a, "Landroid/view/View;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class ChatRoomPanelItem {
    private final PanelActionProvider a;

    public abstract int a();

    public abstract void a(View view);

    public void a(HSImageView hSImageView) {
        l.d(hSImageView, "icon");
    }

    public abstract String b();

    public ChatRoomPanelItem(PanelActionProvider panelActionProvider) {
        PanelActionProvider panelActionProvider2 = (PanelActionProvider) ZeusTransformUtils.wrapperContextForParams(panelActionProvider, PanelActionProvider.class, "com.byted.broadcast.lite");
        l.d(panelActionProvider2, "action");
        this.a = panelActionProvider2;
    }

    /* renamed from: c, reason: from getter */
    public final PanelActionProvider getA() {
        return this.a;
    }
}
