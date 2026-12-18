package glide.w_.a.h;

import com.six.common.photos.PhotoBean;
import java.util.ArrayList;

/* compiled from: AlbumItemBean.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f81488a;

    /* renamed from: b, reason: collision with root package name */
    public String f81489b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList<PhotoBean> f81490c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f81491d;

    public a(String str, ArrayList<PhotoBean> arrayList) {
        this.f81488a = str;
        this.f81490c = arrayList;
        this.f81489b = arrayList.get(0).f64506b;
    }

    public String a() {
        return this.f81489b;
    }

    public String b() {
        return this.f81488a;
    }

    public ArrayList<PhotoBean> c() {
        return this.f81490c;
    }

    public boolean d() {
        return this.f81491d;
    }

    public void e(boolean z) {
        this.f81491d = z;
    }
}
