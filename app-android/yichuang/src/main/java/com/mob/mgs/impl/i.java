package com.mob.mgs.impl;

import com.mob.MobSDK;
import com.mob.tools.utils.SharePrefrenceHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class i {
    private static SharePrefrenceHelper a;

    public static synchronized void a(boolean z) {
        synchronized (i.class) {
            e();
            a.putInt("device_switch_local_cache", Integer.valueOf(z ? 1 : 0));
        }
    }

    public static synchronized void b(boolean z) {
        synchronized (i.class) {
            e();
            a.putInt("device_switch_remote_cache", Integer.valueOf(z ? 1 : 0));
        }
    }

    public static synchronized String c() {
        String string;
        synchronized (i.class) {
            e();
            string = a.getString("duid_remote_cache", "");
        }
        return string;
    }

    public static synchronized String d() {
        String string;
        synchronized (i.class) {
            e();
            string = a.getString("guard_id_remote_cache", "");
        }
        return string;
    }

    private static void e() {
        if (a == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(MobSDK.getContext());
            a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("gu", 0);
        }
    }

    public static synchronized Boolean a() {
        Boolean bool;
        synchronized (i.class) {
            e();
            int i = a.getInt("device_switch_local_cache", -1);
            if (i == 1) {
                bool = Boolean.TRUE;
            } else {
                bool = i == 0 ? Boolean.FALSE : null;
            }
        }
        return bool;
    }

    public static synchronized Boolean b() {
        Boolean bool;
        synchronized (i.class) {
            e();
            int i = a.getInt("device_switch_remote_cache", -1);
            if (i == 1) {
                bool = Boolean.TRUE;
            } else {
                bool = i == 0 ? Boolean.FALSE : null;
            }
        }
        return bool;
    }

    public static synchronized void a(String str) {
        synchronized (i.class) {
            e();
            a.putString("duid_remote_cache", str);
        }
    }

    public static synchronized void b(String str) {
        synchronized (i.class) {
            e();
            a.putString("guard_id_remote_cache", str);
        }
    }
}
