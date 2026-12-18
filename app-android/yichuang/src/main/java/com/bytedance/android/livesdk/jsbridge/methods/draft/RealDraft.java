package com.bytedance.android.livesdk.jsbridge.methods.draft;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.jsbridge.methods.LiveCommerceSaveDraftMethod;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RealDraft.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0002\u0010\u001bJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u000fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010=\u001a\u00020\u0018HÆ\u0003J\t\u0010>\u001a\u00020\u001aHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\nHÆ\u0003J\t\u0010E\u001a\u00020\nHÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003JÃ\u0001\u0010G\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001J\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\t\u0010L\u001a\u00020\u000fHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0010\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u0012\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0014\u0010\u0011\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0014\u0010\u000b\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010\r\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010!¨\u0006N"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/RealDraft;", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/Draft;", "videoPath", "", "videoId", IHostAction.BUNDLE_TITLE, "type", "roomId", "roomTime", "startTime", "", "endTime", "shootWay", "fragmentId", "anchorBusinessType", "", "anchorContent", "anchorTitle", "anchorSource", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "anchor", "Lcom/bytedance/android/live/base/model/user/User;", "shoppingExtras", "Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$ShoppingExtras;", "trackExtras", "Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$TrackExtras;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/base/model/user/User;Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$ShoppingExtras;Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$TrackExtras;)V", "getAnchor", "()Lcom/bytedance/android/live/base/model/user/User;", "getAnchorBusinessType", "()I", "getAnchorContent", "()Ljava/lang/String;", "getAnchorSource", "getAnchorTitle", "getEndTime", "()J", "getFragmentId", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoomId", "getRoomTime", "getShootWay", "getShoppingExtras", "()Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$ShoppingExtras;", "getStartTime", "getTitle", "getTrackExtras", "()Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$TrackExtras;", "getType", "getVideoId", "getVideoPath", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.h, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class RealDraft implements Draft {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final long g;
    private final long h;
    private final String i;
    private final String j;
    private final int k;
    private final String l;
    private final String m;
    private final int n;
    private final Room o;
    private final User p;
    private final LiveCommerceSaveDraftMethod.ShoppingExtras q;
    private final LiveCommerceSaveDraftMethod.TrackExtras r;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, RealDraft.class)) {
            return false;
        }
        RealDraft realDraft = (RealDraft) ZeusTransformUtils.preCheckCast(other, RealDraft.class, "com.byted.broadcast.lite");
        return l.a(getA(), realDraft.getA()) && l.a(getB(), realDraft.getB()) && l.a(getC(), realDraft.getC()) && l.a(getD(), realDraft.getD()) && l.a(getE(), realDraft.getE()) && l.a(getF(), realDraft.getF()) && getG() == realDraft.getG() && getH() == realDraft.getH() && l.a(getI(), realDraft.getI()) && l.a(getJ(), realDraft.getJ()) && getK() == realDraft.getK() && l.a(getL(), realDraft.getL()) && l.a(getM(), realDraft.getM()) && getN() == realDraft.getN() && l.a(getO(), realDraft.getO()) && l.a(getP(), realDraft.getP()) && l.a(getQ(), realDraft.getQ()) && l.a(getR(), realDraft.getR());
    }

    public int hashCode() {
        String a = getA();
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        String b = getB();
        int hashCode2 = (hashCode + (b != null ? b.hashCode() : 0)) * 31;
        String c = getC();
        int hashCode3 = (hashCode2 + (c != null ? c.hashCode() : 0)) * 31;
        String d = getD();
        int hashCode4 = (hashCode3 + (d != null ? d.hashCode() : 0)) * 31;
        String e = getE();
        int hashCode5 = (hashCode4 + (e != null ? e.hashCode() : 0)) * 31;
        String f = getF();
        int hashCode6 = (((((hashCode5 + (f != null ? glide.hashCode() : 0)) * 31) + hashCode.hashCode(getG())) * 31) + hashCode.hashCode(getH())) * 31;
        String i = getI();
        int hashCode7 = (hashCode6 + (i != null ? i.hashCode() : 0)) * 31;
        String j = getJ();
        int hashCode8 = (((hashCode7 + (j != null ? j.hashCode() : 0)) * 31) + getK()) * 31;
        String l = getL();
        int hashCode9 = (hashCode8 + (l != null ? l.hashCode() : 0)) * 31;
        String m = getM();
        int hashCode10 = (((hashCode9 + (m != null ? m.hashCode() : 0)) * 31) + getN()) * 31;
        Room o = getO();
        int hashCode11 = (hashCode10 + (o != null ? o.hashCode() : 0)) * 31;
        User p = getP();
        int hashCode12 = (hashCode11 + (p != null ? p.hashCode() : 0)) * 31;
        LiveCommerceSaveDraftMethod.ShoppingExtras q = getQ();
        int hashCode13 = (hashCode12 + (q != null ? q.hashCode() : 0)) * 31;
        LiveCommerceSaveDraftMethod.TrackExtras r = getR();
        return hashCode13 + (r != null ? r.hashCode() : 0);
    }

    public String toString() {
        return "RealDraft(videoPath=" + getA() + ", videoId=" + getB() + ", title=" + getC() + ", type=" + getD() + ", roomId=" + getE() + ", roomTime=" + getF() + ", startTime=" + getG() + ", endTime=" + getH() + ", shootWay=" + getI() + ", fragmentId=" + getJ() + ", anchorBusinessType=" + getK() + ", anchorContent=" + getL() + ", anchorTitle=" + getM() + ", anchorSource=" + getN() + ", room=" + getO() + ", anchor=" + getP() + ", shoppingExtras=" + getQ() + ", trackExtras=" + getR() + ")";
    }

    public RealDraft(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, String str7, String str8, int i, String str9, String str10, int i2, Room room, User user, LiveCommerceSaveDraftMethod.ShoppingExtras shoppingExtras, LiveCommerceSaveDraftMethod.TrackExtras trackExtras) {
        l.d(str2, "videoId");
        l.d(str3, IHostAction.BUNDLE_TITLE);
        l.d(str4, "type");
        l.d(str5, "roomId");
        l.d(str6, "roomTime");
        l.d(str7, "shootWay");
        l.d(str8, "fragmentId");
        l.d(str9, "anchorContent");
        l.d(str10, "anchorTitle");
        l.d(shoppingExtras, "shoppingExtras");
        l.d(trackExtras, "trackExtras");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = j;
        this.h = j2;
        this.i = str7;
        this.j = str8;
        this.k = i;
        this.l = str9;
        this.m = str10;
        this.n = i2;
        this.o = room;
        this.p = user;
        this.q = shoppingExtras;
        this.r = trackExtras;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: a, reason: from getter */
    public String getA() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: b, reason: from getter */
    public String getB() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: c, reason: from getter */
    public String getC() {
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: getType, reason: from getter */
    public String getD() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: d, reason: from getter */
    public String getE() {
        return this.e;
    }

    /* renamed from: k, reason: from getter */
    public String getF() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: e, reason: from getter */
    public long getG() {
        return this.g;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: f, reason: from getter */
    public long getH() {
        return this.h;
    }

    /* renamed from: l, reason: from getter */
    public String getI() {
        return this.i;
    }

    /* renamed from: m, reason: from getter */
    public String getJ() {
        return this.j;
    }

    /* renamed from: n, reason: from getter */
    public int getK() {
        return this.k;
    }

    /* renamed from: o, reason: from getter */
    public String getL() {
        return this.l;
    }

    /* renamed from: p, reason: from getter */
    public String getM() {
        return this.m;
    }

    /* renamed from: q, reason: from getter */
    public int getN() {
        return this.n;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: g, reason: from getter */
    public Room getO() {
        return this.o;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: h, reason: from getter */
    public User getP() {
        return this.p;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: i, reason: from getter */
    public LiveCommerceSaveDraftMethod.ShoppingExtras getQ() {
        return this.q;
    }

    @Override // com.bytedance.android.livesdk.jsbridge.methods.draft.Draft
    /* renamed from: j, reason: from getter */
    public LiveCommerceSaveDraftMethod.TrackExtras getR() {
        return this.r;
    }
}
