package com.bytedance.android.livesdk.official.feed;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.event.bh;
import com.bytedance.android.livesdk.message.model.dm;
import com.bytedance.android.livesdk.official.feed.helper.RecommendUiHelper;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;

/* compiled from: OfficialActivityDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends LiveDialogFragment {
    private boolean b;
    private boolean c;
    private com.bytedance.ies.sdk.widgets.a d;
    private List<Object> e;
    private dm f;
    private int a = 1;
    private final CompositeDisposable g = new CompositeDisposable();

    public static c a(boolean z) {
        c cVar = new c();
        cVar.c = z;
        cVar.a = 1;
        cVar.setVertical(z);
        return cVar;
    }

    public static c a(boolean z, List<Object> list, com.bytedance.ies.sdk.widgets.a aVar) {
        List<Object> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        c cVar = new c();
        cVar.e = list2;
        cVar.c = z;
        cVar.a = 2;
        cVar.d = aVar;
        cVar.setVertical(z);
        return cVar;
    }

    public static c a(boolean z, dm dmVar, com.bytedance.ies.sdk.widgets.a aVar) {
        c cVar = new c();
        cVar.f = dmVar;
        cVar.c = z;
        cVar.a = 2;
        cVar.d = aVar;
        cVar.setVertical(z);
        return cVar;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle bundle) {
        int i;
        String str;
        super.onCreate(bundle);
        if (this.c) {
            i = R.style.ttlive_CommonBottomDialog;
            str = "ttlive_CommonBottomDialog";
        } else {
            i = R.style.ttlivebase_ttlive_recommend_user_dialog_landscape;
            str = "ttlivebase_ttlive_recommend_user_dialog_landscape";
        }
        setStyle(1, ZeusTransformUtils.mapRes(i, "style", str));
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        if (onCreateDialog != null && (window = onCreateDialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
            a(window);
        }
        return onCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(bundle);
    }

    private void a(View view) {
        int i;
        String str;
        if (this.a == 2) {
            if (this.c) {
                i = R.drawable.ttlive_bg_dialog_recommend_official_activity_top;
                str = "ttlive_bg_dialog_recommend_official_activity_top";
            } else {
                i = R.drawable.ttlive_recommend_user_land_bg;
                str = "ttlive_recommend_user_land_bg";
            }
            view.setBackgroundResource(ZeusTransformUtils.mapRes(i, "drawable", str));
            return;
        }
        view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_dialog_official_activity_top, "drawable", "ttlive_bg_dialog_official_activity_top"));
    }

    private void a(Window window) {
        if (window != null) {
            if (!this.c) {
                b(window);
            } else {
                c(window);
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
        }
    }

    private void b(Window window) {
        if (this.a == 2 && !this.c) {
            window.setGravity(8388613);
            window.setLayout(an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_recommend_horizontal_user_height, "dimen", "ttlive_recommend_horizontal_user_height")), UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_recommend_user_margin_top, "dimen", "ttlive_recommend_user_margin_top")));
        } else {
            window.setGravity(8388613);
            window.setLayout(-2, -1);
        }
    }

    private void c(Window window) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.d.b("data_abs_bottom_to_video_height", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        Logger.d("OfficialActivityDialog", "absBottomToVideoHeight: " + intValue);
        window.setGravity(80);
        if (this.a == 2 && this.c) {
            window.setLayout(-1, RecommendUiHelper.a(this.f, intValue));
        } else {
            window.setLayout(-1, -2);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_official_activity_layout, "layout", "ttlive_dialog_official_activity_layout"), viewGroup, false, "com.byted.broadcast.lite");
        a(inflate);
        this.b = true;
        a(com.bytedance.android.livesdk.official.feed.a.c.class);
        a(com.bytedance.android.livesdk.official.feed.a.b.class);
        a(com.bytedance.android.livesdk.official.feed.a.a.class);
        a(bh.class);
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle bundle) {
        Fragment a;
        super.onViewCreated(view, bundle);
        if (this.a == 1) {
            a = com.bytedance.android.livesdk.official.feed.b.a.a();
        } else {
            a = com.bytedance.android.livesdk.official.feed.b.b.a(this.d, this.f, this.c);
        }
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        beginTransaction.replace(ZeusTransformUtils.mapRes(R.id.fr_container, "id", "fr_container"), a);
        beginTransaction.commitAllowingStateLoss();
    }

    private <T> void a(Class<T> cls) {
        this.g.add(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.-$$Lambda$c$uytqcyv3ISZlp1lqz_cQV0-Vsv8
            public final void accept(Object obj) {
                c.this.a(obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) throws Exception {
        if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.livesdk.official.feed.a.c.class)) {
            a((com.bytedance.android.livesdk.official.feed.a.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.official.feed.a.c.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.livesdk.official.feed.a.b.class)) {
            a((com.bytedance.android.livesdk.official.feed.a.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.official.feed.a.b.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.livesdk.official.feed.a.a.class)) {
            a((com.bytedance.android.livesdk.official.feed.a.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.official.feed.a.a.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(obj, bh.class)) {
            a((bh) ZeusTransformUtils.preCheckCast(obj, bh.class, "com.byted.broadcast.lite"));
        }
    }

    private void a(com.bytedance.android.livesdk.official.feed.a.a aVar) {
        if (!this.b || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || aVar == null || !aVar.a()) {
            return;
        }
        dismiss();
    }

    private void a(bh bhVar) {
        if (!this.b || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || bhVar == null) {
            return;
        }
        dismiss();
    }

    private void a(com.bytedance.android.livesdk.official.feed.a.c cVar) {
        Room room;
        if (!this.b || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || (room = cVar.a) == null || !room.isPullUrlValid()) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_no_network, "string", "ttlive_live_no_network"));
            return;
        }
        dismiss();
        Bundle buildRoomArgs = ArgumentsBuilder.buildRoomArgs(room);
        buildRoomArgs.putString("enter_method", cVar.c == 1 ? "live_cell" : "video_cell");
        if (cVar.b != null) {
            buildRoomArgs.putLongArray("live.intent.extra.ENTER_ROOM_IDS", cVar.b);
        }
        if (room.getOwner() != null) {
            buildRoomArgs.putString("anchor_id", room.getOwnerUserId());
        }
        buildRoomArgs.putLong("from_room_id", room.getId());
        buildRoomArgs.putString("enter_from_merge", "official_room");
        com.bytedance.android.livesdk.ak.a.a().a(new JumpToOtherRoomEvent(room.getId(), "official_room", buildRoomArgs));
    }

    private void a(com.bytedance.android.livesdk.official.feed.a.b bVar) {
        d dVar;
        User user;
        Room room;
        if (!this.b || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || (dVar = bVar.a) == null) {
            return;
        }
        if (dVar.a != 1) {
            if (dVar.a != 2 || (user = dVar.c) == null) {
                return;
            }
            HashMap hashMap = new HashMap(1);
            hashMap.put("sec_user_id", user.getSecUid());
            hashMap.put("click_user_position", "anchor_recommend");
            hashMap.put("source", "anchor_recommend");
            hashMap.put("is_from_recommend_dialog", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            h.k().i().showUserProfile(user.getId(), "half", hashMap, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            return;
        }
        Room room2 = dVar.b;
        if (room2 == null) {
            return;
        }
        Bundle buildRoomArgs = ArgumentsBuilder.buildRoomArgs(room2);
        buildRoomArgs.putString("enter_method", bVar.c == 1 ? "live_cell" : "anchor_recommend");
        if (bVar.b != null) {
            buildRoomArgs.putLongArray("live.intent.extra.ENTER_ROOM_IDS", bVar.b);
        }
        if (room2.getOwner() != null) {
            buildRoomArgs.putString("anchor_id", room2.getOwnerUserId());
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.d;
        if (aVar != null && (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")) != null) {
            buildRoomArgs.putLong("from_room_id", room.getId());
        }
        buildRoomArgs.putString("enter_from_merge", "live_detail");
        buildRoomArgs.putInt("back_source", 5);
        com.bytedance.android.livesdk.chatroom.helper.a.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.d, buildRoomArgs);
        com.bytedance.android.livesdk.ak.a.a().a(new JumpToOtherRoomEvent(room2.getId(), "live_detail", buildRoomArgs));
        try {
            dismissAllowingStateLoss();
        } catch (Throwable th) {
            Logger.e(th.toString());
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.b = false;
        this.g.clear();
    }
}
