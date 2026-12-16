package com.bytedance.android.livesdk.setting;

import android.content.res.Resources;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.model.BarrageSettingArea;
import com.bytedance.android.livesdk.model.BarrageSettingFont;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PrivilegeDanmakuSettingConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u000278B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0007J\b\u00105\u001a\u000206H\u0002R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR\u0015\u0010\u001f\u001a\u00060 R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\fR\u0011\u0010+\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\fR\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00069"}, d2 = {"Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;", "", "barrageArea", "Lcom/bytedance/android/livesdk/model/BarrageSettingArea;", "barrageFont", "Lcom/bytedance/android/livesdk/model/BarrageSettingFont;", "barrageAlpha", "", "(Lcom/bytedance/android/livesdk/model/BarrageSettingArea;Lcom/bytedance/android/livesdk/model/BarrageSettingFont;F)V", "advancedBarrageSpaceLandscape", "", "getAdvancedBarrageSpaceLandscape", "()I", "advancedBarrageSpacePortrait", "getAdvancedBarrageSpacePortrait", "<set-?>", "getBarrageAlpha", "()F", "getBarrageArea", "()Lcom/bytedance/android/livesdk/model/BarrageSettingArea;", "setBarrageArea", "(Lcom/bytedance/android/livesdk/model/BarrageSettingArea;)V", "getBarrageFont", "()Lcom/bytedance/android/livesdk/model/BarrageSettingFont;", "setBarrageFont", "(Lcom/bytedance/android/livesdk/model/BarrageSettingFont;)V", "value", "canDisplayLines", "getCanDisplayLines", "setCanDisplayLines", "(I)V", "curBarrageAttrs", "Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig$DanmakuAttributes;", "getCurBarrageAttrs", "()Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig$DanmakuAttributes;", "privilegeBarrageLines", "", "getPrivilegeBarrageLines", "()[I", "setPrivilegeBarrageLines", "([I)V", "supremeBarrageSpaceLandscape", "getSupremeBarrageSpaceLandscape", "supremeBarrageSpacePortrait", "getSupremeBarrageSpacePortrait", "type", "Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig$BarrageType;", "getType", "()Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig$BarrageType;", "setType", "(Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig$BarrageType;)V", "dp2Px", "dp", "ensureBarrageLines", "", "BarrageType", "DanmakuAttributes", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.am.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PrivilegeDanmakuSettingConfig {
    private final b a;
    private BarrageSettingArea b;
    private BarrageSettingFont c;
    private float d;
    private int[] e;
    private int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private a k;

    public PrivilegeDanmakuSettingConfig(BarrageSettingArea barrageSettingArea, BarrageSettingFont barrageSettingFont, float f) {
        b bVar;
        PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig;
        l.d(barrageSettingArea, "barrageArea");
        l.d(barrageSettingFont, "barrageFont");
        this.e = new int[0];
        this.g = a(200.0f);
        this.h = a(140.0f);
        this.i = a(100.0f);
        this.j = a(40.0f);
        int i = d.a[barrageSettingFont.ordinal()];
        if (i == 1) {
            int[] iArr = null;
            privilegeDanmakuSettingConfig = this;
            bVar = new b(privilegeDanmakuSettingConfig, a(32.0f), a(20.0f), a(14.0f), a(20.0f), null, 0, 0, a(130.0f), a(100.0f), 0, iArr, null, iArr, iArr, 0, 0, 0, a(50.0f), 130672, null);
        } else if (i == 2) {
            privilegeDanmakuSettingConfig = this;
            bVar = new b(privilegeDanmakuSettingConfig, privilegeDanmakuSettingConfig.a(28.0f), privilegeDanmakuSettingConfig.a(16.0f), privilegeDanmakuSettingConfig.a(13.0f), privilegeDanmakuSettingConfig.a(16.0f), null, 0, 0, privilegeDanmakuSettingConfig.a(100.0f), privilegeDanmakuSettingConfig.a(75.0f), 0, null, null, null, null, 0, 0, 0, privilegeDanmakuSettingConfig.a(45.0f), 130672, null);
        } else if (i == 3) {
            privilegeDanmakuSettingConfig = this;
            bVar = new b(privilegeDanmakuSettingConfig, a(24.0f), a(12.0f), a(12.0f), a(12.0f), null, 0, 0, a(70.0f), a(50.0f), 0, null, null, null, null, 0, 0, 0, a(40.0f), 130672, null);
        } else {
            int[] iArr2 = null;
            privilegeDanmakuSettingConfig = this;
            bVar = new b(privilegeDanmakuSettingConfig, a(28.0f), a(16.0f), a(13.0f), a(16.0f), null, 0, 0, a(100.0f), a(75.0f), 0, null, iArr2, iArr2, iArr2, 0, 0, 0, a(40.0f), 130672, null);
        }
        privilegeDanmakuSettingConfig.a = bVar;
        privilegeDanmakuSettingConfig.b = barrageSettingArea;
        privilegeDanmakuSettingConfig.c = barrageSettingFont;
        privilegeDanmakuSettingConfig.d = f;
    }

    /* renamed from: a, reason: from getter */
    public final b getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final BarrageSettingFont getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final float getD() {
        return this.d;
    }

    public final void a(int[] iArr) {
        l.d(iArr, "<set-?>");
        this.e = iArr;
    }

    /* renamed from: d, reason: from getter */
    public final int[] getE() {
        return this.e;
    }

    public final void a(int i) {
        this.f = i - 1;
        i();
    }

    /* renamed from: e, reason: from getter */
    public final int getG() {
        return this.g;
    }

    /* renamed from: f, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* renamed from: g, reason: from getter */
    public final int getI() {
        return this.i;
    }

    /* renamed from: h, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* renamed from: getType, reason: from getter */
    public final a getK() {
        return this.k;
    }

    public final int a(float f) {
        Resources system = Resources.getSystem();
        l.b(system, "Resources.getSystem()");
        return (int) ((f * system.getDisplayMetrics().density) - 0.5f);
    }

    private final void i() {
        int[] iArr;
        if (this.b == BarrageSettingArea.FULL) {
            int i = this.f;
            iArr = new int[]{(i / 2) - 1, i / 2};
        } else {
            int i2 = this.f;
            iArr = new int[]{i2 - 1, i2};
        }
        this.e = iArr;
    }

    /* compiled from: PrivilegeDanmakuSettingConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig$BarrageType;", "", "i", "", "(Ljava/lang/String;II)V", "NORMAL", "ADVANCED", "Companion", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.am.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        NORMAL(0),
        ADVANCED(1);

        public static final C0041a c = new C0041a(null);

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
        }

        /* compiled from: PrivilegeDanmakuSettingConfig.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig$BarrageType$Companion;", "", "()V", "of", "Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig$BarrageType;", "type", "", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.am.c$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0041a {
            private C0041a() {
            }

            public /* synthetic */ C0041a(g gVar) {
                this();
            }
        }
    }

    /* compiled from: PrivilegeDanmakuSettingConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b%\b\u0086\u0004\u0018\u00002\u00020\u0001B±\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003¢\u0006\u0002\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010+R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001c¨\u0006-"}, d2 = {"Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig$DanmakuAttributes;", "", "barrageLineHeight", "", "mainBarrageFontSize", "attachedBarrageFontSize", "normalBarrgeFontSize", "supremeTextColor", "", "supremeStrokeColor", "supremeStrokeColorLandscape", "firstLineStart", "thirdLineStart", "supremeBackgroundColor", "supremeBgStrokeColor", "advancedTextColor", "advancedStrokeColor", "advancedStrokeColorLandscape", "baseTextColor", "baseStrokeTextColor", "baseStrokeColorLandscape", "gap", "(Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;IIII[IIIIII[I[I[I[IIIII)V", "getAdvancedStrokeColor", "()[I", "getAdvancedStrokeColorLandscape", "getAdvancedTextColor", "getAttachedBarrageFontSize", "()I", "getBarrageLineHeight", "getBaseStrokeColorLandscape", "getBaseStrokeTextColor", "getBaseTextColor", "getFirstLineStart", "getGap", "getMainBarrageFontSize", "getNormalBarrgeFontSize", "getSupremeBackgroundColor", "getSupremeBgStrokeColor", "getSupremeStrokeColor", "getSupremeStrokeColorLandscape", "getSupremeTextColor", "setSupremeTextColor", "([I)V", "getThirdLineStart", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.am.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class b {
        final /* synthetic */ PrivilegeDanmakuSettingConfig a;
        private final int b;
        private final int c;
        private final int d;
        private final int e;
        private int[] f;
        private final int g;
        private final int h;
        private final int i;
        private final int j;
        private final int k;
        private final int[] l;
        private final int[] m;
        private final int[] n;
        private final int[] o;
        private final int p;
        private final int q;
        private final int r;
        private final int s;

        public b(PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig, int i, int i2, int i3, int i4, int[] iArr, int i5, int i6, int i7, int i8, int i9, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int i10, int i11, int i12, int i13) {
            l.d(iArr, "supremeTextColor");
            l.d(iArr2, "supremeBgStrokeColor");
            l.d(iArr3, "advancedTextColor");
            l.d(iArr4, "advancedStrokeColor");
            l.d(iArr5, "advancedStrokeColorLandscape");
            this.a = privilegeDanmakuSettingConfig;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = iArr;
            this.g = i5;
            this.h = i6;
            this.i = i7;
            this.j = i8;
            this.k = i9;
            this.l = iArr2;
            this.m = iArr3;
            this.n = iArr4;
            this.o = iArr5;
            this.p = i10;
            this.q = i11;
            this.r = i12;
            this.s = i13;
        }

        /* renamed from: a, reason: from getter */
        public final int getC() {
            return this.c;
        }

        /* renamed from: b, reason: from getter */
        public final int getD() {
            return this.d;
        }

        /* renamed from: c, reason: from getter */
        public final int getE() {
            return this.e;
        }

        public /* synthetic */ b(PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig, int i, int i2, int i3, int i4, int[] iArr, int i5, int i6, int i7, int i8, int i9, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int i10, int i11, int i12, int i13, int i14, g gVar) {
            this(privilegeDanmakuSettingConfig, i, i2, i3, i4, (i14 & 16) != 0 ? new int[]{-5972, -4154, -5972} : iArr, (i14 & 32) != 0 ? -2139998464 : i5, (i14 & 64) != 0 ? -9292032 : i6, (i14 & 128) != 0 ? privilegeDanmakuSettingConfig.a(70.0f) : i7, (i14 & 256) != 0 ? privilegeDanmakuSettingConfig.a(50.0f) : i8, (i14 & 512) != 0 ? 1291113378 : i9, (i14 & 1024) != 0 ? new int[]{-10618, -6475, -10618} : iArr2, (i14 & 2048) != 0 ? new int[]{-5454, -3278337} : iArr3, (i14 & 4096) != 0 ? new int[]{-2146492617, -2139274240} : iArr4, (i14 & 8192) != 0 ? new int[]{-15786185, -8567808} : iArr5, (i14 & 16384) != 0 ? -3540737 : i10, (32768 & i14) != 0 ? 1459617792 : i11, (65536 & i14) != 0 ? -1073741824 : i12, (i14 & 131072) != 0 ? 0 : i13);
        }

        /* renamed from: d, reason: from getter */
        public final int[] getF() {
            return this.f;
        }

        /* renamed from: e, reason: from getter */
        public final int getG() {
            return this.g;
        }

        /* renamed from: f, reason: from getter */
        public final int getH() {
            return this.h;
        }

        /* renamed from: g, reason: from getter */
        public final int getI() {
            return this.i;
        }

        /* renamed from: h, reason: from getter */
        public final int getJ() {
            return this.j;
        }

        /* renamed from: i, reason: from getter */
        public final int[] getM() {
            return this.m;
        }

        /* renamed from: j, reason: from getter */
        public final int[] getN() {
            return this.n;
        }

        /* renamed from: k, reason: from getter */
        public final int[] getO() {
            return this.o;
        }

        /* renamed from: l, reason: from getter */
        public final int getP() {
            return this.p;
        }

        /* renamed from: m, reason: from getter */
        public final int getQ() {
            return this.q;
        }

        /* renamed from: n, reason: from getter */
        public final int getR() {
            return this.r;
        }

        /* renamed from: o, reason: from getter */
        public final int getS() {
            return this.s;
        }
    }
}
