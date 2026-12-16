package cn.sharesdk.framework.a.b;

import android.text.TextUtils;

/* compiled from: ShareErrorEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i extends j {
    @Override // cn.sharesdk.framework.a.b.j, cn.sharesdk.framework.a.b.e
    public String a() {
        return "[SHE]";
    }

    @Override // cn.sharesdk.framework.a.b.j, cn.sharesdk.framework.a.b.e
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append('|');
        if (!TextUtils.isEmpty(this.m)) {
            sb.append(this.m);
        }
        sb.append('|');
        if (!TextUtils.isEmpty(this.n)) {
            sb.append(this.n);
        }
        return sb.toString();
    }
}
