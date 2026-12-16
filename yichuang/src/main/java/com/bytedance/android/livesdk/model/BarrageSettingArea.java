package com.bytedance.android.livesdk.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: BarrageSettingEnum.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/model/BarrageSettingArea;", "", "area", "", "(Ljava/lang/String;II)V", "getArea", "()I", "CLOSE", "TOP", "HALF", "FULL", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.model.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum BarrageSettingArea {
    CLOSE(0),
    TOP(1),
    HALF(2),
    FULL(3);

    public static final a e = new a(null);
    private final int g;

    public static BarrageSettingArea valueOf(String str) {
        return (BarrageSettingArea) ZeusTransformUtils.preCheckCast(Enum.valueOf(BarrageSettingArea.class, str), BarrageSettingArea.class, "com.byted.broadcast.lite");
    }

    BarrageSettingArea(int i) {
        this.g = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getG() {
        return this.g;
    }

    /* compiled from: BarrageSettingEnum.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/model/BarrageSettingArea$Companion;", "", "()V", "of", "Lcom/bytedance/android/livesdk/model/BarrageSettingArea;", "area", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.model.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final BarrageSettingArea a(int i) {
            if (i == 0) {
                return BarrageSettingArea.CLOSE;
            }
            if (i == 1) {
                return BarrageSettingArea.TOP;
            }
            if (i == 2) {
                return BarrageSettingArea.HALF;
            }
            if (i == 3) {
                return BarrageSettingArea.FULL;
            }
            return BarrageSettingArea.HALF;
        }
    }
}
