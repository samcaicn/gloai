package com.bytedance.android.livesdk.interactivity.api;

import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.interactivity.api.comment.ICommentWidget;
import com.bytedance.android.livesdk.interactivity.api.comment.audio.ILiveAudioCommentDialog;
import com.bytedance.android.livesdk.interactivity.comment.CommentWidget;
import com.bytedance.android.livesdk.interactivity.comment.LandscapeCommentWidget;
import com.bytedance.android.livesdk.interactivity.comment.audio.LiveAudioCommentDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CommentService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements ICommentService {
    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public Class<? extends ICommentWidget> getCommentWidgetClass() {
        return CommentWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public Class<? extends ICommentWidget> getLandScapeCommentWidgetClass() {
        return LandscapeCommentWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public ILiveAudioCommentDialog createAudioCommentDialog(Context context, Room room, DialogInterface.OnDismissListener onDismissListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
        LiveAudioCommentDialog liveAudioCommentDialog = new LiveAudioCommentDialog(context2, room);
        liveAudioCommentDialog.setOnDismissListener(onDismissListener2);
        return liveAudioCommentDialog;
    }
}
