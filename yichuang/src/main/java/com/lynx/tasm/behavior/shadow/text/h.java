package com.lynx.tasm.behavior.shadow.text;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: EventTargetSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h extends ClickableSpan implements com.lynx.tasm.behavior.a.a {
    private int a;
    private WeakReference<com.lynx.tasm.behavior.a.a> b;
    private Map<String, com.lynx.tasm.b.a> c;
    private boolean d;

    @Override // com.lynx.tasm.behavior.a.a
    public boolean blockNativeEvent() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.a.a
    public boolean dispatchTouch(String str, MotionEvent motionEvent) {
        return false;
    }

    @Override // com.lynx.tasm.behavior.a.a
    public boolean isFocusable() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.a.a
    public void offResponseChain() {
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
    }

    @Override // com.lynx.tasm.behavior.a.a
    public void onFocusChanged(boolean z, boolean z2) {
    }

    @Override // com.lynx.tasm.behavior.a.a
    public void onResponseChain() {
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
    }

    public h(int i, Map<String, com.lynx.tasm.b.a> map, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = i;
        this.b = null;
        this.d = z;
        if (map2 != null) {
            HashMap hashMap = new HashMap();
            this.c = hashMap;
            hashMap.putAll(map2);
            return;
        }
        this.c = null;
    }

    @Override // com.lynx.tasm.behavior.a.a
    public int getSign() {
        return this.a;
    }

    public void a(com.lynx.tasm.behavior.a.a aVar) {
        this.b = new WeakReference<>((com.lynx.tasm.behavior.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.behavior.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.a.a
    public com.lynx.tasm.behavior.a.a parent() {
        return (com.lynx.tasm.behavior.a.a) ZeusTransformUtils.preCheckCast(this.b.get(), com.lynx.tasm.behavior.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.lynx.tasm.behavior.a.a
    public Map<String, com.lynx.tasm.b.a> getEvents() {
        return this.c;
    }

    @Override // com.lynx.tasm.behavior.a.a
    public boolean ignoreFocus() {
        return this.d;
    }
}
