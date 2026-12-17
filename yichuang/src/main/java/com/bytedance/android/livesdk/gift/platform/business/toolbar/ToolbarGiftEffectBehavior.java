package com.bytedance.android.livesdk.gift.platform.business.toolbar;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarGiftEffectBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftEffectBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "effectIsOpen", "", "redDotIsShowing", "getRedDotIsShowing", "()Z", "setRedDotIsShowing", "(Z)V", "onClick", "", "view", "Landroid/view/View;", "onLoad", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarGiftEffectBehavior implements n.b {
    private boolean a;
    private boolean b;
    private final a c;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(View view, a aVar) {
        n.b.CC.$default$b(this, view, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public ToolbarGiftEffectBehavior(a aVar) {
        l.d(aVar, "dataCenter");
        this.c = aVar;
        this.a = true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        int i;
        String str;
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        Object b = aVar.b("cmd_gift_effect_is_open", true);
        l.b(b, "dataCenter.get(WidgetCon…IFT_EFFECT_IS_OPEN, true)");
        this.a = ((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        if (!ZeusTransformUtils.instanceOf(findViewById, View.class)) {
            findViewById = null;
        }
        if (findViewById != null) {
            if (this.a) {
                i = R.drawable.ttlive_ic_gift_effect_open;
                str = "ttlive_ic_gift_effect_open";
            } else {
                i = R.drawable.ttlive_ic_gift_effect_close;
                str = "ttlive_ic_gift_effect_close";
            }
            findViewById.setBackgroundResource(ZeusTransformUtils.mapRes(i, "drawable", str));
        }
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.red_dot, "id", "red_dot"));
        l.b(findViewById2, "view.findViewById<View>(R.id.red_dot)");
        this.b = findViewById2.getVisibility() == 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        l.d(view, "view");
        boolean z = !this.a;
        this.a = z;
        this.c.a("cmd_gift_effect_is_open", Boolean.valueOf(z));
        String str = this.b ? "popup" : "panel";
        h a = h.a();
        HashMap hashMap = new HashMap();
        hashMap.put("button_type", this.a ? "open" : "close");
        hashMap.put("request_page", str);
        a.a("livesdk_gift_effect_button_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }
}
