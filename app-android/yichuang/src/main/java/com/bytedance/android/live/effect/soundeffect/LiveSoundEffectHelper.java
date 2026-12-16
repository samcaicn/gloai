package com.bytedance.android.live.effect.soundeffect;

import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.i;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.soundeffect.LiveSoundAdapter;
import com.bytedance.android.live.effect.soundeffect.SoundRepelContext;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.c.a.j;
import com.bytedance.c.a.w;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.avframework.engine.AudioDeviceModule;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: LiveSoundEffectHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 X2\u00020\u0001:\u0005XYZ[\\B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u000fJ\u0010\u00103\u001a\u0002012\u0006\u00104\u001a\u00020$H\u0002J\u0006\u00105\u001a\u000201J\u0006\u00106\u001a\u000201J\u0010\u00107\u001a\u0004\u0018\u00010$2\u0006\u00104\u001a\u00020$J\u0016\u00108\u001a\u0012\u0012\u0004\u0012\u00020$0\u000ej\b\u0012\u0004\u0012\u00020$`\u0010J\u0012\u00109\u001a\u0002012\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0010\u0010<\u001a\u00020$2\u0006\u0010=\u001a\u00020>H\u0002J\u000e\u0010?\u001a\u00020\u00122\u0006\u00104\u001a\u00020$J\u001e\u0010@\u001a\u0002012\n\b\u0002\u00102\u001a\u0004\u0018\u00010A2\b\b\u0002\u0010B\u001a\u00020CH\u0007J\u001e\u0010D\u001a\u0002012\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0F2\b\u00102\u001a\u0004\u0018\u00010AJ\r\u0010G\u001a\u0004\u0018\u00010/¢\u0006\u0002\u0010HJ\u0006\u0010I\u001a\u000201J\u0012\u0010J\u001a\u0002012\b\b\u0002\u0010K\u001a\u00020LH\u0002J\u000e\u0010M\u001a\u0002012\u0006\u00102\u001a\u00020\u000fJ\u0016\u0010N\u001a\u0002012\u0006\u00104\u001a\u00020$2\u0006\u0010O\u001a\u00020\u0012J\u000e\u0010P\u001a\u0002012\u0006\u0010Q\u001a\u00020\u0004J(\u0010R\u001a\u0002012\u0006\u00104\u001a\u00020$2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010TH\u0007J\b\u0010U\u001a\u000201H\u0002J\u000e\u0010V\u001a\u0002012\u0006\u0010W\u001a\u00020\u0012R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010'\u001a\u0012\u0012\u0004\u0012\u00020$0\u000ej\b\u0012\u0004\u0012\u00020$`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper;", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler$IHandler;", "()V", "audioFilterManager", "Lcom/ss/avframework/livestreamv2/filter/IAudioFilterManager;", "audioStrangeVoice", "Lcom/ss/avframework/effect/IAudioStrangeVoice;", "auditionModeChangeCallback", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveAuditionModeChangeCallback;", "getAuditionModeChangeCallback", "()Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveAuditionModeChangeCallback;", "setAuditionModeChangeCallback", "(Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveAuditionModeChangeCallback;)V", "downloadCallbackList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemDownloadCallback;", "Lkotlin/collections/ArrayList;", "value", "", "enableAudioFilter", "getEnableAudioFilter", "()Z", "setEnableAudioFilter", "(Z)V", "firstSetFlag", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getFirstSetFlag", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setFirstSetFlag", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "loadSoundItemDataFlag", "getLoadSoundItemDataFlag", "setLoadSoundItemDataFlag", "mHandler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "mSelectSoundSticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "mSoundRepelContext", "Lcom/bytedance/android/live/effect/soundeffect/SoundRepelContext;", "soundEffectItemList", "soundItemSelectChangeCallback", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemSelectChangeCallback;", "getSoundItemSelectChangeCallback", "()Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemSelectChangeCallback;", "setSoundItemSelectChangeCallback", "(Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemSelectChangeCallback;)V", "soundRepelCount", "", "addDownloadCallback", "", "callback", "addSoundSticker", "sticker", "disablePlayMode", "enablePlayMode", "findSoundItemForSticker", "getSoundEffectItemList", "handleMsg", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "handleSoundEffect", "effect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "isOriginalSound", "loadSoundEffectData", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemLoadCallback;", "panel", "", "loadSoundEffectItemSuccess", "list", "", "readLastSelected", "()Ljava/lang/Integer;", "release", "removeCurrentSticker", "state", "Lcom/bytedance/android/live/effect/soundeffect/SoundRepelContext$SoundEffectState;", "removeDownloadCallback", "selectSoundEffect", "isSelected", "setAudioManager", "audioManager", "tryDownloadSoundEffect", "viewHolder", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundAdapter$ViewHolder;", "updateSoundEffect", "updateSoundRepelState", "isAdd", "Companion", "LiveAuditionModeChangeCallback", "LiveSoundItemDownloadCallback", "LiveSoundItemLoadCallback", "LiveSoundItemSelectChangeCallback", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.soundeffect.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSoundEffectHelper implements WeakHandler.IHandler {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4063a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.d.d f4064b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4065c;
    private com.ss.avframework.effect.a e;
    private int h;
    private Sticker i;
    private SoundRepelContext j;
    private b l;
    private e m;
    private AtomicBoolean d = new AtomicBoolean(true);
    private final ArrayList<Sticker> f = new ArrayList<>();
    private final ArrayList<c> g = new ArrayList<>();
    private final WeakHandler k = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));

    /* compiled from: LiveSoundEffectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveAuditionModeChangeCallback;", "", "onChange", "", "enable", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(boolean z);
    }

    /* compiled from: LiveSoundEffectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001c\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemDownloadCallback;", "", "onError", "", "onProgress", NotificationCompat.CATEGORY_PROGRESS, "", "viewHolder", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundAdapter$ViewHolder;", "onSuccess", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a(int i, LiveSoundAdapter.b bVar);

        void a(Sticker sticker);

        void b();
    }

    /* compiled from: LiveSoundEffectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemLoadCallback;", "", "onError", "", "onSuccess", "stickerList", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d {
        void a();

        void a(List<Sticker> list);
    }

    /* compiled from: LiveSoundEffectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemSelectChangeCallback;", "", "onChange", "", "isSelected", "", "isOriginal", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface e {
        void a(boolean z, boolean z2);
    }

    /* compiled from: LiveSoundEffectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.b$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class AnonymousClass1 extends m implements Function1<Boolean, ab> {
        AnonymousClass1() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return ab.a;
        }

        public final void a(boolean z) {
            if (z) {
                return;
            }
            LiveSoundEffectHelper.this.c(false);
        }
    }

    public LiveSoundEffectHelper() {
        w<Boolean> b2;
        Observable b3;
        com.bytedance.c.a.g a2 = j.a("SoundRepelContext");
        SoundRepelContext soundRepelContext = (SoundRepelContext) ZeusTransformUtils.preCheckCast((com.bytedance.c.a.g) ZeusTransformUtils.preCheckCast((SoundRepelContext) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, SoundRepelContext.class) ? a2 : null, SoundRepelContext.class, "com.byted.broadcast.lite"), com.bytedance.c.a.g.class, "com.byted.broadcast.lite"), SoundRepelContext.class, "com.byted.broadcast.lite");
        this.j = soundRepelContext;
        if (soundRepelContext == null || (b2 = soundRepelContext.b()) == null || (b3 = b2.b()) == null) {
            return;
        }
        k.a(b3, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveSoundEffectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$Companion;", "", "()V", "TAG", "", "WHAT_SEND_SOUND_EFFECT_EFFECTIVE_LOG", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a(boolean z) {
        this.f4065c = z;
    }

    public final void b(boolean z) {
        com.ss.avframework.livestreamv2.d.d dVar = this.f4064b;
        com.ss.avframework.effect.a aVar = this.e;
        if (dVar == null || aVar == null) {
            return;
        }
        if (z) {
            dVar.a(z);
            aVar.a(z);
        } else {
            aVar.a(z);
            dVar.a(z);
        }
        com.bytedance.android.live.core.b.a.b("LiveSoundEffectHelper", "set audioFilter(" + z + "), nowState:audioFilterManager:" + dVar.b() + " , audioStrangeVoice = " + aVar.a());
    }

    public final void a(com.ss.avframework.livestreamv2.d.d dVar) {
        l.d(dVar, "audioManager");
        try {
            this.f4064b = dVar;
            this.e = dVar.f();
        } catch (Exception e2) {
            com.bytedance.android.live.core.b.a.b("LiveSoundEffectHelper", "error when setAudioManager", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public static /* synthetic */ void a(LiveSoundEffectHelper liveSoundEffectHelper, d dVar, String str, int i, Object obj) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            dVar2 = (d) ZeusTransformUtils.preCheckCast((Object) null, d.class, "com.byted.broadcast.lite");
        }
        if ((i & 2) != 0) {
            str = "livesoundeffect";
        }
        liveSoundEffectHelper.a(dVar2, str);
    }

    /* compiled from: LiveSoundEffectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$loadSoundEffectData$1", "Lcom/bytedance/android/live/effect/api/ILiveStickerPresenter$SyncStickerListener;", "onSyncStickersFailed", "", "onSyncStickersSuccess", "effectCategoryResponseList", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectChannelResponse;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements i.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveSoundEffectHelper f4069a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f4070b;

        g(LiveSoundEffectHelper liveSoundEffectHelper, d dVar) {
            d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
            this.f4069a = liveSoundEffectHelper;
            this.f4070b = dVar2;
        }

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a(EffectChannelResponse effectChannelResponse) {
            if (effectChannelResponse == null || Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                d dVar = this.f4070b;
                if (dVar != null) {
                    dVar.a();
                    return;
                }
                return;
            }
            this.f4069a.a(effectChannelResponse.getAllCategoryEffects(), this.f4070b);
        }

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a() {
            this.f4069a.a(false);
            d dVar = this.f4070b;
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    public final void a(d dVar, String str) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(str, "panel");
        LiveEffectContext.f3807a.c().a().a(str, (i.c) ZeusTransformUtils.preCheckCast(new g(this, dVar2), i.c.class, "com.byted.broadcast.lite"));
    }

    public final void a(List<? extends Effect> list, d dVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(list2, "list");
        this.f4065c = true;
        this.f.clear();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(a((Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite")));
        }
        List<Sticker> l = s.l((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"));
        if (Lists.isEmpty(l)) {
            if (dVar2 != null) {
                dVar2.a();
            }
        } else if (dVar2 != null) {
            dVar2.a(l);
        }
    }

    private final Sticker a(Effect effect) {
        Sticker a2 = com.bytedance.android.live.effect.sticker.e.a(effect);
        a2.setDownloaded(LiveEffectContext.f3807a.c().a().a(a2));
        if (!a2.isDownloaded()) {
            l.b(a2, "stickerBean");
            if (a(a2)) {
                a(this, a2, (c) ZeusTransformUtils.preCheckCast(new f(a2), c.class, "com.byted.broadcast.lite"), null, 4, null);
            }
        }
        this.f.add(a2);
        l.b(a2, "stickerBean");
        return a2;
    }

    /* compiled from: LiveSoundEffectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$handleSoundEffect$1", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemDownloadCallback;", "onError", "", "onProgress", NotificationCompat.CATEGORY_PROGRESS, "", "viewHolder", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundAdapter$ViewHolder;", "onSuccess", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements c {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Sticker f4068b;

        @Override // com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper.c
        public void a(int i, LiveSoundAdapter.b bVar) {
        }

        @Override // com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper.c
        public void b() {
        }

        f(Sticker sticker) {
            this.f4068b = sticker;
        }

        @Override // com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper.c
        public void a(Sticker sticker) {
            l.d(sticker, "sticker");
            sticker.setDownloaded(LiveEffectContext.f3807a.c().a().a(this.f4068b));
            LiveSoundEffectHelper.this.a(sticker, true);
        }
    }

    public static /* synthetic */ void a(LiveSoundEffectHelper liveSoundEffectHelper, Sticker sticker, c cVar, LiveSoundAdapter.b bVar, int i, Object obj) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            cVar2 = (c) ZeusTransformUtils.preCheckCast((Object) null, c.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            bVar = (LiveSoundAdapter.b) ZeusTransformUtils.preCheckCast((Object) null, LiveSoundAdapter.b.class, "com.byted.broadcast.lite");
        }
        liveSoundEffectHelper.a(sticker, cVar2, bVar);
    }

    public final void a(Sticker sticker, c cVar, LiveSoundAdapter.b bVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        l.d(sticker, "sticker");
        if (LiveEffectContext.f3807a.c().a().a(sticker)) {
            sticker.setDownloaded(true);
            if (cVar2 != null) {
                cVar2.a(sticker);
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).a(sticker);
            }
            return;
        }
        LiveEffectContext.f3807a.c().a().a("livesoundeffect", sticker, (i.a) ZeusTransformUtils.preCheckCast(new h(this, cVar2, bVar), i.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveSoundEffectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"com/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$tryDownloadSoundEffect$2", "Lcom/bytedance/android/live/effect/api/ILiveStickerPresenter$StickerProcessDownloadListener;", "onDownloadFail", "", "panel", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "e", "Lcom/ss/android/ugc/effectmanager/common/task/ExceptionResult;", "onDownloadStart", "onDownloadSuccess", "onProgress", NotificationCompat.CATEGORY_PROGRESS, "", "totalsize", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements i.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveSoundEffectHelper f4071a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f4072b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ LiveSoundAdapter.b f4073c;

        h(LiveSoundEffectHelper liveSoundEffectHelper, c cVar, LiveSoundAdapter.b bVar) {
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            this.f4071a = liveSoundEffectHelper;
            this.f4072b = cVar2;
            this.f4073c = bVar;
        }

        @Override // com.bytedance.android.live.effect.b.i.a
        public void a(String str, Sticker sticker) {
            if (sticker != null) {
                LiveSoundEffectLogger.a(sticker);
            }
        }

        @Override // com.bytedance.android.live.effect.b.i.a
        public void a(String str, Sticker sticker, com.ss.android.ugc.effectmanager.common.c.a aVar) {
            if (l.a("livesoundeffect", str)) {
                String simpleName = getClass().getSimpleName();
                StringBuilder sb = new StringBuilder();
                sb.append("sound effect download fail response: sticker: ");
                sb.append(sticker != null ? Long.valueOf(sticker.getId()) : null);
                sb.append(" path: ");
                sb.append(sticker != null ? sticker.getUnzipPath() : null);
                Logger.d(simpleName, sb.toString());
                c cVar = this.f4072b;
                if (cVar != null) {
                    cVar.b();
                }
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f4071a.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).b();
                }
            }
        }

        @Override // com.bytedance.android.live.effect.b.i.a
        public void b(String str, Sticker sticker) {
            if (l.a("livesoundeffect", str)) {
                if (sticker == null) {
                    Logger.d(getClass().getSimpleName(), "sound effect download fail response: sticker: null");
                    c cVar = this.f4072b;
                    if (cVar != null) {
                        cVar.b();
                    }
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f4071a.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).b();
                    }
                    return;
                }
                Logger.d(getClass().getSimpleName(), "sound effect download success ^_^,response: sticker: " + sticker.getId() + " path: " + sticker.getUnzipPath());
                LiveSoundEffectLogger.b(sticker);
                sticker.setDownloaded(true);
                c cVar2 = this.f4072b;
                if (cVar2 != null) {
                    cVar2.a(sticker);
                }
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f4071a.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    ((c) ZeusTransformUtils.preCheckCast(it2.next(), c.class, "com.byted.broadcast.lite")).a(sticker);
                }
            }
        }

        @Override // com.bytedance.android.live.effect.b.i.b
        public void a(String str, int i, long j) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f4071a.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).a(i, this.f4073c);
            }
        }
    }

    public final void a(Sticker sticker, boolean z) {
        l.d(sticker, "sticker");
        e eVar = this.m;
        if (eVar != null) {
            eVar.a(z, a(sticker));
        }
        if (z) {
            com.bytedance.android.livesdk.ao.c<Long> cVar = com.bytedance.android.live.effect.base.a.a.s;
            l.b(cVar, "LivePluginProperties.LIVE_SOUND_EFFECT_SELECTED_ID");
            cVar.setValue(Long.valueOf(sticker.getId()));
            if (a(sticker)) {
                a(this, null, 1, null);
                this.i = (Sticker) ZeusTransformUtils.preCheckCast((Object) null, Sticker.class, "com.byted.broadcast.lite");
                return;
            }
            this.i = sticker;
            if (sticker != null && !sticker.isDownloaded()) {
                sticker.setDownloaded(true);
            }
            d();
            return;
        }
        LiveSoundEffectLogger.b(sticker, this.k);
        a(this, null, 1, null);
    }

    public final void c(boolean z) {
        int i = this.h;
        this.h = z ? i + 1 : i - 1;
        com.bytedance.android.live.core.b.a.b("LiveSoundEffectHelper", "update sound repel state ,isAdd = " + z + " , nowCount = " + this.h);
        d();
    }

    private final void d() {
        if (this.h < 0) {
            this.h = 0;
        }
        if (this.h == 0) {
            Sticker sticker = this.i;
            if (sticker != null) {
                b(sticker);
                return;
            }
            return;
        }
        a(SoundRepelContext.b.DISABLE_CAUSE_SOUNDSTICKER);
    }

    private final void b(Sticker sticker) {
        w<SoundRepelContext.b> a2;
        b(false);
        b(true);
        com.ss.avframework.effect.a aVar = this.e;
        if (aVar != null) {
            aVar.a((String) null);
        }
        com.ss.avframework.effect.a aVar2 = this.e;
        if (aVar2 != null) {
            aVar2.a(sticker.getUnzipPath());
        }
        SoundRepelContext soundRepelContext = this.j;
        if (soundRepelContext != null && (a2 = soundRepelContext.a()) != null) {
            a2.a(SoundRepelContext.b.USING);
        }
        LiveSoundEffectLogger.a(sticker, this.k);
        com.bytedance.android.live.core.b.a.b("LiveSoundEffectHelper", "add Sound Sticker, id = " + sticker.getId() + ",path = " + sticker.getUnzipPath());
    }

    static /* synthetic */ void a(LiveSoundEffectHelper liveSoundEffectHelper, SoundRepelContext.b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            bVar = SoundRepelContext.b.ENABLE;
        }
        liveSoundEffectHelper.a(bVar);
    }

    private final void a(SoundRepelContext.b bVar) {
        w<SoundRepelContext.b> a2;
        b(false);
        com.ss.avframework.effect.a aVar = this.e;
        if (aVar != null) {
            aVar.a((String) null);
        }
        SoundRepelContext soundRepelContext = this.j;
        if (soundRepelContext != null && (a2 = soundRepelContext.a()) != null) {
            a2.a(bVar);
        }
        com.bytedance.android.live.core.b.a.b("LiveSoundEffectHelper", "remove All Sound Sticker ,audio Resources now null");
    }

    public final void a() {
        com.ss.avframework.effect.a aVar = this.e;
        if (aVar != null) {
            aVar.b(true);
        }
        AudioDeviceModule.d(true);
        b bVar = this.l;
        if (bVar != null) {
            bVar.a(true);
        }
        com.bytedance.android.live.core.b.a.b("LiveSoundEffectHelper", "enable PlayMode");
    }

    public final void b() {
        com.ss.avframework.effect.a aVar = this.e;
        if (aVar != null) {
            aVar.b(false);
        }
        AudioDeviceModule.d(false);
        b bVar = this.l;
        if (bVar != null) {
            bVar.a(false);
        }
        com.bytedance.android.live.core.b.a.b("LiveSoundEffectHelper", "disable PlayMode");
    }

    public void handleMsg(Message msg) {
        if (msg == null || msg.what != 0) {
            return;
        }
        Object obj = msg.obj;
        if (obj == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.Sticker");
        }
        LiveSoundEffectLogger.f4074a.e((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite"));
    }

    public final boolean a(Sticker sticker) {
        l.d(sticker, "sticker");
        try {
            return new JSONObject(sticker.getExtra()).getBoolean("Original");
        } catch (Exception unused) {
            return false;
        }
    }

    public final void c() {
        this.f.clear();
        this.g.clear();
        b(false);
        SettingKey<Boolean> settingKey = LiveEffectSettingKeys.LIVE_SOUND_EFFECT_REMEMBER;
        l.b(settingKey, "LiveEffectSettingKeys.LIVE_SOUND_EFFECT_REMEMBER");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.ao.c<Long> cVar = com.bytedance.android.live.effect.base.a.a.s;
            l.b(cVar, "LivePluginProperties.LIVE_SOUND_EFFECT_SELECTED_ID");
            cVar.setValue(0L);
        }
        this.d.set(true);
    }
}
