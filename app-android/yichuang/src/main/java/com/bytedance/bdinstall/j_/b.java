package com.bytedance.bdinstall.j_;

import android.accounts.Account;
import android.content.Context;
import com.bytedance.bdinstall.ah;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.am;
import com.bytedance.bdinstall.r;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: IInstallService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface b {
    void a();

    void a(Account account);

    void a(Context context, r rVar, long j, am amVar);

    void a(Context context, Map<String, Object> map);

    void a(Context context, Map<String, String> map, boolean z, boolean z2);

    void a(ah ahVar);

    void a(ai aiVar, r rVar);

    void a(r rVar);

    boolean a(JSONObject jSONObject);

    ah b();

    void b(r rVar);

    String c();

    boolean d();

    JSONObject e();

    boolean f();

    r g();
}
