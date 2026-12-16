package com.bytedance.android.live.liveinteract.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SettingRuleLogUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/utils/SettingRuleLogUtil;", "", "()V", "getReportParams", "", "", "mode", "", "requestPage", "getRoomFunctionType", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingRuleLogUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final SettingRuleLogUtil f4467a = new SettingRuleLogUtil();

    private SettingRuleLogUtil() {
    }

    public final Map<String, String> a(int i, String str) {
        l.d(str, "requestPage");
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("function_type", a(i));
        map.put("request_page", str);
        return map;
    }

    public final String a(int i) {
        return i == 0 ? "" : com.bytedance.android.live.liveinteract.api.l.b(i, 2) ? "audience" : (com.bytedance.android.live.liveinteract.api.l.b(i, 8) || com.bytedance.android.live.liveinteract.api.l.b(i, 32)) ? "radio" : "";
    }
}
