package com.bytedance.android.livesdk.viewmodel;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVoiceTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneEvent;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VoiceTalkRoomSubScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/VoiceTalkRoomSubScene;", "Lcom/bytedance/android/livesdk/chatroom/viewmodel/IVoiceTalkRoomSubScene;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "_subScene", "Lio/reactivex/subjects/BehaviorSubject;", "Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneEvent;", "sceneEventObservable", "Lio/reactivex/Observable;", "getSceneEventObservable", "()Lio/reactivex/Observable;", "value", "switchSceneEvent", "getSwitchSceneEvent", "()Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneEvent;", "setSwitchSceneEvent", "(Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneEvent;)V", "reset", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.as.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VoiceTalkRoomSubScene implements IVoiceTalkRoomSubScene {
    private final BehaviorSubject<SwitchSceneEvent> b;
    private final Observable<SwitchSceneEvent> c;
    private final a d;

    public VoiceTalkRoomSubScene(a aVar) {
        l.d(aVar, "dataCenter");
        this.d = aVar;
        BehaviorSubject<SwitchSceneEvent> createDefault = BehaviorSubject.createDefault(new SwitchSceneEvent(0, false, 2, null));
        l.b(createDefault, "BehaviorSubject.createDe…icScene.SCENE_NONE)\n    )");
        this.b = createDefault;
        this.c = (Observable) ZeusTransformUtils.preCheckCast(createDefault, Observable.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IVoiceTalkRoomSubScene
    public SwitchSceneEvent a() {
        SwitchSceneEvent switchSceneEvent = (SwitchSceneEvent) ZeusTransformUtils.preCheckCast(this.b.getValue(), SwitchSceneEvent.class, "com.byted.broadcast.lite");
        return switchSceneEvent != null ? switchSceneEvent : new SwitchSceneEvent(0, false, 2, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IVoiceTalkRoomSubScene
    public void a(SwitchSceneEvent switchSceneEvent) {
        l.d(switchSceneEvent, "value");
        if (!com.bytedance.android.live.core.utils.l.b(this.d, false, 1, (Object) null) && switchSceneEvent.getA() == 10) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_VOICE_CHAT_ROOM_GUEST_SUPPORT_SHORT_VIDEO;
            l.b(settingKey, "LiveSettingKeys.LIVE_VOI…GUEST_SUPPORT_SHORT_VIDEO");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_support_short_video_tips, "string", "ttlive_guest_not_support_short_video_tips"));
                switchSceneEvent = new SwitchSceneEvent(5, switchSceneEvent.getB());
            }
        }
        BehaviorSubject<SwitchSceneEvent> behaviorSubject = this.b;
        if (!IVoiceTalkRoomSubScene.a.a().contains(Integer.valueOf(switchSceneEvent.getA()))) {
            switchSceneEvent = new SwitchSceneEvent(0, false, 2, null);
        }
        behaviorSubject.onNext(switchSceneEvent);
    }
}
