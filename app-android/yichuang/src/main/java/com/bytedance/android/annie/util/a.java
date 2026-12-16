package com.bytedance.android.annie.util;

import android.app.Application;
import android.text.TextUtils;
import android.widget.Toast;
import com.bytedance.android.annie.AnnieEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnnieToastUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static void a(String str) {
        a(str, 0);
    }

    public static void a(String str, int i) {
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1247a.getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        if (application == null || TextUtils.isEmpty(str)) {
            return;
        }
        Toast makeText = Toast.makeText(application, str, i);
        makeText.setGravity(17, 0, 0);
        makeText.show();
    }
}
