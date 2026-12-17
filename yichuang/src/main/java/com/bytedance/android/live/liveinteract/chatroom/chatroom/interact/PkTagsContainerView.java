package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PkTagsContainerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000 *2\u00020\u0001:\u0001*B'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010 \u001a\u00020\u001cJ\u0006\u0010!\u001a\u00020\u001cJ\u0018\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0007H\u0002J>\u0010$\u001a\u00020\u001c2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010&2\u0006\u0010'\u001a\u00020\n2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010#\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020\u0012R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkTagsContainerView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isOldTag", "", "()Z", "setOldTag", "(Z)V", "mIsReportLog", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mShowFrom", "", "tagsContainerLeftWidth", "tagsContainerWidth", "getTagViewByTagData", "Landroid/view/View;", "tag", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRivalTag;", "getWidth", "view", "loadBackground", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "logTagShow", "reComputeWidth", "resetWidth", "setTag", "tagTextSize", "setTags", "battleRivalTags", "", "isReportLog", "room", "showFrom", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkTagsContainerView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4863a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f4864b;

    /* renamed from: c, reason: collision with root package name */
    private String f4865c;
    private Room d;
    private int e;
    private int f;
    private boolean g;
    private HashMap h;

    public PkTagsContainerView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public View a(int i) {
        if (this.h == null) {
            this.h = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.h.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkTagsContainerView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            java.lang.String r4 = ""
            r2.f4865c = r4
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_item_pk_tags_container
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_item_pk_tags_container"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTagsContainerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ PkTagsContainerView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    public final void setOldTag(boolean z) {
        this.g = z;
    }

    /* compiled from: PkTagsContainerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkTagsContainerView$Companion;", "", "()V", "ROOM_TAG_TEXT_SIZE", "", "TAG_MARGIN", "", "TV_TAG_PADDING_LEFT", "USER_TAG_TEXT_SIZE", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a(List<? extends BattleRivalTag> list, boolean z, Room room, int i, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(str, "showFrom");
        if (list2 == null) {
            return;
        }
        this.f4864b = z;
        this.d = room;
        this.f4865c = str;
        ((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite")).removeAllViews();
        int i2 = this.f;
        if (i2 == 0) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite")).post((Runnable) ZeusTransformUtils.preCheckCast(new c(this, list2, i), Runnable.class, "com.byted.broadcast.lite"));
            return;
        }
        this.e = i2;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            a((BattleRivalTag) ZeusTransformUtils.preCheckCast(it.next(), BattleRivalTag.class, "com.byted.broadcast.lite"), i);
        }
    }

    /* compiled from: PkTagsContainerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PkTagsContainerView f4870a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f4871b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4872c;

        c(PkTagsContainerView pkTagsContainerView, List list, int i) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.f4870a = pkTagsContainerView;
            this.f4871b = list2;
            this.f4872c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f4870a.f > 0) {
                return;
            }
            PkTagsContainerView pkTagsContainerView = this.f4870a;
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(pkTagsContainerView.a(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "tags_container");
            pkTagsContainerView.f = pkTagsContainerView.a((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
            PkTagsContainerView pkTagsContainerView2 = this.f4870a;
            pkTagsContainerView2.e = pkTagsContainerView2.f;
            Iterator it = this.f4871b.iterator();
            while (it.hasNext()) {
                this.f4870a.a((BattleRivalTag) ZeusTransformUtils.preCheckCast(it.next(), BattleRivalTag.class, "com.byted.broadcast.lite"), this.f4872c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(BattleRivalTag battleRivalTag, int i) {
        View b2 = b(battleRivalTag);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tag, "id", "tv_tag")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tagView.tv_tag");
        textView.setTextSize(i);
        if (a(b2) + an.a(4.0f) < this.e) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite")).addView(b2);
            a(battleRivalTag);
            this.e -= a(b2) + an.a(4.0f);
        }
    }

    private final void a(BattleRivalTag battleRivalTag) {
        String ownerUserId;
        if (this.f4864b) {
            HashMap hashMap = new HashMap();
            Room room = this.d;
            if (room != null && (ownerUserId = room.getOwnerUserId()) != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("show_user_id", ownerUserId.toString());
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str = battleRivalTag.content;
            l.b(str, "tag.content");
            map.put("content", str);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("show_from", this.f4865c);
            h.a().a("livesdk_pk_label_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        }
    }

    private final View b(BattleRivalTag battleRivalTag) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_interact_pk_user_tag, "layout", "ttlive_item_interact_pk_user_tag"), (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.chatroom.utils.l.d(battleRivalTag.iconImage)) {
            l.b(inflate, "tagView");
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ic_tag, "id", "ic_tag")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, "tagView.ic_tag");
            imageView.setVisibility(0);
            com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ic_tag, "id", "ic_tag")), ImageView.class, "com.byted.broadcast.lite"), battleRivalTag.iconImage);
            if (this.g) {
                ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ic_tag, "id", "ic_tag")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView2, "tagView.ic_tag");
                imageView2.getLayoutParams().width = an.a(8.0f);
                ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ic_tag, "id", "ic_tag")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView3, "tagView.ic_tag");
                imageView3.getLayoutParams().height = an.a(10.0f);
            }
        } else {
            l.b(inflate, "tagView");
            ImageView imageView4 = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ic_tag, "id", "ic_tag")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView4, "tagView.ic_tag");
            imageView4.setVisibility(8);
        }
        if (battleRivalTag.content != null) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tag, "id", "tv_tag")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tagView.tv_tag");
            textView.setVisibility(0);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tag, "id", "tv_tag")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "tagView.tv_tag");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(battleRivalTag.content, CharSequence.class, "com.byted.broadcast.lite"));
        }
        try {
            ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_tag, "id", "tv_tag")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor(battleRivalTag.fontColor));
        } catch (Throwable unused) {
        }
        if (com.bytedance.android.livesdk.chatroom.utils.l.d(battleRivalTag.backgroundImage)) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tag_container, "id", "tag_container")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "tagView.tag_container");
            View view = (View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite");
            ImageModel imageModel = battleRivalTag.backgroundImage;
            l.b(imageModel, "tag.backgroundImage");
            a(view, imageModel);
            if (com.bytedance.android.livesdk.chatroom.utils.l.d(battleRivalTag.iconImage)) {
                ((LinearLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tag_container, "id", "tag_container")), LinearLayout.class, "com.byted.broadcast.lite")).setPadding(0, 0, an.a(4.0f), 0);
                if (this.g) {
                    ((LinearLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tag_container, "id", "tag_container")), LinearLayout.class, "com.byted.broadcast.lite")).setPadding(an.a(4.0f), 0, an.a(4.0f), 0);
                }
            } else {
                ((LinearLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tag_container, "id", "tag_container")), LinearLayout.class, "com.byted.broadcast.lite")).setPadding(an.a(3.0f), 0, an.a(4.0f), 0);
            }
        } else {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tag_container, "id", "tag_container")), LinearLayout.class, "com.byted.broadcast.lite")).setPadding(0, 0, 0, 0);
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkTagsContainerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageModel f4866a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4867b;

        b(ImageModel imageModel, View view) {
            this.f4866a = imageModel;
            this.f4867b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.utils.l.a(this.f4866a).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.f4867b), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Bitmap>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTagsContainerView.b.1
                public /* synthetic */ void accept(Object obj) {
                    a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
                }

                public final void a(Bitmap bitmap) {
                    b.this.f4867b.setBackground((Drawable) ZeusTransformUtils.preCheckCast(new BitmapDrawable(bitmap), Drawable.class, "com.byted.broadcast.lite"));
                }
            }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTagsContainerView.b.2
                public /* synthetic */ void accept(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }

                public final void a(Throwable th) {
                    l.d(th, "obj");
                    th.printStackTrace();
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(View view, ImageModel imageModel) {
        view.post((Runnable) ZeusTransformUtils.preCheckCast(new b(imageModel, view), Runnable.class, "com.byted.broadcast.lite"));
    }

    public final int a(View view) {
        l.d(view, "view");
        if (view.getWidth() == 0) {
            view.measure(0, 0);
            return view.getMeasuredWidth();
        }
        return view.getWidth();
    }

    public final void a() {
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout, "tags_container");
        this.f = a((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
    }

    public final void b() {
        this.f = 0;
    }
}
