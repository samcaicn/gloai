package com.bytedance.android.livesdk.feed.log;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.EnterConfig;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LiveLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private static b a = new b();

    public static b a() {
        return a;
    }

    public void a(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(str) && !str.startsWith("livesdk_") && !"live_enter".equals(str)) {
            str = "livesdk_" + str;
        }
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        IEnterConfigManager enterConfigManager = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager();
        if (enterConfigManager != null && enterConfigManager.a() != null && enterConfigManager.a().getC()) {
            map2.put("task_source", ((EnterConfig) ZeusTransformUtils.preCheckCast(enterConfigManager.a(), EnterConfig.class, "com.byted.broadcast.lite")).getD().getLogName());
            map2.put("pop_type", "task_area");
        }
        map2.put("sdk_version", String.valueOf(2114));
        map2.put("_param_live_platform", "live");
        LiveFeedContext.hostService().log().logV3(str, map2);
    }

    public void a(Map<String, String> map, Context context) {
        Intent intent;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class) || (intent = ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).getIntent()) == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("gd_label");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = a(intent);
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        map2.put("gd_label", stringExtra);
    }

    public void a(Context context, Bundle bundle) {
        Intent intent;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class) || bundle == null || (intent = ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).getIntent()) == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("gd_label");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = a(intent);
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        bundle.putString("gd_label", stringExtra);
    }

    private String a(Intent intent) {
        Bundle extras;
        Bundle bundle;
        Bundle bundle2;
        return (intent == null || (extras = intent.getExtras()) == null || (bundle = extras.getBundle("live_play_params")) == null || (bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA")) == null) ? "" : bundle2.getString("gd_label", "");
    }
}
