package com.bytedance.android.livesdk.chatroom.textmessage;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.bh;
import com.bytedance.android.livesdk.chatroom.model.aj;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.util.MessageCommonColorUtil;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.message.j;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: AbsTextMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b<T extends i> {
    private int a;
    protected T b;
    protected boolean c;
    protected int d;
    public MessageSceneType e;
    protected aj f;
    protected boolean g;
    private long h;
    private boolean i;
    private String j;
    private Layout k;
    private Layout l;
    private boolean m;
    private List<ImageModel> n;

    /* compiled from: AbsTextMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void updateBitmap(Bitmap bitmap);
    }

    /* compiled from: AbsTextMessage.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.l.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0062b {
        void updateContent(Spannable spannable);
    }

    public abstract Spannable a();

    public void a(a aVar) {
    }

    public abstract boolean b();

    public abstract User c();

    boolean u() {
        return false;
    }

    public boolean w_() {
        return false;
    }

    public ImageModel x_() {
        return null;
    }

    /* compiled from: AbsTextMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum c {
        NORMAL,
        GAME,
        DISPLAY_TEXT,
        MESSAGE_FILTER;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }
    }

    public b(T t) {
        this(t, 0);
        k();
    }

    public b(T t, MessageSceneType messageSceneType) {
        this(t, 0);
        this.e = messageSceneType;
        k();
    }

    public b(T t, MessageSceneType messageSceneType, int i) {
        this(t, i);
        this.e = messageSceneType;
        k();
    }

    private void k() {
        User c2 = c();
        if (c2 != null) {
            List badgeImageList = c2.getBadgeImageList();
            if (Lists.isEmpty(badgeImageList)) {
                return;
            }
            Iterator it = badgeImageList.iterator();
            while (it.hasNext()) {
                if (((ImageModel) ZeusTransformUtils.preCheckCast(it.next(), ImageModel.class, "com.byted.broadcast.lite")).isAnimated()) {
                    this.d = 2;
                    return;
                }
            }
        }
    }

    public b(T t, int i) {
        this.c = false;
        this.a = 0;
        this.h = 0L;
        this.e = MessageSceneType.AUDIENCE_COMMENT_SECTION;
        this.f = new aj();
        this.g = false;
        this.m = false;
        this.n = null;
        this.b = t;
        this.d = i;
    }

    public List<ImageModel> r() {
        User c2;
        if (!b() || (c2 = c()) == null) {
            return null;
        }
        List<ImageModel> list = this.n;
        return list != null ? list : c2.getNewUserBadges();
    }

    public int getType() {
        return this.d;
    }

    public MessageSceneType s() {
        return this.e;
    }

    public boolean a(Context context) {
        if (c() == null) {
            return false;
        }
        bh bhVar = new bh(1, j.a(c()));
        bhVar.a(new bh.a("", TextUtils.equals(w(), this.j), w(), 2));
        com.bytedance.android.livesdk.ak.a.a().a(bhVar);
        return true;
    }

    public void d() {
        if (c() == null) {
            return;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(c()));
    }

    public T t() {
        return this.b;
    }

    public Spannable f() {
        return g().a();
    }

    public aj g() {
        if (this.f.a() == null || TextUtils.isEmpty(this.f.a().toString())) {
            if (this.b.supportDisplayText() && !u() && this.e != MessageSceneType.ANCHOR_MESSAGE_FILTER) {
                l();
            } else {
                this.f.a(a());
            }
        }
        return this.f;
    }

    private void l() {
        Text text;
        if (this.b.getBaseMessage() == null || this.b.getBaseMessage().displayText == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(this.b, ex.class)) {
            text = ((ex) ZeusTransformUtils.preCheckCast(this.b, ex.class, "com.byted.broadcast.lite")).c();
        } else {
            text = this.b.getBaseMessage().displayText;
        }
        String defaultPattern = text.getDefaultPattern();
        if (defaultPattern != null) {
            Logger.d("I18N_MESSAGE", "current message is " + this.b.getMessageType().getWsMethod());
            this.f = e.a(defaultPattern, text, v());
            return;
        }
        Logger.e("I18N_MESSAGE", "pattern is null");
    }

    public e.a v() {
        e.a a2 = e.a();
        a2.a(e());
        a2.d(h());
        a2.c(h());
        a2.b(h());
        a2.e(n());
        a2.a(w_());
        a2.a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        return a2;
    }

    public String w() {
        return c() == null ? "" : c().getId();
    }

    public String m() {
        return MessageStyleFormatter.e() ? MessageStyleFormatter.b() : "#3d000000";
    }

    public void a(List<ImageModel> list) {
        this.n = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public Layout x() {
        return this.k;
    }

    public void a(Layout layout) {
        this.k = layout;
    }

    public Layout y() {
        return this.l;
    }

    public void b(Layout layout) {
        this.l = layout;
    }

    public boolean z() {
        return this.i;
    }

    public void a(boolean z) {
        this.i = z;
    }

    public void a(String str) {
        this.j = str;
    }

    public int e() {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.DEFAULT, z()).getA();
        }
        return MessageCommonColorUtil.a.b(MessageSceneType.DEFAULT);
    }

    public int h() {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.DEFAULT, z()).getB();
        }
        return MessageCommonColorUtil.a.b(MessageSceneType.DEFAULT);
    }

    public String A() {
        if (TextUtils.equals(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), w())) {
            return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_comment_self_pronoun, "string", "ttlive_comment_self_pronoun"));
        }
        return null;
    }

    private int n() {
        if (MessageStyleFormatter.e()) {
            return MessageStyleFormatter.a(MessageStyleFormatter.c.SYSTEM, false).getB();
        }
        return MessageCommonColorUtil.a.b(MessageSceneType.DEFAULT);
    }

    public boolean B() {
        return this.m;
    }

    public void b(boolean z) {
        this.m = z;
    }

    public long C() {
        if (this.b.getBaseMessage() == null || this.b.getBaseMessage().priorityScore == 0) {
            return this.h;
        }
        return this.b.getBaseMessage().priorityScore;
    }

    public b a(long j) {
        this.h = j;
        return this;
    }

    public void a(ImageModel imageModel, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (imageModel == null || af.a(imageModel.mUrls) || aVar2 == null) {
            return;
        }
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(imageModel, new IHostFrescoHelper.GetBitmapCallBack(this, aVar2) { // from class: com.bytedance.android.livesdk.chatroom.textmessage.b.1
            final /* synthetic */ a a;
            final /* synthetic */ b b;

            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
            public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
            }

            {
                a aVar3 = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = aVar3;
            }

            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
            public void onNewResultImpl(Bitmap bitmap) {
                Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                a aVar3 = this.a;
                if (aVar3 != null) {
                    aVar3.updateBitmap(copy);
                }
            }
        });
    }

    public void c(boolean z) {
        this.c = z;
    }
}
