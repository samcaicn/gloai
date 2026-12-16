package com.bytedance.android.livesdk.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: BarrageSettingEnum.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/model/BarrageSettingFont;", "", "font", "", "(Ljava/lang/String;II)V", "getFont", "()I", "BIG", "MID", "SMALL", "VS_PORTRAIT", "VS_PORTRAIT_SMALL", "VS_PORTRAIT_MID", "VS_PORTRAIT_BIG", "PORTRAIT", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.model.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum BarrageSettingFont {
    BIG(0),
    MID(1),
    SMALL(2),
    VS_PORTRAIT(3),
    VS_PORTRAIT_SMALL(4),
    VS_PORTRAIT_MID(5),
    VS_PORTRAIT_BIG(6),
    PORTRAIT(7);

    public static final a i = new a(null);
    private final int k;

    public static BarrageSettingFont valueOf(String str) {
        return (BarrageSettingFont) ZeusTransformUtils.preCheckCast(Enum.valueOf(BarrageSettingFont.class, str), BarrageSettingFont.class, "com.byted.broadcast.lite");
    }

    BarrageSettingFont(int i2) {
        this.k = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getK() {
        return this.k;
    }

    /* compiled from: BarrageSettingEnum.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/model/BarrageSettingFont$Companion;", "", "()V", "of", "Lcom/bytedance/android/livesdk/model/BarrageSettingFont;", "font", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.model.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final BarrageSettingFont a(int i) {
            switch (i) {
                case 0:
                    return BarrageSettingFont.BIG;
                case 1:
                    return BarrageSettingFont.MID;
                case 2:
                    return BarrageSettingFont.SMALL;
                case 3:
                    return BarrageSettingFont.VS_PORTRAIT;
                case 4:
                    return BarrageSettingFont.VS_PORTRAIT_SMALL;
                case 5:
                    return BarrageSettingFont.VS_PORTRAIT_MID;
                case 6:
                    return BarrageSettingFont.VS_PORTRAIT_BIG;
                case 7:
                    return BarrageSettingFont.PORTRAIT;
                default:
                    return BarrageSettingFont.MID;
            }
        }
    }
}
