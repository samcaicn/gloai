package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.action.instance.AudioTalkInviteAction;
import com.bytedance.android.livesdk.action.instance.VideoTalkInviteAction;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.w;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.viewmodel.CommonGuideViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;

/* compiled from: CommonGuideDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u001c\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u001a\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020'H\u0002J\u0012\u0010(\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010\u001fH\u0002J\u0018\u0010*\u001a\u00020\u00152\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/CommonGuideDialog;", "Lcom/bytedance/android/livesdk/common/BaseLiveDialog;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "viewModel", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel;)V", "guideButtonIv", "Lcom/bytedance/android/live/core/widget/HSImageView;", "guideButtonTv", "Landroid/widget/TextView;", "guideIcon", "guideSubTitleContainer", "Landroid/widget/LinearLayout;", "guideTitle", "message", "Lcom/bytedance/android/livesdk/message/model/CommonGuideMessage;", "getViewModel", "()Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel;", "bindData", "", "onClick", v.a, "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "parseText", "Landroid/text/Spannable;", "text", "Lcom/bytedance/android/livesdkapi/message/Text;", "updateButton", "buttonText", "buttonBg", "Lcom/bytedance/android/live/base/model/ImageModel;", "updateGuideIcon", "imageModel", "isRound", "", "updateGuideTitle", "titleText", "updateSubTitle", "subTitle", "", "Lcom/bytedance/android/livesdk/message/model/CommonGuideMessage$ComplexContent;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.widget.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommonGuideDialog extends com.bytedance.android.livesdk.common.c implements View.OnClickListener {
    private w a;
    private HSImageView b;
    private TextView c;
    private LinearLayout d;
    private TextView e;
    private HSImageView f;
    private final CommonGuideViewModel g;

    public CommonGuideDialog(Context context, CommonGuideViewModel commonGuideViewModel) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), true);
        this.g = commonGuideViewModel;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_common_guide_dialog, "layout", "ttlive_common_guide_dialog"));
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.guide_icon, "id", "guide_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.guide_title, "id", "guide_title")), TextView.class, "com.byted.broadcast.lite");
        this.d = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.guide_subtitle_container, "id", "guide_subtitle_container")), LinearLayout.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.guide_button_tv, "id", "guide_button_tv")), TextView.class, "com.byted.broadcast.lite");
        this.f = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.guide_button_iv, "id", "guide_button_iv")), HSImageView.class, "com.byted.broadcast.lite");
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.guide_dialog_blank, "id", "guide_dialog_blank"));
        if (findViewById != null) {
            findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        CommonGuideViewModel commonGuideViewModel = this.g;
        if (commonGuideViewModel != null) {
            CommonGuideViewModel.i a2 = commonGuideViewModel.getA().getA();
            if (ZeusTransformUtils.instanceOf(a2, CommonGuideViewModel.CommonGuideStateShow.class)) {
                this.a = ((CommonGuideViewModel.CommonGuideStateShow) ZeusTransformUtils.preCheckCast(a2, CommonGuideViewModel.CommonGuideStateShow.class, "com.byted.broadcast.lite")).getMessage();
                a();
            } else {
                dismiss();
            }
        }
    }

    private final void a() {
        User owner;
        String id;
        String str;
        User owner2;
        w wVar = this.a;
        if (wVar != null) {
            a(wVar.d, wVar.i);
            a(wVar.b);
            a(wVar.c);
            a(wVar.e, wVar.g);
            String str2 = wVar.f;
            kotlin.jvm.internal.l.b(str2, "this.buttonActionSchema");
            String str3 = "";
            if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(AudioTalkInviteAction.METHOD, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                HashMap hashMap = new HashMap();
                IService a2 = com.bytedance.android.live.m.e.a(m.class);
                if (a2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "voice_live");
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                if (currentRoom == null || (owner2 = currentRoom.getOwner()) == null || (str = owner2.getId()) == null) {
                    str = "";
                }
                map.put("anchor_id", str);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom != null ? Long.valueOf(currentRoom.getId()) : null));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "popup");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_apply_guide_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
            }
            String str4 = wVar.f;
            kotlin.jvm.internal.l.b(str4, "this.buttonActionSchema");
            if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(VideoTalkInviteAction.METHOD, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                HashMap hashMap2 = new HashMap();
                IService a3 = com.bytedance.android.live.m.e.a(m.class);
                if (a3 == null) {
                    kotlin.jvm.internal.l.a();
                }
                Room currentRoom2 = ((m) ZeusTransformUtils.preCheckCast(a3, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
                if (currentRoom2 != null && (owner = currentRoom2.getOwner()) != null && (id = owner.getId()) != null) {
                    str3 = id;
                }
                map2.put("anchor_id", str3);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom2 != null ? Long.valueOf(currentRoom2.getId()) : null));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("request_page", "popup");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_apply_guide_show", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[0]);
            }
        }
    }

    private final void a(ImageModel imageModel, boolean z) {
        if (z) {
            com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(this.b, ImageView.class, "com.byted.broadcast.lite"), imageModel);
        } else {
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.b, imageModel);
        }
    }

    private final void a(Text text) {
        TextView textView;
        Spannable b = b(text);
        if (b == null || (textView = this.c) == null) {
            return;
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(b, CharSequence.class, "com.byted.broadcast.lite"));
    }

    private final void a(List<? extends w.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                w.a aVar = (w.a) ZeusTransformUtils.preCheckCast(it.next(), w.a.class, "com.byted.broadcast.lite");
                String str = aVar.a;
                if (str != null) {
                    int hashCode = str.hashCode();
                    if (hashCode != -842613072) {
                        if (hashCode == 104387 && str.equals("img")) {
                            ImageModel imageModel = aVar.f;
                            ImageView imageView = new ImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                            com.bytedance.android.livesdk.chatroom.utils.l.a(imageView, imageModel, (z.a) ZeusTransformUtils.preCheckCast(new a(imageView), z.a.class, "com.byted.broadcast.lite"));
                            LinearLayout linearLayout = this.d;
                            if (linearLayout != null) {
                                linearLayout.addView((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"), linearLayout.getChildCount());
                            }
                        }
                    } else if (str.equals("rich_text")) {
                        String str2 = aVar.c;
                        int i = aVar.d;
                        String str3 = aVar.b;
                        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"));
                        try {
                            textView.setTextColor(Color.parseColor(str2));
                        } catch (IllegalArgumentException e) {
                            e.printStackTrace();
                        }
                        textView.setTextSize(i);
                        textView.setMaxLines(1);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        LinearLayout linearLayout2 = this.d;
                        if (linearLayout2 != null) {
                            linearLayout2.addView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), linearLayout2.getChildCount(), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LinearLayout.LayoutParams(-2, -2), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
            }
        }
    }

    /* compiled from: CommonGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/CommonGuideDialog$updateSubTitle$1$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements z.a {
        final /* synthetic */ ImageView a;

        public void a(ImageModel imageModel) {
        }

        public void a(ImageModel imageModel, Exception exc) {
        }

        a(ImageView imageView) {
            this.a = imageView;
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            int d = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_common_guide_secondary_icon_width, "dimen", "ttlive_common_guide_secondary_icon_width"));
            if (layoutParams != null) {
                layoutParams.height = d;
            }
            if (layoutParams != null) {
                layoutParams.width = (i / i2) * d;
            }
            this.a.setLayoutParams(layoutParams);
        }
    }

    private final void a(Text text, ImageModel imageModel) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(b(text), CharSequence.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.f, imageModel);
    }

    private final Spannable b(Text text) {
        if (text != null) {
            return com.bytedance.android.livesdk.chatroom.textmessage.e.a(text.getDefaultPattern(), text);
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        CommonGuideViewModel commonGuideViewModel = this.g;
        if (commonGuideViewModel != null) {
            Integer valueOf = v != null ? Integer.valueOf(v.getId()) : null;
            int mapRes = ZeusTransformUtils.mapRes(R.id.guide_dialog_blank, "id", "guide_dialog_blank");
            if (valueOf != null && valueOf.intValue() == mapRes) {
                commonGuideViewModel.getA().a((CommonGuideViewModel.h) ZeusTransformUtils.preCheckCast(new CommonGuideViewModel.a(), CommonGuideViewModel.h.class, "com.byted.broadcast.lite"));
                return;
            }
            int mapRes2 = ZeusTransformUtils.mapRes(R.id.guide_button_tv, "id", "guide_button_tv");
            if (valueOf != null && valueOf.intValue() == mapRes2) {
                CommonGuideViewModel.f a2 = commonGuideViewModel.getA();
                w wVar = this.a;
                a2.a((CommonGuideViewModel.h) ZeusTransformUtils.preCheckCast(new CommonGuideViewModel.CommonGuideActionHandleSchema(wVar != null ? wVar.f : null), CommonGuideViewModel.h.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
