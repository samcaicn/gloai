package com.bytedance.android.livesdk.official;

import android.text.TextUtils;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.utils.t;
import com.bytedance.android.livesdk.rank.e;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class OfficialOnlineCountWidget extends LiveRecyclableWidget implements e {
    private TextView a;
    private n<e> b;
    private String c = IHostAction.IBeautyValueChangeService.GENDER_MALE;
    private String d = IHostAction.IBeautyValueChangeService.GENDER_MALE;

    public void a(Exception exc) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b.a.a(6, j_(), th.getStackTrace());
    }

    public void a(List<com.bytedance.android.livesdk.rank.model.a> list, List<com.bytedance.android.livesdk.rank.model.a> list2) {
    }

    public void a(boolean z, long j, String str, String str2, int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public void a(Object[] objArr) {
        this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_official_online_count_tv, "id", "douyin_official_online_count_tv")), TextView.class, "com.byted.broadcast.lite");
        this.b = t.b();
    }

    public void b(Object[] objArr) {
        n<e> nVar = this.b;
        if (nVar != null) {
            nVar.a((n<e>) this);
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (room == null) {
            return;
        }
        String userCountStr = room.getStats() == null ? "" : room.getStats().getUserCountStr();
        b(room.getUserCount(), userCountStr, userCountStr);
    }

    public void a_() {
        n<e> nVar = this.b;
        if (nVar != null) {
            nVar.detachView();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_douyin_official_online_count_widget, "layout", "ttlive_douyin_official_online_count_widget");
    }

    private void b(int i, String str, String str2) {
        if (isViewValid()) {
            if (TextUtils.isEmpty(str2)) {
                str2 = this.d;
            }
            this.dataCenter.a("data_member_count", Integer.valueOf(i));
            this.dataCenter.a("data_member_count_str", str2);
            a(str);
            this.c = str;
            this.d = str2;
        }
    }

    private void a(String str) {
        this.a.setText(str);
    }

    public void a(int i, String str) {
        if (i >= 0) {
            b(i, str, str);
        }
    }

    public void a(int i, String str, String str2) {
        boolean z = false;
        if (this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            z = true;
        }
        String str3 = z ? str2 : str;
        if (i >= 0) {
            if (TextUtils.isEmpty(str3)) {
                str3 = this.c;
            }
            b(i, str3, str);
            if (TextUtils.isEmpty(str2) || this.dataCenter == null) {
                return;
            }
            this.dataCenter.a("data_exact_member_count_str", str2);
        }
    }
}
