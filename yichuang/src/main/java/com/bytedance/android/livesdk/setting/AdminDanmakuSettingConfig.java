package com.bytedance.android.livesdk.setting;

import android.content.res.Resources;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.model.BarrageSettingArea;
import com.bytedance.android.livesdk.model.BarrageSettingFont;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AdminDanmakuSettingConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007R$\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0011\u001a\u00060\u0012R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/setting/AdminDanmakuSettingConfig;", "", "barrageArea", "Lcom/bytedance/android/livesdk/model/BarrageSettingArea;", "barrageFont", "Lcom/bytedance/android/livesdk/model/BarrageSettingFont;", "barrageAlpha", "", "(Lcom/bytedance/android/livesdk/model/BarrageSettingArea;Lcom/bytedance/android/livesdk/model/BarrageSettingFont;Ljava/lang/Float;)V", "<set-?>", "getBarrageAlpha", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBarrageFont", "()Lcom/bytedance/android/livesdk/model/BarrageSettingFont;", "setBarrageFont", "(Lcom/bytedance/android/livesdk/model/BarrageSettingFont;)V", "curBarrageAttrs", "Lcom/bytedance/android/livesdk/setting/AdminDanmakuSettingConfig$DanmakuAttributes;", "getCurBarrageAttrs", "()Lcom/bytedance/android/livesdk/setting/AdminDanmakuSettingConfig$DanmakuAttributes;", "dp2Px", "", "dp", "DanmakuAttributes", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.am.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AdminDanmakuSettingConfig {
    private final a a;
    private BarrageSettingFont b;
    private Float c;

    public AdminDanmakuSettingConfig(BarrageSettingArea barrageSettingArea, BarrageSettingFont barrageSettingFont, Float f) {
        a aVar;
        if (barrageSettingFont != null) {
            int i = b.a[barrageSettingFont.ordinal()];
            if (i == 1) {
                aVar = new a(a(20.0f), a(27.5f), a(46.0f));
            } else if (i == 2) {
                aVar = new a(a(16.0f), a(24.0f), a(42.0f));
            } else if (i == 3) {
                aVar = new a(a(12.0f), a(18.0f), a(29.0f));
            } else if (i == 4) {
                aVar = new a(a(16.0f), a(20.0f), a(38.0f));
            }
            this.a = aVar;
            this.b = barrageSettingFont;
            this.c = f;
        }
        aVar = new a(a(16.0f), a(24.0f), a(42.0f));
        this.a = aVar;
        this.b = barrageSettingFont;
        this.c = f;
    }

    /* renamed from: a, reason: from getter */
    public final a getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final Float getC() {
        return this.c;
    }

    public final int a(float f) {
        Resources system = Resources.getSystem();
        l.b(system, "Resources.getSystem()");
        return (int) ((f * system.getDisplayMetrics().density) - 0.5f);
    }

    /* compiled from: AdminDanmakuSettingConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/setting/AdminDanmakuSettingConfig$DanmakuAttributes;", "", "textSize", "", "imageHeight", "imageWidth", "(Lcom/bytedance/android/livesdk/setting/AdminDanmakuSettingConfig;III)V", "getImageHeight", "()I", "getImageWidth", "getTextSize", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.am.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class a {
        private final int b;
        private final int c;
        private final int d;

        public a(int i, int i2, int i3) {
            this.b = i;
            this.c = i2;
            this.d = i3;
        }

        /* renamed from: a, reason: from getter */
        public final int getB() {
            return this.b;
        }

        /* renamed from: b, reason: from getter */
        public final int getC() {
            return this.c;
        }

        /* renamed from: c, reason: from getter */
        public final int getD() {
            return this.d;
        }
    }
}
