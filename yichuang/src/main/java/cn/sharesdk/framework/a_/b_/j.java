package cn.sharesdk.framework.a_.b_;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Base64;
import cn.sharesdk.framework.InnerShareParams;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.Hashon;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: ShareEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j extends e {
    private static int q;
    private static long r;
    public int a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public String f102c;

    /* renamed from: d, reason: collision with root package name */
    public a f103d = new a();
    public String o;
    public String[] p;

    /* compiled from: ShareEvent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a {
        public String b;
        public HashMap<String, Object> g;
        public String a = BuildConfig.FLAVOR;

        /* renamed from: c, reason: collision with root package name */
        public ArrayList<String> f104c = new ArrayList<>();

        /* renamed from: d, reason: collision with root package name */
        public ArrayList<String> f105d = new ArrayList<>();

        /* renamed from: e, reason: collision with root package name */
        public ArrayList<String> f106e = new ArrayList<>();

        /* renamed from: f, reason: collision with root package name */
        public ArrayList<Bitmap> f107f = new ArrayList<>();

        public String toString() {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(this.b)) {
                String replaceAll = this.b.trim().replaceAll("\r", BuildConfig.FLAVOR);
                this.b = replaceAll;
                String replaceAll2 = replaceAll.trim().replaceAll("\n", BuildConfig.FLAVOR);
                this.b = replaceAll2;
                this.b = replaceAll2.trim().replaceAll("\r\n", BuildConfig.FLAVOR);
            }
            hashMap.put(InnerShareParams.TEXT, this.b);
            hashMap.put(InnerShareParams.URL, this.f104c);
            ArrayList<String> arrayList = this.f105d;
            if (arrayList != null && arrayList.size() > 0) {
                hashMap.put("imgs", this.f105d);
            }
            if (this.g != null) {
                hashMap.put("attch", new Hashon().fromHashMap(this.g));
            }
            return new Hashon().fromHashMap(hashMap);
        }
    }

    @Override // cn.sharesdk.framework.a_.b_.e
    public String a() {
        return "[SHR]";
    }

    @Override // cn.sharesdk.framework.a_.b_.e
    public void a(long j) {
        r = j;
    }

    @Override // cn.sharesdk.framework.a_.b_.e
    public int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.a_.b_.e
    public int c() {
        return 30;
    }

    @Override // cn.sharesdk.framework.a_.b_.e
    public long d() {
        return q;
    }

    @Override // cn.sharesdk.framework.a_.b_.e
    public long e() {
        return r;
    }

    @Override // cn.sharesdk.framework.a_.b_.e
    public void f() {
        q++;
    }

    @Override // cn.sharesdk.framework.a_.b_.e
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append('|');
        sb.append(this.a);
        sb.append('|');
        sb.append(this.b);
        sb.append('|');
        sb.append(TextUtils.isEmpty(this.f102c) ? BuildConfig.FLAVOR : this.f102c);
        String[] strArr = this.p;
        if (strArr == null || strArr.length <= 0) {
            str = BuildConfig.FLAVOR;
        } else {
            str = "[\"" + TextUtils.join("\",\"", this.p) + "\"]";
        }
        sb.append('|');
        sb.append(str);
        sb.append('|');
        a aVar = this.f103d;
        if (aVar != null) {
            try {
                String encodeToString = Base64.encodeToString(Data.AES128Encode(this.f98f.substring(0, 16), aVar.toString()), 0);
                if (encodeToString.contains("\n")) {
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
        if (!TextUtils.isEmpty(this.o)) {
            try {
                String encodeToString2 = Base64.encodeToString(Data.AES128Encode(this.f98f.substring(0, 16), this.o), 0);
                if (!TextUtils.isEmpty(encodeToString2) && encodeToString2.contains("\n")) {
                    encodeToString2 = encodeToString2.replace("\n", BuildConfig.FLAVOR);
                }
                sb.append(encodeToString2);
            } catch (Throwable th2) {
                SSDKLog.b().b(th2);
            }
        }
        return sb.toString();
    }
}
