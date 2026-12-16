package com.bytedance.android.live.textmessage.textaudio;

import android.content.Context;
import com.bytedance.android.live.textmessage.textaudio.ITextAudioManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ITextAudioManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/textmessage/textaudio/TextAudioManagerDummy;", "Lcom/bytedance/android/live/textmessage/textaudio/BaseTextAudioManager;", "()V", "getPlaying", "Lcom/bytedance/android/live/textmessage/textaudio/ITextAudioManager$AudioInfo;", "isPlaying", "", "playAudioByPath", "", "context", "Landroid/content/Context;", "audioInfo", "playAudioByUrl", "register", "listener", "Lcom/bytedance/android/live/textmessage/textaudio/ITextAudioManager$Listener;", "setLiveStream", "liveStream", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/IBroadcastStream;", "stopAudio", "unregister", "livetextmessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.j.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TextAudioManagerDummy extends BaseTextAudioManager {
    public static final TextAudioManagerDummy a = new TextAudioManagerDummy();

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void a() {
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void a(Context context, ITextAudioManager.a aVar) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        l.d(aVar, "audioInfo");
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void a(ITextAudioManager.b bVar) {
        l.d((ITextAudioManager.b) ZeusTransformUtils.wrapperContextForParams(bVar, ITextAudioManager.b.class, "com.byted.broadcast.lite"), "listener");
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void b(Context context, ITextAudioManager.a aVar) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        l.d(aVar, "audioInfo");
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public void b(ITextAudioManager.b bVar) {
        l.d((ITextAudioManager.b) ZeusTransformUtils.wrapperContextForParams(bVar, ITextAudioManager.b.class, "com.byted.broadcast.lite"), "listener");
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public boolean b() {
        return false;
    }

    @Override // com.bytedance.android.live.textmessage.textaudio.ITextAudioManager
    public ITextAudioManager.a c() {
        return null;
    }

    private TextAudioManagerDummy() {
    }
}
