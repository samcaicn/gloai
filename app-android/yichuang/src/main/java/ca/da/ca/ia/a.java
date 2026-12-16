package ca.da.ca.ia;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: AccountCacheHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends c {

    /* renamed from: c, reason: collision with root package name */
    public final AccountManager f355c;
    public Account d;
    public final ConcurrentHashMap<String, String> e;

    /* compiled from: AccountCacheHelper.java */
    /* renamed from: ca.da.ca.ia.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class RunnableC0011a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Account f356a;

        public RunnableC0011a(Account account) {
            this.f356a = account;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (a.this.e != null && a.this.e.size() > 0 && a.this.f355c != null) {
                    Iterator<Map.Entry<String, String>> it = a.this.e.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        if (entry != null) {
                            a.this.f355c.setUserData(this.f356a, (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                        }
                    }
                    a.this.e.clear();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.e = new ConcurrentHashMap<>();
        this.f355c = AccountManager.get(context2);
    }

    @Override // ca.da.ca.ia.c
    public void a(String str, String str2) {
        Account account = this.d;
        if (account == null) {
            this.e.put(str, str2);
            return;
        }
        if (str == null || str2 == null) {
            return;
        }
        try {
            this.f355c.setUserData(account, str, str2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // ca.da.ca.ia.c
    public String b(String str) {
        Account account = this.d;
        if (account == null) {
            return (String) ZeusTransformUtils.preCheckCast(this.e.get(str), String.class, "com.byted.broadcast.lite");
        }
        try {
            return this.f355c.getUserData(account, str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void a(Account account) {
        if (account != null) {
            this.d = account;
            ConcurrentHashMap<String, String> concurrentHashMap = this.e;
            if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
                return;
            }
            this.f362b.post(new RunnableC0011a(account));
        }
    }

    @Override // ca.da.ca.ia.c
    public void a(String str) {
        AccountManager accountManager;
        ConcurrentHashMap<String, String> concurrentHashMap = this.e;
        if (concurrentHashMap != null && concurrentHashMap.containsKey(str)) {
            this.e.remove(str);
        }
        try {
            Account account = this.d;
            if (account != null && (accountManager = this.f355c) != null) {
                accountManager.setUserData(account, str, null);
            }
        } catch (Exception unused) {
        }
        c cVar = this.f361a;
        if (cVar != null) {
            cVar.a(str);
        }
    }
}
