package com.bytedance.android.live.liveinteract.videotalk;

import android.os.Bundle;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.k;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DiffCallBack.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/DiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "mOldDatas", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mNewDatas", "(Ljava/util/List;Ljava/util/List;)V", "getMNewDatas", "()Ljava/util/List;", "setMNewDatas", "(Ljava/util/List;)V", "getMOldDatas", "setMOldDatas", "areContentsTheSame", "", "oldItemPosition", "", "newItemPosition", "areItemsTheSame", "getChangePayload", "", "getNewListSize", "getOldListSize", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DiffCallBack extends DiffUtil.Callback {
    public static final String PAYLOAD_KEY_AVATAR_MEDIUM = "avatar_medium";
    public static final String PAYLOAD_KEY_FAN_TICKET = "fan_ticket";
    public static final String PAYLOAD_KEY_LOCK_STATUS = "lock_status";
    public static final String PAYLOAD_KEY_MEDIA_TYPE = "media_type";
    public static final String PAYLOAD_KEY_SILENCE_STATUS = "silence_status";
    public static final String PAYLOAD_KEY_USER_ADMIN_STATUS = "user_attr";
    private List<? extends d> mNewDatas;
    private List<? extends d> mOldDatas;

    public DiffCallBack(List<? extends d> list, List<? extends d> list2) {
        List<? extends d> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<? extends d> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        l.d(list3, "mOldDatas");
        l.d(list4, "mNewDatas");
        this.mOldDatas = list3;
        this.mNewDatas = list4;
    }

    public final List<d> getMNewDatas() {
        return this.mNewDatas;
    }

    public final List<d> getMOldDatas() {
        return this.mOldDatas;
    }

    public final void setMNewDatas(List<? extends d> list) {
        List<? extends d> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.mNewDatas = list2;
    }

    public final void setMOldDatas(List<? extends d> list) {
        List<? extends d> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.mOldDatas = list2;
    }

    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        User a;
        User a2;
        List<? extends d> list = this.mOldDatas;
        String str = null;
        d dVar = list != null ? (d) ZeusTransformUtils.preCheckCast(list.get(oldItemPosition), d.class, "com.byted.broadcast.lite") : null;
        List<? extends d> list2 = this.mNewDatas;
        d dVar2 = list2 != null ? (d) ZeusTransformUtils.preCheckCast(list2.get(newItemPosition), d.class, "com.byted.broadcast.lite") : null;
        String id = (dVar == null || (a2 = dVar.a()) == null) ? null : a2.getId();
        if (dVar2 != null && (a = dVar2.a()) != null) {
            str = a.getId();
        }
        return !(l.a(id, str) ^ true);
    }

    public int getOldListSize() {
        return this.mOldDatas.size();
    }

    public int getNewListSize() {
        return this.mNewDatas.size();
    }

    public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
        boolean z;
        User a;
        k userAttr;
        User a2;
        k userAttr2;
        User a3;
        User a4;
        User a5;
        ImageModel avatarMedium;
        User a6;
        List<? extends d> list = this.mOldDatas;
        d dVar = list != null ? (d) ZeusTransformUtils.preCheckCast(list.get(oldItemPosition), d.class, "com.byted.broadcast.lite") : null;
        List<? extends d> list2 = this.mNewDatas;
        d dVar2 = list2 != null ? (d) ZeusTransformUtils.preCheckCast(list2.get(newItemPosition), d.class, "com.byted.broadcast.lite") : null;
        if (dVar == null || (a5 = dVar.a()) == null || (avatarMedium = a5.getAvatarMedium()) == null) {
            z = false;
        } else {
            z = avatarMedium.equalsOnlyUri((dVar2 == null || (a6 = dVar2.a()) == null) ? null : a6.getAvatarMedium());
        }
        if (!l.a((dVar == null || (a4 = dVar.a()) == null) ? null : a4.getId(), (dVar2 == null || (a3 = dVar2.a()) == null) ? null : a3.getId()) || !z) {
            return false;
        }
        if (!l.a(dVar != null ? Long.valueOf(dVar.c()) : null, dVar2 != null ? Long.valueOf(dVar2.c()) : null)) {
            return false;
        }
        if (!l.a(dVar != null ? Integer.valueOf(dVar.y) : null, dVar2 != null ? Integer.valueOf(dVar2.y) : null)) {
            return false;
        }
        if (!l.a(dVar != null ? Integer.valueOf(dVar.d) : null, dVar2 != null ? Integer.valueOf(dVar2.d) : null)) {
            return false;
        }
        if (l.a((dVar == null || (a2 = dVar.a()) == null || (userAttr2 = a2.getUserAttr()) == null) ? null : Boolean.valueOf(userAttr2.b()), (dVar2 == null || (a = dVar2.a()) == null || (userAttr = a.getUserAttr()) == null) ? null : Boolean.valueOf(userAttr.b()))) {
            return l.a(dVar != null ? Integer.valueOf(dVar.z) : null, dVar2 != null ? Integer.valueOf(dVar2.z) : null);
        }
        return false;
    }

    public Object getChangePayload(int oldItemPosition, int newItemPosition) {
        boolean z;
        k userAttr;
        k userAttr2;
        ImageModel avatarMedium;
        Bundle bundle = new Bundle();
        d dVar = (d) ZeusTransformUtils.preCheckCast(this.mOldDatas.get(oldItemPosition), d.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.preCheckCast(this.mNewDatas.get(newItemPosition), d.class, "com.byted.broadcast.lite");
        if (dVar.z != dVar2.z) {
            bundle.putInt(PAYLOAD_KEY_LOCK_STATUS, dVar2.z);
        }
        if (dVar.c() != dVar2.c()) {
            bundle.putLong(PAYLOAD_KEY_FAN_TICKET, dVar2.c());
        }
        if (dVar.y != dVar2.y) {
            bundle.putInt(PAYLOAD_KEY_MEDIA_TYPE, dVar2.y);
        }
        if (dVar.d != dVar2.d) {
            bundle.putInt(PAYLOAD_KEY_SILENCE_STATUS, dVar2.d);
        }
        User a = dVar.a();
        Boolean bool = null;
        if (a == null || (avatarMedium = a.getAvatarMedium()) == null) {
            z = false;
        } else {
            User a2 = dVar2.a();
            z = avatarMedium.equalsOnlyUri(a2 != null ? a2.getAvatarMedium() : null);
        }
        if (!z) {
            bundle.putInt(PAYLOAD_KEY_AVATAR_MEDIUM, 1);
        }
        User a3 = dVar2.a();
        Boolean valueOf = (a3 == null || (userAttr2 = a3.getUserAttr()) == null) ? null : Boolean.valueOf(userAttr2.b());
        User a4 = dVar.a();
        if (a4 != null && (userAttr = a4.getUserAttr()) != null) {
            bool = Boolean.valueOf(userAttr.b());
        }
        if (!l.a(valueOf, bool)) {
            bundle.putBoolean(PAYLOAD_KEY_USER_ADMIN_STATUS, true);
        }
        return bundle;
    }
}
