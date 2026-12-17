package com.bytedance.android.live.textmessage.textaudio;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: TextAudioManagerGetHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/textmessage/textaudio/TextAudioManagerGetHelper;", "", "()V", "get", "Lcom/bytedance/android/live/textmessage/textaudio/ITextAudioManager;", "context", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "livetextmessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.j.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TextAudioManagerGetHelper {
    public static final TextAudioManagerGetHelper a = new TextAudioManagerGetHelper();

    private TextAudioManagerGetHelper() {
    }

    @JvmStatic
    public static final ITextAudioManager a(RoomContext roomContext) {
        r<ViewModel> D;
        ViewModel viewModel = (roomContext == null || (D = roomContext.D()) == null) ? null : (ViewModel) ZeusTransformUtils.preCheckCast(D.c(), ViewModel.class, "com.byted.broadcast.lite");
        ITextAudioManager iTextAudioManager = (ITextAudioManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(viewModel, ITextAudioManager.class) ? viewModel : null, ITextAudioManager.class, "com.byted.broadcast.lite");
        return iTextAudioManager != null ? iTextAudioManager : (ITextAudioManager) ZeusTransformUtils.preCheckCast(TextAudioManagerDummy.a, ITextAudioManager.class, "com.byted.broadcast.lite");
    }
}
