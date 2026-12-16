package com.bytedance.android.livesdk.chatroom.ui.decoration;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.arch.core.util.Function;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.event.aq;
import com.bytedance.android.livesdk.chatroom.model.RoomDecorationList;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: StickerPageFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/decoration/StickerPageFragment;", "Landroidx/fragment/app/Fragment;", "()V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "functionalListAdapter", "Lcom/bytedance/android/livesdk/chatroom/ui/decoration/RoomDecorationListAdapter;", "normalListAdapter", "stickers", "Lcom/bytedance/android/livesdk/chatroom/model/RoomDecorationList;", "createStickerRecyclerViewAdapter", "pageType", "", "getFunctionalStickers", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "getNormalList", "isTextStickerPage", "", "nextStepFragment", "selected", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StickerPageFragment extends Fragment {
    public static final a a = new a(null);
    private RoomDecorationList b;
    private com.bytedance.android.livesdk.chatroom.ui.decoration.a c;
    private com.bytedance.android.livesdk.chatroom.ui.decoration.a d;
    private com.bytedance.ies.sdk.widgets.a e;
    private HashMap f;

    public View a(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StickerPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "decoration", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "kotlin.jvm.PlatformType", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<I, O> implements Function<RoomDecoration, Void> {
        b() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((RoomDecoration) ZeusTransformUtils.preCheckCast(obj, RoomDecoration.class, "com.byted.broadcast.lite"));
        }

        public final Void a(RoomDecoration roomDecoration) {
            l.b(roomDecoration, "decoration");
            if (roomDecoration.isComposeSticker()) {
                StickerPageFragment.this.getChildFragmentManager().beginTransaction().setCustomAnimations(ZeusTransformUtils.mapRes(R.anim.ttlive_slide_in_right, "anim", "ttlive_slide_in_right"), ZeusTransformUtils.mapRes(R.anim.ttlive_slide_out_right, "anim", "ttlive_slide_out_right")).add(ZeusTransformUtils.mapRes(R.id.containerPreviewSticker, "id", "containerPreviewSticker"), StickerPageFragment.this.a(roomDecoration)).addToBackStack((String) null).commitAllowingStateLoss();
            } else {
                com.bytedance.android.livesdk.ak.a.a().a(new aq(roomDecoration));
            }
            return null;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        if (container != null) {
            return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_sticker_page, "layout", "ttlive_fragment_sticker_page"), container, false, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null) {
            l.a();
        }
        int i = arguments.getInt("extra.page_type");
        boolean b2 = b();
        this.c = b(i);
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.normalStickersRecyclerView, "id", "normalStickersRecyclerView")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView, "normalStickersRecyclerView");
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.c, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        if (b2) {
            this.d = b(i);
            RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.specialStickersRecyclerView, "id", "specialStickersRecyclerView")), RecyclerView.class, "com.byted.broadcast.lite");
            l.b(recyclerView2, "specialStickersRecyclerView");
            recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.d, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        RoomDecorationList roomDecorationList = this.b;
        if (roomDecorationList != null) {
            List<RoomDecoration> b3 = b(roomDecorationList);
            boolean z = !((Collection) ZeusTransformUtils.preCheckCast(b3, Collection.class, "com.byted.broadcast.lite")).isEmpty();
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.normalStickersTitle, "id", "normalStickersTitle")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "normalStickersTitle");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), b2);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.specialStickersTitle, "id", "specialStickersTitle")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "specialStickersTitle");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView2, View.class, "com.byted.broadcast.lite"), z);
            RecyclerView recyclerView3 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.specialStickersRecyclerView, "id", "specialStickersRecyclerView")), RecyclerView.class, "com.byted.broadcast.lite");
            l.b(recyclerView3, "specialStickersRecyclerView");
            ay.a((View) ZeusTransformUtils.preCheckCast(recyclerView3, View.class, "com.byted.broadcast.lite"), z);
            com.bytedance.android.livesdk.chatroom.ui.decoration.a aVar = this.c;
            if (aVar != null) {
                aVar.a(a(roomDecorationList));
            }
            com.bytedance.android.livesdk.chatroom.ui.decoration.a aVar2 = this.d;
            if (aVar2 != null) {
                aVar2.a(b3);
            }
        }
    }

    private final com.bytedance.android.livesdk.chatroom.ui.decoration.a b(int i) {
        return new com.bytedance.android.livesdk.chatroom.ui.decoration.a(i, (Function) ZeusTransformUtils.preCheckCast(new b(), Function.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Fragment a(RoomDecoration roomDecoration) {
        RoomDecorationList roomDecorationList = this.b;
        SetupPreviewStickerFragment a2 = SetupPreviewStickerFragment.a.a(roomDecoration, roomDecorationList != null ? roomDecorationList.getD() : false, this.e);
        if (a2.getArguments() == null) {
            a2.setArguments(new Bundle());
        }
        Bundle arguments = a2.getArguments();
        if (arguments == null) {
            l.a();
        }
        arguments.putAll(getArguments());
        return (Fragment) ZeusTransformUtils.preCheckCast(a2, Fragment.class, "com.byted.broadcast.lite");
    }

    private final List<RoomDecoration> a(RoomDecorationList roomDecorationList) {
        if (b()) {
            List<RoomDecoration> c = roomDecorationList.c();
            if (c == null) {
                return s.a();
            }
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj : iterable) {
                if (((RoomDecoration) ZeusTransformUtils.preCheckCast(obj, RoomDecoration.class, "com.byted.broadcast.lite")).isComposeSticker()) {
                    collection.add(obj);
                }
            }
            return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        }
        List<RoomDecoration> a2 = roomDecorationList.a();
        return a2 != null ? a2 : s.a();
    }

    private final List<RoomDecoration> b(RoomDecorationList roomDecorationList) {
        if (b()) {
            List<RoomDecoration> b2 = roomDecorationList.b();
            return b2 != null ? b2 : s.a();
        }
        return s.a();
    }

    private final boolean b() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getInt("extra.page_type") == 0;
    }

    /* compiled from: StickerPageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/decoration/StickerPageFragment$Companion;", "", "()V", "PAGE_TYPE", "", "newInstance", "Lcom/bytedance/android/livesdk/chatroom/ui/decoration/StickerPageFragment;", "decorations", "Lcom/bytedance/android/livesdk/chatroom/model/RoomDecorationList;", "pageType", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final StickerPageFragment a(RoomDecorationList roomDecorationList, int i, com.bytedance.ies.sdk.widgets.a aVar) {
            l.d(roomDecorationList, "decorations");
            Bundle bundle = new Bundle();
            bundle.putInt("extra.page_type", i);
            StickerPageFragment stickerPageFragment = new StickerPageFragment();
            stickerPageFragment.setArguments(bundle);
            stickerPageFragment.b = roomDecorationList;
            stickerPageFragment.e = aVar;
            return stickerPageFragment;
        }
    }
}
