package com.bytedance.android.livesdk.gift.effect.entry.e;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdk.utils.e;

/* compiled from: BaseUserMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private String a;
    private String b;
    private int c;
    private String d;
    private ImageModel e;
    private ImageModel f;
    private String g;
    private int h;
    private String i;
    private int j;
    private int k;
    private ex.a l;
    private e.b m;
    private long n;
    private String o;
    private ImageModel p;
    private int q;

    public boolean o() {
        return false;
    }

    public a a(long j) {
        this.n = j;
        return this;
    }

    public a a(String str) {
        this.o = str;
        return this;
    }

    public a a(ImageModel imageModel) {
        this.p = imageModel;
        return this;
    }

    public a a(int i) {
        this.q = i;
        return this;
    }

    public a(String str, String str2, String str3) {
        this(str, str2, str3, "");
    }

    public a(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.d = str3;
        this.g = str4;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public a b(String str) {
        this.b = str;
        return this;
    }

    public a b(int i) {
        this.c = i;
        return this;
    }

    public String c() {
        return this.d;
    }

    public ImageModel d() {
        return this.e;
    }

    public a b(ImageModel imageModel) {
        this.e = imageModel;
        return this;
    }

    public ImageModel e() {
        return this.f;
    }

    public a c(ImageModel imageModel) {
        this.f = imageModel;
        return this;
    }

    public e.b f() {
        return this.m;
    }

    public void a(e.b bVar) {
        this.m = bVar;
    }

    public String g() {
        return this.g;
    }

    public a c(int i) {
        this.h = i;
        return this;
    }

    public String h() {
        return this.i;
    }

    public a c(String str) {
        this.i = str;
        return this;
    }

    public int i() {
        return this.j;
    }

    public a d(int i) {
        this.j = i;
        return this;
    }

    public int j() {
        return this.k;
    }

    public a e(int i) {
        this.k = i;
        return this;
    }

    public ex.a k() {
        return this.l;
    }

    public a a(ex.a aVar) {
        this.l = aVar;
        return this;
    }

    public boolean l() {
        ex.a k = k();
        return k != null && k.getType() == 3;
    }

    public boolean m() {
        ex.a k = k();
        return k != null && (k.getType() == 3 || k.getType() == 4 || k.getType() == 5 || k.getType() == 6 || k.getType() == 7 || k.getType() == 8);
    }

    public boolean n() {
        ex.a k = k();
        return k != null && (k.getType() == 5 || k.getType() == 7) && this.m != null;
    }
}
