package com.bytedance.android.livesdk.broadcast.presettings;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: PreSettingsContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/presettings/PreSettingsContext;", "Lcom/bytedance/live/datacontext/DataContext;", "()V", "preSettingModel", "Lcom/bytedance/live/datacontext/IConstantNullable;", "Lcom/bytedance/android/livesdk/broadcast/presettings/PreSettingModel;", "getPreSettingModel", "()Lcom/bytedance/live/datacontext/IConstantNullable;", "preSettingModel$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.e.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PreSettingsContext extends g {
    static final /* synthetic */ h[] a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(PreSettingsContext.class), "preSettingModel", "getPreSettingModel()Lcom/bytedance/live/datacontext/IConstantNullable;")), h.class, "com.byted.broadcast.lite")};
    public static final a b = new a(null);
    private final z c = com.bytedance.live.datacontext.a.a(this, (Function1) null, 1, (Object) null);

    public final r<PreSettingModel> a() {
        return (r) ZeusTransformUtils.preCheckCast(this.c.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"), a[0]), r.class, "com.byted.broadcast.lite");
    }

    /* compiled from: PreSettingsContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/presettings/PreSettingsContext$Companion;", "", "()V", "TAG", "", "getShared", "Lcom/bytedance/android/livesdk/broadcast/presettings/PreSettingsContext;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.e.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final PreSettingsContext a() {
            g a = j.a(PreSettingsContext.class);
            if (!ZeusTransformUtils.instanceOf(a, PreSettingsContext.class)) {
                a = null;
            }
            PreSettingsContext preSettingsContext = (PreSettingsContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((PreSettingsContext) ZeusTransformUtils.preCheckCast(a, PreSettingsContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), PreSettingsContext.class, "com.byted.broadcast.lite");
            if (preSettingsContext != null) {
                return preSettingsContext;
            }
            g a2 = j.a("PreSettingsContext");
            return (PreSettingsContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((PreSettingsContext) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, PreSettingsContext.class) ? a2 : null, PreSettingsContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), PreSettingsContext.class, "com.byted.broadcast.lite");
        }
    }
}
