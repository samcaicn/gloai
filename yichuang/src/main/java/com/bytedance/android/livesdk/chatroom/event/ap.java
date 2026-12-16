package com.bytedance.android.livesdk.chatroom.event;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ReportAnchorEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ap {
    private static final Set<String> a;
    private final String b;
    private final long c;
    private final String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private boolean i;

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        hashSet.add("pk");
        hashSet.add(UserProfileEvent.SOURCE_ANCHOR_AVATAR);
        hashSet.add("audience_linkmic");
        hashSet.add("anchor_linkmic");
        hashSet.add("audience_audio");
    }

    public ap(String str, long j, String str2) {
        this.b = str;
        this.c = j;
        this.d = str2;
    }

    public ap(String str, long j, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.b = str;
        this.c = j;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = z;
    }

    public String a() {
        return this.b;
    }

    public long b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.g;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        return this.e;
    }

    public String g() {
        return this.h;
    }

    public boolean h() {
        return this.i;
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && a.contains(str);
    }
}
