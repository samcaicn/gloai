package com.bytedance.android.livesdk.viewmodel;

import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VideoTalkRoomSubScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/VideoTalkRoomSubScene;", "Lcom/bytedance/android/livesdk/chatroom/viewmodel/IVideoTalkRoomSubScene;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "_subScene", "Lio/reactivex/subjects/BehaviorSubject;", "Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneWithPlayModeEvent;", "sceneEventObservable", "Lio/reactivex/Observable;", "getSceneEventObservable", "()Lio/reactivex/Observable;", "value", "switchSceneEvent", "getSwitchSceneEvent", "()Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneWithPlayModeEvent;", "setSwitchSceneEvent", "(Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneWithPlayModeEvent;)V", "reset", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.as.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkRoomSubScene implements IVideoTalkRoomSubScene {
    private final BehaviorSubject<SwitchSceneWithPlayModeEvent> b;
    private final Observable<SwitchSceneWithPlayModeEvent> c;
    private final a d;

    public VideoTalkRoomSubScene(a aVar) {
        l.d(aVar, "dataCenter");
        this.d = aVar;
        BehaviorSubject<SwitchSceneWithPlayModeEvent> createDefault = BehaviorSubject.createDefault(new SwitchSceneWithPlayModeEvent(0, null));
        l.b(createDefault, "BehaviorSubject.createDe…e.SCENE_NONE, null)\n    )");
        this.b = createDefault;
        this.c = (Observable) ZeusTransformUtils.preCheckCast(createDefault, Observable.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene
    public SwitchSceneWithPlayModeEvent a() {
        SwitchSceneWithPlayModeEvent switchSceneWithPlayModeEvent = (SwitchSceneWithPlayModeEvent) ZeusTransformUtils.preCheckCast(this.b.getValue(), SwitchSceneWithPlayModeEvent.class, "com.byted.broadcast.lite");
        return switchSceneWithPlayModeEvent != null ? switchSceneWithPlayModeEvent : new SwitchSceneWithPlayModeEvent(0, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene
    public void a(SwitchSceneWithPlayModeEvent switchSceneWithPlayModeEvent) {
        l.d(switchSceneWithPlayModeEvent, "value");
        BehaviorSubject<SwitchSceneWithPlayModeEvent> behaviorSubject = this.b;
        if (!IVideoTalkRoomSubScene.a.a().contains(Integer.valueOf(switchSceneWithPlayModeEvent.getA()))) {
            switchSceneWithPlayModeEvent = new SwitchSceneWithPlayModeEvent(0, null);
        }
        behaviorSubject.onNext(switchSceneWithPlayModeEvent);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene
    public Observable<SwitchSceneWithPlayModeEvent> b() {
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene
    public void c() {
        a(new SwitchSceneWithPlayModeEvent(0, null));
    }
}
