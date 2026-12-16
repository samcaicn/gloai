package com.bytedance.android.livesdk.feed.openui;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: LiveCoverConfigExtend.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/LiveCoverConfigExtend;", "Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "enableOperationLabel", "", "enableContentLabel", "enableCategoryLabel", "cardCornerRadius", "", "enableAvatar", "enableRank", "enableDouyinTag", "(ZZZLjava/lang/Integer;ZZZ)V", "getCardCornerRadius", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEnableAvatar", "()Z", "getEnableCategoryLabel", "getEnableContentLabel", "getEnableDouyinTag", "getEnableOperationLabel", "getEnableRank", "liveTagColor", "getLiveTagColor", "setLiveTagColor", "(Ljava/lang/Integer;)V", "liveTagRadius", "getLiveTagRadius", "setLiveTagRadius", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveCoverConfigExtend extends LiveCoverConfig {
    private Integer a;
    private Integer b;
    private final boolean c;
    private final boolean d;
    private final boolean e;
    private final Integer f;
    private final boolean g;
    private final boolean h;
    private final boolean i;

    public LiveCoverConfigExtend() {
        this(false, false, false, null, false, false, false, 127, null);
    }

    /* renamed from: getEnableOperationLabel, reason: from getter */
    public boolean getC() {
        return this.c;
    }

    /* renamed from: getEnableContentLabel, reason: from getter */
    public boolean getD() {
        return this.d;
    }

    /* renamed from: getEnableCategoryLabel, reason: from getter */
    public boolean getE() {
        return this.e;
    }

    public /* synthetic */ LiveCoverConfigExtend(boolean z, boolean z2, boolean z3, Integer num, boolean z4, boolean z5, boolean z6, int i, g gVar) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? 0 : num, (i & 16) != 0 ? true : z4, (i & 32) != 0 ? false : z5, (i & 64) != 0 ? true : z6);
    }

    /* renamed from: c, reason: from getter */
    public final Integer getF() {
        return this.f;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    public LiveCoverConfigExtend(boolean z, boolean z2, boolean z3, Integer num, boolean z4, boolean z5, boolean z6) {
        super(z, z2, z3);
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = num;
        this.g = z4;
        this.h = z5;
        this.i = z6;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getI() {
        return this.i;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getA() {
        return this.a;
    }

    public final void a(Integer num) {
        this.a = num;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getB() {
        return this.b;
    }

    public final void b(Integer num) {
        this.b = num;
    }
}
