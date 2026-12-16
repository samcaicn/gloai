package com.bytedance.android.livesdk.chatroom.end;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveBroadcastEndActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/end/LiveBroadcastEndActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "createLiveBroadcastEndFragment", "Landroidx/fragment/app/Fragment;", "finishUrl", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastEndActivity extends AppCompatActivity {
    public void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.mapRes(R.layout.activity_live_broadcast_end, "layout", "activity_live_broadcast_end"));
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
            window.addFlags(128);
            window.setBackgroundDrawable(null);
        }
        Bundle bundle = new Bundle();
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            bundle = extras;
        }
        Fragment a = a((CharSequence) ZeusTransformUtils.preCheckCast(bundle.getString("live_end_finish_url"), CharSequence.class, "com.byted.broadcast.lite"));
        if (a != null) {
            a.setArguments(bundle);
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        l.b(beginTransaction, "supportFragmentManager.beginTransaction()");
        beginTransaction.add(ZeusTransformUtils.mapRes(R.id.end_fragment_container, "id", "end_fragment_container"), a);
        beginTransaction.commit();
    }

    public final Fragment a(CharSequence charSequence) {
        return (Fragment) ZeusTransformUtils.preCheckCast(!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite")) ? new g() : new b(), Fragment.class, "com.byted.broadcast.lite");
    }
}
