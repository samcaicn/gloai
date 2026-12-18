package com.bytedance.android.livesdk.floatview;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.view.AudioWaveView;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.live.api.RoomStatApi;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdk.utils.bk;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: VideoFloatWindowView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 L2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001LB\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010#\u001a\u00020$H\u0003J\b\u0010%\u001a\u00020\u0011H\u0002J\b\u0010&\u001a\u00020$H\u0002J\u0018\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0002J\n\u0010*\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010+\u001a\u0004\u0018\u00010\u0019J\b\u0010,\u001a\u00020\u0001H\u0016J\b\u0010-\u001a\u00020$H\u0002J\b\u0010.\u001a\u00020$H\u0002J\b\u0010/\u001a\u00020$H\u0002J\b\u00100\u001a\u00020$H\u0016J\u0012\u00101\u001a\u00020$2\b\u00102\u001a\u0004\u0018\u000103H\u0014J\b\u00104\u001a\u00020$H\u0016J\b\u00105\u001a\u00020$H\u0016J\b\u00106\u001a\u00020$H\u0016J\b\u00107\u001a\u00020$H\u0016J\b\u00108\u001a\u00020$H\u0016J\b\u00109\u001a\u00020$H\u0016J\b\u0010:\u001a\u00020$H\u0016J\b\u0010;\u001a\u00020$H\u0016J\b\u0010<\u001a\u00020$H\u0002J\b\u0010=\u001a\u00020$H\u0016J\u0010\u0010>\u001a\u00020$2\u0006\u0010\u0004\u001a\u00020\fH\u0016J\u0012\u0010?\u001a\u00020$2\b\u0010@\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010A\u001a\u00020$H\u0002J\u0012\u0010B\u001a\u00020$2\b\u0010C\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010D\u001a\u00020$H\u0002J\b\u0010E\u001a\u00020$H\u0002J\b\u0010F\u001a\u00020$H\u0002J\b\u0010G\u001a\u00020$H\u0002J\b\u0010H\u001a\u00020$H\u0016J\u000e\u0010I\u001a\u00020$2\u0006\u00100\u001a\u00020\u0011J\b\u0010J\u001a\u00020$H\u0016J\b\u0010K\u001a\u00020$H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdk/floatview/IVideoFloatView;", "Lcom/bytedance/android/livesdk/utils/ScreenObserver$ScreenStateListener;", "context", "Landroid/content/Context;", "type", "", "(Landroid/content/Context;I)V", "checkPlayDisposable", "Lio/reactivex/disposables/Disposable;", "containerContext", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity;", "disposable", "mFloatViewListener", "Lcom/bytedance/android/livesdk/floatview/IFloatViewListener;", "mLiveAlive", "", "mLivePlayerView", "Lcom/bytedance/android/livesdkapi/view/ILivePlayerView;", "mPlayerCallback", "Lcom/bytedance/android/livesdkapi/view/ILivePlayerView$PlayerCallback;", "mQueryInterval", "", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mStartCheckTime", "mType", "margin", "screenObserver", "Lcom/bytedance/android/livesdk/utils/ScreenObserver;", "videoFloatLogger", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowViewLogger;", "videoHeight", "videoWidth", "checkLiveAlive", "", "checkSameRoom", "clickMute", "createCountDownObservable", "countDownTime", "delayTime", "getContainContext", "getCurRoomData", "getVideoContainer", "init", "initData", "initView", "mute", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onPause", "onResume", "onScreenOff", "onScreenOn", "onStart", "onStop", "onUserPresent", "reset", "resetView", "resumeNormal", "setContainContext", "setFloatViewListener", "listener", "showEndView", "start", "room", "startAudioLinkAnim", "startCheckAudioCollision", "startCheckLiveState", "startPlayer", "stop", "toggleLiveAudio", "unMute", "updateView", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFloatWindowView extends FrameLayout implements IVideoFloatView, bk.b {
    public static final a a = new a(null);
    private IFloatViewListener b;
    private Disposable c;
    private Disposable d;
    private Room e;
    private ILivePlayerView f;
    private int g;
    private int h;
    private InnerContextEntity i;
    private int j;
    private final int k;
    private VideoFloatWindowViewLogger l;
    private bk m;
    private long n;
    private long o;
    private boolean p;
    private final ILivePlayerView.PlayerCallback q;
    private HashMap r;

    public View a(int i2) {
        if (this.r == null) {
            this.r = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.r.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.r.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void i() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/ListResponse;", "Lcom/bytedance/android/livesdk/live/model/RoomStatsModel;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.c<com.bytedance.android.livesdk.live.model.e>> {
        final /* synthetic */ Room b;

        b(Room room) {
            this.b = room;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.c.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.c<com.bytedance.android.livesdk.live.model.e> cVar) {
            List<com.bytedance.android.livesdk.live.model.e> list = cVar.b;
            boolean z = false;
            com.bytedance.android.livesdk.live.model.e eVar = null;
            if (list != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    T next = it.next();
                    if (((com.bytedance.android.livesdk.live.model.e) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.livesdk.live.model.e.class, "com.byted.broadcast.lite")).a == this.b.getId()) {
                        eVar = next;
                        break;
                    }
                }
                eVar = (com.bytedance.android.livesdk.live.model.e) ZeusTransformUtils.preCheckCast(eVar, com.bytedance.android.livesdk.live.model.e.class, "com.byted.broadcast.lite");
            }
            if (eVar != null && eVar.b) {
                z = true;
            }
            if (!z && VideoFloatWindowView.this.p != z) {
                VideoFloatWindowView.this.o();
            }
            VideoFloatWindowView.this.p = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Long> {
        final /* synthetic */ long b;

        d(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(VideoFloatWindowView.this.a(ZeusTransformUtils.mapRes(R.id.float_end_count_down, "id", "float_end_count_down")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "float_end_count_down");
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_float_end_count_down, "string", "ttlive_float_end_count_down");
            long j = this.b;
            kotlin.jvm.internal.l.b(l, "it");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes, new Object[]{Long.valueOf((j - l.longValue()) - 1)}), CharSequence.class, "com.byted.broadcast.lite"));
            if ((this.b - l.longValue()) - 1 == 0) {
                VideoFloatWindowViewLogger videoFloatWindowViewLogger = VideoFloatWindowView.this.l;
                if (videoFloatWindowViewLogger != null) {
                    VideoFloatWindowViewLogger.a(videoFloatWindowViewLogger, true, null, null, 6, null);
                }
                IFloatViewListener iFloatViewListener = VideoFloatWindowView.this.b;
                if (iFloatViewListener != null) {
                    iFloatViewListener.d();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Long> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ILivePlayerView iLivePlayerView;
            IService a = com.bytedance.android.live.m.e.a(IHostApp.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getService(IHostApp::class.java)");
            Boolean isHostPlaying = ((IHostApp) ZeusTransformUtils.preCheckCast(a, IHostApp.class, "com.byted.broadcast.lite")).isHostPlaying();
            kotlin.jvm.internal.l.b(isHostPlaying, "ServiceManager.getServic…class.java).isHostPlaying");
            if (!isHostPlaying.booleanValue() || (iLivePlayerView = VideoFloatWindowView.this.f) == null) {
                return;
            }
            iLivePlayerView.setMute(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Consumer<Throwable> {
        public static final k a = new k();

        k() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowView$Companion;", "", "()V", "CHECK_INTERVAL", "", "RADIO_EFFECT_URL_DOUYIN", "", "TIME_5000L", "TYPE_IN", "", "TYPE_OUT", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public static final /* synthetic */ void a(VideoFloatWindowView videoFloatWindowView, ILivePlayerView iLivePlayerView) {
        videoFloatWindowView.f = (ILivePlayerView) ZeusTransformUtils.wrapperContextForParams(iLivePlayerView, ILivePlayerView.class, "com.byted.broadcast.lite");
    }

    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¨\u0006\u0016"}, d2 = {"com/bytedance/android/livesdk/floatview/VideoFloatWindowView$mPlayerCallback$1", "Lcom/bytedance/android/livesdkapi/view/ILivePlayerView$PlayerCallback;", "onBufferingEnd", "", "onBufferingStart", "onError", "errorMsg", "", "onInteractSeiUpdate", "parameter", "", "onMute", "mute", "", "onPlayComplete", "onPlayDisplayed", "onRoomFinish", "onUserKicked", "onVideoSizeChanged", "width", "", "height", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements ILivePlayerView.PlayerCallback {
        public void onBufferingEnd() {
        }

        public void onBufferingStart() {
        }

        public void onInteractSeiUpdate(Object parameter) {
        }

        i() {
        }

        public void onPlayComplete() {
            VideoFloatWindowView.this.v();
        }

        public void onPlayDisplayed() {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(VideoFloatWindowView.this.a(ZeusTransformUtils.mapRes(R.id.flaot_edge, "id", "flaot_edge")), FrameLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(frameLayout, "flaot_edge");
            frameLayout.setVisibility(0);
            Room room = VideoFloatWindowView.this.e;
            if (room != null && room.getStreamType() != LiveMode.AUDIO) {
                HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(VideoFloatWindowView.this.a(ZeusTransformUtils.mapRes(R.id.float_background_view, "id", "float_background_view")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView, "float_background_view");
                hSImageView.setVisibility(8);
            }
            VideoFloatWindowViewLogger videoFloatWindowViewLogger = VideoFloatWindowView.this.l;
            if (videoFloatWindowViewLogger != null) {
                videoFloatWindowViewLogger.a(VideoFloatWindowView.this.getI(), VideoFloatWindowView.this.e, VideoFloatWindowView.this.g <= VideoFloatWindowView.this.h);
            }
        }

        public void onUserKicked() {
            VideoFloatWindowViewLogger videoFloatWindowViewLogger = VideoFloatWindowView.this.l;
            if (videoFloatWindowViewLogger != null) {
                VideoFloatWindowViewLogger.a(videoFloatWindowViewLogger, true, null, null, 6, null);
            }
            IFloatViewListener iFloatViewListener = VideoFloatWindowView.this.b;
            if (iFloatViewListener != null) {
                iFloatViewListener.c();
            }
        }

        public void onRoomFinish() {
            if (VideoFloatWindowView.this.u()) {
                VideoFloatWindowView.this.o();
            }
        }

        public void onError(String errorMsg) {
            VideoFloatWindowView.this.v();
        }

        public void onVideoSizeChanged(int width, int height) {
            VideoFloatWindowView.this.g = width;
            VideoFloatWindowView.this.h = height;
            VideoFloatWindowView.this.r();
        }

        public void onMute(boolean mute) {
            View a = VideoFloatWindowView.this.a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
            kotlin.jvm.internal.l.b(a, "float_mute");
            a.setSelected(mute);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoFloatWindowView(android.content.Context r5, int r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>(r5)
            r5 = 1
            r4.j = r5
            android.content.Context r0 = r4.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            r2 = 1095761920(0x41500000, float:13.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r2)
            int r0 = (int) r0
            r4.k = r0
            r2 = 5000(0x1388, double:2.4703E-320)
            r4.o = r2
            r4.p = r5
            com.bytedance.android.livesdk.floatview.m$i r5 = new com.bytedance.android.livesdk.floatview.m$i
            r5.<init>()
            java.lang.Class<com.bytedance.android.livesdkapi.view.ILivePlayerView$PlayerCallback> r0 = com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            com.bytedance.android.livesdkapi.view.ILivePlayerView$PlayerCallback r5 = (com.bytedance.android.livesdkapi.view.ILivePlayerView.PlayerCallback) r5
            r4.q = r5
            r4.j = r6
            r4.k()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.VideoFloatWindowView.<init>(android.content.Context, int):void");
    }

    private final void k() {
        m();
        l();
    }

    private final void l() {
        ((DragRelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_drag_container, "id", "float_drag_container")), DragRelativeLayout.class, "com.byted.broadcast.lite")).a(this.j == 1);
        this.l = new VideoFloatWindowViewLogger(this.j);
    }

    private final void m() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_float_view, "layout", "ttlive_float_view"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse("http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/big_party_radio_effect.webp")).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        kotlin.jvm.internal.l.b(j2, "Fresco.newDraweeControll…\n                .build()");
        com.facebook.drawee.g.a aVar = (com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_radio_effect, "id", "float_radio_effect")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView, "float_radio_effect");
        hSImageView.setController(aVar);
        a(ZeusTransformUtils.mapRes(R.id.float_close, "id", "float_close")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View a2 = a(ZeusTransformUtils.mapRes(R.id.float_close, "id", "float_close"));
        kotlin.jvm.internal.l.b(a2, "float_close");
        a2.setContentDescription((CharSequence) ZeusTransformUtils.preCheckCast("关闭", CharSequence.class, "com.byted.broadcast.lite"));
        a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View a3 = a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
        kotlin.jvm.internal.l.b(a3, "float_mute");
        a3.setContentDescription((CharSequence) ZeusTransformUtils.preCheckCast("声音打开/声音关闭", CharSequence.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_back, "id", "float_end_back")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (this.j == 1) {
            ((FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            DragRelativeLayout dragRelativeLayout = (DragRelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_drag_container, "id", "float_drag_container")), DragRelativeLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(dragRelativeLayout, "float_drag_container");
            ViewGroup.LayoutParams layoutParams = dragRelativeLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            int i2 = this.k;
            layoutParams2.setMargins(i2, i2, i2, i2);
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(frameLayout, "float_container");
            frameLayout.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoFloatWindowViewLogger videoFloatWindowViewLogger = VideoFloatWindowView.this.l;
            if (videoFloatWindowViewLogger != null) {
                videoFloatWindowViewLogger.a(false, VideoFloatWindowView.this.getI(), VideoFloatWindowView.this.e);
            }
            IFloatViewListener iFloatViewListener = VideoFloatWindowView.this.b;
            if (iFloatViewListener != null) {
                iFloatViewListener.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoFloatWindowView.this.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IFloatViewListener iFloatViewListener = VideoFloatWindowView.this.b;
            if (iFloatViewListener != null) {
                iFloatViewListener.e();
            }
            VideoFloatWindowViewLogger videoFloatWindowViewLogger = VideoFloatWindowView.this.l;
            if (videoFloatWindowViewLogger != null) {
                videoFloatWindowViewLogger.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IFloatViewListener iFloatViewListener = VideoFloatWindowView.this.b;
            if (iFloatViewListener != null) {
                iFloatViewListener.b();
            }
            VideoFloatWindowLogger a = VideoFloatWindowLogger.a.a();
            VideoFloatWindowViewLogger videoFloatWindowViewLogger = VideoFloatWindowView.this.l;
            a.a("in", videoFloatWindowViewLogger != null ? videoFloatWindowViewLogger.getG() : null, VideoFloatWindowView.this.getI(), VideoFloatWindowView.this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        View a2 = a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
        kotlin.jvm.internal.l.b(a2, "float_mute");
        if (!a2.isSelected()) {
            d();
        } else {
            c();
        }
    }

    public void c() {
        View a2 = a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
        kotlin.jvm.internal.l.b(a2, "float_mute");
        kotlin.jvm.internal.l.b(a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute")), "float_mute");
        a2.setSelected(!r1.isSelected());
        com.bytedance.android.livesdk.utils.f.a();
        ILivePlayerView iLivePlayerView = this.f;
        if (iLivePlayerView != null) {
            iLivePlayerView.setMute(false);
        }
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.c(getI(), this.e);
        }
        VideoFloatWindowViewLogger videoFloatWindowViewLogger2 = this.l;
        if (videoFloatWindowViewLogger2 != null) {
            videoFloatWindowViewLogger2.f();
        }
    }

    public void d() {
        View a2 = a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
        kotlin.jvm.internal.l.b(a2, "float_mute");
        kotlin.jvm.internal.l.b(a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute")), "float_mute");
        a2.setSelected(!r1.isSelected());
        ILivePlayerView iLivePlayerView = this.f;
        if (iLivePlayerView != null) {
            iLivePlayerView.setMute(true);
        }
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.e();
        }
        VideoFloatWindowViewLogger videoFloatWindowViewLogger2 = this.l;
        if (videoFloatWindowViewLogger2 != null) {
            videoFloatWindowViewLogger2.b(getI(), this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.d(getI(), this.e);
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_tv, "id", "float_end_tv")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "float_end_tv");
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_back, "id", "float_end_back")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "float_end_back");
        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(frameLayout, "float_container");
        int i2 = frameLayout.getLayoutParams().width;
        FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(frameLayout2, "float_container");
        if (i2 >= frameLayout2.getLayoutParams().height) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class) ? null : layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams3 != null) {
                layoutParams3.topMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 20.0f);
            }
            Room room = this.e;
            if ((room != null ? room.getStreamType() : null) == LiveMode.AUDIO) {
                layoutParams2.width = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 86.0f);
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams2, RelativeLayout.LayoutParams.class) ? layoutParams2 : null, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams4 != null) {
                    layoutParams4.bottomMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f);
                }
            } else {
                layoutParams2.width = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 100.0f);
                RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams2, RelativeLayout.LayoutParams.class) ? layoutParams2 : null, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams5 != null) {
                    layoutParams5.bottomMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 17.0f);
                }
            }
        } else {
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(layoutParams2, RelativeLayout.LayoutParams.class) ? null : layoutParams2, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams6 != null) {
                layoutParams6.bottomMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f);
            }
            layoutParams2.width = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 93.0f);
            RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class) ? layoutParams : null, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams7 != null) {
                layoutParams7.topMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 73.0f);
            }
        }
        if (this.j == 1) {
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_back, "id", "float_end_back")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView3, "float_end_back");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_float_back_room, "string", "ttlive_float_back_room")), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_back, "id", "float_end_back")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView4, "float_end_back");
            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_float_back, "string", "ttlive_float_back")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (VideoFloatWindowViewLogger.a.a(this.e)) {
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_back, "id", "float_end_back")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView5, "float_end_back");
            textView5.setVisibility(8);
        } else {
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_back, "id", "float_end_back")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView6, "float_end_back");
            textView6.setVisibility(0);
        }
        TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_tv, "id", "float_end_tv")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView7, "float_end_tv");
        textView7.setLayoutParams(layoutParams);
        TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_back, "id", "float_end_back")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView8, "float_end_back");
        textView8.setLayoutParams(layoutParams2);
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_view_container, "id", "float_end_view_container")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout, "float_end_view_container");
        relativeLayout.setVisibility(0);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_background_view, "id", "float_background_view")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView, "float_background_view");
        hSImageView.setVisibility(0);
        RelativeLayout relativeLayout2 = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_video_view_container, "id", "float_video_view_container")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout2, "float_video_view_container");
        relativeLayout2.setVisibility(8);
        AudioWaveView audioWaveView = (AudioWaveView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_wave_view, "id", "float_audio_wave_view")), AudioWaveView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(audioWaveView, "float_audio_wave_view");
        audioWaveView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_link_container, "id", "float_audio_link_container")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "float_audio_link_container");
        linearLayout.setVisibility(8);
        View a2 = a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
        kotlin.jvm.internal.l.b(a2, "float_mute");
        a2.setVisibility(8);
        this.c = a(6L, 0L);
        ILivePlayerView iLivePlayerView = this.f;
        if (iLivePlayerView != null) {
            iLivePlayerView.stop(true);
        }
    }

    public void setFloatViewListener(IFloatViewListener iFloatViewListener) {
        this.b = (IFloatViewListener) ZeusTransformUtils.wrapperContextForParams(iFloatViewListener, IFloatViewListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.floatview.IVideoFloatView
    public void a() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        Disposable disposable2 = this.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.d = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        bk bkVar = this.m;
        if (bkVar != null) {
            bkVar.a();
        }
        this.m = (bk) ZeusTransformUtils.preCheckCast((Object) null, bk.class, "com.byted.broadcast.lite");
        ILivePlayerView iLivePlayerView = this.f;
        if (iLivePlayerView != null) {
            iLivePlayerView.stop(true);
        }
        ILivePlayerView iLivePlayerView2 = this.f;
        if (iLivePlayerView2 != null) {
            iLivePlayerView2.detachParentView();
        }
        this.f = (ILivePlayerView) ZeusTransformUtils.preCheckCast((Object) null, ILivePlayerView.class, "com.byted.broadcast.lite");
        s();
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.b(getI(), this.e, this.g <= this.h);
        }
        VideoFloatWindowViewLogger videoFloatWindowViewLogger2 = this.l;
        if (videoFloatWindowViewLogger2 != null) {
            videoFloatWindowViewLogger2.c(getI(), this.e);
        }
        VideoFloatWindowViewLogger videoFloatWindowViewLogger3 = this.l;
        if (videoFloatWindowViewLogger3 != null) {
            videoFloatWindowViewLogger3.h();
        }
        this.h = 0;
        this.g = 0;
        this.e = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite");
        this.p = true;
    }

    @Override // com.bytedance.android.livesdk.floatview.IVideoFloatView
    public void b() {
        this.e = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite");
        this.p = true;
    }

    public void e() {
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.b();
        }
    }

    public void f() {
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.c();
        }
    }

    public FrameLayout getVideoContainer() {
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(frameLayout, "float_container");
        return frameLayout;
    }

    @Override // com.bytedance.android.livesdk.floatview.IVideoFloatView
    public void a(Room room) {
        User owner;
        ImageModel avatarThumb;
        User owner2;
        User owner3;
        String str;
        com.bytedance.android.live.base.model.user.h author;
        this.p = true;
        if (this.j == 0 && this.m == null) {
            bk bkVar = new bk((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            this.m = bkVar;
            bkVar.a((bk.b) ZeusTransformUtils.preCheckCast(this, bk.b.class, "com.byted.broadcast.lite"));
        }
        if (this.j == 1 && this.d == null) {
            t();
        }
        Room room2 = this.e;
        if (room2 != null) {
            long id = room2.getId();
            if (room != null && id == room.getId()) {
                if (room2.getStreamType() == LiveMode.AUDIO && room2.isWithLinkMic()) {
                    q();
                    return;
                }
                return;
            }
        }
        this.e = room;
        com.bytedance.android.livesdk.ak.a.a().a(new y(32));
        p();
        View a2 = a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
        kotlin.jvm.internal.l.b(a2, "float_mute");
        a2.setSelected(false);
        Room room3 = this.e;
        String str2 = null;
        if ((room3 != null ? room3.getStreamType() : null) == LiveMode.AUDIO) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_background_view, "id", "float_background_view")), HSImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(hSImageView, "float_background_view");
            hSImageView.setVisibility(0);
            Room room4 = this.e;
            if (room4 != null && room4.isWithLinkMic()) {
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_link_container, "id", "float_audio_link_container")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout, "float_audio_link_container");
                linearLayout.setVisibility(8);
                AudioWaveView audioWaveView = (AudioWaveView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_wave_view, "id", "float_audio_wave_view")), AudioWaveView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(audioWaveView, "float_audio_wave_view");
                audioWaveView.setVisibility(0);
                q();
            } else {
                LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_link_container, "id", "float_audio_link_container")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout2, "float_audio_link_container");
                linearLayout2.setVisibility(0);
                AudioWaveView audioWaveView2 = (AudioWaveView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_wave_view, "id", "float_audio_wave_view")), AudioWaveView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(audioWaveView2, "float_audio_wave_view");
                audioWaveView2.setVisibility(8);
                com.bytedance.android.livesdk.chatroom.utils.l.b((VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_anchor_head, "id", "float_anchor_head")), VHeadView.class, "com.byted.broadcast.lite"), (room == null || (owner3 = room.getOwner()) == null) ? null : owner3.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_anchor_name, "id", "float_anchor_name")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "float_anchor_name");
                if (room != null && (owner2 = room.getOwner()) != null) {
                    str2 = owner2.getNickName();
                }
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"));
            }
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_background_view, "id", "float_background_view")), HSImageView.class, "com.byted.broadcast.lite");
            SettingKey<com.bytedance.android.livesdk.model.e> settingKey = LiveSettingKeys.LIVE_AUDIO_LIVE_BG;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_AUDIO_LIVE_BG");
            com.bytedance.android.livesdk.model.e eVar = (com.bytedance.android.livesdk.model.e) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.model.e.class, "com.byted.broadcast.lite");
            Room room5 = this.e;
            if (room5 == null || (author = room5.author()) == null || (str = author.getId()) == null) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, com.bytedance.android.livesdk.model.e.a(eVar, str));
        } else {
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_background_view, "id", "float_background_view")), HSImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(hSImageView3, "float_background_view");
            hSImageView3.setVisibility(8);
            float screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) / UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            List urls = (room == null || (owner = room.getOwner()) == null || (avatarThumb = owner.getAvatarThumb()) == null) ? null : avatarThumb.getUrls();
            if (Lists.notEmpty(urls)) {
                com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_background_view, "id", "float_background_view")), HSImageView.class, "com.byted.broadcast.lite"), new ImageModel((String) null, urls), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(2, screenWidth, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("res://");
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                sb.append(context.getPackageName());
                sb.append("/");
                sb.append(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_default_bg, "drawable", "ttlive_ic_live_default_bg"));
                com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_background_view, "id", "float_background_view")), HSImageView.class, "com.byted.broadcast.lite"), sb.toString(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, screenWidth, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
            }
            AudioWaveView audioWaveView3 = (AudioWaveView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_wave_view, "id", "float_audio_wave_view")), AudioWaveView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(audioWaveView3, "float_audio_wave_view");
            audioWaveView3.setVisibility(8);
        }
        IFloatViewListener iFloatViewListener = this.b;
        if (iFloatViewListener != null) {
            iFloatViewListener.a();
        }
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.d();
        }
        VideoFloatWindowViewLogger videoFloatWindowViewLogger2 = this.l;
        if (videoFloatWindowViewLogger2 != null) {
            videoFloatWindowViewLogger2.a(getI(), this.e);
        }
    }

    private final void p() {
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(frameLayout, "float_container");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.width = 1;
        layoutParams.height = 1;
        ((FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite")).post((Runnable) ZeusTransformUtils.preCheckCast(new l(), Runnable.class, "com.byted.broadcast.lite"));
        w();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoFloatWindowView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.m$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            VideoFloatWindowView videoFloatWindowView = VideoFloatWindowView.this;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(videoFloatWindowView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            Room room = VideoFloatWindowView.this.e;
            long id = room != null ? room.getId() : -1L;
            Room room2 = VideoFloatWindowView.this.e;
            if (room2 == null || (str = room2.getOwnerUserId()) == null) {
                str = "";
            }
            VideoFloatWindowView.a(videoFloatWindowView, (ILivePlayerView) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.player.f.a(context, id, str), ILivePlayerView.class, "com.byted.broadcast.lite"));
            ILivePlayerView iLivePlayerView = VideoFloatWindowView.this.f;
            if (iLivePlayerView != null) {
                iLivePlayerView.attachParentView((RelativeLayout) ZeusTransformUtils.preCheckCast(VideoFloatWindowView.this.a(ZeusTransformUtils.mapRes(R.id.float_video_view_container, "id", "float_video_view_container")), RelativeLayout.class, "com.byted.broadcast.lite"));
            }
            ILivePlayerView iLivePlayerView2 = VideoFloatWindowView.this.f;
            if (iLivePlayerView2 != null) {
                iLivePlayerView2.setPlayerCallback(VideoFloatWindowView.this.q);
            }
            ILivePlayerView iLivePlayerView3 = VideoFloatWindowView.this.f;
            if (iLivePlayerView3 != null) {
                Room room3 = VideoFloatWindowView.this.e;
                String multiStreamData = room3 != null ? room3.getMultiStreamData() : null;
                Room room4 = VideoFloatWindowView.this.e;
                String multiStreamDefaultQualitySdkKey = room4 != null ? room4.getMultiStreamDefaultQualitySdkKey() : null;
                Room room5 = VideoFloatWindowView.this.e;
                iLivePlayerView3.setDataSource(multiStreamData, multiStreamDefaultQualitySdkKey, room5 != null ? room5.getStreamType() : null);
            }
            ILivePlayerView iLivePlayerView4 = VideoFloatWindowView.this.f;
            if (iLivePlayerView4 != null) {
                iLivePlayerView4.start();
            }
            ILivePlayerView iLivePlayerView5 = VideoFloatWindowView.this.f;
            if (iLivePlayerView5 != null) {
                iLivePlayerView5.onBackground();
            }
        }
    }

    public void g() {
        com.bytedance.android.livesdk.ak.a.a().a(new y(33));
    }

    public void setContainContext(InnerContextEntity context) {
        kotlin.jvm.internal.l.d(context, "context");
        this.i = context;
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.a(context.getRequestPage());
        }
    }

    /* renamed from: getContainContext, reason: from getter */
    public InnerContextEntity getI() {
        return this.i;
    }

    private final Disposable a(long j2, long j3) {
        Disposable subscribe = com.bytedance.android.livesdk.utils.c.b.a(j3, 1L, TimeUnit.SECONDS).take(j2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(j2), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "ObservableWapper.interva…      }\n                }");
        return subscribe;
    }

    private final void q() {
        ((AudioWaveView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_wave_view, "id", "float_audio_wave_view")), AudioWaveView.class, "com.byted.broadcast.lite")).a(new short[]{100, 500, 5000, -5000, -500, -100, 0});
        ((AudioWaveView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_wave_view, "id", "float_audio_wave_view")), AudioWaveView.class, "com.byted.broadcast.lite")).a();
        AudioWaveView audioWaveView = (AudioWaveView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_wave_view, "id", "float_audio_wave_view")), AudioWaveView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(audioWaveView, "float_audio_wave_view");
        audioWaveView.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        int dip2Px;
        int i2;
        float dip2Px2;
        Room room = this.e;
        if (room != null) {
            if (room.getStreamType() != LiveMode.AUDIO) {
                int i3 = this.h;
                int i4 = this.g;
                float f2 = i3 / i4;
                if (i4 > i3) {
                    if (this.j == 1) {
                        dip2Px2 = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 210.0f);
                        dip2Px = (int) dip2Px2;
                        i2 = (int) (dip2Px * f2);
                        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
                        kotlin.jvm.internal.l.b(frameLayout, "float_container");
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        layoutParams.width = dip2Px;
                        layoutParams.height = i2;
                    } else {
                        dip2Px = (UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * 3) / 5;
                        i2 = (int) (dip2Px * f2);
                        FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
                        kotlin.jvm.internal.l.b(frameLayout2, "float_container");
                        ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                        layoutParams2.width = dip2Px;
                        layoutParams2.height = i2;
                    }
                } else if (this.j == 1) {
                    dip2Px2 = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 110.0f);
                    dip2Px = (int) dip2Px2;
                    i2 = (int) (dip2Px * f2);
                    FrameLayout frameLayout22 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(frameLayout22, "float_container");
                    ViewGroup.LayoutParams layoutParams22 = frameLayout22.getLayoutParams();
                    layoutParams22.width = dip2Px;
                    layoutParams22.height = i2;
                } else {
                    dip2Px = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) / 3;
                    i2 = (int) (dip2Px * f2);
                    FrameLayout frameLayout222 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(frameLayout222, "float_container");
                    ViewGroup.LayoutParams layoutParams222 = frameLayout222.getLayoutParams();
                    layoutParams222.width = dip2Px;
                    layoutParams222.height = i2;
                }
            } else {
                dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 110.0f);
                FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_container, "id", "float_container")), FrameLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(frameLayout3, "float_container");
                ViewGroup.LayoutParams layoutParams3 = frameLayout3.getLayoutParams();
                layoutParams3.width = dip2Px;
                layoutParams3.height = dip2Px;
                i2 = dip2Px;
            }
            IFloatViewListener iFloatViewListener = this.b;
            if (iFloatViewListener != null) {
                iFloatViewListener.a(dip2Px, i2);
            }
        }
    }

    private final void s() {
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_link_container, "id", "float_audio_link_container")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "float_audio_link_container");
        linearLayout.setVisibility(8);
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_video_view_container, "id", "float_video_view_container")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout, "float_video_view_container");
        relativeLayout.setVisibility(0);
        AudioWaveView audioWaveView = (AudioWaveView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_wave_view, "id", "float_audio_wave_view")), AudioWaveView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(audioWaveView, "float_audio_wave_view");
        audioWaveView.setVisibility(8);
        RelativeLayout relativeLayout2 = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_end_view_container, "id", "float_end_view_container")), RelativeLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(relativeLayout2, "float_end_view_container");
        relativeLayout2.setVisibility(8);
        View a2 = a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
        kotlin.jvm.internal.l.b(a2, "float_mute");
        a2.setVisibility(0);
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.flaot_edge, "id", "flaot_edge")), FrameLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(frameLayout, "flaot_edge");
        frameLayout.setVisibility(8);
        View a3 = a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
        kotlin.jvm.internal.l.b(a3, "float_mute");
        a3.setSelected(false);
        ((AudioWaveView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.float_audio_wave_view, "id", "float_audio_wave_view")), AudioWaveView.class, "com.byted.broadcast.lite")).b();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        IFloatViewListener iFloatViewListener = this.b;
        if (iFloatViewListener != null) {
            iFloatViewListener.a(newConfig);
        }
    }

    private final void t() {
        this.d = com.bytedance.android.livesdk.utils.c.b.a(2000L, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(k.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    public void h() {
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.b();
        }
    }

    public void j() {
        VideoFloatWindowViewLogger videoFloatWindowViewLogger = this.l;
        if (videoFloatWindowViewLogger != null) {
            videoFloatWindowViewLogger.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u() {
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        Long valueOf = currentRoom != null ? Long.valueOf(currentRoom.getId()) : null;
        Room room = this.e;
        return kotlin.jvm.internal.l.a(valueOf, room != null ? Long.valueOf(room.getId()) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        if (!u() && System.currentTimeMillis() - this.n >= this.o) {
            this.n = System.currentTimeMillis();
            w();
        }
    }

    private final void w() {
        Room room;
        if (u() || (room = this.e) == null) {
            return;
        }
        ((RoomStatApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(RoomStatApi.class), RoomStatApi.class, "com.byted.broadcast.lite")).checkRoom(String.valueOf(room.getId())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(room), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void a(boolean z) {
        View a2 = a(ZeusTransformUtils.mapRes(R.id.float_mute, "id", "float_mute"));
        kotlin.jvm.internal.l.b(a2, "float_mute");
        a2.setSelected(!z);
        if (z) {
            ILivePlayerView iLivePlayerView = this.f;
            if (iLivePlayerView != null) {
                iLivePlayerView.setMute(true);
                return;
            }
            return;
        }
        com.bytedance.android.livesdk.utils.f.a();
        ILivePlayerView iLivePlayerView2 = this.f;
        if (iLivePlayerView2 != null) {
            iLivePlayerView2.setMute(false);
        }
    }

    /* renamed from: getCurRoomData, reason: from getter */
    public final Room getE() {
        return this.e;
    }
}
