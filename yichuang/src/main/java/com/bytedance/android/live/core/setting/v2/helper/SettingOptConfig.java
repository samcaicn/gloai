package com.bytedance.android.live.core.setting.v2.helper;

import com.bytedance.android.live.setting.LiveSettingManager;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: SettingOptConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/helper/SettingOptConfig;", "", "()V", "isAnnieOPt", "", "isOptV2", "isPreloadOpt", "isTransientMode", "isTypeOpt", "NewOptConfig", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.v2.helper.SettingOptConfig, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingOptConfig {

    /* renamed from: a, reason: collision with root package name */
    public static final SettingOptConfig f3531a = new SettingOptConfig();

    private SettingOptConfig() {
    }

    public final boolean a() {
        return LiveSettingManager.f4305a.b().getF3534c();
    }

    public final boolean b() {
        return LiveSettingManager.f4305a.b().getF3532a();
    }

    public final boolean c() {
        return LiveSettingManager.f4305a.b().getD();
    }

    /* compiled from: SettingOptConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\t\"\u0004\b\f\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/helper/SettingOptConfig$NewOptConfig;", "", "isTypeOpt", "", "isPreloadOpt", "isCommonOpt", "isTransientMode", "isAnnieOpt", "(ZZZZZ)V", "()Z", "setAnnieOpt", "(Z)V", "setCommonOpt", "setPreloadOpt", "setTransientMode", "setTypeOpt", "live-setting_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.setting.a.b.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f3532a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f3533b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3534c;
        private boolean d;
        private boolean e;

        public a() {
            this(false, false, false, false, false, 31, null);
        }

        public a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            this.f3532a = z;
            this.f3533b = z2;
            this.f3534c = z3;
            this.d = z4;
            this.e = z5;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getF3532a() {
            return this.f3532a;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getF3534c() {
            return this.f3534c;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getD() {
            return this.d;
        }

        public /* synthetic */ a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, g gVar) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5);
        }
    }
}
