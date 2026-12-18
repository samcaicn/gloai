package com.bytedance.android.livesdk.broadcast.watchuser;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ak;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.broadcast.OpenTransparentHybridActivity;
import com.bytedance.android.livesdk.broadcast.watchuser.a_.b;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.rank.e;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BroadcastWatchUserWidget extends LiveRecyclableWidget implements e, WeakHandler.IHandler {
    private static final String a = "com.bytedance.android.livesdk.broadcast.watchuser.BroadcastWatchUserWidget";
    private Room b;
    private a c;
    private com.bytedance.android.livesdk.broadcast.watchuser.a_.a e;
    private RecyclerView f;
    private TextView d = null;
    private int g = 0;

    public void a(Exception exc) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    public void handleMsg(Message message) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.open_broadcast_watch_user, "layout", "open_broadcast_watch_user");
    }

    public void a(Object... objArr) {
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_user_count, "id", "tv_user_count")), TextView.class, "com.byted.broadcast.lite");
        this.f = (RecyclerView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.watch_user_list_view, "id", "watch_user_list_view")), RecyclerView.class, "com.byted.broadcast.lite");
        SSLinearLayoutManager sSLinearLayoutManager = new SSLinearLayoutManager(this.context, 0, false);
        this.e = new b(this.context, this.f);
        this.f.setLayoutManager(sSLinearLayoutManager);
        this.f.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f.setAdapter(this.e);
        UIUtils.setClickListener(true, this.contentView, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.broadcast.watchuser.-$$Lambda$BroadcastWatchUserWidget$Owoam1q1t3loPLUlOvzgz4AhbGY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BroadcastWatchUserWidget.this.a(view);
            }
        });
        this.f.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (ak.a()) {
            if (this.b.getTobLiteStatus() == 2) {
                OpenTransparentHybridActivity.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.b, this.g);
            } else if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
                OpenTransparentHybridActivity.a.a((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), this.b, null, this.g);
            }
        }
    }

    public void b(Object... objArr) {
        this.c = new a();
        b(0, IHostAction.IBeautyValueChangeService.GENDER_MALE);
        this.c.a2((e) this);
        this.b = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.e.a(true);
        this.e.a(this.dataCenter);
        this.c.a(((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_BROADCAST_USE_ENTER_COUNT.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        Room room = this.b;
        if (room != null && room.getStats() != null) {
            this.c.a(Pair.create(Integer.valueOf(this.b.getStats().getTotalUser()), this.b.getStats().getTotalUserStr()));
        }
        Room room2 = this.b;
        if (room2 == null || room2.getOwner() == null) {
            return;
        }
        this.c.a(this.b.getId(), this.b.getOwner().getId(), 18);
    }

    public void a_() {
        this.c.detachView();
        this.e.a();
    }

    public void onResume() {
        super.onResume();
    }

    public void onPause() {
        super.onPause();
    }

    public void a(List<com.bytedance.android.livesdk.rank.model.a> list, List<com.bytedance.android.livesdk.rank.model.a> list2) {
        List<com.bytedance.android.livesdk.rank.model.a> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<com.bytedance.android.livesdk.rank.model.a> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        Log.e("Demo---", "onUserListRefresh: seats=" + list3 + "; userList=" + list4);
        if (!isViewValid() || list4 == null) {
            return;
        }
        b(list3, list4);
        if (!CollectionUtils.isEmpty(list3)) {
            for (int i = 0; i < list3.size(); i++) {
                ((com.bytedance.android.livesdk.rank.model.a) ZeusTransformUtils.preCheckCast(list3.get(i), com.bytedance.android.livesdk.rank.model.a.class, "com.byted.broadcast.lite")).a(true);
                list4.add(i, list3.get(i));
            }
        }
        this.e.a(list4.subList(0, Math.min(list4.size(), 3)));
        this.f.post(new Runnable() { // from class: com.bytedance.android.livesdk.broadcast.watchuser.-$$Lambda$BroadcastWatchUserWidget$wc6-c2_4CLtr7dyAITibse-wdUI
            @Override // java.lang.Runnable
            public final void run() {
                BroadcastWatchUserWidget.this.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        if (isViewValid() && ZeusTransformUtils.instanceOf(this.f.getLayoutManager(), LinearLayoutManager.class)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(this.f.getLayoutManager(), LinearLayoutManager.class, "com.byted.broadcast.lite");
            if (((LinearLayoutManager) ZeusTransformUtils.preCheckCast(this.f.getLayoutManager(), LinearLayoutManager.class, "com.byted.broadcast.lite")).getStackFromEnd()) {
                linearLayoutManager.setStackFromEnd(false);
                this.f.requestLayout();
            }
        }
    }

    private void b(List<com.bytedance.android.livesdk.rank.model.a> list, List<com.bytedance.android.livesdk.rank.model.a> list2) {
        this.f.setVisibility(!CollectionUtils.isEmpty((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")) || !CollectionUtils.isEmpty((List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite")) ? 0 : 8);
    }

    public void a(int i, String str) {
        b(i, str, str);
    }

    public void a(boolean z, long j, String str, String str2, int i) {
        com.bytedance.android.livesdk.broadcast.watchuser.a_.a aVar;
        if (isViewValid()) {
            com.bytedance.android.live.core.b_.a.c(a, "onNewUserCountAdapter  isHidden : " + z + "  realCount :  " + j + " middleStr :  " + str);
            this.g = (int) j;
            this.d.setText(str);
            this.dataCenter.a("data_member_count", Integer.valueOf(this.g));
            if (j != 0 || (aVar = this.e) == null) {
                return;
            }
            aVar.a();
        }
    }

    private void b(int i, String str, String str2) {
        com.bytedance.android.livesdk.broadcast.watchuser.a_.a aVar;
        if (isViewValid()) {
            if (TextUtils.isEmpty(str)) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            this.dataCenter.a("data_member_count", Integer.valueOf(i));
            if (TextUtils.isEmpty(str2)) {
                str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            this.dataCenter.a("data_member_count_str", str2);
            this.g = i;
            b(i, str);
            if (i != 0 || (aVar = this.e) == null) {
                return;
            }
            aVar.a();
        }
    }

    public void a(int i, String str, String str2) {
        boolean z = false;
        if (this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            z = true;
        }
        b(i, z ? str2 : str, str);
        if (this.dataCenter == null || TextUtils.isEmpty(str2)) {
            return;
        }
        this.dataCenter.a("data_exact_member_count_str", str2);
    }

    private void b(int i, String str) {
        this.d.setText(str);
    }
}
