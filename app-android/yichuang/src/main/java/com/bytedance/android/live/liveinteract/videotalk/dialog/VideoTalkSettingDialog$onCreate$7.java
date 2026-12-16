package com.bytedance.android.live.liveinteract.videotalk.dialog;

import android.view.View;
import android.widget.Switch;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VideoTalkSettingDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkSettingDialog$onCreate$7 extends m implements Function1<View, ab> {
    final /* synthetic */ VideoTalkSettingDialog this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkSettingDialog$onCreate$7(VideoTalkSettingDialog videoTalkSettingDialog) {
        super(1);
        this.this$0 = videoTalkSettingDialog;
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    public final void invoke(View view) {
        l.d(view, "it");
        Switch r8 = (Switch) ZeusTransformUtils.preCheckCast(this.this$0.findViewById(ZeusTransformUtils.mapRes(R.id.switch_send_gift, "id", "switch_send_gift")), Switch.class, "com.byted.broadcast.lite");
        l.b(r8, "switch_send_gift");
        final boolean z = !r8.isChecked();
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", 4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", 11);
        jSONObject.put("value", z ? 1 : 2);
        jSONArray.put(jSONObject);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("incremental_update", jSONArray);
        this.this$0.getMCompositeDisposable().add(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateSetting(this.this$0.getRoom().getId(), (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<d<Void>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkSettingDialog$onCreate$7.1
            public /* synthetic */ void accept(Object obj) {
                accept((d<Void>) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(d<Void> dVar) {
                Switch r5 = (Switch) ZeusTransformUtils.preCheckCast(VideoTalkSettingDialog$onCreate$7.this.this$0.findViewById(ZeusTransformUtils.mapRes(R.id.switch_send_gift, "id", "switch_send_gift")), Switch.class, "com.byted.broadcast.lite");
                l.b(r5, "switch_send_gift");
                r5.setChecked(z);
                c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ey;
                l.b(cVar, "LivePluginProperties.BIG…PPORT_SEND_GIFT_TO_LINKER");
                cVar.setValue(Boolean.valueOf(z));
                HashMap hashMap2 = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("anchor_id", VideoTalkSettingDialog$onCreate$7.this.this$0.getRoom().getOwnerUserId().toString());
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(VideoTalkSettingDialog$onCreate$7.this.this$0.getRoom().getId()));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("room_orientation", VideoTalkSettingDialog$onCreate$7.this.this$0.getIsVertical() ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("gift_guest_switch_type", z ? "on" : "off");
                String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(32);
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
                l.b(changeMode2String, "giftScene");
                map.put("send_gift_scene", changeMode2String);
                h.a().a("gift_guest_switch", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkSettingDialog$onCreate$7.2
            public final void accept(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
    }
}
