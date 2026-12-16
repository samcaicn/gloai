package com.bytedance.bdinstall.f;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.geckox.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RomLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class x extends d {
    /* JADX INFO: Access modifiers changed from: package-private */
    public x() {
        super(true, false);
    }

    @Override // com.bytedance.bdinstall.f.d
    public boolean a(JSONObject jSONObject) throws JSONException {
        StringBuilder sb = new StringBuilder(16);
        if (com.bytedance.bdinstall.l.p.o()) {
            sb.append("MIUI-");
        } else if (com.bytedance.bdinstall.l.p.g()) {
            sb.append("FLYME-");
        } else {
            String a = com.bytedance.bdinstall.l.p.a();
            if (com.bytedance.bdinstall.l.p.a(a)) {
                sb.append("EMUI-");
                if (!TextUtils.isEmpty(a)) {
                    sb.append(a);
                    sb.append(Constants.KEY_SEPARATOR);
                }
            }
        }
        sb.append(Build.VERSION.INCREMENTAL);
        jSONObject.put("rom", sb.toString());
        String b = com.bytedance.bdinstall.l.p.b();
        if (TextUtils.isEmpty(b)) {
            return true;
        }
        jSONObject.put("rom_version", b);
        return true;
    }
}
