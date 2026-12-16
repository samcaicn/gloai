package com.bytedance.android.live.liveinteract.multianchor.data;

import com.bytedance.android.live.liveinteract.multianchor.utils.b;
import com.bytedance.android.livesdkapi.model.CropSeiData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONArray;

/* compiled from: PlayerLayoutDescriptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/data/PlayerLayoutDescriptor;", "", "playerWidth", "", "playerHeight", "coreLeftMargin", "coreTopMargin", "coreWidth", "coreHeight", "(IIIIII)V", "getCoreHeight", "()I", "getCoreLeftMargin", "getCoreTopMargin", "getCoreWidth", "getPlayerHeight", "getPlayerWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.b.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class PlayerLayoutDescriptor {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5527a = new a(null);

    /* renamed from: b, reason: collision with root package name and from toString */
    private final int playerWidth;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final int playerHeight;

    /* renamed from: d, reason: from toString */
    private final int coreLeftMargin;

    /* renamed from: e, reason: from toString */
    private final int coreTopMargin;

    /* renamed from: f, reason: from toString */
    private final int coreWidth;

    /* renamed from: g, reason: from toString */
    private final int coreHeight;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PlayerLayoutDescriptor.class)) {
            return false;
        }
        PlayerLayoutDescriptor playerLayoutDescriptor = (PlayerLayoutDescriptor) ZeusTransformUtils.preCheckCast(other, PlayerLayoutDescriptor.class, "com.byted.broadcast.lite");
        return this.playerWidth == playerLayoutDescriptor.playerWidth && this.playerHeight == playerLayoutDescriptor.playerHeight && this.coreLeftMargin == playerLayoutDescriptor.coreLeftMargin && this.coreTopMargin == playerLayoutDescriptor.coreTopMargin && this.coreWidth == playerLayoutDescriptor.coreWidth && this.coreHeight == playerLayoutDescriptor.coreHeight;
    }

    public int hashCode() {
        return (((((((((this.playerWidth * 31) + this.playerHeight) * 31) + this.coreLeftMargin) * 31) + this.coreTopMargin) * 31) + this.coreWidth) * 31) + this.coreHeight;
    }

    public String toString() {
        return "PlayerLayoutDescriptor(playerWidth=" + this.playerWidth + ", playerHeight=" + this.playerHeight + ", coreLeftMargin=" + this.coreLeftMargin + ", coreTopMargin=" + this.coreTopMargin + ", coreWidth=" + this.coreWidth + ", coreHeight=" + this.coreHeight + ")";
    }

    /* compiled from: PlayerLayoutDescriptor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002J*\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\"\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002J*\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/data/PlayerLayoutDescriptor$Companion;", "", "()V", "getPlayerLayoutDescriptor", "Lcom/bytedance/android/live/liveinteract/multianchor/data/PlayerLayoutDescriptor;", "playerWidth", "", "playerHeight", "sei", "", "grids", "Lorg/json/JSONArray;", "cropSeiData", "Lcom/bytedance/android/livesdkapi/model/CropSeiData;", "getPlayerLayoutDescriptorRevert", "coreWidth", "coreHeight", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        private final PlayerLayoutDescriptor a(int i, int i2, JSONArray jSONArray) {
            double a2 = b.a(jSONArray);
            double d = b.d(jSONArray);
            if (a2 <= 0.0d || d <= 0.0d) {
                return null;
            }
            double d2 = i;
            double d3 = i2;
            return new PlayerLayoutDescriptor(i, i2, (int) (b.b(jSONArray) * d2), (int) (b.e(jSONArray) * d3), (int) (d2 * a2), (int) (d3 * d));
        }

        private final PlayerLayoutDescriptor a(int i, int i2, JSONArray jSONArray, CropSeiData cropSeiData) {
            double a2 = b.a(jSONArray);
            double d = b.d(jSONArray);
            if (a2 <= 0.0d || d <= 0.0d) {
                return null;
            }
            float f = i;
            int i3 = (int) ((cropSeiData.cropW * f) / cropSeiData.strideW);
            float f2 = i2;
            int i4 = (int) ((f2 * cropSeiData.cropY) / cropSeiData.strideH);
            double d2 = (int) ((f * cropSeiData.cropX) / cropSeiData.strideW);
            double d3 = i3;
            double d4 = (int) ((cropSeiData.cropH * f2) / cropSeiData.strideH);
            return new PlayerLayoutDescriptor(i, i2, (int) (d2 + (b.b(jSONArray) * d3)), (int) (i4 + (b.e(jSONArray) * d4)), (int) (d3 * a2), (int) (d4 * d));
        }

        public final PlayerLayoutDescriptor a(int i, int i2, String str) {
            l.d(str, "sei");
            CropSeiData c2 = com.bytedance.android.live.liveinteract.multianchor.utils.g.c(str);
            JSONArray a2 = com.bytedance.android.live.liveinteract.multianchor.utils.g.a(str);
            if (a2 == null) {
                return null;
            }
            if (c2 == null) {
                return ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b(i, i2, a2);
            }
            return ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b(i, i2, a2, c2);
        }

        private final PlayerLayoutDescriptor b(int i, int i2, JSONArray jSONArray) {
            double a2 = b.a(jSONArray);
            double d = b.d(jSONArray);
            if (a2 <= 0.0d || d <= 0.0d) {
                return null;
            }
            return ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a((int) (i / a2), (int) (i2 / d), jSONArray);
        }

        private final PlayerLayoutDescriptor b(int i, int i2, JSONArray jSONArray, CropSeiData cropSeiData) {
            double a2 = b.a(jSONArray);
            double d = b.d(jSONArray);
            if (a2 <= 0.0d || d <= 0.0d) {
                return null;
            }
            return ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a((int) (((i / a2) * cropSeiData.strideW) / cropSeiData.cropW), (int) (((i2 / d) * cropSeiData.strideH) / cropSeiData.cropH), jSONArray, cropSeiData);
        }
    }

    public PlayerLayoutDescriptor(int i, int i2, int i3, int i4, int i5, int i6) {
        this.playerWidth = i;
        this.playerHeight = i2;
        this.coreLeftMargin = i3;
        this.coreTopMargin = i4;
        this.coreWidth = i5;
        this.coreHeight = i6;
    }

    /* renamed from: a, reason: from getter */
    public final int getPlayerWidth() {
        return this.playerWidth;
    }

    /* renamed from: b, reason: from getter */
    public final int getPlayerHeight() {
        return this.playerHeight;
    }

    /* renamed from: c, reason: from getter */
    public final int getCoreLeftMargin() {
        return this.coreLeftMargin;
    }

    /* renamed from: d, reason: from getter */
    public final int getCoreTopMargin() {
        return this.coreTopMargin;
    }
}
