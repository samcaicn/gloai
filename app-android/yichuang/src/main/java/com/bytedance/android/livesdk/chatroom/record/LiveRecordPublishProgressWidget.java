package com.bytedance.android.livesdk.chatroom.record;

import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveRecordPublishProgressWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000fH\u0016J\u001f\u0010\u0010\u001a\u00020\n2\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\nH\u0002J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/record/LiveRecordPublishProgressWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatusListener;", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$RecordStatusChangeListener;", "()V", "tvContent", "Landroid/widget/TextView;", "getLayoutId", "", "hidePublishProgress", "", "onChange", "status", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$PublishStatus;", "progress", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRecordService$RecordStatus;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "showPublishProgress", "updatePublishVideoProgress", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRecordPublishProgressWidget extends LiveRecyclableWidget implements ILiveRecordService.PublishStatusListener, ILiveRecordService.RecordStatusChangeListener {
    public static final a a = new a(null);
    private TextView b;

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_publish_video_progress_tip, "layout", "ttlive_view_publish_video_progress_tip");
    }

    public void a(Object[] objArr) {
        this.b = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setVisibility(0);
        }
        c();
        com.bytedance.android.livesdk.al.h.k().j().addRecordStatsChangeListener((ILiveRecordService.RecordStatusChangeListener) ZeusTransformUtils.preCheckCast(this, ILiveRecordService.RecordStatusChangeListener.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.al.h.k().j().addPublishStatusListener((ILiveRecordService.PublishStatusListener) ZeusTransformUtils.preCheckCast(this, ILiveRecordService.PublishStatusListener.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        com.bytedance.android.livesdk.al.h.k().j().removePublishStatusListener((ILiveRecordService.PublishStatusListener) ZeusTransformUtils.preCheckCast(this, ILiveRecordService.PublishStatusListener.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.al.h.k().j().removeRecordStatsChangeListener((ILiveRecordService.RecordStatusChangeListener) ZeusTransformUtils.preCheckCast(this, ILiveRecordService.RecordStatusChangeListener.class, "com.byted.broadcast.lite"));
        View view = this.contentView;
        l.b(view, "contentView");
        view.setVisibility(8);
    }

    public void onChange(ILiveRecordService.PublishStatus status, int progress) {
        l.d(status, "status");
        int i = glide.a[status.ordinal()];
        if (i == 1) {
            b();
        } else if (i == 2) {
            c();
        } else if (i == 3) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_publish_success, "string", "ttlive_live_record_publish_success"));
            c();
        } else if (i == 4) {
            a(progress);
        }
        com.bytedance.android.live.core.b_.a.e("LiveRecordPublishProgressWidget", "publish video status:" + status.name() + " progress:" + progress);
    }

    public void onChange(ILiveRecordService.RecordStatus status) {
        l.d(status, "status");
        if (glide.b[status.ordinal()] == 1) {
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
    }

    private final void b() {
        View view = this.contentView;
        l.b(view, "contentView");
        view.setVisibility(0);
        TextView textView = this.b;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_publish_video_progress_tip, "string", "ttlive_publish_video_progress_tip"), new Object[]{0}), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final void c() {
        View view = this.contentView;
        l.b(view, "contentView");
        view.setVisibility(8);
        TextView textView = this.b;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_publish_video_progress_tip, "string", "ttlive_publish_video_progress_tip"), new Object[]{0}), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_publish_video_progress_tip, "string", "ttlive_publish_video_progress_tip"), new Object[]{Integer.valueOf(i)}), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveRecordPublishProgressWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/record/LiveRecordPublishProgressWidget$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
