package com.bytedance.android.livesdk.dislike.action;

import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.event.DislikeMenuEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FollowAction.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/action/FollowAction;", "Lcom/bytedance/android/livesdk/dislike/action/OptionAction;", "actionsManager", "Lcom/bytedance/android/livesdk/dislike/ActionsManager;", "(Lcom/bytedance/android/livesdk/dislike/ActionsManager;)V", "doClick", "", v.a, "Landroid/view/View;", "logFollow", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FollowAction extends OptionAction {
    private final ActionsManager a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowAction(ActionsManager actionsManager) {
        super(actionsManager);
        l.d(actionsManager, "actionsManager");
        this.a = actionsManager;
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public void a(View view) {
        l.d(view, v.a);
        a.a().a(new DislikeMenuEvent(0, getB(), this.a.getE()));
        b();
    }

    private final void b() {
        i a = h.a().a(s.class);
        l.b(a, FileUtils.FILTER);
        String str = a.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "";
        String str2 = a.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "";
        String str3 = a.a().containsKey("action_type") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("action_type"), String.class, "com.byted.broadcast.lite") : "";
        String str4 = a.a().containsKey("video_id") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("video_id"), String.class, "com.byted.broadcast.lite") : "";
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", str2);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", str3);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "long_press");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room a2 = getB();
        map.put("to_user_id", a2 != null ? a2.getOwnerUserId() : null);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "live_detail");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("video_id", str4);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a3 = e.a(IBroadcastService.class);
        l.b(a3, "ServiceManager.getServic…dcastService::class.java)");
        map2.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(a3, IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        ar arVar = ar.a;
        Room a4 = getB();
        map3.put("live_type", arVar.a(a4 != null ? a4.getStreamType() : null));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("from_room_id", l.-CC.a("from_room_id", h.a().a(s.class)));
        hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(getB()), Map.class, "com.byted.broadcast.lite"));
        h.a().a("livesdk_follow", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }
}
