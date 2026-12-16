package e.b.a.l;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.annotation.SuppressLint;
import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: AccountCacheHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a extends c {

    /* renamed from: c, reason: collision with root package name */
    public final AccountManager f323c;

    /* renamed from: d, reason: collision with root package name */
    public Account f324d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap<String, String> f325e = new ConcurrentHashMap<>();

    /* compiled from: AccountCacheHelper.java */
    /* renamed from: e.b.a.l.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class RunnableC0008a implements Runnable {
        public final /* synthetic */ Account a;

        public RunnableC0008a(Account account) {
            this.a = account;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ConcurrentHashMap<String, String> concurrentHashMap = a.this.f325e;
                if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
                    return;
                }
                a aVar = a.this;
                if (aVar.f323c == null) {
                    return;
                }
                for (Map.Entry<String, String> entry : aVar.f325e.entrySet()) {
                    if (entry != null) {
                        a.this.f323c.setUserData(this.a, entry.getKey(), entry.getValue());
                    }
                }
                a.this.f325e.clear();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public a(Context context) {
        this.f323c = AccountManager.get(context);
    }

    @Override // e.b.a.l.c
    @SuppressLint({"MissingPermission"})
    public void c(String str) {
        AccountManager accountManager;
        ConcurrentHashMap<String, String> concurrentHashMap = this.f325e;
        if (concurrentHashMap != null && concurrentHashMap.containsKey(str)) {
            this.f325e.remove(str);
        }
        try {
            Account account = this.f324d;
            if (account != null && (accountManager = this.f323c) != null) {
                accountManager.setUserData(account, str, null);
            }
        } catch (Exception unused) {
        }
        c cVar = this.a;
        if (cVar != null) {
            cVar.c(str);
        }
    }

    @Override // e.b.a.l.c
    public void d(String str, String str2) {
        Account account = this.f324d;
        if (account == null) {
            this.f325e.put(str, str2);
            return;
        }
        if (str == null || str2 == null) {
            return;
        }
        try {
            this.f323c.setUserData(account, str, str2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // e.b.a.l.c
    public String e(String str) {
        Account account = this.f324d;
        if (account == null) {
            return this.f325e.get(str);
        }
        try {
            return this.f323c.getUserData(account, str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void i(Account account) {
        if (account != null) {
            this.f324d = account;
            ConcurrentHashMap<String, String> concurrentHashMap = this.f325e;
            if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
                return;
            }
            this.b.post(new RunnableC0008a(account));
        }
    }
}
