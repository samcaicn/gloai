package com.mob.commons.a;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0244r;
import com.mob.commons.ab;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class i extends c {
    public i() {
        super(C0244r.b("003Uehdbeh"), 0L, C0244r.b("0069ehdbehdiRci"), 2592000L, c.a(C0244r.b("003Uehdbeh"), (Long) 0L));
    }

    @Override // com.mob.commons.a.c
    public void a() {
        DH.requester(MobSDK.getContext()).getSA().request(new DH.DHResponder() { // from class: com.mob.commons.a.i.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                boolean z;
                ArrayList<HashMap<String, String>> sa = dHResponse.getSA();
                if (sa == null || sa.isEmpty()) {
                    return;
                }
                long b = ab.a().b(ab.d, 0L);
                long l = i.this.l() * 1000;
                long currentTimeMillis = System.currentTimeMillis();
                boolean z2 = currentTimeMillis - l >= b;
                if (!z2) {
                    ArrayList<HashMap<String, String>> readArrayListFromFile = ResHelper.readArrayListFromFile(com.mob.commons.m.e, true);
                    Iterator<HashMap<String, String>> it = sa.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String str = it.next().get(C0244r.b("003iXdgdi"));
                        if (!TextUtils.isEmpty(str)) {
                            Iterator<HashMap<String, String>> it2 = readArrayListFromFile.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z = false;
                                    break;
                                } else if (str.equals(it2.next().get(C0244r.b("003i>dgdi")))) {
                                    z = true;
                                    break;
                                }
                            }
                            if (!z) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                }
                if (z2) {
                    i.this.a(0L, "SALMT", sa);
                    ResHelper.saveArrayListToFile(sa, com.mob.commons.m.e, true);
                    ab.a().a(ab.d, currentTimeMillis);
                }
            }
        });
    }
}
