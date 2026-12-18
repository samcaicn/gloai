package com.bytedance.bdinstall;

import android.accounts.Account;
import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: IBDInstallApi.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface w {
    ah a(long j) throws InterruptedException;

    ah a(g gVar);

    String a(Context context, String str, boolean z, Level level);

    String a(Context context, StringBuilder sb, String str, boolean z, Level level);

    String a(Context context, StringBuilder sb, boolean z, Level level);

    void a(Account account);

    void a(Context context);

    void a(Context context, r rVar, long j, am amVar);

    void a(Context context, String str);

    void a(Context context, String str, String str2);

    void a(Context context, Map<String, String> map, boolean z, Level level);

    void a(Context context, JSONObject jSONObject);

    void a(IOaidObserver iOaidObserver);

    void a(ab abVar);

    void a(ac acVar);

    void a(ah ahVar);

    void a(ai aiVar, r rVar);

    void a(com.bytedance.bdinstall.e_.a aVar);

    void a(com.bytedance.bdinstall.e_.c cVar);

    void a(r rVar);

    void a(s sVar, String str);

    void a(u uVar);

    void a(y yVar);

    void a(String str, Level level);

    void a(String str, String str2, Level level);

    void a(Map<String, String> map);

    void a(boolean z, IOaidObserver iOaidObserver);

    void a(boolean z, ac acVar);

    void a(boolean z, u uVar);

    boolean a(JSONObject jSONObject);

    void b(Context context, r rVar, long j, am amVar);

    void b(Context context, String str);

    void b(Context context, JSONObject jSONObject);

    void b(g gVar);

    void b(r rVar);

    void b(y yVar);

    void c(r rVar);

    Map<String, String> d();

    void e();

    r f();

    JSONObject g();

    ah h();

    String i();

    ah j();

    boolean k();

    com.bytedance.bdinstall.j_.d l();

    boolean m();

    boolean n();

    boolean o();

    com.bytedance.bdinstall.e_.c p();

    com.bytedance.bdinstall.e_.a q();

    ai r();

    g s();
}
