package com.bytedance.android.livehostapi.business.depend.notification;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: NotificationData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/notification/NotificationData;", "", "roomCover", "Landroid/graphics/Bitmap;", "roomTitle", "", "anchorNickname", "isPlaying", "", "contentIntent", "Landroid/app/PendingIntent;", "playActionIntent", "channelId", "pauseCancelNotificationActionIntent", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;ZLandroid/app/PendingIntent;Landroid/app/PendingIntent;Ljava/lang/String;Landroid/app/PendingIntent;)V", "getAnchorNickname", "()Ljava/lang/String;", "getChannelId", "getContentIntent", "()Landroid/app/PendingIntent;", "()Z", "getPauseCancelNotificationActionIntent", "getPlayActionIntent", "getRoomCover", "()Landroid/graphics/Bitmap;", "getRoomTitle", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NotificationData {
    private final String anchorNickname;
    private final String channelId;
    private final PendingIntent contentIntent;
    private final boolean isPlaying;
    private final PendingIntent pauseCancelNotificationActionIntent;
    private final PendingIntent playActionIntent;
    private final Bitmap roomCover;
    private final String roomTitle;

    public NotificationData(Bitmap bitmap, String str, String str2, boolean z, PendingIntent pendingIntent, PendingIntent pendingIntent2, String str3, PendingIntent pendingIntent3) {
        l.d(pendingIntent, "contentIntent");
        l.d(str3, "channelId");
        this.roomCover = bitmap;
        this.roomTitle = str;
        this.anchorNickname = str2;
        this.isPlaying = z;
        this.contentIntent = pendingIntent;
        this.playActionIntent = pendingIntent2;
        this.channelId = str3;
        this.pauseCancelNotificationActionIntent = pendingIntent3;
    }

    public final Bitmap getRoomCover() {
        return this.roomCover;
    }

    public final String getRoomTitle() {
        return this.roomTitle;
    }

    public final String getAnchorNickname() {
        return this.anchorNickname;
    }

    /* renamed from: isPlaying, reason: from getter */
    public final boolean getIsPlaying() {
        return this.isPlaying;
    }

    public final PendingIntent getContentIntent() {
        return this.contentIntent;
    }

    public final PendingIntent getPlayActionIntent() {
        return this.playActionIntent;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public /* synthetic */ NotificationData(Bitmap bitmap, String str, String str2, boolean z, PendingIntent pendingIntent, PendingIntent pendingIntent2, String str3, PendingIntent pendingIntent3, int i, g gVar) {
        this(bitmap, str, str2, z, pendingIntent, pendingIntent2, str3, (i & 128) != 0 ? (PendingIntent) ZeusTransformUtils.preCheckCast((Object) null, PendingIntent.class, "com.byted.broadcast.lite") : pendingIntent3);
    }

    public final PendingIntent getPauseCancelNotificationActionIntent() {
        return this.pauseCancelNotificationActionIntent;
    }
}
