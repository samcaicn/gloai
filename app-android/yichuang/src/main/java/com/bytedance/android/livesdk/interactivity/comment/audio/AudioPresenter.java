package com.bytedance.android.livesdk.interactivity.comment.audio;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView;
import com.bytedance.android.livesdk.interactivity.comment.audio.BaseAudioController;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: AudioPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\u0006\u0010\u0013\u001a\u00020\rJ\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\rH\u0016J\u000e\u0010 \u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tJ\b\u0010!\u001a\u00020\rH\u0016J\b\u0010\"\u001a\u00020\rH\u0016J\b\u0010#\u001a\u00020\rH\u0016J\b\u0010$\u001a\u00020\rH\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPresenter;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController$OnRecordListener;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$IAudioPresenter;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "audioPanelView", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView;)V", "audioCallback", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPresenter$AudioPanelCallback;", "audioController", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/BaseAudioController;", "cancel", "", "destroy", "disableTouchEvent", "enableTouchEvent", "finishAsr", "finishRecord", "init", "onAsrFinished", "result", "", "onAudioAsrResultReceived", "onAudioPCMDataReceived", "data", "", "onRecordFinished", "filePath", "duration", "", "resetAsrResult", "setAudioPanelCallback", "startRecord", "switchToAsr", "switchToKeyboard", "switchToRecord", "AudioPanelCallback", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudioPresenter implements AudioPanelView.e, BaseAudioController.b {
    private BaseAudioController a;
    private a b;
    private final com.bytedance.ies.sdk.widgets.a c;
    private final AudioPanelView d;

    /* compiled from: AudioPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPresenter$AudioPanelCallback;", "", "disableTouchEvent", "", "enableTouchEvent", "onAudioAsrResult", "asrResult", "", "onSendAudioComment", "filePath", "duration", "", "onSwitchToKeyBoard", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        void a(String str);

        void a(String str, long j);

        void b();

        void c();
    }

    public AudioPresenter(com.bytedance.ies.sdk.widgets.a aVar, AudioPanelView audioPanelView) {
        this.c = aVar;
        this.d = audioPanelView;
    }

    public final void k() {
        this.a = new BaseAudioController(this.c, (BaseAudioController.b) ZeusTransformUtils.preCheckCast(this, BaseAudioController.b.class, "com.byted.broadcast.lite"));
    }

    public final void l() {
        BaseAudioController baseAudioController = this.a;
        if (baseAudioController != null) {
            baseAudioController.e();
        }
    }

    public final void a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "audioCallback");
        this.b = aVar2;
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.BaseAudioController.b
    public void a(String str, long j) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.a(str, j);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.BaseAudioController.b
    public void a(String str) {
        l.d(str, "result");
        if (str.length() > 50) {
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(str.subSequence(0, 50).toString());
            }
        } else {
            a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.a(str);
            }
        }
        h.a().a("livesdk_voice_pannel_transfer", ak.a(t.a(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE, "result_empty")), new Object[]{Room.class, s.class});
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.BaseAudioController.b
    public void a(byte[] bArr) {
        l.d(bArr, "data");
        AudioPanelView audioPanelView = this.d;
        if (audioPanelView != null) {
            audioPanelView.a(bArr);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void a() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void b() {
        BaseAudioController baseAudioController = this.a;
        if (baseAudioController != null) {
            baseAudioController.a();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void c() {
        BaseAudioController baseAudioController = this.a;
        if (baseAudioController != null) {
            baseAudioController.d();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void d() {
        BaseAudioController baseAudioController = this.a;
        if (baseAudioController != null) {
            baseAudioController.c();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void e() {
        BaseAudioController baseAudioController = this.a;
        if (baseAudioController != null) {
            baseAudioController.b();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void f() {
        BaseAudioController baseAudioController = this.a;
        if (baseAudioController != null) {
            baseAudioController.a(false, false);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void g() {
        BaseAudioController baseAudioController = this.a;
        if (baseAudioController != null) {
            baseAudioController.a(true, false);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void h() {
        BaseAudioController baseAudioController = this.a;
        if (baseAudioController != null) {
            baseAudioController.a(false, true);
        }
        h.a().a("livesdk_voice_comment_cancel", ak.a(t.a("entrance", "voice_pannel")), new Object[]{Room.class, s.class});
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void i() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.e
    public void j() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.c();
        }
    }
}
