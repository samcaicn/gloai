package com.bytedance.bdinstall.k;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: AccountCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends d {
    private final AccountManager a;
    private final String b;
    private Account c;
    private final ConcurrentHashMap<String, String> d;
    private ai e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, String str, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = new ConcurrentHashMap<>();
        this.a = AccountManager.get(context2);
        this.b = str;
        this.e = aiVar;
    }

    @Override // com.bytedance.bdinstall.k.d, com.bytedance.bdinstall.k.i
    public void a(String str, String str2) {
        String c = c(str);
        Account account = this.c;
        if (account == null) {
            this.d.put(c, str2);
        } else {
            if (str2 == null) {
                return;
            }
            try {
                this.a.setUserData(account, c, str2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private String c(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(this.b);
        if (!this.e.o()) {
            stringBuffer.append("_");
            stringBuffer.append(this.e.b());
        }
        return stringBuffer.toString();
    }

    @Override // com.bytedance.bdinstall.k.d, com.bytedance.bdinstall.k.i
    public String a(String str) {
        String c = c(str);
        String str2 = (String) ZeusTransformUtils.preCheckCast(this.d.get(c), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        Account account = this.c;
        if (account == null) {
            return null;
        }
        try {
            return this.a.getUserData(account, c);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.bytedance.bdinstall.k.d
    public String[] b(String str) {
        String a = a(str);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return a.split("\n");
    }

    @Override // com.bytedance.bdinstall.k.d
    public void a(String str, String[] strArr) {
        if (str == null || strArr == null) {
            return;
        }
        a(str, TextUtils.join("\n", strArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, final Account account) {
        if (account != null) {
            this.c = account;
            if (this.d.size() <= 0) {
                return;
            }
            t.b(str, new Runnable() { // from class: com.bytedance.bdinstall.k.b.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (b.this.d.size() > 0 && b.this.a != null) {
                            Iterator it = b.this.d.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (entry != null) {
                                    b.this.a.setUserData(account, (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                                }
                            }
                            b.this.d.clear();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.bdinstall.k.d
    public void a(List<String> list) {
        AccountManager accountManager;
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return;
        }
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            String c = c((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.d.remove(c);
            try {
                Account account = this.c;
                if (account != null && (accountManager = this.a) != null) {
                    accountManager.setUserData(account, c, null);
                }
            } catch (Exception unused) {
            }
        }
        super.a(list2);
    }
}
