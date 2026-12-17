package com.bytedance.android.livesdk.chatroom.widget.landscape;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.bl;
import com.bytedance.android.livesdk.widget.gesture.IIndicatorView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LandscapeBrightnessVolumeWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020(H\u0002J\u001f\u0010)\u001a\u00020$2\u0010\u0010*\u001a\f\u0012\u0006\b\u0001\u0012\u00020,\u0018\u00010+H\u0016¢\u0006\u0002\u0010-J\u001f\u0010.\u001a\u00020$2\u0010\u0010*\u001a\f\u0012\u0006\b\u0001\u0012\u00020,\u0018\u00010+H\u0016¢\u0006\u0002\u0010-J\u0016\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u0002012\u0006\u0010'\u001a\u000202J\b\u00103\u001a\u00020$H\u0016J\b\u00104\u001a\u00020$H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/landscape/LandscapeBrightnessVolumeWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "mBrightnessView", "Lcom/bytedance/android/livesdk/widget/gesture/IBrightnessView;", "mVolumeView", "Lcom/bytedance/android/livesdk/widget/gesture/IIndicatorView;", "(Lcom/bytedance/android/livesdk/widget/gesture/IBrightnessView;Lcom/bytedance/android/livesdk/widget/gesture/IIndicatorView;)V", "SCREEN_HEIGHT", "", "SCREEN_WIDTH", "SWIPE_THRESHOLD", "TAG", "", "adjustBright", "", "adjustVolume", "deltaX", "", "deltaY", "enabled", "getEnabled", "()Z", "setEnabled", "(Z)V", "initialX", "initialY", "lastDeltaX", "lastDeltaY", "mCurrentView", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onChanged", "", "t", "onEvent", "event", "Lcom/bytedance/android/livesdk/event/ActivityKeyEvent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onTouchEvent", "view", "Landroid/view/View;", "Landroid/view/MotionEvent;", "onUnload", "sendLog", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeBrightnessVolumeWidget extends LiveRecyclableWidget implements Observer<d> {
    private final String a;
    private final int b;
    private final int c;
    private Room d;
    private c e;
    private boolean f;
    private boolean g;
    private final int h;
    private float i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;
    private Disposable o;
    private boolean p;
    private final com.bytedance.android.livesdk.widget.gesture.a q;
    private final c r;

    public void a(d dVar) {
    }

    public void a(Object[] objArr) {
    }

    /* compiled from: LandscapeBrightnessVolumeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/event/ActivityKeyEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.livesdk.TobGoldBoxHelper.a> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.livesdk.TobGoldBoxHelper.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.TobGoldBoxHelper.a.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.TobGoldBoxHelper.a aVar) {
            LandscapeBrightnessVolumeWidget landscapeBrightnessVolumeWidget = LandscapeBrightnessVolumeWidget.this;
            l.b(aVar, "event");
            landscapeBrightnessVolumeWidget.a(aVar);
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public LandscapeBrightnessVolumeWidget(com.bytedance.android.livesdk.widget.gesture.a aVar, c cVar) {
        com.bytedance.android.livesdk.widget.gesture.a aVar2 = (com.bytedance.android.livesdk.widget.gesture.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.widget.gesture.a.class, "com.byted.broadcast.lite");
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        l.d(aVar2, "mBrightnessView");
        l.d(cVar2, "mVolumeView");
        this.q = aVar2;
        this.r = cVar2;
        this.a = "LandscapeBrightnessVolumeWidget";
        this.b = bl.b();
        this.c = bl.a();
        this.h = an.a(15.0f);
        this.p = true;
    }

    public final void a(boolean z) {
        this.p = z;
    }

    public void b(Object[] objArr) {
        Room room;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.d = room;
        com.bytedance.android.livesdk.widget.gesture.a aVar2 = this.q;
        if (room == null) {
            l.c("mRoom");
        }
        aVar2.a(room);
        com.bytedance.android.livesdk.widget.gesture.a aVar3 = this.q;
        com.bytedance.ies.sdk.widgets.a aVar4 = this.dataCenter;
        l.b(aVar4, "dataCenter");
        aVar3.a(aVar4);
        Disposable subscribe = com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.TobGoldBoxHelper.a.class).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(getAutoUnbindTransformer(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "RxBus.getInstance().regi…event -> onEvent(event) }");
        this.o = subscribe;
        com.bytedance.android.livesdk.provideservices.a.a().a((ViewModel) ZeusTransformUtils.preCheckCast(this.dataCenter, ViewModel.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.TobGoldBoxHelper.a aVar) {
        if (aVar.a != 0) {
            return;
        }
        int i = aVar.b;
        if (i == 24) {
            this.r.e();
            this.r.c();
        } else {
            if (i != 25) {
                return;
            }
            this.r.f();
            this.r.c();
        }
    }

    public void a_() {
        Disposable disposable = this.o;
        if (disposable == null) {
            l.c("mDisposable");
        }
        if (disposable.isDisposed()) {
            return;
        }
        Disposable disposable2 = this.o;
        if (disposable2 == null) {
            l.c("mDisposable");
        }
        disposable2.dispose();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0059, code lost:
    
        if (r0 != 3) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(android.view.View r8, android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeBrightnessVolumeWidget.a(android.view.View, android.view.MotionEvent):boolean");
    }

    private final void b() {
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room = this.d;
        if (room == null) {
            l.c("mRoom");
        }
        String idStr = room.getIdStr();
        l.b(idStr, "mRoom.idStr");
        map.put(DefaultLivePlayerActivity.ROOM_ID, idStr);
        h.a().a(this.f ? "livesdk_fullscreen_gesture_voice" : "livesdk_fullscreen_gesture_brightness", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }
}
