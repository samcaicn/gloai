package com.bytedance.android.live.core.gift;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveGiftConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/core/gift/LiveGiftConfig;", "", "()V", "ugpTaskToken", "", "getUgpTaskToken", "()Ljava/lang/String;", "setUgpTaskToken", "(Ljava/lang/String;)V", "clearUgpTaskToken", "", "getSendGiftExtra", "Companion", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.gift.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveGiftConfig {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3371a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static LiveGiftConfig f3372c;

    /* renamed from: b, reason: collision with root package name */
    private String f3373b;

    @JvmStatic
    public static final synchronized LiveGiftConfig d() {
        LiveGiftConfig a2;
        synchronized (LiveGiftConfig.class) {
            a2 = f3371a.a();
        }
        return a2;
    }

    private LiveGiftConfig() {
    }

    public /* synthetic */ LiveGiftConfig(g gVar) {
        this();
    }

    public final void a(String str) {
        this.f3373b = str;
    }

    public final void a() {
        this.f3373b = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
    }

    public final String b() {
        JSONObject jSONObject = new JSONObject();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.f3373b, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return jSONObject.toString();
        }
        try {
            jSONObject.put("ugp_tasktoken", this.f3373b);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* compiled from: LiveGiftConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0007R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/core/gift/LiveGiftConfig$Companion;", "", "()V", "instance", "Lcom/bytedance/android/live/core/gift/LiveGiftConfig;", "getInstance", "()Lcom/bytedance/android/live/core/gift/LiveGiftConfig;", "setInstance", "(Lcom/bytedance/android/live/core/gift/LiveGiftConfig;)V", "get", "livecore_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.gift.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        private final LiveGiftConfig b() {
            if (LiveGiftConfig.f3372c == null) {
                LiveGiftConfig.f3372c = new LiveGiftConfig(null);
            }
            return LiveGiftConfig.f3372c;
        }

        @JvmStatic
        public final synchronized LiveGiftConfig a() {
            LiveGiftConfig b2;
            b2 = ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b();
            if (b2 == null) {
                l.a();
            }
            return b2;
        }
    }
}
