package com.bytedance.android.live.liveinteract.b.method;

import com.bytedance.android.live.browser.jsbridge.base.AbsNotifyPKEventMethod;
import com.bytedance.android.live.browser.jsbridge.base.NotifyPKEventParamModel;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTask;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: NotifyPKEventMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0019\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0094\u0002J\u000e\u0010\u0010\u001a\u00020\n*\u0004\u0018\u00010\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u0013*\u0004\u0018\u00010\u0011H\u0002¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/jsbridge/method/NotifyPKEventMethod;", "Lcom/bytedance/android/live/browser/jsbridge/base/AbsNotifyPKEventMethod;", "Lcom/bytedance/android/live/browser/jsbridge/base/NotifyPKEventParamModel;", "Lcom/bytedance/android/live/browser/jsbridge/base/NotifyPKEventResultModel;", "()V", "calculateTeamTaskRatio", "", "extra", "Lcom/google/gson/JsonObject;", "getExtraShow", "", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "optBoolean", "Lcom/google/gson/JsonElement;", "optLong", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.b.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class NotifyPKEventMethod extends AbsNotifyPKEventMethod<NotifyPKEventParamModel, Object> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4457a = new a(null);

    /* compiled from: NotifyPKEventMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/jsbridge/method/NotifyPKEventMethod$Companion;", "", "()V", "TEAM_TASK_ADDITION_ANIM_EVENT", "", "TEAM_TASK_SEC_KILL_LINE_EVENT", "UNDEFINED_EVENT", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.b.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((NotifyPKEventParamModel) ZeusTransformUtils.preCheckCast(obj, NotifyPKEventParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(NotifyPKEventParamModel notifyPKEventParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        l.d(notifyPKEventParamModel, "params");
        l.d(gVar, "context");
        com.bytedance.android.live.core.b_.a.b("NotifyPKEventMethod", "param: " + notifyPKEventParamModel);
        Integer f2545a = notifyPKEventParamModel.getF2545a();
        if (f2545a != null && f2545a.intValue() == 1) {
            c.h().G = b(notifyPKEventParamModel.getF2546b());
            c.h().a("data_pk_team_task_sec_kill_line_show", Boolean.valueOf(a(notifyPKEventParamModel.getF2546b())));
        } else {
            Integer f2545a2 = notifyPKEventParamModel.getF2545a();
            if (f2545a2 != null && f2545a2.intValue() == 2) {
                c.h().a("data_pk_team_task_addition_anim_show", Boolean.valueOf(a(notifyPKEventParamModel.getF2546b())));
            }
        }
    }

    private final boolean a(JsonElement jsonElement) {
        Object f;
        try {
            o.a aVar = o.a;
            f = o.f(jsonElement != null ? Boolean.valueOf(jsonElement.getAsBoolean()) : null);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(o.b(f) ? null : f, Boolean.class, "com.byted.broadcast.lite");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final long b(JsonElement jsonElement) {
        Object f;
        try {
            o.a aVar = o.a;
            f = o.f(jsonElement != null ? Long.valueOf(jsonElement.getAsLong()) : null);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        Long l = (Long) ZeusTransformUtils.preCheckCast(o.b(f) ? null : f, Long.class, "com.byted.broadcast.lite");
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private final boolean a(JsonObject jsonObject) {
        if (jsonObject == null) {
            return false;
        }
        return a(jsonObject.get("show"));
    }

    private final float b(JsonObject jsonObject) {
        if (jsonObject == null) {
            return 0.0f;
        }
        long b2 = b(jsonObject.get("role"));
        long b3 = b(jsonObject.get("ratio"));
        if (b2 == TeamTask.Role.RoleAttacker.ordinal()) {
            return (((float) b3) * 1.0f) / ((float) (b3 + 100));
        }
        if (b2 == TeamTask.Role.RoleDefender.ordinal()) {
            return 1 - ((((float) b3) * 1.0f) / ((float) (b3 + 100)));
        }
        return 0.0f;
    }
}
