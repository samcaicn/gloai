package f.f.a.a;

import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.List;

/* compiled from: ArrayWheelAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a<T> implements f.j.a.a {
    public List<T> a;

    public a(List<T> list) {
        this.a = list;
    }

    @Override // f.j.a.a
    public int a() {
        return this.a.size();
    }

    @Override // f.j.a.a
    public Object getItem(int i) {
        return (i < 0 || i >= this.a.size()) ? BuildConfig.FLAVOR : this.a.get(i);
    }
}
