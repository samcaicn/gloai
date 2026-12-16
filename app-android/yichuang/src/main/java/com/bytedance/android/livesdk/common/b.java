package com.bytedance.android.livesdk.common;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: AbsViewModule.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b {
    protected boolean a;
    protected Context b;
    protected View c;
    private Set<Dialog> d = new HashSet();

    public void a() {
    }

    public void a(Bundle bundle) {
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    public void a(Context context, View view, Bundle bundle) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.c = view;
        this.a = true;
    }

    public void e() {
        this.a = false;
        this.b = ZeusTransformUtils.wrapperContext((Object) null, "com.byted.broadcast.lite");
        this.c = null;
        Iterator<Dialog> it = this.d.iterator();
        while (it.hasNext()) {
            Dialog dialog = (Dialog) ZeusTransformUtils.preCheckCast(it.next(), Dialog.class, "com.byted.broadcast.lite");
            if (dialog != null && dialog.isShowing()) {
                dialog.dismiss();
            }
        }
        this.d.clear();
    }
}
