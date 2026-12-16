package com.bytedance.android.livesdk.broadcast;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.IBroadcastCallbackWrapper;
import com.bytedance.android.live.base.api.IBroadcastPageCallbackWrapper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: OpenPortraitInteractionFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 .2\u00020\u0001:\u0001.B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u0019\u001a\u00020\u0018J\u0012\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010&\u001a\u00020\u0018H\u0016J\b\u0010'\u001a\u00020\u0018H\u0016J\b\u0010(\u001a\u00020\u0018H\u0016J\b\u0010)\u001a\u00020\u0018H\u0016J\b\u0010*\u001a\u00020\u0018H\u0016J\b\u0010+\u001a\u00020\u0018H\u0016J\u001a\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/OpenPortraitInteractionFragment;", "Landroidx/fragment/app/DialogFragment;", "()V", "config", "Lorg/json/JSONObject;", "getConfig", "()Lorg/json/JSONObject;", "setConfig", "(Lorg/json/JSONObject;)V", "exitDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog;", "interactionView", "Lcom/bytedance/android/livesdk/broadcast/OpenPortraitInteractionView;", "pageCallback", "Lcom/bytedance/android/live/base/api/IBroadcastPageCallbackWrapper;", "getPageCallback", "()Lcom/bytedance/android/live/base/api/IBroadcastPageCallbackWrapper;", "setPageCallback", "(Lcom/bytedance/android/live/base/api/IBroadcastPageCallbackWrapper;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "rootView", "Landroid/view/ViewGroup;", "createPushView", "", "createRoom", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", "context", "Landroid/content/Context;", "onCreate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "onDestroy", "onDestroyView", "onDetach", "onResume", "onStart", "onStop", "onViewCreated", "view", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenPortraitInteractionFragment extends DialogFragment {
    public static final a a = new a(null);
    private ViewGroup b;
    private final Room c = new Room();
    private IBroadcastPageCallbackWrapper d;
    private JSONObject e;
    private OpenPortraitInteractionView f;
    private HashMap g;

    public void c() {
        HashMap hashMap = this.g;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: OpenPortraitInteractionFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/OpenPortraitInteractionFragment$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final IBroadcastPageCallbackWrapper getD() {
        return this.d;
    }

    public final void a(IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper) {
        this.d = (IBroadcastPageCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastPageCallbackWrapper, IBroadcastPageCallbackWrapper.class, "com.byted.broadcast.lite");
    }

    public final void a(JSONObject jSONObject) {
        this.e = jSONObject;
    }

    /* compiled from: OpenPortraitInteractionFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/broadcast/OpenPortraitInteractionFragment$onCreateView$1", "Lcom/bytedance/android/live/base/api/IBroadcastCallbackWrapper;", "onCloseClick", "", "onEvent", "event", "", "onHideClick", "onMoreClick", "context", "Landroid/content/Context;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IBroadcastCallbackWrapper {
        b() {
        }

        public void onHideClick() {
            IBroadcastPageCallbackWrapper d = OpenPortraitInteractionFragment.this.getD();
            if (d != null) {
                d.onHideClick();
            }
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenPortraitInteractionFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                fragmentActivity.finish();
            }
        }

        public void onMoreClick(Context context) {
            IBroadcastPageCallbackWrapper d = OpenPortraitInteractionFragment.this.getD();
            if (d != null) {
                d.onMoreClick((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenPortraitInteractionFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
        }

        public void onCloseClick() {
            IBroadcastPageCallbackWrapper d = OpenPortraitInteractionFragment.this.getD();
            if (d != null) {
                d.onCloseClick();
            }
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenPortraitInteractionFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                fragmentActivity.finish();
            }
        }

        public void onEvent(int event) {
            FragmentActivity fragmentActivity;
            if (event != 2 || (fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenPortraitInteractionFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            fragmentActivity.finish();
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view;
        View view2;
        l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.open_broadcast_fragment_layout, "layout", "open_broadcast_fragment_layout"), container, false, "com.byted.broadcast.lite");
        if (inflate == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        this.b = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate, ViewGroup.class, "com.byted.broadcast.lite");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            l.a();
        }
        l.b(context, "context!!");
        OpenPortraitInteractionView openPortraitInteractionView = new OpenPortraitInteractionView(context, (IBroadcastCallbackWrapper) ZeusTransformUtils.preCheckCast(new b(), IBroadcastCallbackWrapper.class, "com.byted.broadcast.lite"));
        this.f = openPortraitInteractionView;
        if (openPortraitInteractionView != null) {
            openPortraitInteractionView.setInPlugin(true);
        }
        d();
        OpenPortraitInteractionView openPortraitInteractionView2 = this.f;
        if (ZeusTransformUtils.instanceOf((openPortraitInteractionView2 == null || (view2 = openPortraitInteractionView2.getView()) == null) ? null : view2.getParent(), ViewGroup.class)) {
            OpenPortraitInteractionView openPortraitInteractionView3 = this.f;
            ViewParent parent = (openPortraitInteractionView3 == null || (view = openPortraitInteractionView3.getView()) == null) ? null : view.getParent();
            if (parent == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
            OpenPortraitInteractionView openPortraitInteractionView4 = this.f;
            viewGroup.removeView(openPortraitInteractionView4 != null ? openPortraitInteractionView4.getView() : null);
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 == null) {
            l.c("rootView");
        }
        ViewGroup viewGroup3 = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup2.findViewById(ZeusTransformUtils.mapRes(R.id.interaction_layout, "id", "interaction_layout")), ViewGroup.class, "com.byted.broadcast.lite");
        OpenPortraitInteractionView openPortraitInteractionView5 = this.f;
        viewGroup3.addView(openPortraitInteractionView5 != null ? openPortraitInteractionView5.getView() : null, -1, -1);
        OpenPortraitInteractionView openPortraitInteractionView6 = this.f;
        if (openPortraitInteractionView6 != null) {
            openPortraitInteractionView6.onCreate();
        }
        ViewGroup viewGroup4 = this.b;
        if (viewGroup4 == null) {
            l.c("rootView");
        }
        return (View) ZeusTransformUtils.preCheckCast(viewGroup4, View.class, "com.byted.broadcast.lite");
    }

    private final void d() {
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper = this.d;
        View onCreatePushView = iBroadcastPageCallbackWrapper != null ? iBroadcastPageCallbackWrapper.onCreatePushView() : null;
        if (onCreatePushView == null) {
            OpenPortraitInteractionView openPortraitInteractionView = this.f;
            if (openPortraitInteractionView != null) {
                openPortraitInteractionView.a(true);
                return;
            }
            return;
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            l.c("rootView");
        }
        ((FrameLayout) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.stream_container, "id", "stream_container")), FrameLayout.class, "com.byted.broadcast.lite")).addView(onCreatePushView, -1, -1);
        OpenPortraitInteractionView openPortraitInteractionView2 = this.f;
        if (openPortraitInteractionView2 != null) {
            openPortraitInteractionView2.a(false);
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }

    public void onAttach(Context context) {
        super.onAttach((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper = this.d;
        if (iBroadcastPageCallbackWrapper != null) {
            iBroadcastPageCallbackWrapper.onAttach();
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper = this.d;
        if (iBroadcastPageCallbackWrapper != null) {
            iBroadcastPageCallbackWrapper.onCreate();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper = this.d;
        if (iBroadcastPageCallbackWrapper != null) {
            iBroadcastPageCallbackWrapper.onDestroyView();
        }
        c();
    }

    public void onDetach() {
        super.onDetach();
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper = this.d;
        if (iBroadcastPageCallbackWrapper != null) {
            iBroadcastPageCallbackWrapper.onDetach();
        }
    }

    public void onStart() {
        super.onStart();
        OpenPortraitInteractionView openPortraitInteractionView = this.f;
        if (openPortraitInteractionView != null) {
            openPortraitInteractionView.onStarted();
        }
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper = this.d;
        if (iBroadcastPageCallbackWrapper != null) {
            iBroadcastPageCallbackWrapper.onStart();
        }
    }

    public void onResume() {
        super.onResume();
        OpenPortraitInteractionView openPortraitInteractionView = this.f;
        if (openPortraitInteractionView != null) {
            openPortraitInteractionView.onResume();
        }
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper = this.d;
        if (iBroadcastPageCallbackWrapper != null) {
            iBroadcastPageCallbackWrapper.onResume();
        }
    }

    public void onStop() {
        super.onStop();
        OpenPortraitInteractionView openPortraitInteractionView = this.f;
        if (openPortraitInteractionView != null) {
            openPortraitInteractionView.onStop();
        }
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper = this.d;
        if (iBroadcastPageCallbackWrapper != null) {
            iBroadcastPageCallbackWrapper.onStop();
        }
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper = this.d;
        if (iBroadcastPageCallbackWrapper != null) {
            iBroadcastPageCallbackWrapper.onActivityCreated(savedInstanceState);
        }
        if (this.e != null) {
            b();
        }
    }

    public final void b() {
        OpenPortraitInteractionView openPortraitInteractionView = this.f;
        if (openPortraitInteractionView != null) {
            openPortraitInteractionView.setConfig(this.e);
        }
        OpenPortraitInteractionView openPortraitInteractionView2 = this.f;
        if (openPortraitInteractionView2 != null) {
            openPortraitInteractionView2.a();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        OpenPortraitInteractionView openPortraitInteractionView = this.f;
        if (openPortraitInteractionView != null) {
            openPortraitInteractionView.onDestroy();
        }
    }
}
