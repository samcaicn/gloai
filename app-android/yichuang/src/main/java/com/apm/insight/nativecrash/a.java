package com.apm.insight.nativecrash;

import android.text.TextUtils;
import com.apm.insight.l.o;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, String> f790a;

    public a(File file) {
        String a2;
        File c2 = o.c(file);
        if (!c2.exists() || c2.length() == 0 || (a2 = NativeImpl.a(c2.getAbsolutePath())) == null) {
            return;
        }
        String[] split = a2.split("\n");
        this.f790a = new HashMap();
        for (String str : split) {
            String[] split2 = str.split("=");
            if (split2.length == 2) {
                this.f790a.put(split2[0], split2[1]);
            }
        }
    }

    public boolean a() {
        Map<String, String> map = this.f790a;
        return (map == null || map.isEmpty() || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f790a.get("process_name"), CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f790a.get("crash_thread_name"), CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f790a.get("pid"), CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f790a.get("tid"), CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f790a.get("start_time"), CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f790a.get("crash_time"), CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f790a.get("signal_line"), CharSequence.class, "com.byted.broadcast.lite"))) ? false : true;
    }

    public String b() {
        return (String) ZeusTransformUtils.preCheckCast(this.f790a.get("signal_line"), String.class, "com.byted.broadcast.lite");
    }

    public Map<String, String> c() {
        return this.f790a;
    }
}
