package com.bytedance.android.live.liveinteract.voicechat.emoji.sound;

import android.app.Application;
import android.content.Context;
import android.media.AudioManager;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.TalkRoomEmojiEvent;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.by;
import com.ss.avframework.player.a;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import kotlin.u;

/* compiled from: EmojiSoundManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u0010\u0015\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0005J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0013R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/emoji/sound/EmojiSoundManager;", "", "context", "Landroid/content/Context;", "isAnchor", "", "liveStream", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "(Landroid/content/Context;ZLcom/bytedance/android/live/pushstream/ILiveStream;)V", "anchorAudioPlayer", "Lcom/ss/avframework/player/IAVPlayer;", "audienceAudioPlayer", "Lcom/ss/ttvideoengine/TTVideoEngine;", "currentEmojiSound", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/sound/EmojiSound;", "disposable", "Lio/reactivex/disposables/Disposable;", "headsetOn", "checkAndInitPlayer", "", "checkHeadsetOn", "detach", "isPlaying", "onTalkRoomEmojiEvent", "event", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/TalkRoomEmojiEvent;", "playSound", "emojiMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicDynamicEmojiMessage;", "stopAudio", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EmojiSoundManager {
    public static final a a = new a(null);
    private TTVideoEngine b;
    private com.ss.avframework.player.a c;
    private boolean d;
    private EmojiSound e;
    private Disposable f;
    private final Context g;
    private final boolean h;
    private final com.bytedance.android.live.pushstream.b i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EmojiSoundManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/ss/avframework/player/IAVPlayer;", "kotlin.jvm.PlatformType", "code", "", "exception", "Ljava/lang/Exception;", "onError"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.b.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements a.a {
        d() {
        }
    }

    /* compiled from: EmojiSoundManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/TalkRoomEmojiEvent;", "Lkotlin/ParameterName;", "name", "event", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.b.d$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class AnonymousClass1 extends j implements Function1<TalkRoomEmojiEvent, ab> {
        AnonymousClass1(EmojiSoundManager emojiSoundManager) {
            super(1, emojiSoundManager);
        }

        public final String getName() {
            return "onTalkRoomEmojiEvent";
        }

        public final kotlin.c.d getOwner() {
            return x.b(EmojiSoundManager.class);
        }

        public final String getSignature() {
            return "onTalkRoomEmojiEvent(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/TalkRoomEmojiEvent;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TalkRoomEmojiEvent) ZeusTransformUtils.preCheckCast(obj, TalkRoomEmojiEvent.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TalkRoomEmojiEvent talkRoomEmojiEvent) {
            l.d(talkRoomEmojiEvent, "p1");
            ((EmojiSoundManager) ZeusTransformUtils.preCheckCast(this.receiver, EmojiSoundManager.class, "com.byted.broadcast.lite")).a(talkRoomEmojiEvent);
        }
    }

    public EmojiSoundManager(Context context, boolean z, com.bytedance.android.live.pushstream.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.pushstream.b bVar2 = (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.g = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.h = z;
        this.i = bVar2;
        this.f = com.bytedance.android.livesdk.ak.a.a().a(TalkRoomEmojiEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1((EmojiSoundManager) ZeusTransformUtils.preCheckCast(this, EmojiSoundManager.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: EmojiSoundManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/emoji/sound/EmojiSoundManager$Companion;", "", "()V", "TAG", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.b.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(TalkRoomEmojiEvent talkRoomEmojiEvent) {
        TalkRoomDynamicEmoji emoji = talkRoomEmojiEvent.getEmoji();
        EmojiSound emojiSound = this.e;
        if (l.a(emoji, emojiSound != null ? emojiSound.getEmoji() : null)) {
            if (talkRoomEmojiEvent.getInterceptStopSound()) {
                com.bytedance.android.live.core.b_.a.c("emoji_sound", "intercept stop emoji sound " + talkRoomEmojiEvent.getEmoji().emojiName);
                return;
            }
            if (talkRoomEmojiEvent.getState() == 2 || talkRoomEmojiEvent.getState() == 3) {
                com.bytedance.android.live.core.b_.a.c("emoji_sound", "same emoji state=" + talkRoomEmojiEvent.getState() + " of " + talkRoomEmojiEvent.getEmoji().emojiName + " stopAudio");
                a();
            }
        }
    }

    public final void a(by byVar) {
        EmojiSound emojiSound;
        l.d(byVar, "emojiMessage");
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_LINK_EMOJI_SOUND_ENABLE;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_LINK_EMOJI_SOUND_ENABLE");
        if (((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gn;
            l.b(cVar, "LivePluginProperties.LINK_MIC_EMOJI_SOUND_ENABLE");
            if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                if (b()) {
                    if (byVar.a() && (emojiSound = this.e) != null && !emojiSound.a()) {
                        com.bytedance.android.live.core.b_.a.e("emoji_sound", "stop current sound and play interact emoji sound");
                    } else {
                        com.bytedance.android.live.core.b_.a.e("emoji_sound", "current sound is playing, won't play");
                        return;
                    }
                }
                String str = byVar.c.emojiSoundUrl;
                l.b(str, "emojiMessage.dynamicEmoji.emojiSoundUrl");
                TalkRoomDynamicEmoji talkRoomDynamicEmoji = byVar.c;
                l.b(talkRoomDynamicEmoji, "emojiMessage.dynamicEmoji");
                this.e = new EmojiSound(str, talkRoomDynamicEmoji);
                StringBuilder sb = new StringBuilder();
                sb.append("play emoji sound ");
                EmojiSound emojiSound2 = this.e;
                sb.append(emojiSound2 != null ? emojiSound2.getUrl() : null);
                com.bytedance.android.live.core.b_.a.c("emoji_sound", sb.toString());
                d();
                a(this.g);
                TTVideoEngine tTVideoEngine = this.b;
                if (tTVideoEngine != null) {
                    if (tTVideoEngine != null) {
                        tTVideoEngine.stop();
                        EmojiSound emojiSound3 = this.e;
                        tTVideoEngine.setDirectURL(emojiSound3 != null ? emojiSound3.getUrl() : null);
                    }
                    TTVideoEngine tTVideoEngine2 = this.b;
                    if (tTVideoEngine2 != null) {
                        tTVideoEngine2.play();
                        return;
                    }
                    return;
                }
                com.ss.avframework.player.a aVar = this.c;
                if (aVar == null || aVar == null) {
                    return;
                }
                aVar.b();
                EmojiSound emojiSound4 = this.e;
                aVar.a((Context) null, emojiSound4 != null ? emojiSound4.getUrl() : null);
                aVar.a();
            }
        }
    }

    public final void a() {
        this.e = (EmojiSound) ZeusTransformUtils.preCheckCast((Object) null, EmojiSound.class, "com.byted.broadcast.lite");
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            if (tTVideoEngine != null) {
                tTVideoEngine.stop();
            }
        } else {
            com.ss.avframework.player.a aVar = this.c;
            if (aVar == null || aVar == null) {
                return;
            }
            aVar.b();
        }
    }

    public final boolean b() {
        return this.e != null;
    }

    public final void c() {
        this.d = false;
        this.e = (EmojiSound) ZeusTransformUtils.preCheckCast((Object) null, EmojiSound.class, "com.byted.broadcast.lite");
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            tTVideoEngine.release();
            this.b = (TTVideoEngine) ZeusTransformUtils.preCheckCast((Object) null, TTVideoEngine.class, "com.byted.broadcast.lite");
        }
        com.ss.avframework.player.a aVar = this.c;
        if (aVar != null) {
            aVar.b();
            aVar.c();
            this.c = (com.ss.avframework.player.a) ZeusTransformUtils.preCheckCast((Object) null, com.ss.avframework.player.a.class, "com.byted.broadcast.lite");
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void d() {
        com.bytedance.android.live.pushstream.b bVar;
        boolean z = this.h;
        if (!z && this.b == null) {
            TTVideoEngine tTVideoEngine = new TTVideoEngine((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0);
            this.b = tTVideoEngine;
            if (tTVideoEngine != null) {
                tTVideoEngine.setListener((VideoEngineListener) ZeusTransformUtils.preCheckCast(new b(), VideoEngineListener.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.live.core.b_.a.c("emoji_sound", "init audience TTVideoEngine");
            this.c = (com.ss.avframework.player.a) ZeusTransformUtils.preCheckCast((Object) null, com.ss.avframework.player.a.class, "com.byted.broadcast.lite");
            return;
        }
        if (z && this.c == null && (bVar = this.i) != null) {
            com.ss.avframework.livestreamv2.c_.j f = bVar.getF();
            com.ss.avframework.player.a v = f != null ? glide.v() : null;
            this.c = v;
            if (v != null) {
                v.a((a.b) ZeusTransformUtils.preCheckCast(new c(), a.b.class, "com.byted.broadcast.lite"));
            }
            com.ss.avframework.player.a aVar = this.c;
            if (aVar != null) {
                aVar.a((a.a) ZeusTransformUtils.preCheckCast(new d(), a.a.class, "com.byted.broadcast.lite"));
            }
            com.ss.avframework.livestreamv2.c_.j f2 = this.i.getF();
            if (f2 != null) {
                f2.s();
            }
            this.b = (TTVideoEngine) ZeusTransformUtils.preCheckCast((Object) null, TTVideoEngine.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.b_.a.c("emoji_sound", "init anchor AVPlayer");
        }
    }

    /* compiled from: EmojiSoundManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/liveinteract/voicechat/emoji/sound/EmojiSoundManager$checkAndInitPlayer$1", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/sound/AudienceAudioPlayListener;", "onCompletion", "", "engine", "Lcom/ss/ttvideoengine/TTVideoEngine;", "onError", "error", "Lcom/ss/ttvideoengine/utils/Error;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.b.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.bytedance.android.live.liveinteract.voicechat.emoji.sound.b {
        b() {
        }
    }

    /* compiled from: EmojiSoundManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/liveinteract/voicechat/emoji/sound/EmojiSoundManager$checkAndInitPlayer$2", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/sound/AnchorAudioPlayListener;", "onCompletion", "", "avPlayer", "Lcom/ss/avframework/player/IAVPlayer;", "onPrepared", "ode", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.b.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.bytedance.android.live.liveinteract.voicechat.emoji.sound.a {
        c() {
        }
    }

    private final void a(Context context) {
        Object systemService = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("audio");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.media.AudioManager");
        }
        AudioManager audioManager = (AudioManager) ZeusTransformUtils.preCheckCast(systemService, AudioManager.class, "com.byted.broadcast.lite");
        if (this.d != (audioManager.isWiredHeadsetOn() || audioManager.isBluetoothA2dpOn())) {
            audioManager.setSpeakerphoneOn(this.d);
            this.d = !this.d;
        }
    }
}
