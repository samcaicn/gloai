package com.bytedance.android.live.liveinteract.voicechat.match.utils;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.u;

/* compiled from: VibratorUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ \u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/utils/VibratorUtils;", "", "()V", "vibrator", "Landroid/os/Vibrator;", "getVibrator", "()Landroid/os/Vibrator;", "setVibrator", "(Landroid/os/Vibrator;)V", "release", "", "startVibrator", "context", "Landroid/content/Context;", "vibratorLevel", "", "millseconds", "", "amplitude", "stopVibrator", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.utils.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VibratorUtils {
    private static final int c = 0;
    private Vibrator b;
    public static final a a = new a(null);
    private static final int d = 1;
    private static final int e = 2;

    /* compiled from: VibratorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/utils/VibratorUtils$Companion;", "", "()V", "VIBRATOR_EFFECT_HEAVY", "", "getVIBRATOR_EFFECT_HEAVY", "()I", "VIBRATOR_EFFECT_MIDDLE", "getVIBRATOR_EFFECT_MIDDLE", "VIBRATOR_EFFECT_SLIGHT", "getVIBRATOR_EFFECT_SLIGHT", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.utils.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final int a() {
            return VibratorUtils.c;
        }

        public final int b() {
            return VibratorUtils.e;
        }
    }

    public final void a(Context context, int i) {
        int i2;
        long j;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (i == e) {
            i2 = NormalGiftView.ALPHA_255;
            j = 400;
        } else if (i == d) {
            i2 = 120;
            j = 250;
        } else {
            i2 = 10;
            j = 110;
        }
        a(context2, j, i2);
    }

    public final void a(Context context, long j, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return;
        }
        if (this.b == null) {
            Object systemService = context2.getSystemService("vibrator");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.os.Vibrator");
            }
            this.b = (Vibrator) ZeusTransformUtils.preCheckCast(systemService, Vibrator.class, "com.byted.broadcast.lite");
        }
        a();
        if (Build.VERSION.SDK_INT < 26) {
            Vibrator vibrator = this.b;
            if (vibrator != null) {
                vibrator.vibrate(j);
                return;
            }
            return;
        }
        if (i <= 0) {
            i = 1;
        }
        if (i > 255) {
            i = NormalGiftView.ALPHA_255;
        }
        if (j <= 0) {
            j = 1;
        }
        VibrationEffect createOneShot = VibrationEffect.createOneShot(j, i);
        Vibrator vibrator2 = this.b;
        if (vibrator2 != null) {
            vibrator2.vibrate(createOneShot);
        }
    }

    public final void a() {
        Vibrator vibrator = this.b;
        if (vibrator == null || vibrator == null) {
            return;
        }
        vibrator.cancel();
    }

    public final void b() {
        Vibrator vibrator = this.b;
        if (vibrator == null) {
            return;
        }
        if (vibrator != null) {
            vibrator.cancel();
        }
        this.b = (Vibrator) ZeusTransformUtils.preCheckCast((Object) null, Vibrator.class, "com.byted.broadcast.lite");
    }
}
