package com.bytedance.android.livesdk.chatroom.event;

/* compiled from: WannaSendMessageEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bh {
    private int a;
    private String b;
    private boolean c;
    private a d;

    public bh() {
        this.a = 0;
    }

    public bh(int i, String str) {
        this.a = 0;
        this.a = i;
        this.b = str;
    }

    public bh(int i, boolean z) {
        this.a = 0;
        this.a = i;
        this.c = z;
    }

    public int getType() {
        return this.a;
    }

    public String a() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }

    public bh a(a aVar) {
        this.d = aVar;
        return this;
    }

    public a c() {
        return this.d;
    }

    /* compiled from: WannaSendMessageEvent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        boolean a;
        String b;
        String c;
        int d;

        public a(String str, boolean z, String str2, int i) {
            this.a = z;
            this.c = str;
            this.b = str2;
            this.d = i;
        }

        public boolean a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public int d() {
            return this.d;
        }
    }
}
