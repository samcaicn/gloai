package com.bytedance.android.livesdk.broadcast;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.IBroadcastPageCallbackWrapper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: OpenBroadcastActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/OpenBroadcastActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "config", "Lorg/json/JSONObject;", "getConfig", "()Lorg/json/JSONObject;", "setConfig", "(Lorg/json/JSONObject;)V", "finish", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateFragmentConfig", "onKeyDown", "", "keyCode", "", "event", "Landroid/view/KeyEvent;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenBroadcastActivity extends AppCompatActivity {
    public static final a a = new a(null);
    private static IBroadcastPageCallbackWrapper c;
    private static OpenBroadcastActivity d;
    private JSONObject b;

    public static final /* synthetic */ void a(IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper) {
        c = (IBroadcastPageCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastPageCallbackWrapper, IBroadcastPageCallbackWrapper.class, "com.byted.broadcast.lite");
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.bytedance.android.live.core.b_.a.b("OpenBroadcastActivity", "OpenBroadcastActivity onCreate");
        d = (OpenBroadcastActivity) ZeusTransformUtils.preCheckCast(this, OpenBroadcastActivity.class, "com.byted.broadcast.lite");
        setContentView(ZeusTransformUtils.mapRes(R.layout.open_broadcast_activity_layout, "layout", "open_broadcast_activity_layout"));
        OpenPortraitInteractionFragment openPortraitInteractionFragment = new OpenPortraitInteractionFragment();
        openPortraitInteractionFragment.a(c);
        c = (IBroadcastPageCallbackWrapper) ZeusTransformUtils.preCheckCast((Object) null, IBroadcastPageCallbackWrapper.class, "com.byted.broadcast.lite");
        getSupportFragmentManager().beginTransaction().replace(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container"), (Fragment) ZeusTransformUtils.preCheckCast(openPortraitInteractionFragment, Fragment.class, "com.byted.broadcast.lite"), "broadcast_fragment").commit();
    }

    public void finish() {
        super.finish();
        d = (OpenBroadcastActivity) ZeusTransformUtils.preCheckCast((Object) null, OpenBroadcastActivity.class, "com.byted.broadcast.lite");
    }

    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    public final void a(JSONObject jSONObject) {
        this.b = jSONObject;
        Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag("broadcast_fragment");
        if (findFragmentByTag != null) {
            if (findFragmentByTag != null) {
                OpenPortraitInteractionFragment openPortraitInteractionFragment = (OpenPortraitInteractionFragment) ZeusTransformUtils.preCheckCast(findFragmentByTag, OpenPortraitInteractionFragment.class, "com.byted.broadcast.lite");
                openPortraitInteractionFragment.a(jSONObject);
                openPortraitInteractionFragment.b();
                return;
            }
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.broadcast.OpenPortraitInteractionFragment");
        }
    }

    /* compiled from: OpenBroadcastActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001a\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/OpenBroadcastActivity$Companion;", "", "()V", "TAG", "", "currentActivity", "Lcom/bytedance/android/livesdk/broadcast/OpenBroadcastActivity;", "getCurrentActivity", "()Lcom/bytedance/android/livesdk/broadcast/OpenBroadcastActivity;", "setCurrentActivity", "(Lcom/bytedance/android/livesdk/broadcast/OpenBroadcastActivity;)V", "fragmentTag", "pageCallback", "Lcom/bytedance/android/live/base/api/IBroadcastPageCallbackWrapper;", "getPageCallback", "()Lcom/bytedance/android/live/base/api/IBroadcastPageCallbackWrapper;", "setPageCallback", "(Lcom/bytedance/android/live/base/api/IBroadcastPageCallbackWrapper;)V", "backToBroadcastPage", "", "context", "Landroid/content/Context;", "onCreateConfig", "config", "Lorg/json/JSONObject;", "startBroadcast", "cb", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper) {
            OpenBroadcastActivity.a((IBroadcastPageCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastPageCallbackWrapper, IBroadcastPageCallbackWrapper.class, "com.byted.broadcast.lite"));
        }

        public final OpenBroadcastActivity a() {
            return (OpenBroadcastActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenBroadcastActivity.d, "com.byted.broadcast.lite"), OpenBroadcastActivity.class, "com.byted.broadcast.lite");
        }

        @JvmStatic
        public final void a(Context context, IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper2 = (IBroadcastPageCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastPageCallbackWrapper, IBroadcastPageCallbackWrapper.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            if (iBroadcastPageCallbackWrapper2 == null) {
                return;
            }
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(iBroadcastPageCallbackWrapper2);
            Intent intent = new Intent(context2, (Class<?>) OpenBroadcastActivity.class);
            intent.addFlags(268435456);
            ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
        }

        @JvmStatic
        public final void a(JSONObject jSONObject) {
            l.d(jSONObject, "config");
            OpenBroadcastActivity openBroadcastActivity = (OpenBroadcastActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(), "com.byted.broadcast.lite"), OpenBroadcastActivity.class, "com.byted.broadcast.lite");
            if (openBroadcastActivity != null) {
                openBroadcastActivity.a(jSONObject);
            }
        }
    }
}
