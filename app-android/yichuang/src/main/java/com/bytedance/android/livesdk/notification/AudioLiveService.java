package com.bytedance.android.livesdk.notification;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentCallbacks;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.t;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.pushstream.AudioFocusChangedEvent;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ComponentOperate;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.service.PluginService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: AudioLiveService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0006\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\nH\u0002J\b\u0010\u001c\u001a\u00020\u0010H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0016J\b\u0010#\u001a\u00020\u0010H\u0016J\"\u0010$\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0016J\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0013H\u0002J\b\u0010-\u001a\u00020\u0010H\u0002J\u0010\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u001aH\u0002J$\u00100\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0002J\u0010\u00103\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/bytedance/android/livesdk/notification/AudioLiveService;", "Landroid/app/Service;", "()V", "audioFocusDisposable", "Lio/reactivex/disposables/Disposable;", "componentCallbacks", "com/bytedance/android/livesdk/notification/AudioLiveService$componentCallbacks$1", "Lcom/bytedance/android/livesdk/notification/AudioLiveService$componentCallbacks$1;", "disposable", "isNightNow", "", "notification", "Landroid/app/Notification;", "notificationManager", "Landroid/app/NotificationManager;", "config", "", "createNotificationChannel", "getContentTitle", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getNotificationBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "getPlaySwitchBitmap", "isPlaying", "", "getSmallIcon", "hideNotification", "isTalkRoomOnline", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "refreshNightState", "newConfig", "Landroid/content/res/Configuration;", "retrievePlaybackAction", "Landroid/app/PendingIntent;", "action", "sendEventControlRoomPlayer", "sendLog", "nextStatusIsPlaying", "showDefaultNotification", "bitmap", "Landroid/graphics/Bitmap;", "showNotification", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudioLiveService extends PluginService {
    public static final a a = new a(null);
    private static boolean h;
    private static boolean i;
    private NotificationManager b;
    private Disposable c;
    private Disposable d;
    private Notification e;
    private int f = -1;
    private final b g = new b(this);

    public IBinder onBind(Intent intent) {
        return null;
    }

    /* compiled from: AudioLiveService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<y> {
        final /* synthetic */ AudioLiveService a;

        c(AudioLiveService audioLiveService) {
            this.a = (AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite"));
        }

        public final void a(y yVar) {
            l.b(yVar, "it");
            if (yVar.b() == 7) {
                this.a.stopSelf();
            }
        }
    }

    /* compiled from: AudioLiveService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/pushstream/AudioFocusChangedEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<AudioFocusChangedEvent> {
        final /* synthetic */ AudioLiveService a;

        d(AudioLiveService audioLiveService) {
            this.a = (AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((AudioFocusChangedEvent) ZeusTransformUtils.preCheckCast(obj, AudioFocusChangedEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(AudioFocusChangedEvent audioFocusChangedEvent) {
            StringBuilder sb = new StringBuilder();
            sb.append("livesdk_live_backstage_focus_changed-");
            sb.append(audioFocusChangedEvent != null ? audioFocusChangedEvent : "");
            com.bytedance.android.live.core.b.a.b("AudioLiveService", sb.toString());
            if (audioFocusChangedEvent != null) {
                AudioLiveService.a(this.a, audioFocusChangedEvent.getA());
            }
        }
    }

    /* compiled from: AudioLiveService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function0<ab> {
        final /* synthetic */ AudioLiveService a;
        final /* synthetic */ Intent b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(AudioLiveService audioLiveService, Intent intent) {
            super(0);
            this.a = (AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite");
            this.b = intent;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            String action;
            if (AudioLiveService.a(this.a) == null) {
                AudioLiveService audioLiveService = this.a;
                AudioLiveService.a(audioLiveService, new NotificationCompat.Builder((Context) ZeusTransformUtils.preCheckCast(audioLiveService, Context.class, "com.byted.broadcast.lite"), "audio_live_notify_channel").build());
            }
            AudioLiveService audioLiveService2 = this.a;
            audioLiveService2.startForeground(ComponentOperate.InitMorePanelData, AudioLiveService.a(audioLiveService2));
            Intent intent = this.b;
            if (intent == null || (action = intent.getAction()) == null) {
                return;
            }
            switch (action.hashCode()) {
                case -105855280:
                    if (action.equals("com.bytedance.android.livesdk.switch_play") && NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(this.a, Context.class, "com.byted.broadcast.lite"))) {
                        AudioLiveService.d(this.a);
                        boolean z = !AudioLiveService.b(this.a);
                        AudioLiveService.a(this.a, z);
                        AudioLiveService.b(this.a, z);
                        return;
                    }
                    return;
                case 65383299:
                    if (action.equals("com.bytedance.android.livesdk.audio_action.PAUSE_CANCEL")) {
                        AudioLiveService.c(this.a);
                        com.bytedance.android.livesdk.ak.a.a().a(new PauseByNotifyEvent());
                        return;
                    }
                    return;
                case 1121966330:
                    if (action.equals("com.bytedance.android.livesdk.audio_action.CANCEL")) {
                        AudioLiveService.c(this.a);
                        return;
                    }
                    return;
                case 1463101821:
                    if (action.equals("com.bytedance.android.livesdk.audio_action.SHOW")) {
                        AudioLiveService audioLiveService3 = this.a;
                        AudioLiveService.a(audioLiveService3, AudioLiveService.b(audioLiveService3));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: AudioLiveService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/notification/AudioLiveService$Companion;", "", "()V", "ACTION_CANCEL_NOTIFICATION", "", "ACTION_PAUSE_CANCEL_NOTIFICATION", "ACTION_SHOW_NOTIFICATION", "ACTION_SWITCH_LIVE_PLAY", "AUDIO_NOTIFY_CHANNEL_ID", "AUDIO_NOTIFY_CHANNEL_NAME", "NOTIFICATION_ID", "", "TAG", "isStarted", "", "isStopped", "enableNotification", "enableUseHostNotification", "stopService", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void stopService() {
            AudioLiveService.i = true;
            if (!AudioLiveService.h) {
                com.bytedance.android.live.core.b.a.b("AudioLiveService", "livesdk_live_backstage_stop_return");
                return;
            }
            try {
                com.bytedance.android.live.core.b.a.b("AudioLiveService", "livesdk_live_backstage_stop_service");
                ZeusTransformUtils.stopService((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), new Intent((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (Class<?>) AudioLiveService.class), "com.byted.broadcast.lite");
            } catch (Exception unused) {
            }
        }

        public final boolean a() {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.HOST_NOTIFICATION_ENABLE;
            l.b(settingKey, "LiveConfigSettingKeys.HOST_NOTIFICATION_ENABLE");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.HO…NOTIFICATION_ENABLE.value");
            return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
    }

    public static final /* synthetic */ Notification a(AudioLiveService audioLiveService) {
        return ((AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite")).e;
    }

    public static final /* synthetic */ void a(AudioLiveService audioLiveService, Notification notification) {
        ((AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite")).e = notification;
    }

    public static final /* synthetic */ void a(AudioLiveService audioLiveService, Room room, boolean z, Bitmap bitmap) {
        ((AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite")).a(room, z, bitmap);
    }

    public static final /* synthetic */ void a(AudioLiveService audioLiveService, boolean z) {
        ((AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite")).c(z);
    }

    public static final /* synthetic */ boolean a(AudioLiveService audioLiveService, Configuration configuration) {
        return ((AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite")).a(configuration);
    }

    public static final /* synthetic */ void b(AudioLiveService audioLiveService, boolean z) {
        ((AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite")).b(z);
    }

    public static final /* synthetic */ boolean b(AudioLiveService audioLiveService) {
        return ((AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite")).e();
    }

    public static final /* synthetic */ void c(AudioLiveService audioLiveService) {
        ((AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite")).h();
    }

    public static final /* synthetic */ void d(AudioLiveService audioLiveService) {
        ((AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite")).d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Service*/.onCreate();
        Object systemService = getSystemService("notification");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.app.NotificationManager");
        }
        this.b = (NotificationManager) ZeusTransformUtils.preCheckCast(systemService, NotificationManager.class, "com.byted.broadcast.lite");
        c();
        startForeground(ComponentOperate.InitMorePanelData, new NotificationCompat.Builder((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), "audio_live_notify_channel").build());
        a();
        h = true;
        if (i) {
            com.bytedance.android.live.core.b.a.b("AudioLiveService", "livesdk_live_backstage_stopped_when_create");
            a.stopService();
            i = false;
        }
        this.c = com.bytedance.android.livesdk.ak.a.a().a(y.class).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(this), Consumer.class, "com.byted.broadcast.lite"));
        this.d = com.bytedance.android.livesdk.ak.a.a().a(AudioFocusChangedEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(this), Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void c() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("audio_live_notify_channel", (CharSequence) ZeusTransformUtils.preCheckCast("audio_live_channel", CharSequence.class, "com.byted.broadcast.lite"), 3);
            notificationChannel.setDescription(getString(ZeusTransformUtils.mapRes(R.string.ttlive_audio_live_notification_channel_description, "string", "ttlive_audio_live_notification_channel_description")));
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setLockscreenVisibility(1);
            NotificationManager notificationManager = this.b;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
    }

    public int onStartCommand(Intent intent, int flags, int startId) {
        com.bytedance.android.live.core.b.a.b("AudioLiveService", "livesdk_live_backstage_onStartCommand");
        ay.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new e(this, intent), Function0.class, "com.byted.broadcast.lite"), 7, (Object) null);
        return 2;
    }

    private final void b(boolean z) {
        String str = z ? "livesdk_play_backstage" : "livesdk_pause_backstage";
        try {
            com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
            Room currentRoom = mVar != null ? mVar.getCurrentRoom() : null;
            if (currentRoom != null) {
                h.a().a(str, new Object[]{currentRoom});
            }
        } catch (Exception e2) {
            com.bytedance.android.live.core.b.a.e("AudioLiveService", "sendLog error:" + e2.getMessage());
        }
    }

    private final void d() {
        com.bytedance.android.livesdk.ak.a.a().a(new SwitchPlayStatusByNotifyEvent());
    }

    private final void c(boolean z) {
        Room currentRoom;
        try {
            com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
            if (mVar == null || (currentRoom = mVar.getCurrentRoom()) == null) {
                return;
            }
            l.b(currentRoom, "ServiceManager.getServic…a)?.currentRoom ?: return");
            if (a.a()) {
                if (currentRoom.getCover() == null) {
                    a(this, currentRoom, z, null, 4, null);
                    return;
                }
                IHostFrescoHelper iHostFrescoHelper = (IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite");
                if (iHostFrescoHelper != null) {
                    iHostFrescoHelper.loadFirstAvailableImageBitmap(currentRoom.getCover(), (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.preCheckCast(new f(this, currentRoom, z), IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            a(this, currentRoom, z, null, 4, null);
        } catch (Exception e2) {
            com.bytedance.android.live.core.b.a.e("AudioLiveService", "showNotification error:" + e2.getMessage());
        }
    }

    /* compiled from: AudioLiveService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/notification/AudioLiveService$showNotification$1", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$GetBitmapCallBack;", "fail", "", "failObject", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$BitmapDataSource;", "onNewResultImpl", "bitmap", "Landroid/graphics/Bitmap;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements IHostFrescoHelper.GetBitmapCallBack {
        final /* synthetic */ AudioLiveService a;
        final /* synthetic */ Room b;
        final /* synthetic */ boolean c;

        f(AudioLiveService audioLiveService, Room room, boolean z) {
            this.a = (AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite");
            this.b = room;
            this.c = z;
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void fail(IHostFrescoHelper.BitmapDataSource failObject) {
            AudioLiveService.a(this.a, this.b, this.c, null, 4, null);
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void onNewResultImpl(Bitmap bitmap) {
            if (bitmap == null || bitmap.isRecycled()) {
                AudioLiveService.a(this.a, this.b, this.c, null, 4, null);
            } else {
                AudioLiveService.a(this.a, this.b, this.c, bitmap);
            }
        }
    }

    private final boolean e() {
        Room currentRoom;
        try {
            com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
            if (mVar != null && (currentRoom = mVar.getCurrentRoom()) != null) {
                l.b(currentRoom, "ServiceManager.getServic…rrentRoom ?: return false");
                long id = currentRoom.getId();
                currentRoom.getOwnerUserId();
                ILivePlayerClient currentClient = LiveRoomPlayer.getCurrentClient();
                if (currentClient != null) {
                    boolean z = !currentClient.isMute() && currentClient.isPlaying();
                    IMediaReplayService iMediaReplayService = (IMediaReplayService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite");
                    return (iMediaReplayService == null || !iMediaReplayService.isReplaySync(id)) ? z : iMediaReplayService.isPlaying();
                }
            }
            return false;
        } catch (Exception e2) {
            com.bytedance.android.live.core.b.a.e("AudioLiveService", "isPlaying：error:" + e2.getMessage());
            return false;
        }
    }

    static /* synthetic */ void a(AudioLiveService audioLiveService, Room room, boolean z, Bitmap bitmap, int i2, Object obj) {
        AudioLiveService audioLiveService2 = (AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite");
        if ((i2 & 4) != 0) {
            bitmap = (Bitmap) ZeusTransformUtils.preCheckCast((Object) null, Bitmap.class, "com.byted.broadcast.lite");
        }
        audioLiveService2.a(room, z, bitmap);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.bytedance.android.livesdkapi.depend.model.live.Room r19, boolean r20, android.graphics.Bitmap r21) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.notification.AudioLiveService.a(com.bytedance.android.livesdkapi.depend.model.live.Room, boolean, android.graphics.Bitmap):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036 A[Catch: Exception -> 0x0045, TRY_LEAVE, TryCatch #0 {Exception -> 0x0045, blocks: (B:3:0x0003, B:7:0x0026, B:9:0x0036, B:19:0x001d), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean f() {
        /*
            r6 = this;
            java.lang.String r0 = "com.byted.broadcast.lite"
            r1 = 0
            com.bytedance.android.live.liveinteract.api.a.a.a r2 = com.bytedance.android.live.liveinteract.api.a.a.a.a()     // Catch: java.lang.Exception -> L45
            java.lang.String r3 = "LinkPlayerState.inst()"
            kotlin.jvm.internal.l.b(r2, r3)     // Catch: java.lang.Exception -> L45
            java.lang.Object r2 = r2.q()     // Catch: java.lang.Exception -> L45
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r0)     // Catch: java.lang.Exception -> L45
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Exception -> L45
            r3 = 2
            r4 = 1
            if (r2 != 0) goto L1d
            goto L25
        L1d:
            int r2 = r2.intValue()     // Catch: java.lang.Exception -> L45
            if (r2 != r3) goto L25
            r2 = 1
            goto L26
        L25:
            r2 = 0
        L26:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r3 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.m.e.a(r3)     // Catch: java.lang.Exception -> L45
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r5 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r0)     // Catch: java.lang.Exception -> L45
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0     // Catch: java.lang.Exception -> L45
            if (r0 == 0) goto L3e
            boolean r0 = r0.isAudienceLinkEngineOn()     // Catch: java.lang.Exception -> L45
            if (r0 != r4) goto L3e
            r0 = 1
            goto L3f
        L3e:
            r0 = 0
        L3f:
            if (r2 != 0) goto L43
            if (r0 == 0) goto L44
        L43:
            r1 = 1
        L44:
            return r1
        L45:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "后台通知栏异常："
            r2.append(r3)
            java.lang.Throwable r0 = r0.getCause()
            if (r0 == 0) goto L5c
            java.lang.String r0 = r0.getMessage()
            goto L5d
        L5c:
            r0 = 0
        L5d:
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "AudioLiveService"
            com.bytedance.android.live.core.b.a.e(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.notification.AudioLiveService.f():boolean");
    }

    private final NotificationCompat.Builder g() {
        NotificationCompat.Builder sound = new NotificationCompat.Builder((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "audio_live_notify_channel").setSmallIcon(i()).setPriority(1).setOngoing(true).setAutoCancel(true).setWhen(System.currentTimeMillis()).setVisibility(1).setCategory("transport").setSound((Uri) null);
        l.b(sound, "NotificationCompat.Build…          .setSound(null)");
        return sound;
    }

    private final PendingIntent a(String str) {
        Intent intent = new Intent(str);
        intent.setComponent(new ComponentName((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), (Class<?>) AudioLiveService.class));
        intent.setAction(str);
        PendingIntent service = PendingIntent.getService((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), 0, intent, 0);
        l.b(service, "PendingIntent.getService(this, 0, intent, 0)");
        return service;
    }

    private final void h() {
        com.bytedance.android.live.core.b.a.b("AudioLiveService", "livesdk_live_backstage_hideNotification");
        try {
            startForeground(ComponentOperate.InitMorePanelData, new NotificationCompat.Builder((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), "audio_live_notify_channel").build());
            stopForeground(true);
            NotificationManagerCompat.from((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite")).cancel(ComponentOperate.InitMorePanelData);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private final String a(Room room) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(room.getTitle(), CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || charSequence.length() == 0)) {
            String title = room.getTitle();
            l.b(title, "room.title");
            return title;
        }
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_audio_live_notification_default_title, "string", "ttlive_audio_live_notification_default_title");
        Object[] objArr = new Object[1];
        User owner = room.getOwner();
        objArr[0] = owner != null ? owner.getNickName() : null;
        String string = getString(mapRes, objArr);
        l.b(string, "getString(R.string.ttliv…le, room.owner?.nickName)");
        return string;
    }

    private final int i() {
        try {
            IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
            int appIcon = iHostContext != null ? iHostContext.appIcon() : 0;
            return appIcon == 0 ? ZeusTransformUtils.mapRes(R.drawable.ic_launcher_default, "drawable", "ic_launcher_default") : appIcon;
        } catch (Exception e2) {
            com.bytedance.android.live.core.b.a.e("AudioLiveService", "getSmallIcon error:" + e2.getMessage());
            return ZeusTransformUtils.mapRes(R.drawable.ic_launcher_default, "drawable", "ic_launcher_default");
        }
    }

    private final int d(boolean z) {
        int i2;
        String str;
        if (z) {
            i2 = R.drawable.ttlive_ic_small_notification_pause;
            str = "ttlive_ic_small_notification_pause";
        } else {
            i2 = R.drawable.ttlive_ic_small_notification_play;
            str = "ttlive_ic_small_notification_play";
        }
        return ZeusTransformUtils.mapRes(i2, "drawable", str);
    }

    public final void a() {
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getApplication(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        l.b(application, "application");
        Resources resources = ZeusTransformUtils.getResources(application, "com.byted.broadcast.lite");
        l.b(resources, "application.resources");
        Configuration configuration = resources.getConfiguration();
        l.b(configuration, "application.resources.configuration");
        a(configuration);
        ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getApplication(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).registerComponentCallbacks((ComponentCallbacks) ZeusTransformUtils.preCheckCast(this.g, ComponentCallbacks.class, "com.byted.broadcast.lite"));
    }

    private final boolean a(Configuration configuration) {
        if ((configuration.uiMode & 48) == 32) {
            if (this.f == 1) {
                return false;
            }
            this.f = 1;
        } else {
            if (this.f == 0) {
                return false;
            }
            this.f = 0;
        }
        return true;
    }

    /* compiled from: AudioLiveService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/notification/AudioLiveService$componentCallbacks$1", "Landroid/content/ComponentCallbacks;", "onConfigurationChanged", "", "newConfig", "Landroid/content/res/Configuration;", "onLowMemory", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ComponentCallbacks {
        final /* synthetic */ AudioLiveService a;

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        b(AudioLiveService audioLiveService) {
            this.a = (AudioLiveService) ZeusTransformUtils.wrapperContextForParams(audioLiveService, AudioLiveService.class, "com.byted.broadcast.lite");
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            l.d(newConfig, "newConfig");
            if (AudioLiveService.a(this.a, newConfig)) {
                t.a().post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: AudioLiveService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AudioLiveService.a(b.this.a, AudioLiveService.b(b.this.a));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        Disposable disposable;
        Disposable disposable2;
        super/*android.app.Service*/.onDestroy();
        h = false;
        i = false;
        com.bytedance.android.live.core.b.a.b("AudioLiveService", "livesdk_live_backstage_on_destory");
        h();
        Disposable disposable3 = this.c;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.c) != null) {
            disposable2.dispose();
        }
        Disposable disposable4 = this.d;
        if (disposable4 == null || disposable4.isDisposed() || (disposable = this.d) == null) {
            return;
        }
        disposable.dispose();
    }
}
