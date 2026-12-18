package com.lynx.tasm;

import android.content.Context;
import android.view.View;
import com.lynx.tasm.behavior.f;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.xml.transform.Transformer;

/* compiled from: LynxViewClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class n implements com.lynx.tasm.behavior.f {
    public void a() {
    }

    @Override // com.lynx.tasm.behavior.f
    public void a(Context context, String str, String str2, float f, float f2, Transformer transformer, glide.a aVar) {
    }

    public void a(LynxPerfMetric lynxPerfMetric) {
    }

    public void a(h hVar) {
    }

    public void a(j jVar) {
    }

    public void a(a aVar) {
    }

    public void a(b bVar) {
    }

    public void a(String str) {
    }

    public void a(String str, String str2, int i) {
    }

    public void a(HashMap<String, Object> hashMap) {
    }

    public void a(Map<String, Object> map) {
    }

    public void a(Map<String, Object> map, Map<String, Long> map2, String str) {
    }

    public void a(Set<String> set) {
    }

    public void b() {
    }

    public void b(LynxPerfMetric lynxPerfMetric) {
    }

    public void b(j jVar) {
    }

    public void b(b bVar) {
    }

    @Deprecated
    public void b(String str) {
    }

    public void b(Map<String, Object> map) {
    }

    @Override // com.lynx.tasm.behavior.f
    @Deprecated
    public String c(String str) {
        return null;
    }

    public void c() {
    }

    public void c(j jVar) {
    }

    public void c(b bVar) {
    }

    public void d() {
    }

    public void d(j jVar) {
    }

    @Deprecated
    public void d(String str) {
    }

    public void e() {
    }

    public void f() {
    }

    public void g() {
    }

    public void h() {
    }

    /* compiled from: LynxViewClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        public View a;
        public String b;
        public String c;

        public b(View view, String str, String str2) {
            this.a = view;
            this.b = str;
            this.c = str2;
        }

        public String toString() {
            return String.format("ViewInfo @%d view %s, name %s, monitor-name %s", Integer.valueOf(hashCode()), this.a.getClass().getSimpleName(), this.b, this.c);
        }
    }

    /* compiled from: LynxViewClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        public final boolean a;
        public final long b;
        public final long c;

        public a(boolean z, long j, long j2) {
            this.a = z;
            this.b = j;
            this.c = j2;
        }

        public String toString() {
            return String.format("FlushInfo is sync:" + this.a + ", begin timing:" + this.b + ", end timing:" + this.c, new Object[0]);
        }
    }
}
