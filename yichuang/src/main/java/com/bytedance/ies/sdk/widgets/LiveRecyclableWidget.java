package com.bytedance.ies.sdk.widgets;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class LiveRecyclableWidget extends LiveWidget implements b {
    private boolean a = false;
    private boolean b;
    private boolean c;
    private boolean d;
    private Object[] e;

    public abstract void a(Object[] objArr);

    public abstract void a_();

    public abstract void b(Object[] objArr);

    public void q_() {
    }

    public void s_() {
    }

    public boolean v() {
        return false;
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        this.c = true;
        super.onCreate();
        if (!this.b) {
            a(this.e);
            this.b = true;
        }
        b(this.e);
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        if (this.contentView != null && this.containerView != null) {
            this.containerView.removeView(this.contentView);
        }
        releaseSubWidgetManager();
        try {
            a_();
        } catch (Exception e) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("stacktrace", Log.getStackTraceString(e));
                com.bytedance.android.live.core.monitor.f.a("widget_unload_data_center_null", -3, jSONObject);
            } catch (Exception e2) {
                try {
                    jSONObject.put("stacktrace", Log.getStackTraceString(e2));
                } catch (JSONException unused) {
                }
                com.bytedance.android.live.core.monitor.f.a("widget_unload_data_center_null", -4, jSONObject);
            }
        }
        super.onDestroy();
        this.containerView = null;
        this.dataCenter = null;
        setWidgetCallback(null);
        this.e = null;
        this.context = ZeusTransformUtils.wrapperContext((Object) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.containerView = null;
        this.c = false;
        if (this.d || !this.a) {
            q_();
            this.b = false;
        }
    }

    public final void c(Object[] objArr) {
        this.e = objArr;
    }

    @Override // com.bytedance.ies.sdk.widgets.b
    public final void r() {
        this.a = true;
    }

    @Override // com.bytedance.ies.sdk.widgets.b
    public final void s() {
        if (this.c) {
            this.d = true;
        } else if (this.isDestroyed) {
            q_();
        }
    }

    public final boolean u() {
        return this.b;
    }

    @Override // com.bytedance.ies.sdk.widgets.b
    public final boolean t() {
        return this.c;
    }

    public boolean w() {
        if (this.dataCenter != null) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", (String) false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        }
        return false;
    }

    public Boolean r_() {
        return false;
    }
}
