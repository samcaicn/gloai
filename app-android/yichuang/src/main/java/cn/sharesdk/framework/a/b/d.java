package cn.sharesdk.framework.a.b;

import android.text.TextUtils;
import android.util.Base64;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.mob.tools.utils.Data;

/* compiled from: AuthEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d extends e {
    private static int o;
    private static long p;
    public int a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public String f95c;

    /* renamed from: d, reason: collision with root package name */
    public String f96d;

    @Override // cn.sharesdk.framework.a.b.e
    public String a() {
        return "[AUT]";
    }

    @Override // cn.sharesdk.framework.a.b.e
    public void a(long j) {
        p = j;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public int c() {
        return 5;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public long d() {
        return o;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public long e() {
        return p;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public void f() {
        o++;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append('|');
        sb.append(this.a);
        sb.append('|');
        sb.append(this.b);
        sb.append('|');
        if (!TextUtils.isEmpty(this.f96d)) {
            try {
                String encodeToString = Base64.encodeToString(Data.AES128Encode(this.f98f.substring(0, 16), this.f96d), 0);
                if (!TextUtils.isEmpty(encodeToString) && encodeToString.contains("\n")) {
                    encodeToString = encodeToString.replace("\n", BuildConfig.FLAVOR);
                }
                sb.append(encodeToString);
            } catch (Throwable th) {
                SSDKLog.b().a(th);
            }
        }
        sb.append('|');
        if (!TextUtils.isEmpty(this.l)) {
            sb.append(this.l);
        }
        sb.append('|');
        if (!TextUtils.isEmpty(this.f95c)) {
            sb.append(this.f95c);
        }
        return sb.toString();
    }
}
