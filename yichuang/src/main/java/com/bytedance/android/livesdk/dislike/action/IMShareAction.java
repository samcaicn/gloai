package com.bytedance.android.livesdk.dislike.action;

import android.view.View;
import com.bytedance.android.live.base.model.user.e;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.event.DislikeMenuEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IMShareAction.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/action/IMShareAction;", "Lcom/bytedance/android/livesdk/dislike/action/OptionAction;", "actionsManager", "Lcom/bytedance/android/livesdk/dislike/ActionsManager;", "contact", "Lcom/bytedance/android/live/base/model/user/ContactUser;", "(Lcom/bytedance/android/livesdk/dislike/ActionsManager;Lcom/bytedance/android/live/base/model/user/ContactUser;)V", "doClick", "", v.a, "Landroid/view/View;", "logShare", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class IMShareAction extends OptionAction {
    private final ActionsManager a;
    private final e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareAction(ActionsManager actionsManager, e eVar) {
        super(actionsManager);
        l.d(actionsManager, "actionsManager");
        l.d(eVar, "contact");
        this.a = actionsManager;
        this.b = eVar;
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public void a(View view) {
        l.d(view, v.a);
        DislikeMenuEvent dislikeMenuEvent = new DislikeMenuEvent(3, getB(), this.a.getE());
        dislikeMenuEvent.a(this.b);
        a.a().a(dislikeMenuEvent);
        a(this.b);
    }

    private final void a(e eVar) {
        i a = h.a().a(s.class);
        l.b(a, FileUtils.FILTER);
        String str = a.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "";
        String str2 = a.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "";
        String str3 = a.a().containsKey("action_type") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("action_type"), String.class, "com.byted.broadcast.lite") : "";
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", str2);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", str3);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("share_platform", "long_press");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("to_user_id", TTLiveSDKContext.getHostService().e().a(eVar));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "live_detail");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("from_room_id", l.-CC.a("from_room_id", h.a().a(s.class)));
        h.a().a("livesdk_share", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, j.a()});
    }
}
