package com.bytedance.ies.web.jsbridge2;

import android.text.TextUtils;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Js2JavaCall.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class x {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final Boolean i;
    public final List<TimeLineEvent> j;

    public static a a() {
        return new a();
    }

    public static x a(String str, int i) {
        return new x(str, i);
    }

    private x(String str, int i) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.j = copyOnWriteArrayList;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = str;
        this.g = null;
        this.a = i;
        this.h = null;
        this.i = false;
        TimeLineEvent.a.a().a("callbackId", str).a("code", Integer.valueOf(i)).a(TimeLineEvent.b.ar, (List<TimeLineEvent>) copyOnWriteArrayList);
    }

    private x(a aVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.j = copyOnWriteArrayList;
        String str = aVar.a;
        this.b = str;
        String str2 = aVar.b;
        this.c = str2;
        String str3 = aVar.c;
        this.d = str3;
        String str4 = aVar.d;
        this.e = str4;
        String str5 = aVar.e;
        this.f = str5;
        String str6 = aVar.f;
        this.g = str6;
        this.a = 1;
        String str7 = aVar.g;
        this.h = str7;
        this.i = aVar.h;
        TimeLineEvent.a.a().a("version", str).a("type", str2).a("methodName", str3).a(Api.COL_PARAM, str4).a("namespace", str6).a("callbackId", str5).a("namespace", str6).a("iFrameUrl", str7).a(TimeLineEvent.b.ar, (List<TimeLineEvent>) copyOnWriteArrayList);
    }

    public static boolean a(x xVar) {
        return xVar == null || xVar.a != 1 || TextUtils.isEmpty(xVar.d) || TextUtils.isEmpty(xVar.e);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("methodName: ");
        sb.append(this.d);
        sb.append(", params: ");
        sb.append(this.e);
        sb.append(", callbackId: ");
        sb.append(this.f);
        sb.append(", type: ");
        sb.append(this.c);
        sb.append(", iFrameUrl: ");
        sb.append(TextUtils.isEmpty(this.h) ? TimeLineEvent.b.h : this.h);
        sb.append(", version: ");
        sb.append(this.b);
        sb.append(", ");
        return sb.toString();
    }

    /* compiled from: Js2JavaCall.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private Boolean h;

        private a() {
            this.h = false;
        }

        public a a(Boolean bool) {
            this.h = bool;
            return this;
        }

        public a a(String str) {
            this.a = str;
            return this;
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a c(String str) {
            this.c = str;
            return this;
        }

        public a d(String str) {
            this.d = str;
            return this;
        }

        public a e(String str) {
            this.e = str;
            return this;
        }

        public a f(String str) {
            this.f = str;
            return this;
        }

        public a g(String str) {
            this.g = str;
            return this;
        }

        public x a() {
            return new x(this);
        }
    }
}
