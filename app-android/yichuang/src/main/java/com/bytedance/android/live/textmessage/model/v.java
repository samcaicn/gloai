package com.bytedance.android.live.textmessage.model;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.textmessage.a;
import com.bytedance.android.livesdk.message.model.dr;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RoomRichChatActionMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class v extends a<dr> {
    private static final String[] a = {IHostAction.IBeautyValueChangeService.GENDER_FEMALE, IHostAction.IBeautyValueChangeService.GENDER_ALL, "3", "4", "5", "6", "7", "9", "cmd_pk_mvp_show_list", "cmd_show_gift_task_info", "cmd_show_steal_tower_info"};
    private final boolean h;

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a, com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return null;
    }

    public v(dr drVar) {
        super(drVar);
        boolean z = false;
        int i = 0;
        while (true) {
            String[] strArr = a;
            if (i >= strArr.length) {
                break;
            }
            if (TextUtils.equals(strArr[i], drVar.i())) {
                z = true;
                break;
            }
            i++;
        }
        this.h = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public ImageModel k() {
        return ((dr) ZeusTransformUtils.preCheckCast(this.b, dr.class, "com.byted.broadcast.lite")).g();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public int l() {
        return ((dr) ZeusTransformUtils.preCheckCast(this.b, dr.class, "com.byted.broadcast.lite")).b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public ImageModel o() {
        return ((dr) ZeusTransformUtils.preCheckCast(this.b, dr.class, "com.byted.broadcast.lite")).a();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        CharSequence c = ((dr) ZeusTransformUtils.preCheckCast(this.b, dr.class, "com.byted.broadcast.lite")).c();
        if (!TextUtils.isEmpty(c) && ZeusTransformUtils.instanceOf(c, Spannable.class)) {
            return (Spannable) ZeusTransformUtils.preCheckCast(c, Spannable.class, "com.byted.broadcast.lite");
        }
        return new SpannableString(((dr) ZeusTransformUtils.preCheckCast(this.b, dr.class, "com.byted.broadcast.lite")).e());
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a, com.bytedance.android.livesdk.chatroom.textmessage.b
    public String m() {
        return ((dr) ZeusTransformUtils.preCheckCast(this.b, dr.class, "com.byted.broadcast.lite")).f();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public ImageModel p() {
        return ((dr) ZeusTransformUtils.preCheckCast(this.b, dr.class, "com.byted.broadcast.lite")).d();
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public boolean n() {
        return this.h;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.a
    public void a(Context context, Room room) {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.textmessage.b.a((dr) ZeusTransformUtils.preCheckCast(this.b, dr.class, "com.byted.broadcast.lite")));
    }
}
