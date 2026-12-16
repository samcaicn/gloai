package com.bytedance.android.live.textmessage.textaudio;

import android.app.Application;
import android.content.Context;
import android.media.AudioManager;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.textaudio.ITextAudioManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IBroadcastPlayer;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IBroadcastStream;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: TextAudioManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 )2\u00020\u0001:\u0002()B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\u0012\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u001e\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u001f\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010 \u001a\u00020\u0016H\u0014J\u0018\u0010!\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0014H\u0016J\u0018\u0010\"\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0014H\u0016J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\rH\u0016J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010&\u001a\u00020\u0016H\u0016J\u0010\u0010'\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\rH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/live/textmessage/textaudio/TextAudioManager;", "Lcom/bytedance/android/live/textmessage/textaudio/BaseTextAudioManager;", "isAnchor", "", "isOBSBroadcast", "(ZZ)V", "anchorAudioPlayer", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/IBroadcastPlayer;", "audienceAudioPlayer", "Lcom/ss/ttvideoengine/TTVideoEngine;", "headsetOn", "listenerList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/textmessage/textaudio/ITextAudioManager$Listener;", "Lkotlin/collections/ArrayList;", "liveStream", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/IBroadcastStream;", "playerClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "playingAudio", "Lcom/bytedance/android/live/textmessage/textaudio/ITextAudioManager$AudioInfo;", "checkAndInitPlayer", "", "checkHeadsetOn", "context", "Landroid/content/Context;", "getPlaying", "isPlaying", "notifyPlayComplete", "audioInfo", "notifyPlayEnd", "notifyPlayStart", "onCleared", "playAudioByPath", "playAudioByUrl", "register", "listener", "setLiveStream", "stopAudio", "unregister", "AnchorAudioListener", "Companion", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.j.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TextAudioManager extends BaseTextAudioManager {
    private TTVideoEngine b;
    private IBroadcastStream c;
    private IBroadcastPlayer d;
    private ILivePlayerClient e;
    private ITextAudioManager.a f;
    private boolean g;
    private final ArrayList<ITextAudioManager.b> h = new ArrayList<>();
    private boolean i;
    private boolean j;
    public static final b a = new b(null);
    private static final String k = k;
    private static final String k = k;
    private static final String l = l;
    private static final String l = l;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TextAudioManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\"\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/live/textmessage/textaudio/TextAudioManager$AnchorAudioListener;", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/IBroadcastPlayer$EventListener;", "()V", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.j.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class a implements IBroadcastPlayer.EventListener {
    }

    /* compiled from: TextAudioManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/textmessage/textaudio/TextAudioManager$Companion;", "", "()V", "TTVIDEO_SUBTAG_AUDIO_MESSAGE", "", "TTVIDEO_TAG_LIVE", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.j.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    public TextAudioManager(boolean z, boolean z2) {
        this.i = z;
        this.j = z2;
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void a(ITextAudioManager.b bVar) {
        ITextAudioManager.b bVar2 = (ITextAudioManager.b) ZeusTransformUtils.wrapperContextForParams(bVar, ITextAudioManager.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "listener");
        this.h.add(bVar2);
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void b(ITextAudioManager.b bVar) {
        ITextAudioManager.b bVar2 = (ITextAudioManager.b) ZeusTransformUtils.wrapperContextForParams(bVar, ITextAudioManager.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "listener");
        this.h.remove(bVar2);
    }

    public void onCleared() {
        this.h.clear();
        this.f = (ITextAudioManager.a) ZeusTransformUtils.preCheckCast((Object) null, ITextAudioManager.a.class, "com.byted.broadcast.lite");
        this.g = false;
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            tTVideoEngine.release();
            this.b = (TTVideoEngine) ZeusTransformUtils.preCheckCast((Object) null, TTVideoEngine.class, "com.byted.broadcast.lite");
        }
        IBroadcastPlayer iBroadcastPlayer = this.d;
        if (iBroadcastPlayer != null) {
            iBroadcastPlayer.stop();
            iBroadcastPlayer.release();
            this.d = (IBroadcastPlayer) ZeusTransformUtils.preCheckCast((Object) null, IBroadcastPlayer.class, "com.byted.broadcast.lite");
        }
        ILivePlayerClient iLivePlayerClient = this.e;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.setPlayerVolume(1.0f);
            this.e = (ILivePlayerClient) ZeusTransformUtils.preCheckCast((Object) null, ILivePlayerClient.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void b(Context context, ITextAudioManager.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar, "audioInfo");
        d();
        a(context2);
        ITextAudioManager.a aVar2 = this.f;
        this.f = aVar;
        b(aVar2);
        a(this.f);
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            if (tTVideoEngine != null) {
                tTVideoEngine.stop();
                ITextAudioManager.a aVar3 = this.f;
                tTVideoEngine.setDirectURL(aVar3 != null ? aVar3.getA() : null);
            }
            if (this.e == null) {
                this.e = LiveRoomPlayer.getCurrentClient();
            }
            ILivePlayerClient iLivePlayerClient = this.e;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.setPlayerVolume(0.1f);
            }
            TTVideoEngine tTVideoEngine2 = this.b;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setTag(k);
                tTVideoEngine2.setSubTag(l);
                tTVideoEngine2.play();
                return;
            }
            return;
        }
        IBroadcastPlayer iBroadcastPlayer = this.d;
        if (iBroadcastPlayer != null) {
            if (iBroadcastPlayer != null) {
                iBroadcastPlayer.stop();
                ITextAudioManager.a aVar4 = this.f;
                iBroadcastPlayer.setDataSource((Context) null, aVar4 != null ? aVar4.getA() : null);
                iBroadcastPlayer.prepareAsync();
            }
            ((IKtvService) ZeusTransformUtils.preCheckCast(e.a(IKtvService.class), IKtvService.class, "com.byted.broadcast.lite")).changeKtvVolume(5.0f);
        }
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void a(Context context, ITextAudioManager.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar, "audioInfo");
        d();
        a(context2);
        ITextAudioManager.a aVar2 = this.f;
        this.f = aVar;
        b(aVar2);
        a(this.f);
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            if (tTVideoEngine != null) {
                tTVideoEngine.stop();
                ITextAudioManager.a aVar3 = this.f;
                tTVideoEngine.setLocalURL(aVar3 != null ? aVar3.getA() : null);
            }
            if (this.e == null) {
                this.e = LiveRoomPlayer.getCurrentClient();
            }
            ILivePlayerClient iLivePlayerClient = this.e;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.setPlayerVolume(0.1f);
            }
            TTVideoEngine tTVideoEngine2 = this.b;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setTag(k);
                tTVideoEngine2.setSubTag(l);
                tTVideoEngine2.play();
            }
        }
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void a() {
        ITextAudioManager.a aVar = this.f;
        if (aVar != null) {
            this.f = (ITextAudioManager.a) ZeusTransformUtils.preCheckCast((Object) null, ITextAudioManager.a.class, "com.byted.broadcast.lite");
            b(aVar);
            TTVideoEngine tTVideoEngine = this.b;
            if (tTVideoEngine != null) {
                if (tTVideoEngine != null) {
                    tTVideoEngine.stop();
                }
                ILivePlayerClient iLivePlayerClient = this.e;
                if (iLivePlayerClient != null) {
                    iLivePlayerClient.setPlayerVolume(1.0f);
                    return;
                }
                return;
            }
            IBroadcastPlayer iBroadcastPlayer = this.d;
            if (iBroadcastPlayer != null) {
                if (iBroadcastPlayer != null) {
                    iBroadcastPlayer.stop();
                }
                ((IKtvService) ZeusTransformUtils.preCheckCast(e.a(IKtvService.class), IKtvService.class, "com.byted.broadcast.lite")).restoreKtvVolume();
            }
        }
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    /* renamed from: c, reason: from getter */
    public ITextAudioManager.a getF() {
        return this.f;
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public boolean b() {
        return this.f != null;
    }

    private final void a(ITextAudioManager.a aVar) {
        if (aVar != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((ITextAudioManager.b) ZeusTransformUtils.preCheckCast(it.next(), ITextAudioManager.b.class, "com.byted.broadcast.lite")).a(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(ITextAudioManager.a aVar) {
        if (aVar != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((ITextAudioManager.b) ZeusTransformUtils.preCheckCast(it.next(), ITextAudioManager.b.class, "com.byted.broadcast.lite")).b(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(ITextAudioManager.a aVar) {
        if (aVar != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((ITextAudioManager.b) ZeusTransformUtils.preCheckCast(it.next(), ITextAudioManager.b.class, "com.byted.broadcast.lite")).c(aVar);
            }
        }
    }

    private final void d() {
        IBroadcastStream iBroadcastStream;
        boolean z = this.i;
        if ((!z || this.j) && this.b == null) {
            TTVideoEngine tTVideoEngine = new TTVideoEngine((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0);
            this.b = tTVideoEngine;
            if (tTVideoEngine != null) {
                tTVideoEngine.setListener((VideoEngineListener) ZeusTransformUtils.preCheckCast(new c(), VideoEngineListener.class, "com.byted.broadcast.lite"));
            }
            this.d = (IBroadcastPlayer) ZeusTransformUtils.preCheckCast((Object) null, IBroadcastPlayer.class, "com.byted.broadcast.lite");
            return;
        }
        if (z && this.d == null && (iBroadcastStream = this.c) != null) {
            this.d = iBroadcastStream != null ? iBroadcastStream.createPlayer() : null;
            a aVar = (a) ZeusTransformUtils.preCheckCast(new d(), a.class, "com.byted.broadcast.lite");
            IBroadcastPlayer iBroadcastPlayer = this.d;
            if (iBroadcastPlayer != null) {
                iBroadcastPlayer.setEventListener((IBroadcastPlayer.EventListener) ZeusTransformUtils.preCheckCast(aVar, IBroadcastPlayer.EventListener.class, "com.byted.broadcast.lite"));
            }
            IBroadcastStream iBroadcastStream2 = this.c;
            if (iBroadcastStream2 != null) {
                iBroadcastStream2.startAudioPlayer();
            }
            this.b = (TTVideoEngine) ZeusTransformUtils.preCheckCast((Object) null, TTVideoEngine.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: TextAudioManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/textmessage/textaudio/TextAudioManager$checkAndInitPlayer$1", "Lcom/bytedance/android/live/textmessage/textaudio/AudienceAudioListener;", "onCompletion", "", "engine", "Lcom/ss/ttvideoengine/TTVideoEngine;", "onError", "error", "Lcom/ss/ttvideoengine/utils/Error;", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.j.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.bytedance.android.live.textmessage.textaudio.a {
        c() {
        }
    }

    /* compiled from: TextAudioManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001c\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/textmessage/textaudio/TextAudioManager$checkAndInitPlayer$anchorAudioListener$1", "Lcom/bytedance/android/live/textmessage/textaudio/TextAudioManager$AnchorAudioListener;", "onCompletion", "", "onError", "code", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onPrepared", "ode", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.j.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends a {
        d() {
        }

        public void onCompletion() {
            ((IKtvService) ZeusTransformUtils.preCheckCast(e.a(IKtvService.class), IKtvService.class, "com.byted.broadcast.lite")).restoreKtvVolume();
            AndroidSchedulers.mainThread().scheduleDirect((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: TextAudioManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.textmessage.j.d$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ITextAudioManager.a aVar = TextAudioManager.this.f;
                TextAudioManager.this.f = (ITextAudioManager.a) ZeusTransformUtils.preCheckCast((Object) null, ITextAudioManager.a.class, "com.byted.broadcast.lite");
                TextAudioManager.this.c(aVar);
            }
        }

        /* compiled from: TextAudioManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.textmessage.j.d$d$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                IBroadcastPlayer iBroadcastPlayer = TextAudioManager.this.d;
                if (iBroadcastPlayer != null) {
                    iBroadcastPlayer.start();
                }
            }
        }

        public void onPrepared(int ode) {
            AndroidSchedulers.mainThread().scheduleDirect((Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: TextAudioManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.textmessage.j.d$d$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                IBroadcastPlayer iBroadcastPlayer = TextAudioManager.this.d;
                if (iBroadcastPlayer != null) {
                    iBroadcastPlayer.stop();
                }
                ITextAudioManager.a aVar = TextAudioManager.this.f;
                TextAudioManager.this.f = (ITextAudioManager.a) ZeusTransformUtils.preCheckCast((Object) null, ITextAudioManager.a.class, "com.byted.broadcast.lite");
                TextAudioManager.this.b(aVar);
            }
        }

        public void onError(int code, Exception e) {
            l.d(e, "e");
            AndroidSchedulers.mainThread().scheduleDirect((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(Context context) {
        Object systemService = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("audio");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.media.AudioManager");
        }
        AudioManager audioManager = (AudioManager) ZeusTransformUtils.preCheckCast(systemService, AudioManager.class, "com.byted.broadcast.lite");
        if (this.g != (audioManager.isWiredHeadsetOn() || audioManager.isBluetoothA2dpOn())) {
            audioManager.setSpeakerphoneOn(this.g);
            this.g = !this.g;
        }
    }
}
