package com.bytedance.android.livesdk.open;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.g;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livesdk.chatroom.debug.LiveDebugDialog;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DebugPanelActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/open/DebugPanelActivity;", "Landroidx/fragment/app/FragmentActivity;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DebugPanelActivity extends FragmentActivity {
    private HashMap _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (k.a() && BDLiveSdk.getAppInfo().isDebug()) {
            setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_activity_debug_panel, "layout", "ttlive_activity_debug_panel"));
            Button button = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.debug_dialog, "id", "debug_dialog")), Button.class, "com.byted.broadcast.lite");
            l.b(button, "button");
            button.setText((CharSequence) ZeusTransformUtils.preCheckCast("Debug Dialog", CharSequence.class, "com.byted.broadcast.lite"));
            button.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(this) { // from class: com.bytedance.android.livesdk.open.DebugPanelActivity$onCreate$1
                final /* synthetic */ DebugPanelActivity this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.this$0 = (DebugPanelActivity) ZeusTransformUtils.wrapperContextForParams(this, DebugPanelActivity.class, "com.byted.broadcast.lite");
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    new LiveDebugDialog().show(this.this$0.getSupportFragmentManager(), "");
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"));
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            l.b(beginTransaction, "supportFragmentManager.beginTransaction()");
            beginTransaction.add(ZeusTransformUtils.mapRes(R.id.setting_place, "id", "setting_place"), (Fragment) ZeusTransformUtils.preCheckCast(new g(), Fragment.class, "com.byted.broadcast.lite"));
            beginTransaction.commit();
        }
    }
}
