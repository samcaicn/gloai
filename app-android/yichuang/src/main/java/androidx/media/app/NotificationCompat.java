package androidx.media.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.core.app.BundleCompat;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.core.app.NotificationCompat;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class NotificationCompat {
    private NotificationCompat() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class MediaStyle extends NotificationCompat.Style {
        private static final int MAX_MEDIA_BUTTONS = 5;
        private static final int MAX_MEDIA_BUTTONS_IN_COMPACT = 3;
        int[] mActionsToShowInCompact = null;
        PendingIntent mCancelButtonIntent;
        boolean mShowCancelButton;
        MediaSessionCompat.Token mToken;

        public static MediaSessionCompat.Token getMediaSession(Notification notification) {
            Bundle extras = androidx.core.app.NotificationCompat.getExtras(notification);
            if (extras == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                Parcelable parcelable = extras.getParcelable(androidx.core.app.NotificationCompat.EXTRA_MEDIA_SESSION);
                if (parcelable != null) {
                    return MediaSessionCompat.Token.fromToken(parcelable);
                }
                return null;
            }
            IBinder binder = BundleCompat.getBinder(extras, androidx.core.app.NotificationCompat.EXTRA_MEDIA_SESSION);
            if (binder == null) {
                return null;
            }
            Parcel obtain = Parcel.obtain();
            obtain.writeStrongBinder(binder);
            obtain.setDataPosition(0);
            MediaSessionCompat.Token token = (MediaSessionCompat.Token) ZeusTransformUtils.preCheckCast(MediaSessionCompat.Token.CREATOR.createFromParcel(obtain), MediaSessionCompat.Token.class, "com.byted.broadcast.lite");
            obtain.recycle();
            return token;
        }

        public MediaStyle() {
        }

        public MediaStyle(NotificationCompat.Builder builder) {
            setBuilder(builder);
        }

        public MediaStyle setShowActionsInCompactView(int... iArr) {
            this.mActionsToShowInCompact = iArr;
            return this;
        }

        public MediaStyle setMediaSession(MediaSessionCompat.Token token) {
            this.mToken = token;
            return this;
        }

        public MediaStyle setShowCancelButton(boolean z) {
            if (Build.VERSION.SDK_INT < 21) {
                this.mShowCancelButton = z;
            }
            return this;
        }

        public MediaStyle setCancelButtonIntent(PendingIntent pendingIntent) {
            this.mCancelButtonIntent = pendingIntent;
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void apply(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor2 = (NotificationBuilderWithBuilderAccessor) ZeusTransformUtils.wrapperContextForParams(notificationBuilderWithBuilderAccessor, NotificationBuilderWithBuilderAccessor.class, "com.byted.broadcast.lite");
            if (Build.VERSION.SDK_INT >= 21) {
                notificationBuilderWithBuilderAccessor2.getBuilder().setStyle(fillInMediaStyle(new Notification.MediaStyle()));
            } else if (this.mShowCancelButton) {
                notificationBuilderWithBuilderAccessor2.getBuilder().setOngoing(true);
            }
        }

        Notification.MediaStyle fillInMediaStyle(Notification.MediaStyle mediaStyle) {
            int[] iArr = this.mActionsToShowInCompact;
            if (iArr != null) {
                mediaStyle.setShowActionsInCompactView(iArr);
            }
            MediaSessionCompat.Token token = this.mToken;
            if (token != null) {
                mediaStyle.setMediaSession((MediaSession.Token) ZeusTransformUtils.preCheckCast(token.getToken(), MediaSession.Token.class, "com.byted.broadcast.lite"));
            }
            return mediaStyle;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public RemoteViews makeContentView(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return generateContentView();
        }

        RemoteViews generateContentView() {
            RemoteViews applyStandardTemplate = applyStandardTemplate(false, getContentViewLayoutResource(), true);
            int size = this.mBuilder.mActions.size();
            int[] iArr = this.mActionsToShowInCompact;
            int min = iArr == null ? 0 : Math.min(iArr.length, 3);
            applyStandardTemplate.removeAllViews(ZeusTransformUtils.mapRes(R.id.media_actions, "id", "media_actions"));
            if (min > 0) {
                for (int i = 0; i < min; i++) {
                    if (i >= size) {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i), Integer.valueOf(size - 1)));
                    }
                    applyStandardTemplate.addView(ZeusTransformUtils.mapRes(R.id.media_actions, "id", "media_actions"), generateMediaActionButton((NotificationCompat.Action) ZeusTransformUtils.preCheckCast(this.mBuilder.mActions.get(this.mActionsToShowInCompact[i]), NotificationCompat.Action.class, "com.byted.broadcast.lite")));
                }
            }
            if (this.mShowCancelButton) {
                applyStandardTemplate.setViewVisibility(ZeusTransformUtils.mapRes(R.id.end_padder, "id", "end_padder"), 8);
                applyStandardTemplate.setViewVisibility(ZeusTransformUtils.mapRes(R.id.cancel_action, "id", "cancel_action"), 0);
                applyStandardTemplate.setOnClickPendingIntent(ZeusTransformUtils.mapRes(R.id.cancel_action, "id", "cancel_action"), this.mCancelButtonIntent);
                applyStandardTemplate.setInt(ZeusTransformUtils.mapRes(R.id.cancel_action, "id", "cancel_action"), "setAlpha", ZeusTransformUtils.getResources(this.mBuilder.mContext, "com.byted.broadcast.lite").getInteger(ZeusTransformUtils.mapRes(R.integer.cancel_button_image_alpha, "integer", "cancel_button_image_alpha")));
            } else {
                applyStandardTemplate.setViewVisibility(ZeusTransformUtils.mapRes(R.id.end_padder, "id", "end_padder"), 0);
                applyStandardTemplate.setViewVisibility(ZeusTransformUtils.mapRes(R.id.cancel_action, "id", "cancel_action"), 8);
            }
            return applyStandardTemplate;
        }

        private RemoteViews generateMediaActionButton(NotificationCompat.Action action) {
            boolean z = action.getActionIntent() == null;
            RemoteViews remoteViews = new RemoteViews(this.mBuilder.mContext.getPackageName(), ZeusTransformUtils.mapRes(R.layout.notification_media_action, "layout", "notification_media_action"));
            remoteViews.setImageViewResource(ZeusTransformUtils.mapRes(R.id.action0, "id", "action0"), action.getIcon());
            if (!z) {
                remoteViews.setOnClickPendingIntent(ZeusTransformUtils.mapRes(R.id.action0, "id", "action0"), action.getActionIntent());
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(ZeusTransformUtils.mapRes(R.id.action0, "id", "action0"), action.getTitle());
            }
            return remoteViews;
        }

        int getContentViewLayoutResource() {
            return ZeusTransformUtils.mapRes(R.layout.notification_template_media, "layout", "notification_template_media");
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public RemoteViews makeBigContentView(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return generateBigContentView();
        }

        RemoteViews generateBigContentView() {
            int min = Math.min(this.mBuilder.mActions.size(), 5);
            RemoteViews applyStandardTemplate = applyStandardTemplate(false, getBigContentViewLayoutResource(min), false);
            applyStandardTemplate.removeAllViews(ZeusTransformUtils.mapRes(R.id.media_actions, "id", "media_actions"));
            if (min > 0) {
                for (int i = 0; i < min; i++) {
                    applyStandardTemplate.addView(ZeusTransformUtils.mapRes(R.id.media_actions, "id", "media_actions"), generateMediaActionButton((NotificationCompat.Action) ZeusTransformUtils.preCheckCast(this.mBuilder.mActions.get(i), NotificationCompat.Action.class, "com.byted.broadcast.lite")));
                }
            }
            if (this.mShowCancelButton) {
                applyStandardTemplate.setViewVisibility(ZeusTransformUtils.mapRes(R.id.cancel_action, "id", "cancel_action"), 0);
                applyStandardTemplate.setInt(ZeusTransformUtils.mapRes(R.id.cancel_action, "id", "cancel_action"), "setAlpha", ZeusTransformUtils.getResources(this.mBuilder.mContext, "com.byted.broadcast.lite").getInteger(ZeusTransformUtils.mapRes(R.integer.cancel_button_image_alpha, "integer", "cancel_button_image_alpha")));
                applyStandardTemplate.setOnClickPendingIntent(ZeusTransformUtils.mapRes(R.id.cancel_action, "id", "cancel_action"), this.mCancelButtonIntent);
            } else {
                applyStandardTemplate.setViewVisibility(ZeusTransformUtils.mapRes(R.id.cancel_action, "id", "cancel_action"), 8);
            }
            return applyStandardTemplate;
        }

        int getBigContentViewLayoutResource(int i) {
            int i2;
            String str;
            if (i <= 3) {
                i2 = R.layout.notification_template_big_media_narrow;
                str = "notification_template_big_media_narrow";
            } else {
                i2 = R.layout.notification_template_big_media;
                str = "notification_template_big_media";
            }
            return ZeusTransformUtils.mapRes(i2, "layout", str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class DecoratedMediaCustomViewStyle extends MediaStyle {
        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        public void apply(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor2 = (NotificationBuilderWithBuilderAccessor) ZeusTransformUtils.wrapperContextForParams(notificationBuilderWithBuilderAccessor, NotificationBuilderWithBuilderAccessor.class, "com.byted.broadcast.lite");
            if (Build.VERSION.SDK_INT >= 24) {
                notificationBuilderWithBuilderAccessor2.getBuilder().setStyle(fillInMediaStyle(new Notification.DecoratedMediaCustomViewStyle()));
            } else {
                super.apply(notificationBuilderWithBuilderAccessor2);
            }
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        public RemoteViews makeContentView(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            boolean z = true;
            boolean z2 = this.mBuilder.getContentView() != null;
            if (Build.VERSION.SDK_INT >= 21) {
                if (!z2 && this.mBuilder.getBigContentView() == null) {
                    z = false;
                }
                if (z) {
                    RemoteViews generateContentView = generateContentView();
                    if (z2) {
                        buildIntoRemoteViews(generateContentView, this.mBuilder.getContentView());
                    }
                    setBackgroundColor(generateContentView);
                    return generateContentView;
                }
            } else {
                RemoteViews generateContentView2 = generateContentView();
                if (z2) {
                    buildIntoRemoteViews(generateContentView2, this.mBuilder.getContentView());
                    return generateContentView2;
                }
            }
            return null;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        int getContentViewLayoutResource() {
            return this.mBuilder.getContentView() != null ? ZeusTransformUtils.mapRes(R.layout.notification_template_media_custom, "layout", "notification_template_media_custom") : super.getContentViewLayoutResource();
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        public RemoteViews makeBigContentView(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            RemoteViews contentView;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.mBuilder.getBigContentView() != null) {
                contentView = this.mBuilder.getBigContentView();
            } else {
                contentView = this.mBuilder.getContentView();
            }
            if (contentView == null) {
                return null;
            }
            RemoteViews generateBigContentView = generateBigContentView();
            buildIntoRemoteViews(generateBigContentView, contentView);
            if (Build.VERSION.SDK_INT >= 21) {
                setBackgroundColor(generateBigContentView);
            }
            return generateBigContentView;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        int getBigContentViewLayoutResource(int i) {
            int i2;
            String str;
            if (i <= 3) {
                i2 = R.layout.notification_template_big_media_narrow_custom;
                str = "notification_template_big_media_narrow_custom";
            } else {
                i2 = R.layout.notification_template_big_media_custom;
                str = "notification_template_big_media_custom";
            }
            return ZeusTransformUtils.mapRes(i2, "layout", str);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public RemoteViews makeHeadsUpContentView(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            RemoteViews contentView;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.mBuilder.getHeadsUpContentView() != null) {
                contentView = this.mBuilder.getHeadsUpContentView();
            } else {
                contentView = this.mBuilder.getContentView();
            }
            if (contentView == null) {
                return null;
            }
            RemoteViews generateBigContentView = generateBigContentView();
            buildIntoRemoteViews(generateBigContentView, contentView);
            if (Build.VERSION.SDK_INT >= 21) {
                setBackgroundColor(generateBigContentView);
            }
            return generateBigContentView;
        }

        private void setBackgroundColor(RemoteViews remoteViews) {
            int color;
            if (this.mBuilder.getColor() != 0) {
                color = this.mBuilder.getColor();
            } else {
                color = ZeusTransformUtils.getResources(this.mBuilder.mContext, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.notification_material_background_media_default_color, "color", "notification_material_background_media_default_color"));
            }
            remoteViews.setInt(ZeusTransformUtils.mapRes(R.id.status_bar_latest_event_content, "id", "status_bar_latest_event_content"), "setBackgroundColor", color);
        }
    }
}
