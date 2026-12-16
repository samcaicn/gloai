package com.bytedance.android.livesdk.gift.platform.business.config;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DiamondConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0002\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/config/DiamondConfig;", "", "coinType", "", "coinResId", "coinImageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "diamondSuffix", "", "diamondSuffixShort", "lowerDiamondSuffix", "(IILcom/bytedance/android/live/base/model/ImageModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCoinImageModel", "()Lcom/bytedance/android/live/base/model/ImageModel;", "getCoinResId", "()I", "getCoinType", "getDiamondSuffix", "()Ljava/lang/String;", "getDiamondSuffixShort", "getLowerDiamondSuffix", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiamondConfig {
    public static final a a = new a(null);
    private final int b;
    private final int c;
    private final ImageModel d;
    private final String e;
    private final String f;
    private final String g;

    public DiamondConfig() {
        this(0, 0, null, null, null, null, 63, null);
    }

    @JvmStatic
    public static final DiamondConfig g() {
        return a.a();
    }

    @JvmStatic
    public static final DiamondConfig h() {
        return a.b();
    }

    public DiamondConfig(int i, int i2, ImageModel imageModel, String str, String str2, String str3) {
        l.d(str, "diamondSuffix");
        l.d(str2, "diamondSuffixShort");
        l.d(str3, "lowerDiamondSuffix");
        this.b = i;
        this.c = i2;
        this.d = imageModel;
        this.e = str;
        this.f = str2;
        this.g = str3;
    }

    /* renamed from: a, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final int getC() {
        return this.c;
    }

    public /* synthetic */ DiamondConfig(int i, int i2, ImageModel imageModel, String str, String str2, String str3, int i3, g gVar) {
        this((i3 & 1) != 0 ? 1 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite") : imageModel, (i3 & 8) != 0 ? "" : str, (i3 & 16) != 0 ? "" : str2, (i3 & 32) != 0 ? "" : str3);
    }

    /* renamed from: c, reason: from getter */
    public final ImageModel getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: e, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* renamed from: f, reason: from getter */
    public final String getG() {
        return this.g;
    }

    /* compiled from: DiamondConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\u0007H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/config/DiamondConfig$Companion;", "", "()V", "TYPE_IMAGE", "", "TYPE_RES", "getDefault", "Lcom/bytedance/android/livesdk/gift/platform/business/config/DiamondConfig;", "getV1Default", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.a.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final DiamondConfig a() {
            int mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_coin, "drawable", "ttlive_ic_coin");
            String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_diamond, "string", "ttlive_diamond"));
            l.b(a, "ResUtil.getString(R.string.ttlive_diamond)");
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_diamond, "string", "ttlive_diamond"));
            l.b(a2, "ResUtil.getString(R.string.ttlive_diamond)");
            return new DiamondConfig(1, mapRes, null, a, a2, "");
        }

        @JvmStatic
        public final DiamondConfig b() {
            int mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_profile_diamond, "drawable", "ttlive_ic_live_profile_diamond");
            String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cost_diamond, "string", "ttlive_cost_diamond"));
            l.b(a, "ResUtil.getString(R.string.ttlive_cost_diamond)");
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cost_gold_coins, "string", "ttlive_cost_gold_coins"));
            l.b(a2, "ResUtil.getString(R.string.ttlive_cost_gold_coins)");
            return new DiamondConfig(1, mapRes, null, a, "", a2);
        }
    }
}
