package com.bytedance.android.livesdk.official;

import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.chatroom.utils.t;
import com.bytedance.android.livesdk.message.model.cz;
import com.bytedance.android.livesdk.rank.e;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.a.b;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class OfficialInfoWidget extends LiveRecyclableWidget implements Observer<d>, e, g {
    private HSImageView a;
    private TextView b;
    private TextView c;
    private n<e> e;
    private Room f;
    private com.ss.ugc.live.b.a.c.d g;
    private String h;
    private boolean d = false;
    private String i = IHostAction.IBeautyValueChangeService.GENDER_MALE;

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

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_official_head, "id", "douyin_official_head")), HSImageView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_official_name, "id", "douyin_official_name")), TextView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_official_subname, "id", "douyin_official_subname")), TextView.class, "com.byted.broadcast.lite");
        this.e = t.b();
    }

    public void b(Object[] objArr) {
        this.f = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.g = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        Room room = this.f;
        if (room == null || room.getOwner() == null) {
            return;
        }
        com.ss.ugc.live.b.a.c.d dVar = this.g;
        if (dVar != null) {
            dVar.a(MessageType.OFFICIAL_ROOM_MESSAGE.getIntType(), this);
        }
        l.a(this.a, this.f.getOwner().getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        UIUtils.setText(this.b, this.f.getOwner().getNickName());
    }

    public void a_() {
        n<e> nVar = this.e;
        if (nVar != null) {
            nVar.detachView();
        }
        com.ss.ugc.live.b.a.c.d dVar = this.g;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_douyin_official_info_widget, "layout", "ttlive_douyin_official_info_widget");
    }

    public void a(int i, String str) {
        b(i, str, str);
    }

    private void b(int i, String str, String str2) {
        if (isViewValid()) {
            if (TextUtils.isEmpty(str)) {
                str = this.h;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = this.i;
            }
            if (this.d || this.c == null || i < 0) {
                return;
            }
            if (this.dataCenter != null) {
                this.dataCenter.a("data_member_count", Integer.valueOf(i));
                this.dataCenter.a("data_member_count_str", str);
            }
            this.h = str;
            this.i = str2;
            UIUtils.setText(this.c, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_douyin_official_subname, "string", "ttlive_douyin_official_subname"), new Object[]{str}));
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

    public void onMessage(b bVar) {
        OfficialRoomInfo a;
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (bVar2.getIntType() == MessageType.OFFICIAL_ROOM_MESSAGE.getIntType() && ZeusTransformUtils.instanceOf(bVar2, cz.class) && (a = ((cz) ZeusTransformUtils.preCheckCast(bVar2, cz.class, "com.byted.broadcast.lite")).a()) != null) {
            if (this.dataCenter != null) {
                this.dataCenter.a("data_official_room_info", a);
            }
            if (a.isUseServerSubtitle) {
                this.d = true;
                UIUtils.setText(this.c, a.serverSubtitle);
            } else {
                this.d = false;
                UIUtils.setText(this.c, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_douyin_official_subname, "string", "ttlive_douyin_official_subname"), new Object[]{this.h}));
            }
        }
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_keyboard_status_douyin")) {
            UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
        }
    }
}
