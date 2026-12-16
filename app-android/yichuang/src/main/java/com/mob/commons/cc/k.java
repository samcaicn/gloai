package com.mob.commons.cc;

import android.database.ContentObserver;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class k extends ContentObserver implements t<k> {
    private m a;

    public k() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        if (this.a != null) {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            arrayList.add(Boolean.valueOf(z));
            this.a.a("onChange", arrayList);
        }
    }

    public void a(m mVar) {
        this.a = mVar;
    }

    @Override // com.mob.commons.cc.t
    public boolean a(k kVar, Class<k> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (!"setHandler".equals(str) || objArr.length != 1 || objArr[0] == null || !(objArr[0] instanceof m)) {
            return false;
        }
        kVar.a((m) objArr[0]);
        return true;
    }
}
