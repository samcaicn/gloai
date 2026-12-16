package com.bytedance.android.live.textmessage.model;

import android.text.Spannable;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.message.model.db;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PortalTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class s extends b<db> {
    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public Spannable a() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(db dbVar) {
        super(dbVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        if (ZeusTransformUtils.instanceOf(((db) ZeusTransformUtils.preCheckCast(this.b, db.class, "com.byted.broadcast.lite")).i, db.c.class)) {
            return ((db.c) ZeusTransformUtils.preCheckCast(((db) ZeusTransformUtils.preCheckCast(this.b, db.class, "com.byted.broadcast.lite")).i, db.c.class, "com.byted.broadcast.lite")).a;
        }
        return null;
    }
}
