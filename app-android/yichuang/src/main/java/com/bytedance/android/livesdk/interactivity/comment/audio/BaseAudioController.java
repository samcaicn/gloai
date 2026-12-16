package com.bytedance.android.livesdk.interactivity.comment.audio;

import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.os.Vibrator;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentStopPlayEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ComponentOperate;
import com.bytedance.android.livesdk.interactivity.comment.audio.AudioRecorder;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.SAMICoreCallBackListener;
import com.mammon.audiosdk.enums.SAMICoreAudioFormat;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICoreIdentify;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.enums.SAMICoreTokenType;
import com.mammon.audiosdk.structures.SAMICoreAsrContextCreateParameter;
import com.mammon.audiosdk.structures.SAMICoreAudioBin;
import com.mammon.audiosdk.structures.SAMICoreAudioBuffer;
import com.mammon.audiosdk.structures.SAMICoreAudioEncodeContextParameter;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreProperty;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.t;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: BaseAudioController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0012\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0002<=B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020(H\u0002J\u0012\u0010*\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010\u001bH\u0002J\u0012\u0010,\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u0010/\u001a\u00020(H\u0002J\b\u00100\u001a\u00020(H\u0002J\b\u00101\u001a\u00020(H\u0016J\u001a\u00102\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010\u001b2\u0006\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u00020\u0017H\u0016J\b\u00106\u001a\u00020(H\u0016J\u0018\u00107\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020\u0017H\u0016J\b\u0010:\u001a\u00020(H\u0016J\b\u0010;\u001a\u00020(H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController;", "Lcom/bytedance/android/livesdk/interactivity/api/IAudioController;", "Landroid/os/Handler$Callback;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "recordListener", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController$OnRecordListener;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController$OnRecordListener;)V", "audioAsrInterimResult", "", "audioAsrListener", "Lcom/mammon/audiosdk/SAMICoreCallBackListener;", "audioAsrResult", "audioFileDir", "audioFilePath", "audioRecorder", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioRecorder;", "audioRecorderListener", "com/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController$audioRecorderListener$1", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController$audioRecorderListener$1;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "isAsr", "", "isAsrFinish", "isFinish", "onlineAsrSamiCore", "Lcom/mammon/audiosdk/SAMICore;", "pcmFloatBuffer", "", "processHandler", "Landroid/os/Handler;", "processThread", "Landroid/os/HandlerThread;", "getRecordListener", "()Lcom/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController$OnRecordListener;", "recordSamiCore", "recordStartTime", "", "clear", "", "createRecorderAndSamiCore", "destroySamiCoreHandle", "samiCore", "handleMessage", "msg", "Landroid/os/Message;", "initOnlineAsrSamiCore", "initRecordSamiCore", "resetAsrResult", "setSamiCoreProperty", "propertyId", "Lcom/mammon/audiosdk/enums/SAMICorePropertyId;", "startRecordAudio", "stopAsr", "stopRecordAudio", "send", "cancel", "switchToAsr", "switchToRecord", "Companion", "OnRecordListener", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BaseAudioController implements Handler.Callback {
    public static final a a = new a(null);
    private AudioRecorder b;
    private volatile SAMICore c;
    private volatile SAMICore d;
    private HandlerThread e;
    private Handler f;
    private float[] g;
    private String h;
    private String i;
    private volatile String j;
    private volatile String k;
    private long l;
    private volatile boolean m;
    private volatile boolean n;
    private volatile boolean o;
    private d p;
    private SAMICoreCallBackListener q;
    private final com.bytedance.ies.sdk.widgets.a r;
    private final b s;

    /* compiled from: BaseAudioController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController$OnRecordListener;", "", "onAsrFinished", "", "result", "", "onAudioAsrResultReceived", "onAudioPCMDataReceived", "data", "", "onRecordFinished", "filePath", "duration", "", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a(String str);

        void a(String str, long j);

        void a(byte[] bArr);
    }

    /* compiled from: BaseAudioController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "type", "Lcom/mammon/audiosdk/enums/SAMICoreCallBackEventType;", "kotlin.jvm.PlatformType", "data", "Lcom/mammon/audiosdk/structures/SAMICoreBlock;", "onMessageReceived"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c {
        c() {
        }
    }

    public BaseAudioController(com.bytedance.ies.sdk.widgets.a aVar, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "recordListener");
        this.r = aVar;
        this.s = bVar2;
        this.j = "";
        this.k = "";
        this.o = true;
        this.p = new d();
        this.q = (SAMICoreCallBackListener) ZeusTransformUtils.preCheckCast(new c(), SAMICoreCallBackListener.class, "com.byted.broadcast.lite");
    }

    /* renamed from: f, reason: from getter */
    public final b getS() {
        return this.s;
    }

    /* compiled from: BaseAudioController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController$Companion;", "", "()V", "MESSAGE_ARG1_AAC_END_NEED_NOTIFY", "", "MESSAGE_WHAT_PROCESS_AAC", "MESSAGE_WHAT_SAMICORE_AAC_END", "TRANSFER_FAILED_CODE_RESPONSE_ERROR", "TRANSFER_FAILED_CODE_RESPONSE_UNKNOWN", "TRANSFER_FAILED_CODE_RESULT_EMPTY", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public boolean a() {
        this.m = false;
        this.o = false;
        this.n = false;
        g();
        StringBuilder sb = new StringBuilder();
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        l.b(application, "GlobalContext.getApplication()");
        File filesDir = application.getFilesDir();
        l.b(filesDir, "GlobalContext.getApplication().filesDir");
        sb.append(filesDir.getAbsolutePath());
        sb.append("/audio/");
        this.h = sb.toString();
        File file = new File(this.h);
        if (!(!file.exists())) {
            file = null;
        }
        if (file != null) {
            file.mkdir();
        }
        this.i = this.h + DigestUtils.md5Hex(String.valueOf(System.currentTimeMillis())) + ".aac";
        h();
        AudioRecorder audioRecorder = this.b;
        if (audioRecorder != null) {
            audioRecorder.a();
        }
        Object systemService = ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getSystemService("vibrator");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.os.Vibrator");
        }
        Vibrator vibrator = (Vibrator) ZeusTransformUtils.preCheckCast(systemService, Vibrator.class, "com.byted.broadcast.lite");
        if (vibrator != null) {
            vibrator.vibrate(15L);
        }
        ILivePlayerClient currentClient = LiveRoomPlayer.getCurrentClient();
        if (currentClient != null) {
            currentClient.mute();
        }
        com.bytedance.android.livesdk.ak.a.a().a(new AudioCommentStopPlayEvent());
        com.bytedance.ies.sdk.widgets.a aVar = this.r;
        if (aVar != null) {
            aVar.a("data_room_comment_is_audio_recording", true);
        }
        h.a().a("livesdk_voice_comment_click", ak.a(t.a("entrance", "voice_pannel")), new Object[]{Room.class, s.class});
        LiveAudioLogger.a("a100.a100.a313", "startRecordAudio");
        return true;
    }

    public boolean a(boolean z, boolean z2) {
        Handler handler;
        ILivePlayerClient currentClient;
        this.o = true;
        com.bytedance.ies.sdk.widgets.a aVar = this.r;
        boolean z3 = false;
        if (aVar != null) {
            Object b2 = aVar.b("data_game_screen_cast_tv", false);
            l.b(b2, "dataCenter.get(WidgetCon…ME_SCREEN_CAST_TV, false)");
            if (((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                z3 = true;
            }
        }
        if (!z3 && (currentClient = LiveRoomPlayer.getCurrentClient()) != null) {
            currentClient.unmute();
        }
        AudioRecorder audioRecorder = this.b;
        if (audioRecorder != null) {
            audioRecorder.b();
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.r;
        if (aVar2 != null) {
            aVar2.a("data_room_comment_is_audio_recording", false);
        }
        if (z2) {
            Handler handler2 = this.f;
            if (handler2 != null) {
                handler2.sendEmptyMessage(102);
            }
            return true;
        }
        if (this.m) {
            a(this.d);
            String str = this.j + this.k;
            this.s.a(str);
            ((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length();
        } else if (z && (handler = this.f) != null) {
            handler.sendMessage(handler.obtainMessage(102, 1001, (int) (SystemClock.elapsedRealtime() - this.l)));
        }
        LiveAudioLogger.a("a100.a100.a313", "stopRecordAudio");
        return true;
    }

    public void b() {
        this.m = true;
        this.n = false;
        this.j = "";
        this.k = "";
        Handler handler = this.f;
        if (handler != null) {
            handler.sendEmptyMessage(102);
        }
        ThreadPlus.submitRunnable((Runnable) ZeusTransformUtils.preCheckCast(new f(), Runnable.class, "com.byted.broadcast.lite"));
        LiveAudioLogger.a("a100.a100.a313", "Switch To Audio ASR");
    }

    /* compiled from: BaseAudioController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseAudioController.this.i();
        }
    }

    public void c() {
        if (!this.m || this.n) {
            return;
        }
        this.j = "";
        this.k = "";
        LiveAudioLogger.a("a100.a100.a313", "reset asr Result");
    }

    public void d() {
        this.m = false;
        this.n = false;
        this.j = "";
        this.k = "";
        this.i = this.h + DigestUtils.md5Hex(String.valueOf(System.currentTimeMillis())) + ".aac";
        h();
        a(this.d, SAMICorePropertyId.SAMICorePropertyId_ASR_Online_Reset_Recognition);
        LiveAudioLogger.a("a100.a100.a313", "Switch To Audio Record");
    }

    public void e() {
        this.m = false;
        AudioRecorder audioRecorder = this.b;
        if (audioRecorder != null) {
            audioRecorder.a((AudioRecorder.b) null);
            audioRecorder.c();
        }
        a(this.c);
        this.c = (SAMICore) ZeusTransformUtils.preCheckCast((Object) null, SAMICore.class, "com.byted.broadcast.lite");
        a(this.d);
        SAMICore sAMICore = this.d;
        if (sAMICore != null) {
            sAMICore.setListener((SAMICoreCallBackListener) null);
        }
        this.d = (SAMICore) ZeusTransformUtils.preCheckCast((Object) null, SAMICore.class, "com.byted.broadcast.lite");
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        SAMICore sAMICore;
        Integer valueOf = msg != null ? Integer.valueOf(msg.what) : null;
        if (valueOf != null && valueOf.intValue() == 101) {
            Object obj = msg.obj;
            if (!ZeusTransformUtils.instanceOf(obj, SAMICoreBlock.class)) {
                obj = null;
            }
            SAMICoreBlock sAMICoreBlock = (SAMICoreBlock) ZeusTransformUtils.preCheckCast(obj, SAMICoreBlock.class, "com.byted.broadcast.lite");
            if (sAMICoreBlock == null || (sAMICore = this.c) == null) {
                return false;
            }
            sAMICore.SAMICoreProcess(sAMICoreBlock, (SAMICoreBlock) null);
            return false;
        }
        if (valueOf == null || valueOf.intValue() != 102) {
            return false;
        }
        Handler handler = this.f;
        if (handler != null) {
            handler.removeMessages(ComponentOperate.InitMorePanelData);
        }
        a(this.c);
        if (msg.arg1 != 1001) {
            return false;
        }
        AndroidSchedulers.mainThread().scheduleDirect((Runnable) ZeusTransformUtils.preCheckCast(new e(msg.arg2), Runnable.class, "com.byted.broadcast.lite"));
        return false;
    }

    /* compiled from: BaseAudioController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements Runnable {
        final /* synthetic */ long b;

        e(long j) {
            this.b = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseAudioController.this.getS().a(BaseAudioController.this.i, this.b);
        }
    }

    private final void g() {
        HandlerThread handlerThread = new HandlerThread("Audio_Process");
        handlerThread.start();
        this.f = new Handler(handlerThread.getLooper(), (Handler.Callback) ZeusTransformUtils.preCheckCast(this, Handler.Callback.class, "com.byted.broadcast.lite"));
        this.e = handlerThread;
        if (this.b == null) {
            BaseAudioController baseAudioController = (BaseAudioController) ZeusTransformUtils.preCheckCast(this, BaseAudioController.class, "com.byted.broadcast.lite");
            AudioRecorder audioRecorder = new AudioRecorder();
            audioRecorder.a((AudioRecorder.b) ZeusTransformUtils.preCheckCast(baseAudioController.p, AudioRecorder.b.class, "com.byted.broadcast.lite"));
            baseAudioController.b = audioRecorder;
            ab abVar = ab.a;
        }
        if (this.c == null) {
            ((BaseAudioController) ZeusTransformUtils.preCheckCast(this, BaseAudioController.class, "com.byted.broadcast.lite")).c = new SAMICore();
            ab abVar2 = ab.a;
        }
        if (this.d != null) {
            return;
        }
        BaseAudioController baseAudioController2 = (BaseAudioController) ZeusTransformUtils.preCheckCast(this, BaseAudioController.class, "com.byted.broadcast.lite");
        SAMICore sAMICore = new SAMICore();
        sAMICore.setListener(baseAudioController2.q);
        baseAudioController2.d = sAMICore;
        ab abVar3 = ab.a;
    }

    private final void h() {
        SAMICoreAudioEncodeContextParameter sAMICoreAudioEncodeContextParameter = new SAMICoreAudioEncodeContextParameter();
        sAMICoreAudioEncodeContextParameter.sampleRate = 16000;
        sAMICoreAudioEncodeContextParameter.channel = 1;
        sAMICoreAudioEncodeContextParameter.inputFormat = SAMICoreAudioFormat.PCM;
        sAMICoreAudioEncodeContextParameter.outputFormat = SAMICoreAudioFormat.AAC;
        sAMICoreAudioEncodeContextParameter.outputPath = this.i;
        sAMICoreAudioEncodeContextParameter.bitRate = 16000;
        SAMICore sAMICore = this.c;
        Integer valueOf = sAMICore != null ? Integer.valueOf(sAMICore.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_Audio_Encode, sAMICoreAudioEncodeContextParameter)) : null;
        this.l = SystemClock.elapsedRealtime();
        if (valueOf != null && valueOf.intValue() == 0) {
            return;
        }
        LiveAudioLogger.a("a100.a100.a313", "create encoder handle failed, ret " + valueOf);
        LiveAudioLogger.a.a(1, valueOf != null ? valueOf.intValue() : -10086);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        SAMICore sAMICore = this.d;
        if (sAMICore != null) {
            if (!(sAMICore.getHandle() == 0)) {
                sAMICore = null;
            }
            if (sAMICore != null) {
                JSONObject jSONObject = new JSONObject();
                IAuthAbility iAuthAbility = (IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite");
                jSONObject.put("Passport-Auth", "access_token");
                jSONObject.put("Authorization", "Bearer " + iAuthAbility.getAccessToken());
                jSONObject.put("OpenID", iAuthAbility.getOpenId());
                IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
                l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
                String str = ((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isBoe() ? "sami-api-boe.byted.org" : "sami.bytedance.com";
                IService a3 = com.bytedance.android.live.m.e.a(IHostContext.class);
                l.b(a3, "ServiceManager.getServic…IHostContext::class.java)");
                String str2 = ((IHostContext) ZeusTransformUtils.preCheckCast(a3, IHostContext.class, "com.byted.broadcast.lite")).isBoe() ? "xbiMkLaHoU" : "YuYQJskQCi";
                SAMICoreAsrContextCreateParameter sAMICoreAsrContextCreateParameter = new SAMICoreAsrContextCreateParameter();
                sAMICoreAsrContextCreateParameter.url = "wss://" + str + "/api/v1/ws";
                sAMICoreAsrContextCreateParameter.appKey = str2;
                sAMICoreAsrContextCreateParameter.tokenType = SAMICoreTokenType.TOKEN_TO_C_D;
                sAMICoreAsrContextCreateParameter.token = jSONObject.toString();
                sAMICoreAsrContextCreateParameter.format = "pcm";
                sAMICoreAsrContextCreateParameter.sampleRate = 16000;
                sAMICoreAsrContextCreateParameter.channel = 1;
                sAMICoreAsrContextCreateParameter.enable_punctuation = 1;
                int SAMICoreCreateHandleByIdentify = sAMICore.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_Streaming_ASR_Online, sAMICoreAsrContextCreateParameter);
                if (SAMICoreCreateHandleByIdentify != 0) {
                    LiveAudioLogger.a("a100.a100.a313", "create asr handle failed, ret " + SAMICoreCreateHandleByIdentify);
                    LiveAudioLogger.a.a(2, SAMICoreCreateHandleByIdentify);
                }
            }
        }
    }

    private final void a(SAMICore sAMICore) {
        SAMICore sAMICore2 = (SAMICore) ZeusTransformUtils.wrapperContextForParams(sAMICore, SAMICore.class, "com.byted.broadcast.lite");
        if (sAMICore2 != null) {
            if (!(sAMICore2.getHandle() != 0)) {
                sAMICore2 = null;
            }
            if (sAMICore2 != null) {
                sAMICore2.SAMICoreDestroyHandle();
            }
        }
    }

    private final void a(SAMICore sAMICore, SAMICorePropertyId sAMICorePropertyId) {
        SAMICore sAMICore2 = (SAMICore) ZeusTransformUtils.wrapperContextForParams(sAMICore, SAMICore.class, "com.byted.broadcast.lite");
        SAMICorePropertyId sAMICorePropertyId2 = (SAMICorePropertyId) ZeusTransformUtils.wrapperContextForParams(sAMICorePropertyId, SAMICorePropertyId.class, "com.byted.broadcast.lite");
        if (sAMICore2 != null) {
            if (!(sAMICore2.getHandle() != 0)) {
                sAMICore2 = null;
            }
            if (sAMICore2 != null) {
                sAMICore2.SAMICoreSetProperty(sAMICorePropertyId2, (SAMICoreProperty) null);
            }
        }
    }

    /* compiled from: BaseAudioController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController$audioRecorderListener$1", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioRecorder$RecorderListener;", "onPCMDataReceived", "", "pcmData", "", "readSize", "", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements AudioRecorder.b {
        d() {
        }

        /* compiled from: BaseAudioController.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.c$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements Runnable {
            final /* synthetic */ byte[] b;

            a(byte[] bArr) {
                this.b = bArr;
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseAudioController.this.getS().a(this.b);
            }
        }

        @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioRecorder.b
        public void a(byte[] bArr, int i) {
            l.d(bArr, "pcmData");
            AndroidSchedulers.mainThread().scheduleDirect((Runnable) ZeusTransformUtils.preCheckCast(new a(bArr), Runnable.class, "com.byted.broadcast.lite"));
            if (BaseAudioController.this.g == null) {
                BaseAudioController.this.g = new float[bArr.length / 2];
                ab abVar = ab.a;
            }
            if (BaseAudioController.this.o) {
                return;
            }
            if (BaseAudioController.this.m && !BaseAudioController.this.n) {
                SAMICore sAMICore = BaseAudioController.this.d;
                if ((sAMICore != null ? sAMICore.getHandle() : 0L) != 0) {
                    SAMICoreBlock sAMICoreBlock = new SAMICoreBlock();
                    sAMICoreBlock.dataType = SAMICoreDataType.SAMICoreDataType_AudioBin;
                    SAMICoreAudioBin sAMICoreAudioBin = new SAMICoreAudioBin();
                    sAMICoreAudioBin.audioData = (byte[]) bArr.clone();
                    sAMICoreBlock.audioData = new SAMICoreAudioBin[]{sAMICoreAudioBin};
                    sAMICoreBlock.numberAudioData = 1;
                    SAMICore sAMICore2 = BaseAudioController.this.d;
                    if (sAMICore2 != null) {
                        sAMICore2.SAMICoreProcess(sAMICoreBlock, (SAMICoreBlock) null);
                        return;
                    }
                    return;
                }
            }
            if (BaseAudioController.this.m) {
                return;
            }
            SAMICore sAMICore3 = BaseAudioController.this.c;
            if ((sAMICore3 != null ? sAMICore3.getHandle() : 0L) != 0) {
                SAMICoreBlock sAMICoreBlock2 = new SAMICoreBlock();
                sAMICoreBlock2.dataType = SAMICoreDataType.SAMICoreDataType_AudioBuffer;
                sAMICoreBlock2.audioData = new SAMICoreAudioBuffer[]{com.bytedance.android.livesdk.interactivity.comment.b.a.a(bArr, BaseAudioController.this.g)};
                sAMICoreBlock2.numberAudioData = 1;
                Handler handler = BaseAudioController.this.f;
                if (handler != null) {
                    handler.sendMessage(handler.obtainMessage(ComponentOperate.InitMorePanelData, sAMICoreBlock2));
                }
            }
        }
    }
}
