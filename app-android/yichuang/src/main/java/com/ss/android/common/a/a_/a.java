package com.ss.android.common.a.a_;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

/* compiled from: MultiPart.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    Set<Object> a = new HashSet();

    public void a(String str, String str2) {
        this.a.add(new c(str, str2));
    }

    public void a(String str, byte[] bArr, String str2) {
        this.a.add(new C0005a(str, bArr, str2));
    }

    public void a(String str, File file) {
        this.a.add(new b(str, file));
    }

    /* compiled from: MultiPart.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class c {
        String a;
        String b;

        public c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    /* compiled from: MultiPart.java */
    /* renamed from: com.ss.android.common.a.a_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class C0005a {
        String a;
        byte[] b;
        String c;

        public C0005a(String str, byte[] bArr, String str2) {
            this.a = str;
            this.b = bArr;
            this.c = str2;
        }
    }

    /* compiled from: MultiPart.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class b {
        String a;
        File b;

        public b(String str, File file) {
            this.a = str;
            this.b = file;
        }
    }
}
