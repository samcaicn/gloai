package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: ShowToolTipMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class af extends com.bytedance.ies.web.jsbridge2.e<a, Object> {
    private com.bytedance.android.livesdk.popup.b a;
    private Disposable b;

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        Map<ExtendedToolbarButton, View> c;
        View view;
        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak a2 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.a();
        if (ZeusTransformUtils.instanceOf(a2, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak.class) && (c = ((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak.class, "com.byted.broadcast.lite")).c()) != null && a(aVar.a) != null && (view = (View) ZeusTransformUtils.preCheckCast(c.get(ExtendedToolbarButton.a(a(aVar.a))), View.class, "com.byted.broadcast.lite")) != null) {
            a(view, aVar.b);
        }
        finishWithSuccess();
    }

    public void onTerminate() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private ToolbarButton a(String str) {
        if ("pk".equals(str)) {
            return ToolbarButton.PK;
        }
        return null;
    }

    private void a(View view, String str) {
        a();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getCallContext().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_chiji_guide_tips, "layout", "ttlive_chiji_guide_tips"), (ViewGroup) null, "com.byted.broadcast.lite");
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_tip, "id", "tv_interact_tip")), TextView.class, "com.byted.broadcast.lite")).setText(str);
        com.bytedance.android.livesdk.popup.b c = ((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getCallContext().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c();
        this.a = c;
        c.a(view, 1, 0, com.bytedance.android.live.core.utils.an.a(1.0f), com.bytedance.android.live.core.utils.an.a(-4.0f));
        this.b = Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$af$c7ZIeqs3MJl-RCQCVl4-wWKgn2o
            public final void accept(Object obj) {
                af.this.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        a();
    }

    private void a() {
        com.bytedance.android.livesdk.popup.b bVar = this.a;
        if (bVar == null || !bVar.i()) {
            return;
        }
        this.a.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShowToolTipMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("type")
        String a;

        @SerializedName("text")
        String b;

        a() {
        }
    }
}
