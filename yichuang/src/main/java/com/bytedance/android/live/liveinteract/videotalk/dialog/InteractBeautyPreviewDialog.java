package com.bytedance.android.live.liveinteract.videotalk.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.g_.e;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: InteractBeautyPreviewDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0016J\u001a\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "mCallback", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Callback;", "getMCallback", "()Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Callback;", "setMCallback", "(Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Callback;)V", "mLiveVideoClient", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "getMLiveVideoClient", "()Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "setMLiveVideoClient", "(Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;)V", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDetach", "onViewCreated", "view", "Callback", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractBeautyPreviewDialog extends LiveDialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "InteractBeautyPreviewDialog";
    private HashMap _$_findViewCache;
    private Callback mCallback;
    private e mLiveVideoClient;

    /* compiled from: InteractBeautyPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Callback;", "", "getConfirmText", "", "getSurfaceView", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "onCancel", "", "onConfirm", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface Callback {
        String getConfirmText();

        e getSurfaceView();

        void onCancel();

        void onConfirm();
    }

    @JvmStatic
    public static final InteractBeautyPreviewDialog newInstance(Callback callback) {
        return INSTANCE.newInstance((Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final e getMLiveVideoClient() {
        return this.mLiveVideoClient;
    }

    public final void setMLiveVideoClient(e eVar) {
        this.mLiveVideoClient = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
    }

    public final Callback getMCallback() {
        return this.mCallback;
    }

    public final void setMCallback(Callback callback) {
        this.mCallback = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InteractBeautyPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog;", "callback", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Callback;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final InteractBeautyPreviewDialog newInstance(Callback callback) {
            Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
            InteractBeautyPreviewDialog interactBeautyPreviewDialog = new InteractBeautyPreviewDialog();
            interactBeautyPreviewDialog.setMCallback(callback2);
            return interactBeautyPreviewDialog;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setCanceledOnTouchOutside(true);
        return onCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            window.setGravity(80);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_beauty_preview, "layout", "ttlive_dialog_interact_beauty_preview"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        List<Integer> b;
        r<IVideoTalkRoomSubScene> r2;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
        SwitchSceneWithPlayModeEvent a2;
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        Callback callback = this.mCallback;
        e surfaceView = callback != null ? callback.getSurfaceView() : null;
        this.mLiveVideoClient = surfaceView;
        if (ZeusTransformUtils.instanceOf(surfaceView, SurfaceView.class)) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.preview_container, "id", "preview_container")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "preview_container");
            frameLayout.setVisibility(0);
            e eVar = this.mLiveVideoClient;
            if (eVar == null) {
                throw new u("null cannot be cast to non-null type android.view.SurfaceView");
            }
            ((SurfaceView) ZeusTransformUtils.preCheckCast(eVar, SurfaceView.class, "com.byted.broadcast.lite")).setZOrderOnTop(true);
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.preview_container, "id", "preview_container")), FrameLayout.class, "com.byted.broadcast.lite");
            e eVar2 = this.mLiveVideoClient;
            if (eVar2 == null) {
                throw new u("null cannot be cast to non-null type android.view.SurfaceView");
            }
            frameLayout2.addView((View) ZeusTransformUtils.preCheckCast((SurfaceView) ZeusTransformUtils.preCheckCast(eVar2, SurfaceView.class, "com.byted.broadcast.lite"), View.class, "com.byted.broadcast.lite"));
        }
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog$onViewCreated$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                InteractBeautyPreviewDialog.this.dismiss();
                InteractBeautyPreviewDialog.Callback mCallback = InteractBeautyPreviewDialog.this.getMCallback();
                if (mCallback != null) {
                    mCallback.onCancel();
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_confirm, "id", "tv_confirm")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog$onViewCreated$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                r<IVideoTalkRoomSubScene> r3;
                IVideoTalkRoomSubScene iVideoTalkRoomSubScene3;
                SwitchSceneWithPlayModeEvent a3;
                List<Integer> b2;
                r<IVideoTalkRoomSubScene> r4;
                IVideoTalkRoomSubScene iVideoTalkRoomSubScene4;
                SwitchSceneWithPlayModeEvent a4;
                InteractBeautyPreviewDialog.this.dismiss();
                InteractBeautyPreviewDialog.Callback mCallback = InteractBeautyPreviewDialog.this.getMCallback();
                if (mCallback != null) {
                    mCallback.onConfirm();
                }
                c<Boolean> cVar = b.gi;
                l.b(cVar, "LivePluginProperties.LIV…_BEAUTY_PREVIEW_HAS_SHOWN");
                cVar.setValue(true);
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
                RoomContext roomContext2 = roomContext;
                if (roomContext2 != null && (r4 = roomContext2.r()) != null && (iVideoTalkRoomSubScene4 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r4.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a4 = iVideoTalkRoomSubScene4.a()) != null) {
                    TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a4.getA()), (Integer) null, 4, (Object) null);
                }
                RoomContext roomContext3 = roomContext;
                if (roomContext3 != null && (r3 = roomContext3.r()) != null && (iVideoTalkRoomSubScene3 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r3.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a3 = iVideoTalkRoomSubScene3.a()) != null && (b2 = a3.b()) != null) {
                    if ((b2.contains(1) ? b2 : null) != null) {
                        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("play_type", "video_friend");
                    }
                }
                h.a().a("livesdk_guest_connection_user_camera_start", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        if (roomContext != null && (r2 = roomContext.r()) != null && (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a2 = iVideoTalkRoomSubScene2.a()) != null) {
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a2.getA()), (Integer) null, 4, (Object) null);
        }
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene.a()) != null && (b = a.b()) != null) {
            if ((b.contains(1) ? b : null) != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("play_type", "video_friend");
            }
        }
        h.a().a("livesdk_guest_connection_user_beauty_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public void onDetach() {
        super.onDetach();
        e eVar = this.mLiveVideoClient;
        if (eVar != null) {
            eVar.f();
        }
    }
}
