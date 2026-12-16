package com.bytedance.android.livesdk.guide;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BroadcastLongPressTipUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004J\u0016\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/guide/BroadcastLongPressTipUtil;", "", "()V", "getBoolean", "", Api.KEY_ENCRYPT_RESP_KEY, "", Constants.DEFAULT_GROUP, "getInt", "", "setBoolean", "", "value", "setInt", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.s.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastLongPressTipUtil {
    public static final BroadcastLongPressTipUtil a = new BroadcastLongPressTipUtil();

    private BroadcastLongPressTipUtil() {
    }

    public final int a(String str, int i) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        IService a2 = e.a(b.class);
        if (a2 == null) {
            l.a();
        }
        sb.append(((b) ZeusTransformUtils.preCheckCast(a2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b());
        Object value = new c(sb.toString(), Integer.valueOf(i)).getValue();
        l.b(value, "pluginProperty.value");
        return ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public final boolean a(String str, boolean z) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        IService a2 = e.a(b.class);
        if (a2 == null) {
            l.a();
        }
        sb.append(((b) ZeusTransformUtils.preCheckCast(a2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b());
        Object value = new c(sb.toString(), Boolean.valueOf(z)).getValue();
        l.b(value, "pluginProperty.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public final void b(String str, int i) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        IService a2 = e.a(b.class);
        if (a2 == null) {
            l.a();
        }
        sb.append(((b) ZeusTransformUtils.preCheckCast(a2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b());
        new c(sb.toString(), Integer.valueOf(i)).setValue(Integer.valueOf(i));
    }

    public final void b(String str, boolean z) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        IService a2 = e.a(b.class);
        if (a2 == null) {
            l.a();
        }
        sb.append(((b) ZeusTransformUtils.preCheckCast(a2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b());
        new c(sb.toString(), Boolean.valueOf(z)).setValue(Boolean.valueOf(z));
    }
}
