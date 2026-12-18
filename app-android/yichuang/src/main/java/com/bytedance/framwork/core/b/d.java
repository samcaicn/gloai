package com.bytedance.framwork.core.b;

import android.content.Context;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.framwork.core.b.f.f_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import org.json.JSONObject;

/* compiled from: MonitorManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements com.bytedance.framwork.core.b.e.b {
    private c a;
    private final LinkedList<com.bytedance.framwork.core.b.c_.a> b;
    private final int c;
    private long d;
    private final int e;
    private String f;
    private boolean g;

    public d(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new LinkedList<>();
        this.c = 5;
        this.d = 0L;
        this.e = 120000;
        this.g = false;
        this.a = c.a(context2);
        this.f = str;
    }

    public void a() {
        com.bytedance.framwork.core.b.e.a.a().a(this);
    }

    public void a(String str, String str2, JSONObject jSONObject) {
        if (this.g || jSONObject == null) {
            return;
        }
        a(new com.bytedance.framwork.core.b.c_.a(this.f, str, str2, jSONObject.toString(), System.currentTimeMillis()));
    }

    @Override // com.bytedance.framwork.core.b.e.b
    public void onTimeEvent(long j) {
        if (this.g) {
            return;
        }
        a(j, false);
    }

    public void a(com.bytedance.framwork.core.b.c_.a aVar) {
        if (this.b.size() >= 200) {
            a(System.currentTimeMillis(), true);
        }
        this.b.add(aVar);
    }

    public boolean a(long j, boolean z) {
        LinkedList linkedList;
        int size = this.b.size();
        if (size <= 0) {
            return false;
        }
        if (!z && size < 5 && j - this.d <= AppConstants.BLOCK_WV_NETWORK_DELAY_MILLIS) {
            return false;
        }
        this.d = j;
        synchronized (this.b) {
            linkedList = new LinkedList(this.b);
            this.b.clear();
        }
        if (glide.a(linkedList)) {
            return true;
        }
        try {
            this.a.a(this.f, linkedList);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public void b() {
        synchronized (this.b) {
            this.b.clear();
        }
    }

    public void a(boolean z) {
        this.g = z;
    }
}
