package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.mutex.ToolbarMutexHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ToolbarManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ak implements n {
    public ToolbarMutexHelper a;
    private boolean b;
    private com.bytedance.ies.sdk.widgets.a c;
    private Map<ExtendedToolbarButton, View> d = new HashMap();
    private Map<ExtendedToolbarButton, n.b> e = new HashMap();
    private Map<ExtendedToolbarButton, n.b> f = new HashMap();
    private Map<ExtendedToolbarButton, NewToolbarModel> g = new HashMap();
    private Map<ExtendedToolbarButton, String> h = new HashMap();
    private PublishSubject<n.d> i = PublishSubject.create();
    private PublishSubject<n.e> j = PublishSubject.create();

    /* JADX INFO: Access modifiers changed from: package-private */
    public ak(boolean z) {
        this.b = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ToolbarButton toolbarButton, n.b bVar) {
        a(ExtendedToolbarButton.a(toolbarButton), (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ExtendedToolbarButton extendedToolbarButton, n.b bVar) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(extendedToolbarButton), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            b(extendedToolbarButton, view);
        }
        this.f.put(extendedToolbarButton, bVar2);
        if (view != null) {
            a(extendedToolbarButton, view);
        }
        if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class)) {
            ToolbarButton icon = ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon();
            if (icon == ToolbarButton.TURNTABLE) {
                com.bytedance.android.live.core.b_.a.c("ToolbarManager", "load TurnTable");
            } else if (icon == ToolbarButton.TURNTABLE_V2) {
                com.bytedance.android.live.core.b_.a.c("ToolbarManager", "load TurnTable v2");
            } else if (icon == ToolbarButton.GIFT) {
                com.bytedance.android.live.core.b_.a.c("ttlive_gift", "load Gift icon");
            } else if (icon == ToolbarButton.FAST_GIFT) {
                com.bytedance.android.live.core.b_.a.c("ttlive_gift", "load FastGift icon");
            } else if (icon == ToolbarButton.COMMERCE) {
                com.bytedance.android.live.core.b_.a.c("ttlive_gift", "load commerce icon");
            }
            com.bytedance.ies.sdk.widgets.a aVar = this.c;
            if (aVar != null) {
                aVar.a("tool_bar_button_load", extendedToolbarButton);
            }
            this.i.onNext(new n.d(extendedToolbarButton, bVar2, true));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void b(ToolbarButton toolbarButton, n.b bVar) {
        b(ExtendedToolbarButton.a(toolbarButton), (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite"));
    }

    public void b(ExtendedToolbarButton extendedToolbarButton, n.b bVar) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(extendedToolbarButton), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            b(extendedToolbarButton, view);
        }
        this.f.remove(extendedToolbarButton);
        if (extendedToolbarButton.getC()) {
            com.bytedance.ies.sdk.widgets.a aVar = this.c;
            if (aVar != null) {
                aVar.a("tool_bar_button_unload", extendedToolbarButton);
            }
            this.i.onNext(new n.d(extendedToolbarButton, bVar2, false));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ToolbarButton toolbarButton, a aVar) {
        n.b bVar = (n.b) ZeusTransformUtils.preCheckCast(this.f.get(ExtendedToolbarButton.a(toolbarButton)), n.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            bVar.a(aVar);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public boolean a(ToolbarButton toolbarButton) {
        View view;
        return (toolbarButton == null || (view = (View) ZeusTransformUtils.preCheckCast(this.d.get(ExtendedToolbarButton.a(toolbarButton)), View.class, "com.byted.broadcast.lite")) == null || view.getVisibility() != 0) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ToolbarButton toolbarButton, int i) {
        a(ExtendedToolbarButton.a(toolbarButton), i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ExtendedToolbarButton extendedToolbarButton, int i) {
        if (extendedToolbarButton == null || this.f.get(extendedToolbarButton) == null) {
            return;
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.d.get(extendedToolbarButton), View.class, "com.byted.broadcast.lite"), i);
        if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class)) {
            a(((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon(), new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l(i));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void a(ExtendedToolbarButton extendedToolbarButton) {
        if (this.a != null && ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class)) {
            this.a.a(extendedToolbarButton.a());
        } else {
            a(extendedToolbarButton, 0);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n
    public void b(ExtendedToolbarButton extendedToolbarButton) {
        if (this.a != null && ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class)) {
            this.a.b(extendedToolbarButton.a());
        } else {
            a(extendedToolbarButton, 8);
        }
    }

    public void a(ToolbarButton toolbarButton, String str) {
        a(ExtendedToolbarButton.a(toolbarButton), str);
    }

    public void a(ExtendedToolbarButton extendedToolbarButton, String str) {
        this.h.put(extendedToolbarButton, str);
        this.j.onNext(new n.e(extendedToolbarButton, true));
    }

    public void b(ToolbarButton toolbarButton) {
        c(ExtendedToolbarButton.a(toolbarButton));
    }

    public void c(ExtendedToolbarButton extendedToolbarButton) {
        this.h.remove(extendedToolbarButton);
        this.j.onNext(new n.e(extendedToolbarButton, false));
    }

    public boolean d(ExtendedToolbarButton extendedToolbarButton) {
        if (extendedToolbarButton == null) {
            return false;
        }
        if (this.h.containsKey(extendedToolbarButton)) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class)) {
            return false;
        }
        String b = extendedToolbarButton.b();
        if (TextUtils.isEmpty(b)) {
            return false;
        }
        Iterator<ExtendedToolbarButton> it = this.h.keySet().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(b, ((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ExtendedToolbarButton.class, "com.byted.broadcast.lite")).b())) {
                return true;
            }
        }
        return this.h.containsKey(extendedToolbarButton);
    }

    public String e(ExtendedToolbarButton extendedToolbarButton) {
        if (extendedToolbarButton == null) {
            return "";
        }
        if (this.h.containsKey(extendedToolbarButton)) {
            return (String) ZeusTransformUtils.preCheckCast(this.h.get(extendedToolbarButton), String.class, "com.byted.broadcast.lite");
        }
        String b = extendedToolbarButton.b();
        if (TextUtils.isEmpty(b)) {
            return "";
        }
        Iterator<Map.Entry<ExtendedToolbarButton, String>> it = this.h.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (TextUtils.equals(b, ((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(entry.getKey(), ExtendedToolbarButton.class, "com.byted.broadcast.lite")).b())) {
                return (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite");
            }
        }
        return "";
    }

    public Observable<n.d> a() {
        return this.i;
    }

    public Observable<n.e> b() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public void a(ToolbarButton toolbarButton, View view) {
        a(ExtendedToolbarButton.a(toolbarButton), view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final ExtendedToolbarButton extendedToolbarButton, View view) {
        final n.b bVar = (n.b) ZeusTransformUtils.preCheckCast(this.f.get(extendedToolbarButton), n.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            view.setVisibility(0);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$ak$nyhG27pWGWXsjc9aPHEaGI5XOu8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ak.this.a(extendedToolbarButton, bVar, view2);
                }
            });
            bVar.a(view, this.c);
        }
        boolean z = bVar != null;
        if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class)) {
            ToolbarButton icon = ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon();
            if (icon == ToolbarButton.TURNTABLE) {
                com.bytedance.android.live.core.b_.a.c("ToolbarManager", "TurnTable onToolbarButtonReady(), behavior valid: " + z);
                return;
            }
            if (icon == ToolbarButton.TURNTABLE_V2) {
                com.bytedance.android.live.core.b_.a.c("ToolbarManager", "TurnTable v2 onToolbarButtonReady(), behavior valid: " + z);
                return;
            }
            if (icon == ToolbarButton.GIFT) {
                com.bytedance.android.live.core.b_.a.c("ToolbarManager", "Gift onToolbarButtonReady(), behavior valid: " + z);
                return;
            }
            if (icon == ToolbarButton.FAST_GIFT) {
                com.bytedance.android.live.core.b_.a.c("ToolbarManager", "FastGift onToolbarButtonReady(), behavior valid: " + z);
                return;
            }
            if (icon == ToolbarButton.COMMERCE) {
                com.bytedance.android.live.core.b_.a.c("ToolbarManager", "Commerce onToolbarButtonReady(), behavior valid: " + z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ExtendedToolbarButton extendedToolbarButton, n.b bVar, View view) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        if (d(extendedToolbarButton)) {
            String e = e(extendedToolbarButton);
            if (TextUtils.isEmpty(e)) {
                return;
            }
            au.a(e);
            return;
        }
        bVar2.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public void b(ToolbarButton toolbarButton, View view) {
        b(ExtendedToolbarButton.a(toolbarButton), view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ExtendedToolbarButton extendedToolbarButton, View view) {
        n.b bVar = (n.b) ZeusTransformUtils.preCheckCast(this.f.get(extendedToolbarButton), n.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            bVar.b(view, this.c);
            view.setVisibility(8);
            view.setOnClickListener(null);
        }
    }

    @Deprecated
    public n.b c(ToolbarButton toolbarButton) {
        return f(ExtendedToolbarButton.a(toolbarButton));
    }

    public n.b f(ExtendedToolbarButton extendedToolbarButton) {
        return (n.b) ZeusTransformUtils.preCheckCast(this.f.get(extendedToolbarButton), n.b.class, "com.byted.broadcast.lite");
    }

    public void a(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, ToolbarMutexHelper.class)) {
            this.a = (ToolbarMutexHelper) ZeusTransformUtils.preCheckCast(obj, ToolbarMutexHelper.class, "com.byted.broadcast.lite");
        }
    }

    public n.b d(ToolbarButton toolbarButton) {
        return (n.b) ZeusTransformUtils.preCheckCast(this.e.get(toolbarButton.extended()), n.b.class, "com.byted.broadcast.lite");
    }

    public void a(NewToolbarModel newToolbarModel, n.b bVar) {
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        if (NewCommonSlotOpt.a() && this.f.containsValue(bVar2)) {
            bVar2.a(newToolbarModel);
        }
    }

    public void b(NewToolbarModel newToolbarModel, n.b bVar) {
        com.bytedance.ies.sdk.widgets.a aVar;
        ExtendedToolbarButton b;
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        if (!NewCommonSlotOpt.a() || (aVar = this.c) == null || (b = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.i.b(newToolbarModel, ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), !this.b)) == null) {
            return;
        }
        this.g.put(b, newToolbarModel);
        this.d.get(b);
        a(b, bVar2);
    }

    public void c(NewToolbarModel newToolbarModel, n.b bVar) {
        com.bytedance.ies.sdk.widgets.a aVar;
        ExtendedToolbarButton b;
        n.b bVar2 = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite");
        if (!NewCommonSlotOpt.a() || (aVar = this.c) == null || (b = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.i.b(newToolbarModel, ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), !this.b)) == null) {
            return;
        }
        b(b, bVar2);
        if (this.g.get(b) != null) {
            this.g.remove(b);
            bVar2.b(newToolbarModel.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        Iterator<Map.Entry<ExtendedToolbarButton, View>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (((View) ZeusTransformUtils.preCheckCast(this.d.get(entry.getKey()), View.class, "com.byted.broadcast.lite")) != null) {
                b((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(entry.getKey(), ExtendedToolbarButton.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(entry.getValue(), View.class, "com.byted.broadcast.lite"));
            }
        }
        this.d.clear();
        if (z) {
            this.f.clear();
        }
    }

    public Map<ExtendedToolbarButton, View> c() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.c = aVar;
    }
}
