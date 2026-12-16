package com.bytedance.android.livesdk.interactivity.comment.audio;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.utility.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveAudioLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J'\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/LiveAudioLogger;", "", "()V", "LIVE_AUDIO_SPM", "", "LOGGER_TAG", "TAG_SUFFIX", "logCommentClick", "", "chatMessage", "Lcom/bytedance/android/livesdk/message/IChatMessage;", "hiboardShow", "", "isAnchor", "(Lcom/bytedance/android/livesdk/message/IChatMessage;Ljava/lang/Boolean;Z)V", "reportSamiClassCastError", "castType", "", "callback", "reportSamiCreateError", "createType", "errorCode", "trace", "spm", "info", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveAudioLogger {
    public static final LiveAudioLogger a = new LiveAudioLogger();

    private LiveAudioLogger() {
    }

    public final void a(int i, int i2) {
        try {
            new JSONObject().put("error_code", i2);
        } catch (JSONException e) {
            Logger.e("LiveAudioLogger", e.getMessage());
        }
    }

    @JvmStatic
    public static final void a(String str, String str2) {
        l.d(str, "spm");
        l.d(str2, "info");
        com.bytedance.android.logsdk.format.a.a(Spm.Companion.a(str).addArg("info", str2), "LiveAudioComment");
    }
}
