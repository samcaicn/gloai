package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.debug.a;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DebugInfoView extends LinearLayout {
    private TextView a;
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView e;
    private com.bytedance.android.livesdk.chatroom.debug.a f;

    public DebugInfoView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public DebugInfoView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.b();
    }

    private void a() {
        setOrientation(1);
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_debug_chatroom_message_info, "layout", "ttlive_debug_chatroom_message_info"), this, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.digg_msg_number, "id", "digg_msg_number")), TextView.class, "com.byted.broadcast.lite");
        this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.gift_msg_number, "id", "gift_msg_number")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.member_msg_number, "id", "member_msg_number")), TextView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.chat_msg_number, "id", "chat_msg_number")), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.push_bits, "id", "push_bits")), TextView.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.debug.a aVar = new com.bytedance.android.livesdk.chatroom.debug.a();
        this.f = aVar;
        aVar.a(new a.InterfaceC0058a() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$DebugInfoView$sV3Y9RwJsCgIW6oTeOJCgz-SulA
            @Override // com.bytedance.android.livesdk.chatroom.debug.a.InterfaceC0058a
            public final void onMessageReceive(MessageType messageType, long j) {
                DebugInfoView.this.a(messageType, j);
            }
        });
        this.f.a(TTLiveSDKContext.getHostService().g().b());
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.did, "id", "did")), TextView.class, "com.byted.broadcast.lite");
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.uid, "id", "uid")), TextView.class, "com.byted.broadcast.lite")).setText(TTLiveSDKContext.getHostService().g().b());
        textView.setText(TTLiveSDKContext.getHostService().a().getServerDeviceId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.DebugInfoView$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MessageType.values().length];
            a = iArr;
            try {
                iArr[MessageType.GIFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MessageType.DIGG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MessageType.CHAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MessageType.MEMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(MessageType messageType, long j) {
        int i = AnonymousClass1.a[messageType.ordinal()];
        if (i == 1) {
            this.a.setText(String.valueOf(j));
            return;
        }
        if (i == 2) {
            this.c.setText(String.valueOf(j));
        } else if (i == 3) {
            this.b.setText(String.valueOf(j));
        } else {
            if (i != 4) {
                return;
            }
            this.d.setText(String.valueOf(j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(float f) {
        UIUtils.setText(this.e, ((int) f) + "kbps");
    }

    public void a(final float f) {
        this.e.getHandler().post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$DebugInfoView$xpvyAen-lKnxsZ_EE3-jgsWRVhQ
            @Override // java.lang.Runnable
            public final void run() {
                DebugInfoView.this.b(f);
            }
        });
    }
}
